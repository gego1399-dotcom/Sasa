package com.shakebugs.shake.internal;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.view.View;
import com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2;
import com.shakebugs.shake.internal.helpers.BackgroundObserver;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d7 extends t3 implements InterfaceC2787s {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40398a;

    /* renamed from: b, reason: collision with root package name */
    private final a7 f40399b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC2803w1 f40400c;

    /* renamed from: d, reason: collision with root package name */
    private final BackgroundObserver f40401d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f40402e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f40403f;

    public static final class a implements ViewTreeObserverOnDrawListenerC2790s2.d {
        public a() {
        }

        @Override // com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2.d
        public void a() {
        }

        @Override // com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2.d
        public void b() {
            if (d7.this.f40402e) {
                d7.this.f40399b.c();
                d7.this.f40402e = false;
                return;
            }
            if (d7.this.f40403f && !d7.this.f40400c.l() && !d7.this.f40400c.f()) {
                d7.this.f40399b.c();
                d7.this.f40403f = false;
            }
            if (d7.this.f40403f && d7.this.f40400c.l() && !d7.this.f40400c.f()) {
                d7.this.f40399b.d();
                d7.this.f40403f = false;
            }
        }
    }

    public d7(Application application, a7 screenRecordingManager, InterfaceC2803w1 featureFlagProvider, BackgroundObserver backgroundObserver) {
        Intrinsics.d(application, "application");
        Intrinsics.d(screenRecordingManager, "screenRecordingManager");
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(backgroundObserver, "backgroundObserver");
        this.f40398a = application;
        this.f40399b = screenRecordingManager;
        this.f40400c = featureFlagProvider;
        this.f40401d = backgroundObserver;
        this.f40402e = true;
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2787s
    public void a() {
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        View findViewById;
        Intrinsics.d(activity, "activity");
        super.onActivityResumed(activity);
        if (!oa.a(activity) || !this.f40400c.b() || this.f40399b.b() || (findViewById = activity.findViewById(R.id.content)) == null) {
            return;
        }
        ViewTreeObserverOnDrawListenerC2790s2.a(findViewById, new a());
    }

    public final void c() {
        this.f40398a.registerActivityLifecycleCallbacks(this);
        this.f40401d.a(this);
        this.f40401d.a();
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2787s
    public void b() {
        this.f40403f = this.f40399b.b();
        this.f40399b.a((z6) null);
    }
}
