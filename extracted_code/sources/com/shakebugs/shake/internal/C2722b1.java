package com.shakebugs.shake.internal;

import android.R;
import android.app.Activity;
import android.view.View;
import com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.b1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2722b1 extends t3 {

    /* renamed from: a, reason: collision with root package name */
    private final C2734e1 f40324a;

    /* renamed from: b, reason: collision with root package name */
    private final b7 f40325b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC2803w1 f40326c;

    /* renamed from: d, reason: collision with root package name */
    private final p3 f40327d;

    /* renamed from: e, reason: collision with root package name */
    private final g8 f40328e;

    /* renamed from: f, reason: collision with root package name */
    private final h8 f40329f;

    /* renamed from: g, reason: collision with root package name */
    private j4 f40330g;

    /* renamed from: h, reason: collision with root package name */
    private String f40331h;

    /* renamed from: com.shakebugs.shake.internal.b1$a */
    public static final class a implements ViewTreeObserverOnDrawListenerC2790s2.d {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f40333b;

        public a(Activity activity) {
            this.f40333b = activity;
        }

        @Override // com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2.d
        public void a() {
        }

        @Override // com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2.d
        public void b() {
            try {
                if (C2722b1.this.f40324a.g() && C2722b1.this.f40331h == null) {
                    String path = C2722b1.this.f40324a.c().getAbsolutePath();
                    C2722b1.this.f40325b.a(path);
                    Intrinsics.c(path, "path");
                    if (C2723b2.b(path)) {
                        C2722b1.this.f40331h = path;
                    }
                }
                if (C2722b1.this.f40326c.d()) {
                    C2722b1.this.a(this.f40333b);
                } else {
                    C2722b1.this.e();
                }
            } catch (Exception unused) {
                d4.a("Failed to handle saved crash.");
            }
        }
    }

    public C2722b1(C2734e1 crashProvider, b7 screenRecordingMerger, InterfaceC2803w1 featureFlagProvider, p3 invocationLifecycleObserver, g8 shakeReportOpener, h8 shakeReportSender) {
        Intrinsics.d(crashProvider, "crashProvider");
        Intrinsics.d(screenRecordingMerger, "screenRecordingMerger");
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(invocationLifecycleObserver, "invocationLifecycleObserver");
        Intrinsics.d(shakeReportOpener, "shakeReportOpener");
        Intrinsics.d(shakeReportSender, "shakeReportSender");
        this.f40324a = crashProvider;
        this.f40325b = screenRecordingMerger;
        this.f40326c = featureFlagProvider;
        this.f40327d = invocationLifecycleObserver;
        this.f40328e = shakeReportOpener;
        this.f40329f = shakeReportSender;
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        View findViewById;
        Intrinsics.d(activity, "activity");
        super.onActivityStarted(activity);
        if (oa.a(activity) && this.f40324a.a() && (findViewById = activity.findViewById(R.id.content)) != null) {
            ViewTreeObserverOnDrawListenerC2790s2.a(findViewById, new a(activity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        ShakeReport f6 = this.f40324a.f();
        if (f6 != null) {
            String localScreenshot = f6.getLocalScreenshot();
            f6.setLocalVideo("");
            f6.setLocalScreenshot("");
            g8 g8Var = this.f40328e;
            if (localScreenshot == null) {
                localScreenshot = "";
            }
            String str = this.f40331h;
            g8Var.a(localScreenshot, str != null ? str : "", f6);
            this.f40331h = null;
            this.f40330g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        ShakeReport f6 = this.f40324a.f();
        if (f6 != null) {
            f6.setLocalVideo(this.f40331h);
            h8.a(this.f40329f, f6, null, null, 6, null);
            this.f40331h = null;
            this.f40330g = null;
        }
    }

    public final boolean d() {
        return this.f40330g != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Activity activity) {
        j4 j4Var = this.f40330g;
        if (j4Var != null) {
            j4Var.d();
        }
        int i10 = com.shakebugs.shake.R.drawable.shake_sdk_ic_crash_detected;
        String string = activity.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_crash_title);
        Intrinsics.c(string, "activity.getString(R.str…e_sdk_dialog_crash_title)");
        String string2 = activity.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_crash_message);
        Intrinsics.c(string2, "activity.getString(R.str…sdk_dialog_crash_message)");
        String string3 = activity.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_crash_button);
        Intrinsics.c(string3, "activity.getString(R.str…_sdk_dialog_crash_button)");
        j4 j4Var2 = new j4(string, string2, string3, new B(this, activity, 0), new B(this, activity, 1), Integer.valueOf(i10), true);
        this.f40330g = j4Var2;
        AbstractC2791t a2 = j4Var2.a(activity);
        if (a2 != null) {
            a2.c();
        }
    }
}
