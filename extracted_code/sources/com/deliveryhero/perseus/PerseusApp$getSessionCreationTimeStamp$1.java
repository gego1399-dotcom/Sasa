package com.deliveryhero.perseus;

import Bj.h;
import Cj.i;
import com.deliveryhero.perseus.core.session.AppSessionManager;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)J"}, k = 3, mv = {2, 2, 0})
@Cj.e(c = "com.deliveryhero.perseus.PerseusApp$getSessionCreationTimeStamp$1", f = "PerseusApp.kt", l = {290}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class PerseusApp$getSessionCreationTimeStamp$1 extends i implements Function2 {
    int label;

    public PerseusApp$getSessionCreationTimeStamp$1(Continuation<? super PerseusApp$getSessionCreationTimeStamp$1> continuation) {
        super(2, continuation);
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerseusApp$getSessionCreationTimeStamp$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Long> continuation) {
        return ((PerseusApp$getSessionCreationTimeStamp$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        AppSessionManager appSessionProvider = PerseusAppComponent.INSTANCE.getAppSessionProvider();
        this.label = 1;
        Object userSessionCreationTimeStamp = appSessionProvider.getUserSessionCreationTimeStamp(this);
        return userSessionCreationTimeStamp == coroutine_suspended ? coroutine_suspended : userSessionCreationTimeStamp;
    }
}
