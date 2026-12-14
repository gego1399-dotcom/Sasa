package com.incognia.internal;

/* loaded from: classes.dex */
public final class b implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final N6W f36925W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36926b;

    public b(String str, N6W n6w) {
        this.f36926b = str;
        this.f36925W = n6w;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.nT = this.f36925W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36926b;
    }
}
