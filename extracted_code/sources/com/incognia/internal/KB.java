package com.incognia.internal;

/* loaded from: classes4.dex */
public final class KB implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final G4 f35780W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35781b;

    public KB(String str, G4 g42) {
        this.f35781b = str;
        this.f35780W = g42;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35781b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.j43 = this.f35780W;
    }
}
