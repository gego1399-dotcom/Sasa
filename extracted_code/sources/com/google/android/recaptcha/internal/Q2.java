package com.google.android.recaptcha.internal;

import android.app.Application;

/* loaded from: classes3.dex */
public final class Q2 implements Y2 {

    /* renamed from: a, reason: collision with root package name */
    public final Application f31926a;

    /* renamed from: b, reason: collision with root package name */
    public final Qf.c f31927b;

    public Q2(Application application, Qf.c cVar) {
        this.f31926a = application;
        this.f31927b = cVar;
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final int b() {
        return 38;
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final C2557u4 c(C2501o1 c2501o1) {
        return new C2557u4(new Qg.g(this, null, 5));
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final boolean d() {
        return true;
    }
}
