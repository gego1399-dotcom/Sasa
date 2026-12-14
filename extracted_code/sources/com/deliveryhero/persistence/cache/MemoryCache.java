package com.deliveryhero.persistence.cache;

/* loaded from: classes.dex */
public interface MemoryCache {
    <T> T get(String str);

    <T> void put(String str, T t9);

    <T> void put(String str, T t9, long j10);

    void remove(String str);
}
