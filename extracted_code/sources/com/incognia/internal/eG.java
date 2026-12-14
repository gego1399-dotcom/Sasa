package com.incognia.internal;

/* loaded from: classes.dex */
public final class eG implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final fKw f37148W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37149b;

    public eG(String str, fKw fkw) {
        this.f37149b = str;
        this.f37148W = fkw;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37149b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35469Uj = this.f37148W;
    }
}
