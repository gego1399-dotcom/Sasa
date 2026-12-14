package com.incognia.internal;

/* loaded from: classes.dex */
public final class h7 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final hCR f37314W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37315b;

    public h7(String str, hCR hcr) {
        this.f37315b = str;
        this.f37314W = hcr;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.oI = this.f37314W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37315b;
    }
}
