package com.incognia.internal;

/* loaded from: classes.dex */
public final class xZI implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final JBP f38628W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38629b;

    public xZI(String str, JBP jbp) {
        this.f38629b = str;
        this.f38628W = jbp;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f38629b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.eeB = this.f38628W;
    }
}
