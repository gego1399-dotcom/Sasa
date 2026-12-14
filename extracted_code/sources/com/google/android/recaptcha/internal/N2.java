package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.gms.recaptchabase.InitRequest;
import com.google.android.gms.recaptchabase.RecaptchaBase;
import com.google.android.gms.tasks.Task;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import oc.AbstractC4495a;

/* loaded from: classes3.dex */
public final class N2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O2 f31864j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2554u1 f31865k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N2(O2 o22, C2554u1 c2554u1, Continuation continuation) {
        super(2, continuation);
        this.f31864j = o22;
        this.f31865k = c2554u1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new N2(this.f31864j, this.f31865k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((N2) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2583x3 c2583x3 = C2583x3.f32727B0;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        O2 o22 = this.f31864j;
        if (((Qf.c) o22.f31886e).d() != 3) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C2592y3(c2583x3, C2583x3.f32728C, (String) null, 12))));
        }
        C2554u1 c2554u1 = this.f31865k;
        if (!c2554u1.A() || c2554u1.B().w().s() == 0) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C2592y3(c2583x3, C2583x3.f32746M, (String) null, 12))));
        }
        InitRequest initRequest = new InitRequest();
        Application context = (Application) o22.f31884c;
        int i10 = RecaptchaBase.f30892a;
        Intrinsics.d(context, "context");
        fc.f fVar = new fc.f(context, fc.f.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
        Intrinsics.checkNotNull(initRequest);
        Task doRead = fVar.doRead(TaskApiCall.builder().setFeatures(AbstractC4495a.f53452b).run(new C2111q(13, initRequest)).setMethodKey(34001).build());
        Intrinsics.c(doRead, "doRead(...)");
        o22.f31885d = AbstractC2550t6.c(doRead);
        Result.Companion companion3 = Result.INSTANCE;
        return Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
    }
}
