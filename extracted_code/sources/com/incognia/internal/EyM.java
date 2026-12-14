package com.incognia.internal;

/* loaded from: classes.dex */
public final class EyM implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final Ye8 f35415W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35416b;

    public EyM(String str, Ye8 ye8) {
        this.f35416b = str;
        this.f35415W = ye8;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35416b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.OyQ = this.f35415W;
    }
}
