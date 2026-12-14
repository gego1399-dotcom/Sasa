package com.google.android.recaptcha.internal;

import D.C0231d;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class C2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C2584x4 f31557j;

    /* renamed from: k, reason: collision with root package name */
    public int f31558k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2584x4 f31559l;
    public final /* synthetic */ B2 m;
    public final /* synthetic */ long n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C2554u1 f31560o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2(C2584x4 c2584x4, B2 b22, long j10, C2554u1 c2554u1, Continuation continuation) {
        super(2, continuation);
        this.f31559l = c2584x4;
        this.m = b22;
        this.n = j10;
        this.f31560o = c2554u1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2(this.f31559l, this.m, this.n, this.f31560o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        C2584x4 c2584x4;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f31558k;
        try {
        } catch (C2592y3 e10) {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(e10));
        }
        if (i10 == 0) {
            ResultKt.a(obj);
            c2584x4 = this.f31559l;
            B2 b22 = this.m;
            long j10 = this.n;
            C2554u1 c2554u1 = this.f31560o;
            this.f31557j = c2584x4;
            this.f31558k = 1;
            C2548t4 c2548t4 = new C2548t4(b22.d(), new C0231d(b22, j10, c2554u1, (Continuation) null, 5), null);
            if (c2548t4 != coroutine_suspended) {
                obj = c2548t4;
            }
            return coroutine_suspended;
        }
        if (i10 != 1) {
            ResultKt.a(obj);
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
            return Result.m65boximpl(m66constructorimpl);
        }
        c2584x4 = this.f31557j;
        ResultKt.a(obj);
        this.f31557j = null;
        this.f31558k = 2;
        if (((C2548t4) obj).a(c2584x4, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        Result.Companion companion22 = Result.INSTANCE;
        m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
        return Result.m65boximpl(m66constructorimpl);
    }
}
