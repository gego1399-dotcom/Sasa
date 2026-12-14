package com.incognia.internal;

/* loaded from: classes4.dex */
public final class Vpx implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final HLa f36597W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36598b;

    public Vpx(String str, HLa hLa) {
        this.f36598b = str;
        this.f36597W = hLa;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.Lu = this.f36597W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36598b;
    }
}
