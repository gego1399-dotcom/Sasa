package com.incognia.internal;

/* loaded from: classes.dex */
public final class L implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final SO f35823W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35824b;

    public L(String str, SO so) {
        this.f35824b = str;
        this.f35823W = so;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35468S = this.f35823W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35824b;
    }
}
