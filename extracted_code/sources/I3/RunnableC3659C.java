package i3;

import C2.P;
import K2.C0557w;
import c3.C1550C;
import io.sentry.Breadcrumb;
import io.sentry.SentryLevel;
import io.sentry.android.core.AppComponentsBreadcrumbsIntegration;

/* renamed from: i3.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC3659C implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46678a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46679b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f46680c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46681d;

    public /* synthetic */ RunnableC3659C(C0557w c0557w, int i10, long j10) {
        this.f46678a = 0;
        this.f46679b = c0557w;
        this.f46681d = i10;
        this.f46680c = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f46678a;
        int i11 = this.f46681d;
        long j10 = this.f46680c;
        Object obj = this.f46679b;
        switch (i10) {
            case 0:
                I2.C c2 = ((C0557w) obj).f9056b;
                String str = P.f2293a;
                J2.d dVar = c2.f6940a.f7011t;
                J2.a h6 = dVar.h((C1550C) dVar.f8147d.f56810e);
                dVar.l(h6, 1018, new J2.c(h6, i11, j10));
                break;
            case 1:
                I2.C c4 = ((C0557w) obj).f9056b;
                String str2 = P.f2293a;
                J2.d dVar2 = c4.f6940a.f7011t;
                J2.a h10 = dVar2.h((C1550C) dVar2.f8147d.f56810e);
                dVar2.l(h10, 1021, new J2.c(h10, j10, i11));
                break;
            default:
                AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = (AppComponentsBreadcrumbsIntegration) obj;
                if (appComponentsBreadcrumbsIntegration.f48116b != null) {
                    Breadcrumb breadcrumb = new Breadcrumb(j10);
                    breadcrumb.setType("system");
                    breadcrumb.setCategory("device.event");
                    breadcrumb.setMessage("Low memory");
                    breadcrumb.setData("action", "LOW_MEMORY");
                    breadcrumb.setData("level", Integer.valueOf(i11));
                    breadcrumb.setLevel(SentryLevel.WARNING);
                    appComponentsBreadcrumbsIntegration.f48116b.addBreadcrumb(breadcrumb, AppComponentsBreadcrumbsIntegration.f48114e);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC3659C(Object obj, long j10, int i10, int i11) {
        this.f46678a = i11;
        this.f46679b = obj;
        this.f46680c = j10;
        this.f46681d = i10;
    }
}
