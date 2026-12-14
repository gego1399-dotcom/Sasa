package com.shakebugs.shake.internal;

import com.shakebugs.shake.ShakeReportConfiguration;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ShakeFile;
import com.shakebugs.shake.report.ShakeReportData;
import java.util.ArrayList;
import java.util.List;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4453d;
import nl.InterfaceC4450a;

/* loaded from: classes4.dex */
public final class p8 {

    /* renamed from: a, reason: collision with root package name */
    private final y6 f40976a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2803w1 f40977b;

    /* renamed from: c, reason: collision with root package name */
    private final l6 f40978c;

    /* renamed from: d, reason: collision with root package name */
    private final p3 f40979d;

    /* renamed from: e, reason: collision with root package name */
    private final f8 f40980e;

    /* renamed from: f, reason: collision with root package name */
    private final a7 f40981f;

    /* renamed from: g, reason: collision with root package name */
    private final dl.G f40982g;

    /* renamed from: h, reason: collision with root package name */
    private final InterfaceC4450a f40983h;

    public static final class a implements i8 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Continuation f40984a;

        public a(Continuation continuation) {
            this.f40984a = continuation;
        }

        @Override // com.shakebugs.shake.internal.i8
        public void a(String ticketId) {
            Intrinsics.d(ticketId, "ticketId");
            Continuation continuation = this.f40984a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m66constructorimpl(Boolean.TRUE));
        }

        @Override // com.shakebugs.shake.internal.i8
        public void a() {
            Continuation continuation = this.f40984a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m66constructorimpl(Boolean.FALSE));
        }
    }

    public p8(y6 screenProvider, InterfaceC2803w1 featureFlagProvider, l6 reportManager, p3 lifecycleObserver, f8 shakeReportGenerator, a7 screenRecordingManager) {
        Intrinsics.d(screenProvider, "screenProvider");
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(reportManager, "reportManager");
        Intrinsics.d(lifecycleObserver, "lifecycleObserver");
        Intrinsics.d(shakeReportGenerator, "shakeReportGenerator");
        Intrinsics.d(screenRecordingManager, "screenRecordingManager");
        this.f40976a = screenProvider;
        this.f40977b = featureFlagProvider;
        this.f40978c = reportManager;
        this.f40979d = lifecycleObserver;
        this.f40980e = shakeReportGenerator;
        this.f40981f = screenRecordingManager;
        C4061e c4061e = dl.W.f42970a;
        this.f40982g = dl.J.b(ExecutorC4060d.f50774b);
        this.f40983h = AbstractC4453d.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List a(ArrayList joinedList) {
        Intrinsics.d(joinedList, "$joinedList");
        return joinedList;
    }

    public final void a(String str, ShakeReportData shakeReportData, ShakeReportData shakeReportData2, ShakeReportConfiguration shakeReportConfiguration) {
        if (shakeReportConfiguration == null || this.f40977b.o() || !this.f40977b.e()) {
            return;
        }
        dl.J.x(this.f40982g, null, null, new P1(this, shakeReportData2, shakeReportData, shakeReportConfiguration, str, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShakeReportData a(ShakeReportData shakeReportData, ShakeReportData shakeReportData2) {
        List<ShakeFile> attachedFiles = shakeReportData != null ? shakeReportData.attachedFiles() : null;
        List<ShakeFile> attachedFiles2 = shakeReportData2 != null ? shakeReportData2.attachedFiles() : null;
        ArrayList arrayList = new ArrayList();
        if (attachedFiles != null) {
            arrayList.addAll(attachedFiles);
        }
        if (attachedFiles2 != null) {
            arrayList.addAll(attachedFiles2);
        }
        return new Dg.a(1, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(ShakeReport shakeReport, Continuation continuation) {
        Aj.m mVar = new Aj.m(Bj.g.intercepted(continuation));
        this.f40978c.a(shakeReport, new a(mVar));
        Object b7 = mVar.b();
        if (b7 == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return b7;
    }
}
