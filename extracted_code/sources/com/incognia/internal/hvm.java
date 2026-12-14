package com.incognia.internal;

/* loaded from: classes.dex */
public final class hvm implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final K0 f37372W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37373b;

    public hvm(String str, K0 k02) {
        this.f37373b = str;
        this.f37372W = k02;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37373b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.H02 = this.f37372W;
    }
}
