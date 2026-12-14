package com.braze;

import com.braze.storage.DataStoreProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class a extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24300a;

    public a(Continuation continuation) {
        super(2, continuation);
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new a((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24300a;
        if (i10 == 0) {
            ResultKt.a(obj);
            DataStoreProvider.Companion companion = DataStoreProvider.INSTANCE;
            this.f24300a = 1;
            if (companion.shutdownAllDataStores(this) == coroutine_suspended) {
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
