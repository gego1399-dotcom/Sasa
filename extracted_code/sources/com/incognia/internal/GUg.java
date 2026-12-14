package com.incognia.internal;

/* loaded from: classes.dex */
public final class GUg implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final DdD f35560W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35561b;

    public GUg(String str, DdD ddD) {
        this.f35561b = str;
        this.f35560W = ddD;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.DOu = this.f35560W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35561b;
    }
}
