package com.braze.managers;

import com.braze.support.BrazeLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class b0 extends Cj.i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f24626a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(g0 g0Var, Continuation continuation) {
        super(1, continuation);
        this.f24626a = g0Var;
    }

    public static final String a() {
        return "DDR delay elapsed, reconnecting";
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new b0(this.f24626a, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new b0(this.f24626a, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this.f24626a, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(21), 7, (Object) null);
        this.f24626a.a(false);
        return Unit.INSTANCE;
    }
}
