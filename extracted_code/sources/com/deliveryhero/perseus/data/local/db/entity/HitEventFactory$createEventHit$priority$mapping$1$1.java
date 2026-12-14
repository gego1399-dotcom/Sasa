package com.deliveryhero.perseus.data.local.db.entity;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.PerseusEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "predicate", "Lkotlin/Function1;", "Lcom/deliveryhero/perseus/PerseusEvent;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$createEventHit$priority$mapping$1$1", f = "HitEventFactory.kt", l = {73}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class HitEventFactory$createEventHit$priority$mapping$1$1 extends i implements Function2 {
    final /* synthetic */ Map.Entry<Integer, List<Function1<PerseusEvent, Boolean>>> $mapping;
    final /* synthetic */ PerseusEvent $perseusEvent;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HitEventFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HitEventFactory$createEventHit$priority$mapping$1$1(HitEventFactory hitEventFactory, Map.Entry<Integer, ? extends List<? extends Function1<? super PerseusEvent, Boolean>>> entry, PerseusEvent perseusEvent, Continuation<? super HitEventFactory$createEventHit$priority$mapping$1$1> continuation) {
        super(2, continuation);
        this.this$0 = hitEventFactory;
        this.$mapping = entry;
        this.$perseusEvent = perseusEvent;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HitEventFactory$createEventHit$priority$mapping$1$1 hitEventFactory$createEventHit$priority$mapping$1$1 = new HitEventFactory$createEventHit$priority$mapping$1$1(this.this$0, this.$mapping, this.$perseusEvent, continuation);
        hitEventFactory$createEventHit$priority$mapping$1$1.L$0 = obj;
        return hitEventFactory$createEventHit$priority$mapping$1$1;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object evaluatePredicate;
        Function1 function1 = (Function1) this.L$0;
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
        HitEventFactory hitEventFactory = this.this$0;
        int intValue = this.$mapping.getKey().intValue();
        PerseusEvent perseusEvent = this.$perseusEvent;
        this.L$0 = null;
        this.label = 1;
        evaluatePredicate = hitEventFactory.evaluatePredicate(intValue, function1, perseusEvent, this);
        return evaluatePredicate == coroutine_suspended ? coroutine_suspended : evaluatePredicate;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1<? super PerseusEvent, Boolean> function1, Continuation<? super Boolean> continuation) {
        return ((HitEventFactory$createEventHit$priority$mapping$1$1) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
