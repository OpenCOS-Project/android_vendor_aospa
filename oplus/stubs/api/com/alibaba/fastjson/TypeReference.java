package com.alibaba.fastjson;

import com.alibaba.fastjson.util.ParameterizedTypeImpl;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public abstract class TypeReference<T> {
    public static final Type LIST_STRING = new TypeReference<List<String>>() {}.getType();
    public static ConcurrentMap classTypeCache = new ConcurrentHashMap();
    public Type type;

    protected TypeReference() {
        Type superclass = getClass().getGenericSuperclass();
        if (superclass instanceof ParameterizedType) {
            type = ((ParameterizedType) superclass).getActualTypeArguments()[0];
        }
    }

    public Type getType() {
        return type;
    }

    public Class<? super T> getRawType() {
        if (type instanceof Class) {
            return (Class<? super T>) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class<? super T>) ((ParameterizedType) type).getRawType();
        }
        return null;
    }

    public static Type intern(ParameterizedTypeImpl type) {
        return type;
    }

    public static Type handlerParameterizedType(ParameterizedType type, Type[] args, int index) {
        return type;
    }

    public TypeReference(java.lang.reflect.Type[] arg0) { }
}
