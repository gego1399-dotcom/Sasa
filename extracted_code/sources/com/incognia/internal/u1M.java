package com.incognia.internal;

/* loaded from: classes.dex */
public final class u1M implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final Zyk f38232W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38233b;

    public u1M(String str, Zyk zyk) {
        this.f38233b = str;
        this.f38232W = zyk;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f38233b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35466Q = this.f38232W;
    }
}
