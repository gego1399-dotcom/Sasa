package com.deliveryhero.persistence.cache;

import com.deliveryhero.persistence.serializers.SerializerInterface;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.c;
import kotlin.jvm.internal.Intrinsics;

@c
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J+\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\fH\u0016¢\u0006\u0002\u0010\rJ%\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010J+\u0010\u0011\u001a\u00020\u0012\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u0002H\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/deliveryhero/persistence/cache/DiskCacheLegacyImpl;", "Lcom/deliveryhero/persistence/cache/DiskCacheLegacy;", "localStorage", "Lcom/deliveryhero/persistence/cache/LocalStorage;", "serializer", "Lcom/deliveryhero/persistence/serializers/SerializerInterface;", "(Lcom/deliveryhero/persistence/cache/LocalStorage;Lcom/deliveryhero/persistence/serializers/SerializerInterface;)V", "get", "T", "key", "", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "put", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, RemoteMessageConst.TTL, "", "(Ljava/lang/String;Ljava/lang/Object;J)V", "remove", "pandora-persistence_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class DiskCacheLegacyImpl implements DiskCacheLegacy {
    private final LocalStorage localStorage;
    private final SerializerInterface serializer;

    public DiskCacheLegacyImpl(LocalStorage localStorage, SerializerInterface serializer) {
        Intrinsics.d(localStorage, "localStorage");
        Intrinsics.d(serializer, "serializer");
        this.localStorage = localStorage;
        this.serializer = serializer;
    }

    @Override // com.deliveryhero.persistence.cache.DiskCacheLegacy
    public <T> T get(String key, Class<T> clazz) {
        Intrinsics.d(key, "key");
        Intrinsics.d(clazz, "clazz");
        return (T) get(key, (Type) clazz);
    }

    @Override // com.deliveryhero.persistence.cache.DiskCacheLegacy
    public <T> void put(String key, T value, long ttl) {
        Intrinsics.d(key, "key");
        this.localStorage.putString(key, this.serializer.serialize(new CacheData(value, ttl)));
    }

    @Override // com.deliveryhero.persistence.cache.DiskCacheLegacy
    public void remove(String key) {
        Intrinsics.d(key, "key");
        this.localStorage.remove(key);
    }

    @Override // com.deliveryhero.persistence.cache.DiskCacheLegacy
    public <T> T get(String key, Type type) {
        CacheData cacheData;
        Intrinsics.d(key, "key");
        Intrinsics.d(type, "type");
        String string = this.localStorage.getString(key);
        if (string != null) {
            cacheData = (CacheData) this.serializer.deSerialize(string, TypeToken.getParameterized(CacheData.class, type).getType());
            if (cacheData != null && cacheData.isExpired()) {
                remove(key);
            }
        } else {
            cacheData = null;
        }
        if (cacheData == null || cacheData.isExpired()) {
            return null;
        }
        return (T) cacheData.getData();
    }
}
