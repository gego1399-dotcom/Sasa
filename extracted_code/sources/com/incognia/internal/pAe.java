package com.incognia.internal;

/* loaded from: classes4.dex */
public final class pAe implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final Kq f37843W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37844b;

    public pAe(String str, Kq kq) {
        this.f37844b = str;
        this.f37843W = kq;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37844b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.mn = this.f37843W;
    }
}
