package com.deliveryhero.perseus.data.local.db.entity;

import Bj.h;
import Cj.e;
import Cj.i;
import Kj.n;
import com.deliveryhero.perseus.logger.PerseusLogger;
import gl.InterfaceC3448j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t*&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00030\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lgl/j;", "", "", "", "Lkotlin/Function1;", "Lcom/deliveryhero/perseus/PerseusEvent;", "", "", "it", "", "<anonymous>", "(Lgl/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$createEventHit$priority$mapping$2", f = "HitEventFactory.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class HitEventFactory$createEventHit$priority$mapping$2 extends i implements n {
    /* synthetic */ Object L$0;
    int label;

    public HitEventFactory$createEventHit$priority$mapping$2(Continuation<? super HitEventFactory$createEventHit$priority$mapping$2> continuation) {
        super(3, continuation);
    }

    @Override // Kj.n
    public final Object invoke(InterfaceC3448j interfaceC3448j, Throwable th2, Continuation<? super Unit> continuation) {
        HitEventFactory$createEventHit$priority$mapping$2 hitEventFactory$createEventHit$priority$mapping$2 = new HitEventFactory$createEventHit$priority$mapping$2(continuation);
        hitEventFactory$createEventHit$priority$mapping$2.L$0 = th2;
        return hitEventFactory$createEventHit$priority$mapping$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        PerseusLogger perseusLogger;
        Throwable th2 = (Throwable) this.L$0;
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        perseusLogger = HitEventFactory.logger;
        HitEventFactoryKt.logPredicateFailure(perseusLogger, HitEventFactory.TAG, "Failed to evaluate predicate", th2);
        return Unit.INSTANCE;
    }
}
