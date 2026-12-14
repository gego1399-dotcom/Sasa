package com.incognia.internal;

/* loaded from: classes4.dex */
public final class kL implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final OH f37543W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37544b;

    public kL(String str, OH oh2) {
        this.f37544b = str;
        this.f37543W = oh2;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37544b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35464P = this.f37543W;
    }
}
