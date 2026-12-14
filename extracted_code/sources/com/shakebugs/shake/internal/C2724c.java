package com.shakebugs.shake.internal;

import android.app.Activity;
import android.app.Application;

/* renamed from: com.shakebugs.shake.internal.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2724c extends t3 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40357a;

    /* renamed from: b, reason: collision with root package name */
    private final C2720b f40358b;

    public C2724c(Application application, C2720b c2720b) {
        this.f40357a = application;
        this.f40358b = c2720b;
    }

    public void c() {
        this.f40357a.registerActivityLifecycleCallbacks(this);
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        super.onActivityStarted(activity);
        this.f40358b.a(activity);
    }
}
