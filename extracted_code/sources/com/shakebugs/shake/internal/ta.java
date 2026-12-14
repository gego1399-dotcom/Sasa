package com.shakebugs.shake.internal;

import android.app.Application;
import com.shakebugs.shake.form.ShakeForm;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ta {

    /* renamed from: a, reason: collision with root package name */
    public static final ta f41217a = new ta();

    private ta() {
    }

    public final C2716a a(int i10, ArrayList items) {
        Intrinsics.d(items, "items");
        Application b7 = AbstractC2792t0.b();
        Intrinsics.c(b7, "getApplication()");
        return new C2716a(b7, i10, items, t7.d0(), t7.m());
    }

    public final m9 b() {
        Application b7 = AbstractC2792t0.b();
        Intrinsics.c(b7, "getApplication()");
        return new m9(b7);
    }

    public final v4 c(ShakeReport shakeReport) {
        Intrinsics.d(shakeReport, "shakeReport");
        Application b7 = AbstractC2792t0.b();
        Intrinsics.c(b7, "getApplication()");
        return new v4(b7, shakeReport, t7.S(), t7.m(), t7.z());
    }

    public final a5 d(ShakeReport shakeReport) {
        Intrinsics.d(shakeReport, "shakeReport");
        Application b7 = AbstractC2792t0.b();
        Intrinsics.c(b7, "getApplication()");
        ShakeForm shakeForm = AbstractC2792t0.e().getShakeForm();
        Intrinsics.c(shakeForm, "getReportConfiguration().shakeForm");
        return new a5(b7, shakeReport, shakeForm, t7.O(), t7.b(), t7.m());
    }

    public final j3 b(ShakeReport shakeReport) {
        Intrinsics.d(shakeReport, "shakeReport");
        Application b7 = AbstractC2792t0.b();
        Intrinsics.c(b7, "getApplication()");
        return new j3(b7, shakeReport, t7.l(), t7.d(), t7.m());
    }

    public final C2756k a(ShakeReport shakeReport) {
        Intrinsics.d(shakeReport, "shakeReport");
        Application b7 = AbstractC2792t0.b();
        Intrinsics.c(b7, "getApplication()");
        return new C2756k(b7, shakeReport, t7.e0(), t7.m());
    }

    public final a3 a() {
        Application b7 = AbstractC2792t0.b();
        Intrinsics.c(b7, "getApplication()");
        return new a3(b7, t7.A(), t7.X(), t7.k(), t7.y(), t7.w(), t7.z(), t7.T());
    }

    public final C2753j0 a(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        Application b7 = AbstractC2792t0.b();
        Intrinsics.c(b7, "getApplication()");
        return new C2753j0(b7, ticketId, t7.f(), t7.e(), t7.x(), t7.u(), t7.v(), t7.m(), t7.g(), t7.I(), t7.U(), t7.J(), t7.k());
    }
}
