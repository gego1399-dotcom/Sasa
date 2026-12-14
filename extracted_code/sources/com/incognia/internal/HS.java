package com.incognia.internal;

/* loaded from: classes.dex */
public final class HS implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final gQi f35629W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35630b;

    public HS(String str, gQi gqi) {
        this.f35630b = str;
        this.f35629W = gqi;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35630b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.FL = this.f35629W;
    }
}
