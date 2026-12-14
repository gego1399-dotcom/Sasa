package r9;

import A.B;
import G0.C0398g;
import I.C0473p;
import Rh.C;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.shakebugs.shake.internal.O2;
import d1.x;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import o2.C4479d;
import oi.C4528d;
import q1.AbstractC4629a;
import q9.InterfaceC4650a;
import rk.C4745q;
import s9.AbstractC4795d;
import s9.C4792a;
import s9.C4793b;
import s9.C4794c;
import u8.C4910c;
import v.BinderC5010b;
import v.o;

/* renamed from: r9.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4715m implements InterfaceC4650a {
    public static final AtomicLong m = new AtomicLong(0);

    /* renamed from: a, reason: collision with root package name */
    public final Activity f54565a;

    /* renamed from: b, reason: collision with root package name */
    public final P8.b f54566b;

    /* renamed from: c, reason: collision with root package name */
    public final C0473p f54567c;

    /* renamed from: d, reason: collision with root package name */
    public final String f54568d;

    /* renamed from: e, reason: collision with root package name */
    public final o f54569e;

    /* renamed from: f, reason: collision with root package name */
    public final C4745q f54570f;

    /* renamed from: g, reason: collision with root package name */
    public final C4711i f54571g;

    /* renamed from: h, reason: collision with root package name */
    public final C4712j f54572h;

    /* renamed from: i, reason: collision with root package name */
    public final int f54573i;

    /* renamed from: j, reason: collision with root package name */
    public final Function2 f54574j;

    /* renamed from: k, reason: collision with root package name */
    public final String f54575k;

    /* renamed from: l, reason: collision with root package name */
    public C4708f f54576l;

    public C4715m(Activity activity, m9.g processResultUseCase, C0473p c0473p, String str, o oVar, C4745q c4745q, C4711i c4711i, C4712j c4712j, int i10) {
        x xVar = new x(19);
        Intrinsics.d(processResultUseCase, "processResultUseCase");
        this.f54565a = activity;
        this.f54566b = processResultUseCase;
        this.f54567c = c0473p;
        this.f54568d = str;
        this.f54569e = oVar;
        this.f54570f = c4745q;
        this.f54571g = c4711i;
        this.f54572h = c4712j;
        this.f54573i = i10;
        this.f54574j = xVar;
        this.f54575k = C.p("cko-redirect://redirect-callback/", activity.getPackageName());
    }

    @Override // q9.InterfaceC4650a
    public final void a(C4792a c4792a) {
        C4711i c4711i;
        C4711i c4711i2;
        C4712j c4712j = this.f54572h;
        String str = c4792a.f54857a;
        boolean z5 = this.f54569e != null;
        c4712j.f54554c = SystemClock.elapsedRealtime();
        c4712j.f54555d = AbstractC4629a.e(str);
        c4712j.f54556e = z5;
        c4712j.f54557f = false;
        c4712j.f54558g = false;
        if (this.f54565a.isFinishing() || this.f54565a.isDestroyed()) {
            this.f54567c.invoke(this.f54572h.a(UiComponentContainer.RESULT_ERROR, "host_activity_unavailable", null));
            return;
        }
        Activity activity = this.f54565a;
        try {
            String d7 = v.h.d(activity, CollectionsKt.emptyList(), false);
            if (d7 != null) {
                if (v.h.e(activity, d7)) {
                    this.f54572h.f54559h = "auth_tab";
                    if (this.f54570f != null && (c4711i2 = this.f54571g) != null) {
                        c4711i2.f54549f = new O2(1, this.f54572h, C4712j.class, "onNavigationEvent", "onNavigationEvent(I)V", 0, 21);
                    }
                    String key = "cko_auth_tab_redirect_" + this.f54568d + "_" + m.getAndIncrement();
                    LinkedHashMap linkedHashMap = AbstractC4707e.f54537a;
                    int i10 = (-16777216) | this.f54573i;
                    Intent intent = new Intent("android.intent.action.VIEW");
                    Bundle bundle = new Bundle();
                    bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", i10);
                    C4745q c4745q = this.f54570f;
                    if (c4745q != null) {
                        intent.setPackage(((ComponentName) c4745q.f54677c).getPackageName());
                        BinderC5010b binderC5010b = (BinderC5010b) c4745q.f54676b;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBinder("android.support.customtabs.extra.SESSION", binderC5010b);
                        intent.putExtras(bundle2);
                    }
                    intent.putExtra("androidx.browser.auth.extra.LAUNCH_AUTH_TAB", true);
                    if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putBinder("android.support.customtabs.extra.SESSION", null);
                        intent.putExtras(bundle3);
                    }
                    intent.putExtras(new Bundle());
                    intent.putExtras(bundle);
                    C4703a c4703a = new C4703a(new C4479d(17, intent), Uri.parse(c4792a.f54857a));
                    C4713k c4713k = new C4713k(this, c4792a, 0);
                    Intrinsics.d(key, "key");
                    AbstractC4707e.f54537a.put(key, new C4716n(c4703a, c4713k));
                    try {
                        this.f54574j.invoke(this.f54565a, key);
                        return;
                    } catch (Exception e10) {
                        AbstractC4707e.f54537a.remove(key);
                        C4711i c4711i3 = this.f54571g;
                        if (c4711i3 != null) {
                            c4711i3.f54549f = null;
                        }
                        b(e10, c4792a.f54857a, new o6.a(13));
                        return;
                    }
                }
            }
        } catch (Exception unused) {
        }
        Activity activity2 = this.f54565a;
        this.f54572h.f54559h = "custom_tab";
        C4708f c4708f = this.f54576l;
        if (c4708f != null) {
            c4708f.f54538a.getApplication().unregisterActivityLifecycleCallbacks(c4708f);
        }
        C4713k c4713k2 = new C4713k(this, c4792a, 1);
        pj.c.f54026c = activity2.getClass();
        pj.c.f54024a = c4713k2;
        pj.c.f54025b = new C4528d(3, this);
        this.f54576l = new C4708f(activity2, new C4714l(this, 0));
        if (this.f54569e != null && (c4711i = this.f54571g) != null) {
            c4711i.f54549f = new O2(1, this.f54572h, C4712j.class, "onNavigationEvent", "onNavigationEvent(I)V", 0, 22);
        }
        try {
            int i11 = this.f54573i | (-16777216);
            v.i iVar = new v.i(this.f54569e);
            iVar.v(true);
            Bundle bundle4 = new Bundle();
            bundle4.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", i11);
            iVar.f56533f = bundle4;
            iVar.u(2);
            iVar.h(false);
            iVar.n(false);
            iVar.a().a(activity2, Uri.parse(c4792a.f54857a));
        } catch (Exception e11) {
            b(e11, c4792a.f54857a, new C4714l(this, 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r0 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.Exception r6, java.lang.String r7, kotlin.jvm.functions.Function0 r8) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getMessage()
            r1 = 0
            if (r0 == 0) goto L21
            boolean r2 = kotlin.text.StringsKt.G1(r0)
            if (r2 != 0) goto Le
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L21
            java.lang.Class r2 = r6.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = ": "
            java.lang.String r0 = j0.f.i(r2, r3, r0)
            if (r0 != 0) goto L29
        L21:
            java.lang.Class r6 = r6.getClass()
            java.lang.String r0 = r6.getSimpleName()
        L29:
            java.lang.String r6 = "unknown"
            java.net.URI r2 = new java.net.URI     // Catch: java.lang.Exception -> L7b
            r2.<init>(r7)     // Catch: java.lang.Exception -> L7b
            java.lang.String r7 = r2.getScheme()     // Catch: java.lang.Exception -> L7b
            if (r7 == 0) goto L42
            java.util.Locale r3 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> L7b
            java.lang.String r7 = r7.toLowerCase(r3)     // Catch: java.lang.Exception -> L7b
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.c(r7, r3)     // Catch: java.lang.Exception -> L7b
            goto L43
        L42:
            r7 = r1
        L43:
            java.lang.String r3 = r2.getHost()     // Catch: java.lang.Exception -> L7b
            if (r3 == 0) goto L4f
            int r4 = r3.length()     // Catch: java.lang.Exception -> L7b
            if (r4 != 0) goto L50
        L4f:
            r3 = r1
        L50:
            if (r7 == 0) goto L7b
            if (r3 != 0) goto L55
            goto L7b
        L55:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7b
            r4.<init>()     // Catch: java.lang.Exception -> L7b
            r4.append(r7)     // Catch: java.lang.Exception -> L7b
            java.lang.String r7 = "://"
            r4.append(r7)     // Catch: java.lang.Exception -> L7b
            r4.append(r3)     // Catch: java.lang.Exception -> L7b
            java.lang.String r7 = r2.getPath()     // Catch: java.lang.Exception -> L7b
            if (r7 == 0) goto L77
            int r2 = r7.length()     // Catch: java.lang.Exception -> L7b
            if (r2 <= 0) goto L72
            r1 = r7
        L72:
            if (r1 == 0) goto L77
            r4.append(r1)     // Catch: java.lang.Exception -> L7b
        L77:
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Exception -> L7b
        L7b:
            java.lang.String r7 = " url="
            java.lang.String r6 = j0.f.i(r0, r7, r6)
            java.lang.String r7 = "error"
            java.lang.String r0 = "launch_failed"
            r9.j r1 = r5.f54572h
            java.lang.String r6 = r1.a(r7, r0, r6)
            I.p r7 = r5.f54567c
            r7.invoke(r6)
            r8.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r9.C4715m.b(java.lang.Exception, java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    public final void c() {
        C4711i c4711i = this.f54571g;
        if (c4711i != null) {
            c4711i.f54549f = null;
        }
        pj.c.f54024a = null;
        pj.c.f54026c = null;
        pj.c.f54025b = null;
    }

    public final void d(String url, I9.h hVar) {
        Object m66constructorimpl;
        C4712j c4712j = this.f54572h;
        String str = c4712j.f54553b;
        K8.c cVar = c4712j.f54552a;
        Intrinsics.d(url, "url");
        boolean m12 = p.m1(url, this.f54575k, false);
        C0473p c0473p = this.f54567c;
        if (!m12) {
            C0398g c0398g = new C0398g(12, (byte) 0);
            c0398g.h(c4712j.f54559h, "presentation");
            c0398g.h("unexpected_redirect", "type");
            c0398g.h(c4712j.f54555d, "domain");
            c0398g.h(AbstractC4629a.e(url), "redirect_domain");
            c0398g.h(Boolean.valueOf(c4712j.f54556e), "warmup_active");
            long j10 = c4712j.f54554c;
            c0398g.h(Long.valueOf(j10 > 0 ? SystemClock.elapsedRealtime() - j10 : 0L), "time_since_redirect_started_ms");
            c0398g.h(Boolean.valueOf(c4712j.f54557f), "navigation_failed");
            c0398g.h(Boolean.valueOf(c4712j.f54558g), "navigation_finished");
            ((C4910c) cVar).h("Redirect Custom Tab error", str, C.p("type=unexpected_redirect|domain=", c4712j.f54555d), CollectionsKt.T(c0398g.f5385b, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, null, null, null, 62));
            c0473p.invoke(c4712j.a("unexpected_redirect_url", null, null));
            c();
            return;
        }
        AbstractC4795d abstractC4795d = (AbstractC4795d) this.f54566b.a(url);
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(Uri.parse(url).getQueryParameter("cko-payment-session-id"));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Object obj = m66constructorimpl;
        if (Result.m72isFailureimpl(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        String str3 = "failure";
        if (str2 == null ? false : Intrinsics.areEqual(str2, this.f54568d)) {
            if (abstractC4795d != null) {
                hVar.invoke(abstractC4795d, abstractC4795d instanceof C4793b ? c4712j.a("failure", null, null) : "");
            } else {
                c0473p.invoke(c4712j.a("unrecognized_redirect", null, null));
            }
            c();
            return;
        }
        if (Intrinsics.areEqual(abstractC4795d, C4794c.f54860a)) {
            str3 = "success";
        } else if (!(abstractC4795d instanceof C4793b)) {
            if (abstractC4795d != null) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = "unrecognized";
        }
        C0398g c0398g2 = new C0398g(12, (byte) 0);
        c0398g2.h(c4712j.f54559h, "presentation");
        c0398g2.h("session_id_mismatch", "type");
        c0398g2.h(str3, "outcome");
        c0398g2.h(c4712j.f54555d, "domain");
        c0398g2.h(AbstractC4629a.e(url), "redirect_domain");
        c0398g2.h(Boolean.valueOf(c4712j.f54556e), "warmup_active");
        long j11 = c4712j.f54554c;
        c0398g2.h(Long.valueOf(j11 > 0 ? SystemClock.elapsedRealtime() - j11 : 0L), "time_since_redirect_started_ms");
        c0398g2.h(Boolean.valueOf(c4712j.f54557f), "navigation_failed");
        c0398g2.h(Boolean.valueOf(c4712j.f54558g), "navigation_finished");
        ((C4910c) cVar).h("Redirect Custom Tab error", str, B.B("type=session_id_mismatch|outcome=", str3, "|domain=", c4712j.f54555d), CollectionsKt.T(c0398g2.f5385b, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, null, null, null, 62));
        c0473p.invoke(c4712j.a("rejected", "session_id_mismatch", null));
        c();
    }
}
