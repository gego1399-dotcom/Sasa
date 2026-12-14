package com.braze.storage;

import f2.C3252b;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class n0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25225a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3255e f25226b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25227c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(C3255e c3255e, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f25226b = c3255e;
        this.f25227c = obj;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        n0 n0Var = new n0(this.f25226b, this.f25227c, continuation);
        n0Var.f25225a = obj;
        return n0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((n0) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        ((C3252b) this.f25225a).f(this.f25226b, this.f25227c);
        return Unit.INSTANCE;
    }
}
