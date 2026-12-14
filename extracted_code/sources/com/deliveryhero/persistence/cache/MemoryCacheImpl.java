package com.deliveryhero.persistence.cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MemoryCacheImpl implements MemoryCache {
    private Map<String, CacheData> cache = new ConcurrentHashMap();

    @Override // com.deliveryhero.persistence.cache.MemoryCache
    public <T> T get(String str) {
        CacheData cacheData = this.cache.get(str);
        if (cacheData != null && cacheData.isExpired()) {
            remove(str);
        }
        if (cacheData == null || cacheData.isExpired()) {
            return null;
        }
        return (T) cacheData.getData();
    }

    @Override // com.deliveryhero.persistence.cache.MemoryCache
    public <T> void put(String str, T t9, long j10) {
        this.cache.put(str, new CacheData(t9, j10));
    }

    @Override // com.deliveryhero.persistence.cache.MemoryCache
    public void remove(String str) {
        this.cache.remove(str);
    }

    @Override // com.deliveryhero.persistence.cache.MemoryCache
    public <T> void put(String str, T t9) {
        put(str, t9, 0L);
    }
}
