package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ReportType;
import com.shakebugs.shake.report.ShakeReportData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class N extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f40154j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f8 f40155k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ShakeReportData f40156l;
    public final /* synthetic */ ReportType m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(boolean z5, f8 f8Var, ShakeReportData shakeReportData, ReportType reportType, Continuation continuation) {
        super(2, continuation);
        this.f40154j = z5;
        this.f40155k = f8Var;
        this.f40156l = shakeReportData;
        this.m = reportType;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new N(this.f40154j, this.f40155k, this.f40156l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((N) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        ShakeReport a2;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        if (!this.f40154j) {
            return null;
        }
        a2 = this.f40155k.a(this.f40156l, this.m);
        return a2;
    }
}
