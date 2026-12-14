package com.google.android.gms.auth.api.signin.internal;

/* loaded from: classes3.dex */
public class HashAccumulator {

    /* renamed from: a, reason: collision with root package name */
    public int f28643a = 1;

    public HashAccumulator addObject(Object obj) {
        this.f28643a = (this.f28643a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int hash() {
        return this.f28643a;
    }
}
