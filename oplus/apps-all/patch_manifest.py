import struct, zipfile
def parse_axml(data):
 # returns list of (element, attrs dict name->value)
 strings=[]
 def u16(o): return struct.unpack_from('<H',data,o)[0]
 def u32(o): return struct.unpack_from('<I',data,o)[0]
 off=8; resmap=[]
 elems=[]; stack=[]
 while off < len(data):
  typ,hsize,size=struct.unpack_from('<HHI',data,off)
  if size<=0: break
  if typ==0x0001: # string pool
   count,stylecount,flags,strstart,stylesstart=struct.unpack_from('<IIIII',data,off+8)
   utf8=flags&0x100
   for i in range(count):
    so=off+strstart+u32(off+hsize+i*4)
    if utf8:
     # u8 len(s)
     p=so
     for _ in range(2):
      b=data[p]; p+=1
      if b&0x80: p+=1
     end=data.find(b'\x00',p); strings.append(data[p:end].decode('utf-8','replace'))
    else:
     ln=u16(so); p=so+2
     if ln&0x8000: ln=((ln&0x7fff)<<16)|u16(p); p+=2
     strings.append(data[p:p+ln*2].decode('utf-16-le','replace'))
  elif typ==0x0180:
   resmap=[u32(off+hsize+i*4) for i in range((size-hsize)//4)]
  elif typ==0x0102: # start element
   ns,name=struct.unpack_from('<II',data,off+16)
   attrstart,attrsize,attrcount=struct.unpack_from('<HHH',data,off+24)
   attrs={}
   for i in range(attrcount):
    ao=off+16+attrstart+i*attrsize
    ans,aname,raw=struct.unpack_from('<III',data,ao)
    vsize,vzero,vtype,vdata=struct.unpack_from('<HBBI',data,ao+12)
    key=strings[aname] if aname < len(strings) else str(aname)
    if raw!=0xffffffff and raw < len(strings): val=strings[raw]
    elif vtype==0x03: val=strings[vdata] if vdata < len(strings) else vdata
    elif vtype==0x12: val=bool(vdata)
    elif vtype in (0x10,0x11): val=vdata if vdata<0x80000000 else vdata-0x100000000
    else: val=vdata
    attrs[key]=val
   elems.append((strings[name],attrs))
  off+=size
 return elems
def manifest(path):
 z=zipfile.ZipFile(path)
 return parse_axml(z.read('AndroidManifest.xml'))

import struct, zipfile, os, re, sys

def u16(b,o): return struct.unpack_from('<H',b,o)[0]
def u32(b,o): return struct.unpack_from('<I',b,o)[0]

def parse_pool(data,off):
    typ,hsize,size=struct.unpack_from('<HHI',data,off)
    count,stylecount,flags,strstart,stylesstart=struct.unpack_from('<IIIII',data,off+8)
    strings=[]
    for i in range(count):
        so=off+strstart+u32(data,off+hsize+i*4)
        if flags&0x100:
            p=so
            for _ in range(2):
                bb=data[p]; p+=1
                if bb&0x80: p+=1
            end=data.find(b'\x00',p); strings.append(data[p:end].decode('utf-8','replace'))
        else:
            ln=u16(data,so); p=so+2
            if ln&0x8000: ln=((ln&0x7fff)<<16)|u16(data,p); p+=2
            strings.append(data[p:p+ln*2].decode('utf-16-le','replace'))
    return strings,flags,size

def build_pool(strings,flags):
    utf8=flags&0x100
    offsets=[]; blob=b''
    for s in strings:
        offsets.append(len(blob))
        if utf8:
            enc=s.encode('utf-8'); u16len=len(s)
            def enc_len(n):
                return bytes([n]) if n<0x80 else bytes([0x80|(n>>8),n&0xff])
            blob+=enc_len(u16len)+enc_len(len(enc))+enc+b'\x00'
        else:
            enc=s.encode('utf-16-le'); ln=len(s)
            if ln>=0x8000: blob+=struct.pack('<HH',0x8000|(ln>>16),ln&0xffff)
            else: blob+=struct.pack('<H',ln)
            blob+=enc+b'\x00\x00'
    while len(blob)%4: blob+=b'\x00'
    hsize=28; strstart=hsize+len(strings)*4
    size=strstart+len(blob)
    out=struct.pack('<HHI',0x0001,hsize,size)+struct.pack('<IIIII',len(strings),0,flags,strstart,0)
    for o in offsets: out+=struct.pack('<I',o)
    out+=blob
    return out

def make_element(name_idx,attrs,line=1):
    # attrs: list of (ns_idx,name_idx,raw_idx,datatype,data)
    size=16+20+len(attrs)*20
    out=struct.pack('<HHI',0x0102,16,size)+struct.pack('<II',line,0xffffffff)
    out+=struct.pack('<II',0xffffffff,name_idx)
    out+=struct.pack('<HHHHHH',20,20,len(attrs),0,0,0)
    for ns,an,raw,dt,val in attrs:
        out+=struct.pack('<IIIHBBI',ns,an,raw,8,0,dt,val)
    return out

def make_end(name_idx,line=1):
    return struct.pack('<HHI',0x0103,16,24)+struct.pack('<II',line,0xffffffff)+struct.pack('<II',0xffffffff,name_idx)

def patch_manifest(data,permissions,libraries):
    # find chunks
    off=8; pool_off=None; resmap_off=None; app_off=None
    strings=None; flags=0
    elems=[]
    while off<len(data):
        typ,hsize,size=struct.unpack_from('<HHI',data,off)
        if size<=0: break
        if typ==0x0001:
            pool_off=off; strings,flags,_=parse_pool(data,off)
        elif typ==0x0180:
            resmap_off=off
        elif typ==0x0102:
            ns,name=struct.unpack_from('<II',data,off+16)
            if strings and strings[name]=='application' and app_off is None:
                app_off=off
        off+=size
    if pool_off is None or app_off is None: raise ValueError('pool/app not found')
    idx={s:i for i,s in enumerate(strings)}
    def add(s):
        if s not in idx:
            idx[s]=len(strings); strings.append(s)
        return idx[s]
    ns_idx=add('http://schemas.android.com/apk/res/android')
    name_idx=add('name'); required_idx=add('required')
    up_idx=add('uses-permission'); ul_idx=add('uses-library')
    inserts=b''
    for p in permissions:
        inserts+=make_element(up_idx,[(ns_idx,name_idx,add(p),0x03,idx[p])])+make_end(up_idx)
    lib_inserts=b''
    for lib in libraries:
        lib_inserts+=make_element(ul_idx,[(ns_idx,name_idx,add(lib),0x03,idx[lib]),(ns_idx,required_idx,0xffffffff,0x12,0)])+make_end(ul_idx)
    if not inserts and not lib_inserts: return data
    new_pool=build_pool(strings,flags)
    # rebuild: header(8) + new_pool + chunks between pool end and app (resmap extended) + inserts + rest from app
    pool_size=u32(data,pool_off+4) if False else struct.unpack_from('<I',data,pool_off+4)[0]
    middle=data[pool_off+pool_size:app_off]
    # extend resmap if required/name index beyond entries
    if resmap_off is not None:
        rel=resmap_off-(pool_off+pool_size)
        rtyp,rhsize,rsize=struct.unpack_from('<HHI',middle,rel)
        entries=(rsize-rhsize)//4
        need=max(name_idx,required_idx)+1
        if need>entries:
            ext=b'\x00'*((need-entries)*4)
            new_rsize=rsize+len(ext)
            middle=middle[:rel]+struct.pack('<HHI',rtyp,rhsize,new_rsize)+middle[rel+8:]
            # insert ext at end of resmap chunk
            middle=middle[:rel+new_rsize-len(ext)]+ext+middle[rel+new_rsize-len(ext):]
            # set res ids
            m=bytearray(middle)
            struct.pack_into('<I',m,rel+rhsize+name_idx*4,0x01010003)
            struct.pack_into('<I',m,rel+rhsize+required_idx*4,0x0101028e)
            middle=bytes(m)
    app_size=struct.unpack_from('<I',data,app_off+4)[0]
    out=data[:8]+new_pool+middle+inserts+data[app_off:app_off+app_size]+lib_inserts+data[app_off+app_size:]
    out=out[:4]+struct.pack('<I',len(out))+out[8:]
    return out

MEDIA_EXTENSIONS = {
    ".aac", ".amr", ".avi", ".awb", ".flac", ".imy", ".m2ts", ".m4a",
    ".mid", ".midi", ".mkv", ".mov", ".mp3", ".mp4", ".mpeg", ".mpg",
    ".mxmf", ".ogg", ".opus", ".rtttl", ".ts", ".wav", ".webm", ".wma",
    ".wmv", ".xmf", ".3gp",
}

def stored_entry(name):
    lower = name.lower()
    return (lower == "resources.arsc" or lower.endswith(".so")
            or re.match(r"res/raw[^/]*/", lower) is not None
            or os.path.splitext(lower)[1] in MEDIA_EXTENSIONS)

def patch_apk(path,permissions=(),libraries=()):
    elems=manifest(path)
    have_perm={at.get('name') for el,at in elems if el.startswith('uses-permission')}
    have_lib={at.get('name') for el,at in elems if el=='uses-library'}
    perms=[p for p in permissions if p not in have_perm]
    libs=[l for l in libraries if l not in have_lib]
    if not perms and not libs: return False
    zin=zipfile.ZipFile(path)
    data=zin.read('AndroidManifest.xml')
    new=patch_manifest(data,perms,libs)
    tmp=path+'.tmp'; zout=zipfile.ZipFile(tmp,'w',zipfile.ZIP_DEFLATED)
    for item in zin.infolist():
        content=new if item.filename=='AndroidManifest.xml' else zin.read(item.filename)
        compress=zipfile.ZIP_STORED if stored_entry(item.filename) else zipfile.ZIP_DEFLATED
        zout.writestr(zipfile.ZipInfo(item.filename,item.date_time),content,compress_type=compress)
    zin.close(); zout.close(); os.replace(tmp,path)
    print(f'manifest patched {path} +perms={perms} +libs={libs}')
    return True
