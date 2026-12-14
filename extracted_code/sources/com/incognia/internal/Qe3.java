package com.incognia.internal;

/* loaded from: classes.dex */
public final class Qe3 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final vY f36302W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36303b;

    public Qe3(String str, vY vYVar) {
        this.f36303b = str;
        this.f36302W = vYVar;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.hod = this.f36302W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36303b;
    }
}
