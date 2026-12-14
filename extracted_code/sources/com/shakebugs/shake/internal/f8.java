package com.shakebugs.shake.internal;

import android.app.Activity;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ReportType;
import com.shakebugs.shake.report.ShakeReportData;
import java.lang.ref.WeakReference;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f8 {

    /* renamed from: a, reason: collision with root package name */
    private final y6 f40519a;

    /* renamed from: b, reason: collision with root package name */
    private final g7 f40520b;

    /* renamed from: c, reason: collision with root package name */
    private final a7 f40521c;

    /* renamed from: d, reason: collision with root package name */
    private final d8 f40522d;

    public f8(y6 screenProvider, g7 screenshotCapture, a7 screenRecordingManager, d8 shakeReportBuilder) {
        Intrinsics.d(screenProvider, "screenProvider");
        Intrinsics.d(screenshotCapture, "screenshotCapture");
        Intrinsics.d(screenRecordingManager, "screenRecordingManager");
        Intrinsics.d(shakeReportBuilder, "shakeReportBuilder");
        this.f40519a = screenProvider;
        this.f40520b = screenshotCapture;
        this.f40521c = screenRecordingManager;
        this.f40522d = shakeReportBuilder;
    }

    public static /* synthetic */ Object a(f8 f8Var, boolean z5, boolean z6, boolean z10, ShakeReportData shakeReportData, ReportType reportType, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z5 = true;
        }
        if ((i10 & 2) != 0) {
            z6 = true;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            shakeReportData = AbstractC2750i1.c();
        }
        if ((i10 & 16) != 0) {
            reportType = ReportType.MANUAL;
        }
        return f8Var.a(z5, z6, z10, shakeReportData, reportType, continuation);
    }

    public final Object a(boolean z5, boolean z6, boolean z10, ShakeReportData shakeReportData, ReportType reportType, Continuation continuation) {
        C4061e c4061e = dl.W.f42970a;
        return dl.J.C(ExecutorC4060d.f50774b, new P(z6, this, z5, z10, shakeReportData, reportType, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(Continuation continuation) {
        Aj.m mVar = new Aj.m(Bj.g.intercepted(continuation));
        this.f40521c.a(new M(mVar));
        Object b7 = mVar.b();
        if (b7 == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return b7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a() {
        WeakReference a2 = this.f40519a.a();
        return this.f40520b.a(a2 != null ? (Activity) a2.get() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShakeReport a(ShakeReportData shakeReportData, ReportType reportType) {
        return this.f40522d.a(shakeReportData).a(reportType).a();
    }
}
