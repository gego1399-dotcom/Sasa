package com.incognia.internal;

/* loaded from: classes.dex */
public final class dg implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final N8 f37114W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37115b;

    public dg(String str, N8 n82) {
        this.f37115b = str;
        this.f37114W = n82;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37115b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.i2a = this.f37114W;
    }
}
