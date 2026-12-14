package com.incognia.internal;

/* loaded from: classes.dex */
public final class K5 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final IlU f35775W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35776b;

    public K5(String str, IlU ilU) {
        this.f35776b = str;
        this.f35775W = ilU;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.a2F = this.f35775W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35776b;
    }
}
