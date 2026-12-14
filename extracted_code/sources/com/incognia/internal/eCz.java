package com.incognia.internal;

/* loaded from: classes.dex */
public final class eCz implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final py f37145W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37146b;

    public eCz(String str, py pyVar) {
        this.f37146b = str;
        this.f37145W = pyVar;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37146b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.AL = this.f37145W;
    }
}
