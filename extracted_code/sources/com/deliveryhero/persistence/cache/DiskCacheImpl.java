package com.deliveryhero.persistence.cache;

import com.deliveryhero.persistence.serializers.Serializer;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J+\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0016¢\u0006\u0002\u0010\fJ9\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u0002H\b2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0016¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/deliveryhero/persistence/cache/DiskCacheImpl;", "Lcom/deliveryhero/persistence/cache/DiskCache;", "serializer", "Lcom/deliveryhero/persistence/serializers/Serializer;", "localStorage", "Lcom/deliveryhero/persistence/cache/LocalStorage;", "(Lcom/deliveryhero/persistence/serializers/Serializer;Lcom/deliveryhero/persistence/cache/LocalStorage;)V", "get", "T", "key", "", "Lkotlinx/serialization/KSerializer;", "(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;", "put", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, RemoteMessageConst.TTL, "", "(Ljava/lang/String;Ljava/lang/Object;JLkotlinx/serialization/KSerializer;)V", "remove", "pandora-persistence_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class DiskCacheImpl implements DiskCache {
    private final LocalStorage localStorage;
    private final Serializer serializer;

    public DiskCacheImpl(Serializer serializer, LocalStorage localStorage) {
        Intrinsics.d(serializer, "serializer");
        Intrinsics.d(localStorage, "localStorage");
        this.serializer = serializer;
        this.localStorage = localStorage;
    }

    @Override // com.deliveryhero.persistence.cache.DiskCache
    public <T> T get(String key, KSerializer serializer) {
        CacheData cacheData;
        Intrinsics.d(key, "key");
        Intrinsics.d(serializer, "serializer");
        String string = this.localStorage.getString(key);
        if (string != null) {
            cacheData = (CacheData) this.serializer.deserialize(string, CacheData.INSTANCE.serializer(serializer));
            if (cacheData != null ? cacheData.isExpired() : false) {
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

    @Override // com.deliveryhero.persistence.cache.DiskCache
    public <T> void put(String key, T value, long ttl, KSerializer serializer) {
        Intrinsics.d(key, "key");
        Intrinsics.d(serializer, "serializer");
        this.localStorage.putString(key, this.serializer.serialize(new CacheData(value, ttl), CacheData.INSTANCE.serializer(serializer)));
    }

    @Override // com.deliveryhero.persistence.cache.DiskCache
    public void remove(String key) {
        Intrinsics.d(key, "key");
        this.localStorage.remove(key);
    }
}
