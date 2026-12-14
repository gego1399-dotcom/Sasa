package com.incognia.internal;

/* loaded from: classes.dex */
public final class s7 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final Y2r f38049W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38050b;

    public s7(String str, Y2r y2r) {
        this.f38050b = str;
        this.f38049W = y2r;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35456H = this.f38049W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f38050b;
    }
}
