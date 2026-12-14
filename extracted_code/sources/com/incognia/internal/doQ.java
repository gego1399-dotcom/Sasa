package com.incognia.internal;

/* loaded from: classes.dex */
public final class doQ implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final bXV f37121W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37122b;

    public doQ(String str, bXV bxv) {
        this.f37122b = str;
        this.f37121W = bxv;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35465Pk = this.f37121W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37122b;
    }
}
