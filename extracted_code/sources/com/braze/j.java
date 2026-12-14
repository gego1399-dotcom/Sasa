package com.braze;

import Aj.k;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IValueCallback;
import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class j extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24574a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IValueCallback f24575b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Braze f24576c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(IValueCallback iValueCallback, Braze braze, Continuation continuation) {
        super(2, continuation);
        this.f24575b = iValueCallback;
        this.f24576c = braze;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f24575b, this.f24576c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new j(this.f24575b, this.f24576c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24574a;
        if (i10 == 0) {
            ResultKt.a(obj);
            k coroutineContext = BrazeCoroutineScope.INSTANCE.getCoroutineContext();
            i iVar = new i(this.f24575b, this.f24576c, null);
            this.f24574a = 1;
            if (J.C(coroutineContext, iVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}
