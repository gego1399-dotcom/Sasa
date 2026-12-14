package com.shakebugs.shake.internal;

import com.shakebugs.shake.report.ReportType;
import com.shakebugs.shake.report.ShakeReportData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class P extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Object f40177j;

    /* renamed from: k, reason: collision with root package name */
    public int f40178k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40179l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ f8 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f40180o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f40181p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ ShakeReportData f40182q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ReportType f40183r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(boolean z5, f8 f8Var, boolean z6, boolean z10, ShakeReportData shakeReportData, ReportType reportType, Continuation continuation) {
        super(2, continuation);
        this.m = z5;
        this.n = f8Var;
        this.f40180o = z6;
        this.f40181p = z10;
        this.f40182q = shakeReportData;
        this.f40183r = reportType;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        P p10 = new P(this.m, this.n, this.f40180o, this.f40181p, this.f40182q, this.f40183r, continuation);
        p10.f40179l = obj;
        return p10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((P) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a1  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r14.f40178k
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L3e
            if (r1 == r4) goto L32
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1e
            java.lang.Object r0 = r14.f40177j
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r14.f40179l
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.a(r15)
            goto La3
        L1e:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L26:
            java.lang.Object r1 = r14.f40177j
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r14.f40179l
            dl.M r3 = (dl.M) r3
            kotlin.ResultKt.a(r15)
            goto L92
        L32:
            java.lang.Object r1 = r14.f40177j
            dl.M r1 = (dl.M) r1
            java.lang.Object r4 = r14.f40179l
            dl.M r4 = (dl.M) r4
            kotlin.ResultKt.a(r15)
            goto L7f
        L3e:
            kotlin.ResultKt.a(r15)
            java.lang.Object r15 = r14.f40179l
            dl.G r15 = (dl.G) r15
            a0.N r1 = new a0.N
            boolean r5 = r14.m
            com.shakebugs.shake.internal.f8 r8 = r14.n
            r12 = 0
            r1.<init>(r5, r8, r12)
            dl.N r1 = dl.J.e(r15, r12, r1, r2)
            com.shakebugs.shake.internal.O r5 = new com.shakebugs.shake.internal.O
            boolean r6 = r14.f40180o
            r5.<init>(r6, r8, r12)
            dl.N r5 = dl.J.e(r15, r12, r5, r2)
            com.shakebugs.shake.internal.N r6 = new com.shakebugs.shake.internal.N
            com.shakebugs.shake.report.ReportType r10 = r14.f40183r
            r11 = 0
            boolean r7 = r14.f40181p
            com.shakebugs.shake.report.ShakeReportData r9 = r14.f40182q
            r6.<init>(r7, r8, r9, r10, r11)
            dl.N r15 = dl.J.e(r15, r12, r6, r2)
            r14.f40179l = r5
            r14.f40177j = r15
            r14.f40178k = r4
            java.lang.Object r1 = r1.g(r14)
            if (r1 != r0) goto L7b
            goto La0
        L7b:
            r4 = r1
            r1 = r15
            r15 = r4
            r4 = r5
        L7f:
            java.lang.String r15 = (java.lang.String) r15
            r14.f40179l = r1
            r14.f40177j = r15
            r14.f40178k = r3
            java.lang.Object r3 = r4.g(r14)
            if (r3 != r0) goto L8e
            goto La0
        L8e:
            r13 = r1
            r1 = r15
            r15 = r3
            r3 = r13
        L92:
            java.lang.String r15 = (java.lang.String) r15
            r14.f40179l = r1
            r14.f40177j = r15
            r14.f40178k = r2
            java.lang.Object r2 = r3.g(r14)
            if (r2 != r0) goto La1
        La0:
            return r0
        La1:
            r0 = r15
            r15 = r2
        La3:
            com.shakebugs.shake.internal.domain.models.ShakeReport r15 = (com.shakebugs.shake.internal.domain.models.ShakeReport) r15
            com.shakebugs.shake.internal.z7 r2 = new com.shakebugs.shake.internal.z7
            r3 = 0
            r2.<init>(r15, r0, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.P.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
