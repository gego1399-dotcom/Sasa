package com.incognia.internal;

/* loaded from: classes.dex */
public final class k5V implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final RUd f37523W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37524b;

    public k5V(String str, RUd rUd) {
        this.f37524b = str;
        this.f37523W = rUd;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.qnE = this.f37523W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37524b;
    }
}
