package com.deliveryhero.persistence.serializers;

import com.google.gson.i;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

/* loaded from: classes3.dex */
public class GsonSerializer implements SerializerInterface {
    private i gson;

    public GsonSerializer(i iVar) {
        this.gson = iVar;
    }

    @Override // com.deliveryhero.persistence.serializers.SerializerInterface
    public <T> T deSerialize(String str, Class<T> cls) {
        return (T) this.gson.c(str, cls);
    }

    @Override // com.deliveryhero.persistence.serializers.SerializerInterface
    public String serialize(Object obj) {
        return this.gson.h(obj);
    }

    @Override // com.deliveryhero.persistence.serializers.SerializerInterface
    public <T> T deSerialize(String str, TypeToken<T> typeToken) {
        return (T) this.gson.d(str, typeToken.getType());
    }

    @Override // com.deliveryhero.persistence.serializers.SerializerInterface
    public <T> T deSerialize(String str, Type type) {
        return (T) this.gson.d(str, type);
    }
}
