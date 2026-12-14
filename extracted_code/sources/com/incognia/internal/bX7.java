package com.incognia.internal;

/* loaded from: classes.dex */
public final class bX7 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final Ip7 f36978W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36979b;

    public bX7(String str, Ip7 ip7) {
        this.f36979b = str;
        this.f36978W = ip7;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36979b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.jgi = this.f36978W;
    }
}
