package com.deliveryhero.perseus;

import Bj.h;
import Cj.i;
import com.deliveryhero.perseus.core.session.ClientIdProvider;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.Perseus$updateAsync$updaterByChecker$1$4", f = "Perseus.kt", l = {430}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class Perseus$updateAsync$updaterByChecker$1$4 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $clientId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Perseus$updateAsync$updaterByChecker$1$4(String str, Continuation<? super Perseus$updateAsync$updaterByChecker$1$4> continuation) {
        super(1, continuation);
        this.$clientId = str;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Perseus$updateAsync$updaterByChecker$1$4(this.$clientId, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
            if (perseusAppComponent.isInitialized()) {
                ClientIdProvider clientIdProvider = perseusAppComponent.getClientIdProvider();
                String str = this.$clientId;
                Intrinsics.checkNotNull(str);
                this.label = 1;
                if (clientIdProvider.setClientId(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
        return ((Perseus$updateAsync$updaterByChecker$1$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
