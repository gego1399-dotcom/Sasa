package com.braze.storage;

import f2.C3252b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class r extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25262a;

    public r(Continuation continuation) {
        super(2, continuation);
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        r rVar = new r(continuation);
        rVar.f25262a = obj;
        return rVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        r rVar = new r((Continuation) obj2);
        rVar.f25262a = (C3252b) obj;
        return rVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        C3252b c3252b = (C3252b) this.f25262a;
        c3252b.d();
        c3252b.f44407a.clear();
        return Unit.INSTANCE;
    }
}
