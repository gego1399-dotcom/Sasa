package com.braze.storage;

import f2.C3252b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class x extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25308a;

    public x(Continuation continuation) {
        super(2, continuation);
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        x xVar = new x(continuation);
        xVar.f25308a = obj;
        return xVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        x xVar = new x((Continuation) obj2);
        xVar.f25308a = (C3252b) obj;
        return xVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        C3252b c3252b = (C3252b) this.f25308a;
        c3252b.d();
        c3252b.f44407a.clear();
        return Unit.INSTANCE;
    }
}
