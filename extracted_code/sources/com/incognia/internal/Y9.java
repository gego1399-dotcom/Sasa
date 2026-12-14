package com.incognia.internal;

/* loaded from: classes.dex */
public final class Y9 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final hvw f36773W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36774b;

    public Y9(String str, hvw hvwVar) {
        this.f36774b = str;
        this.f36773W = hvwVar;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.CM5 = this.f36773W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36774b;
    }
}
