package com.incognia.internal;

/* loaded from: classes.dex */
public final class YCr implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final qfn f36775W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36776b;

    public YCr(String str, qfn qfnVar) {
        this.f36776b = str;
        this.f36775W = qfnVar;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36776b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.Gw = this.f36775W;
    }
}
