package com.incognia.internal;

/* loaded from: classes.dex */
public final class uB implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final VJU f38244W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38245b;

    public uB(String str, VJU vju) {
        this.f38245b = str;
        this.f38244W = vju;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f38245b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35458J = this.f38244W;
    }
}
