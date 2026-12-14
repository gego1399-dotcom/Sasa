package com.deliveryhero.perseus.core.config;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.google.android.gms.location.LocationRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider$mutateConfigSync$1", f = "DefaultPerseusConfigProvider.kt", l = {LocationRequest.PRIORITY_LOW_POWER}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class DefaultPerseusConfigProvider$mutateConfigSync$1 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ PerseusParamsConfig $snapshot;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPerseusConfigProvider$mutateConfigSync$1(PerseusParamsConfig perseusParamsConfig, Continuation<? super DefaultPerseusConfigProvider$mutateConfigSync$1> continuation) {
        super(1, continuation);
        this.$snapshot = perseusParamsConfig;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DefaultPerseusConfigProvider$mutateConfigSync$1(this.$snapshot, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object persistSnapshot;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            DefaultPerseusConfigProvider defaultPerseusConfigProvider = DefaultPerseusConfigProvider.INSTANCE;
            PerseusParamsConfig perseusParamsConfig = this.$snapshot;
            this.label = 1;
            persistSnapshot = defaultPerseusConfigProvider.persistSnapshot(perseusParamsConfig, this);
            if (persistSnapshot == coroutine_suspended) {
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
        return ((DefaultPerseusConfigProvider$mutateConfigSync$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
