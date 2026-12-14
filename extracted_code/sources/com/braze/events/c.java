package com.braze.events;

import Bj.h;
import Cj.i;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class c extends i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IEventSubscriber f24484a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24485b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(IEventSubscriber iEventSubscriber, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f24484a = iEventSubscriber;
        this.f24485b = obj;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f24484a, this.f24485b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new c(this.f24484a, this.f24485b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        this.f24484a.trigger(this.f24485b);
        return Unit.INSTANCE;
    }
}
