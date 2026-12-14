package com.incognia.internal;

/* loaded from: classes.dex */
public final class CSC implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final LA0 f35246W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35247b;

    public CSC(String str, LA0 la0) {
        this.f35247b = str;
        this.f35246W = la0;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35247b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35482r = this.f35246W;
    }
}
