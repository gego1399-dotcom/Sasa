package com.incognia.internal;

/* loaded from: classes.dex */
public final class ecq implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final oVD f37170W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37171b;

    public ecq(String str, oVD ovd) {
        this.f37171b = str;
        this.f37170W = ovd;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35489z = this.f37170W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37171b;
    }
}
