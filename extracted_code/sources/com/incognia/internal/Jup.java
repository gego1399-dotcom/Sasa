package com.incognia.internal;

import dg.C2975f;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Jup extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Function1 f35763W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dl f35764b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jup(Dl dl2, Function1 function1) {
        super(1);
        this.f35764b = dl2;
        this.f35763W = function1;
    }

    public final void b(Object obj) {
        Dl dl2 = this.f35764b;
        dl2.f35350f9.b(new C2975f(obj, (P0) dl2, this.f35763W, 1));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    public static final void b(Object obj, Dl dl2, Function1 function1) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl == null) {
            s0 s0Var = (s0) obj;
            ZJ zj2 = dl2.gmP;
            if (zj2 == null || !zj2.f36831W.compareAndSet(0, 3)) {
                return;
            }
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new tPp((String) dl2.sVU.getValue(), s0Var))));
            return;
        }
        ZJ zj3 = dl2.gmP;
        if (zj3 == null || !zj3.f36831W.compareAndSet(0, 3)) {
            return;
        }
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl))));
    }
}
