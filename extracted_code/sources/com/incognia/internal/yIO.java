package com.incognia.internal;

/* loaded from: classes.dex */
public final class yIO implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final FCF f38677W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38678b;

    public yIO(String str, FCF fcf) {
        this.f38678b = str;
        this.f38677W = fcf;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f38678b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35480mi = this.f38677W;
    }
}
