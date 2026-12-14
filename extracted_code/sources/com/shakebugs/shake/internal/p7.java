package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p7 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final l6 f40973b;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final ShakeReport f40974a;

        public a(ShakeReport shakeReport) {
            Intrinsics.d(shakeReport, "shakeReport");
            this.f40974a = shakeReport;
        }

        public final ShakeReport a() {
            return this.f40974a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f40974a, ((a) obj).f40974a);
        }

        public int hashCode() {
            return this.f40974a.hashCode();
        }

        public String toString() {
            return "Params(shakeReport=" + this.f40974a + ')';
        }
    }

    public static final class b implements i8 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Continuation f40975a;

        public b(Continuation continuation) {
            this.f40975a = continuation;
        }

        @Override // com.shakebugs.shake.internal.i8
        public void a(String ticketId) {
            Intrinsics.d(ticketId, "ticketId");
            this.f40975a.resumeWith(Result.m66constructorimpl(ticketId));
        }

        @Override // com.shakebugs.shake.internal.i8
        public void a() {
            Continuation continuation = this.f40975a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(new Exception("Failed to send shake report"))));
        }
    }

    public p7(l6 shakeReportManager) {
        Intrinsics.d(shakeReportManager, "shakeReportManager");
        this.f40973b = shakeReportManager;
    }

    @Override // com.shakebugs.shake.internal.v8
    public Object a(a aVar, Continuation continuation) {
        if (aVar == null) {
            throw new Exception("Params not provided");
        }
        Aj.m mVar = new Aj.m(Bj.g.intercepted(continuation));
        this.f40973b.a(aVar.a(), new b(mVar));
        Object b7 = mVar.b();
        if (b7 == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return b7;
    }
}
