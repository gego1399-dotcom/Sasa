package com.google.android.play.core.review;

import Yb.h;
import android.app.PendingIntent;
import android.os.Bundle;
import bd.C1517c;
import cd.g;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class c extends h {

    /* renamed from: b, reason: collision with root package name */
    public final D2.a f31504b;

    /* renamed from: q, reason: collision with root package name */
    public final C4874j f31505q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1517c f31506r;

    public c(C1517c c1517c, C4874j c4874j) {
        D2.a aVar = new D2.a("OnRequestInstallCallback", 6);
        this.f31506r = c1517c;
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.f31504b = aVar;
        this.f31505q = c4874j;
    }

    public final void p0(Bundle bundle) {
        cd.h hVar = this.f31506r.f22987a;
        if (hVar != null) {
            C4874j c4874j = this.f31505q;
            synchronized (hVar.f23705f) {
                hVar.f23704e.remove(c4874j);
            }
            synchronized (hVar.f23705f) {
                try {
                    if (hVar.f23710k.get() <= 0 || hVar.f23710k.decrementAndGet() <= 0) {
                        hVar.a().post(new g(0, hVar));
                    } else {
                        hVar.f23701b.w("Leaving the connection open for other ongoing calls.", new Object[0]);
                    }
                } finally {
                }
            }
        }
        this.f31504b.w("onGetLaunchReviewFlowInfo", new Object[0]);
        this.f31505q.d(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
