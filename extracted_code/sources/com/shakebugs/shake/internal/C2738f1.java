package com.shakebugs.shake.internal;

import android.app.Activity;
import android.app.Application;
import android.os.AsyncTask;
import android.util.Log;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ReportType;

/* renamed from: com.shakebugs.shake.internal.f1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2738f1 implements InterfaceC2726c1 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40486a;

    /* renamed from: b, reason: collision with root package name */
    private final y6 f40487b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC2803w1 f40488c;

    /* renamed from: d, reason: collision with root package name */
    private final ba f40489d;

    /* renamed from: e, reason: collision with root package name */
    private final g7 f40490e;

    /* renamed from: f, reason: collision with root package name */
    private final d8 f40491f;

    /* renamed from: g, reason: collision with root package name */
    private final l6 f40492g;

    /* renamed from: h, reason: collision with root package name */
    private final C2718a1 f40493h;

    /* renamed from: i, reason: collision with root package name */
    private final C2730d1 f40494i;

    /* renamed from: j, reason: collision with root package name */
    private final C2734e1 f40495j;

    /* renamed from: k, reason: collision with root package name */
    private final t3 f40496k;

    /* renamed from: l, reason: collision with root package name */
    private final a7 f40497l;

    public C2738f1(Application application, y6 y6Var, InterfaceC2803w1 interfaceC2803w1, ba baVar, g7 g7Var, d8 d8Var, l6 l6Var, C2718a1 c2718a1, C2730d1 c2730d1, C2734e1 c2734e1, C2722b1 c2722b1, a7 a7Var) {
        this.f40486a = application;
        this.f40487b = y6Var;
        this.f40488c = interfaceC2803w1;
        this.f40489d = baVar;
        this.f40491f = d8Var;
        this.f40490e = g7Var;
        this.f40492g = l6Var;
        this.f40493h = c2718a1;
        c2718a1.a(this);
        this.f40494i = c2730d1;
        this.f40495j = c2734e1;
        this.f40496k = c2722b1;
        this.f40497l = a7Var;
    }

    private void c(Throwable th2, String str) {
        AsyncTask.execute(new Ac.d(this, th2, str, 9));
    }

    public void b() {
        this.f40486a.registerActivityLifecycleCallbacks(this.f40496k);
    }

    public void a() {
        this.f40493h.a(Thread.getDefaultUncaughtExceptionHandler());
        Thread.setDefaultUncaughtExceptionHandler(this.f40493h);
    }

    public void b(Throwable th2, String str) {
        if (th2 == null) {
            return;
        }
        try {
            if (this.f40488c.i() || !this.f40488c.q()) {
                return;
            }
            c(th2, str);
        } catch (Exception e10) {
            d4.a("Failed to handle non fatal crash", e10);
        }
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2726c1
    public void a(Thread thread, Throwable th2) {
        a(th2, (String) null);
    }

    public void a(Throwable th2, String str) {
        if (th2 == null) {
            return;
        }
        try {
            if (this.f40488c.q()) {
                this.f40489d.c();
                String a2 = this.f40490e.a((Activity) this.f40487b.a().get());
                ShakeReport a10 = a(ReportType.FATAL, th2, str);
                a10.setLocalScreenshot(a2);
                a10.setLocalVideo("");
                a10.setStackTrace(Log.getStackTraceString(th2));
                this.f40495j.a(a10);
                this.f40495j.a(this.f40497l.b());
            }
        } catch (Exception e10) {
            d4.a("Failed to report fatal crash", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ShakeReport a(ReportType reportType, Throwable th2, String str) {
        return this.f40491f.a(AbstractC2750i1.c()).a(reportType).a(this.f40494i.a(th2).getThreads()).a(str).a();
    }
}
