package com.incognia.internal;

/* loaded from: classes.dex */
public final class chP implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final fKN f37051W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37052b;

    public chP(String str, fKN fkn) {
        this.f37052b = str;
        this.f37051W = fkn;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.Sn = this.f37051W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37052b;
    }
}
