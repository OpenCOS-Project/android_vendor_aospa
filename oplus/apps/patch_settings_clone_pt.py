"""Cópia de trabalho para o prebuilt de Settings v48, antes da assinatura."""
import hashlib
import pathlib
import sys
import zipfile

def patch(data):
    if hashlib.sha256(data).hexdigest() != 'ba1bb71b9f220a47653ac22b738aefe47e264dea773ae7b685ac28a5c01606d8':
        raise ValueError('resources.arsc fora da base v48. Revise os IDs com aapt2')
    out = bytearray(data)
    for pos, old, new in [
        (0x19dcf66, 'Insira a senha do clone do sistema',
                    'Insira a senha da tela de bloqueio'),
        (0x19d7b68, 'Esta senha está sendo usada para o clone do sistema. Introduza outra senha.',
                    'Esta senha já foi usada. Para continuar, escolha uma senha diferente desta.'),
    ]:
        before, after = old.encode(), new.encode()
        if len(old) != len(new) or len(before) != len(after):
            raise ValueError('Tamanhos incompatíveis')
        if data.count(before) != 1 or data[pos-2:pos+len(before)+1] != bytes([len(old), len(before)]) + before + b'\0':
            raise ValueError(hex(pos))
        out[pos:pos+len(before)] = after
    return out

if __name__ == '__main__':
    src, dst = map(pathlib.Path, sys.argv[1:])
    with zipfile.ZipFile(src) as z:
        patched = patch(z.read('resources.arsc'))
        with zipfile.ZipFile(dst, 'x') as w:
            for e in z.infolist():
                w.writestr(e, patched if e.filename == 'resources.arsc' else z.read(e))
