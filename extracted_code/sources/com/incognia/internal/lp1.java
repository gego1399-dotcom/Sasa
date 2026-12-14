package com.incognia.internal;

/* loaded from: classes4.dex */
public final class lp1 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final GW f37635W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37636b;

    public lp1(String str, GW gw) {
        this.f37636b = str;
        this.f37635W = gw;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37636b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35476el = this.f37635W;
    }
}
