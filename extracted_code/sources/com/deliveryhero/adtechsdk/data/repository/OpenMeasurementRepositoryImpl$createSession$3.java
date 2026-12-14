package com.deliveryhero.adtechsdk.data.repository;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldl/G;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult$Success;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "<anonymous>", "(Ldl/G;)Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult$Success;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.data.repository.OpenMeasurementRepositoryImpl$createSession$3", f = "OpenMeasurementRepositoryImpl.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class OpenMeasurementRepositoryImpl$createSession$3 extends i implements Function2 {
    final /* synthetic */ Function0<AdtechResult.Success<OpenMeasurementSession>> $buildSession;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenMeasurementRepositoryImpl$createSession$3(Function0<AdtechResult.Success<OpenMeasurementSession>> function0, Continuation<? super OpenMeasurementRepositoryImpl$createSession$3> continuation) {
        super(2, continuation);
        this.$buildSession = function0;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenMeasurementRepositoryImpl$createSession$3(this.$buildSession, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super AdtechResult.Success<OpenMeasurementSession>> continuation) {
        return ((OpenMeasurementRepositoryImpl$createSession$3) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        return this.$buildSession.invoke();
    }
}
