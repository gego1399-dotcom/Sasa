package com.shakebugs.shake.internal;

import B.C0133e0;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.shakebugs.shake.ShakeGlobalReportConfiguration;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ShakeOpenListener;
import com.shakebugs.shake.ui.ShakeActivity;
import java.lang.ref.WeakReference;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g8 {

    /* renamed from: a, reason: collision with root package name */
    private final y6 f40550a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2803w1 f40551b;

    /* renamed from: c, reason: collision with root package name */
    private final ba f40552c;

    /* renamed from: d, reason: collision with root package name */
    private final a7 f40553d;

    /* renamed from: e, reason: collision with root package name */
    private final z7 f40554e;

    /* renamed from: f, reason: collision with root package name */
    private final f8 f40555f;

    /* renamed from: g, reason: collision with root package name */
    private final e6 f40556g;

    /* renamed from: h, reason: collision with root package name */
    private final ia f40557h;

    /* renamed from: i, reason: collision with root package name */
    private b8 f40558i;

    /* renamed from: j, reason: collision with root package name */
    private final dl.G f40559j;

    public g8(y6 screenProvider, InterfaceC2803w1 featureFlagProvider, ba touchTracker, a7 screenRecordingManager, z7 invocationData, f8 reportBuilder, e6 registerAppUseCase, ia userRepository) {
        Intrinsics.d(screenProvider, "screenProvider");
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(touchTracker, "touchTracker");
        Intrinsics.d(screenRecordingManager, "screenRecordingManager");
        Intrinsics.d(invocationData, "invocationData");
        Intrinsics.d(reportBuilder, "reportBuilder");
        Intrinsics.d(registerAppUseCase, "registerAppUseCase");
        Intrinsics.d(userRepository, "userRepository");
        this.f40550a = screenProvider;
        this.f40551b = featureFlagProvider;
        this.f40552c = touchTracker;
        this.f40553d = screenRecordingManager;
        this.f40554e = invocationData;
        this.f40555f = reportBuilder;
        this.f40556g = registerAppUseCase;
        this.f40557h = userRepository;
        C4061e c4061e = dl.W.f42970a;
        this.f40559j = dl.J.b(ExecutorC4060d.f50774b);
    }

    public final void b() {
        dl.J.x(this.f40559j, null, null, new C0133e0(this, null, 19), 3);
    }

    public final void a(b8 b8Var) {
        this.f40558i = b8Var;
    }

    public final void a() {
        AbstractC2797u1.a(this.f40556g, null, 1, null);
        if (this.f40551b.r()) {
            a(this, false, 1, null);
            z7 z7Var = this.f40554e;
            z7Var.b(null);
            z7Var.a((String) null);
            z7Var.a((ShakeReport) null);
            a(this, 0, null, 2, null);
        }
    }

    public final void a(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        dl.J.x(this.f40559j, null, null, new V(this, ticketId, null, 0), 3);
    }

    public final void a(String screenshot, String video, ShakeReport report) {
        Intrinsics.d(screenshot, "screenshot");
        Intrinsics.d(video, "video");
        Intrinsics.d(report, "report");
        AbstractC2797u1.a(this.f40556g, null, 1, null);
        if (this.f40551b.r()) {
            a(this, false, 1, null);
            z7 z7Var = this.f40554e;
            z7Var.b(video);
            z7Var.a(screenshot);
            z7Var.a(report);
            a(this, 1, null, 2, null);
        }
    }

    public final void a(boolean z5, boolean z6, boolean z10) {
        dl.J.x(this.f40559j, null, null, new W(this, z5, z6, z10, null), 3);
    }

    public static /* synthetic */ void a(g8 g8Var, boolean z5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z5 = true;
        }
        g8Var.a(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z5) {
        AbstractC2792t0.h(true);
        b8 b8Var = this.f40558i;
        if (b8Var != null) {
            b8Var.d();
        }
        this.f40552c.f();
        if (z5) {
            this.f40553d.a((z6) null);
        }
    }

    public static /* synthetic */ void a(g8 g8Var, int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "";
        }
        g8Var.a(i10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i10, String str) {
        Context b7;
        ShakeGlobalReportConfiguration e10;
        ShakeOpenListener shakeOpenListener;
        d4.a("Opening Shake.");
        WeakReference a2 = this.f40550a.a();
        if (a2 == null || (b7 = (Activity) a2.get()) == null) {
            b7 = AbstractC2792t0.b();
        }
        if (b7 != null) {
            d4.a("Context found.");
            Intent intent = new Intent(b7, (Class<?>) ShakeActivity.class);
            intent.putExtra("shakeScreen", i10);
            intent.putExtra("ticketId", str);
            if (b7 instanceof Application) {
                intent.addFlags(268435456);
            }
            if (!this.f40551b.l() && !this.f40551b.f() && (e10 = AbstractC2792t0.e()) != null && (shakeOpenListener = e10.getShakeOpenListener()) != null) {
                shakeOpenListener.onShakeOpen();
            }
            AbstractC2792t0.e(false);
            AbstractC2792t0.f(false);
            b7.startActivity(intent);
        }
    }
}
