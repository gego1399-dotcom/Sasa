package com.braze.storage;

import f2.C3252b;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class v extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25285a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3255e f25286b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(C3255e c3255e, Continuation continuation) {
        super(2, continuation);
        this.f25286b = c3255e;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f25286b, continuation);
        vVar.f25285a = obj;
        return vVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        v vVar = new v(this.f25286b, (Continuation) obj2);
        vVar.f25285a = (C3252b) obj;
        return vVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        ((C3252b) this.f25285a).e(this.f25286b);
        return Unit.INSTANCE;
    }
}
