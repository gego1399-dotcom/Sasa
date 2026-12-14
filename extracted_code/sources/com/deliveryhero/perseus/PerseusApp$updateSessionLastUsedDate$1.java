package com.deliveryhero.perseus;

import Bj.h;
import Cj.i;
import com.deliveryhero.perseus.core.session.AppSessionManager;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.PerseusApp$updateSessionLastUsedDate$1", f = "PerseusApp.kt", l = {381}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class PerseusApp$updateSessionLastUsedDate$1 extends i implements Function1<Continuation<? super Unit>, Object> {
    int label;

    public PerseusApp$updateSessionLastUsedDate$1(Continuation<? super PerseusApp$updateSessionLastUsedDate$1> continuation) {
        super(1, continuation);
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PerseusApp$updateSessionLastUsedDate$1(continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            AppSessionManager appSessionProvider = PerseusAppComponent.INSTANCE.getAppSessionProvider();
            this.label = 1;
            if (appSessionProvider.refreshSessionTimeStamp(this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PerseusApp$updateSessionLastUsedDate$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
