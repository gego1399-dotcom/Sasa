package com.deliveryhero.perseus.data.local.db.entity;

import Bj.h;
import Cj.e;
import Cj.i;
import Rh.C;
import com.deliveryhero.perseus.PerseusEvent;
import com.deliveryhero.perseus.logger.PerseusLogger;
import dl.G;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)Z"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$evaluatePredicate$2", f = "HitEventFactory.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class HitEventFactory$evaluatePredicate$2 extends i implements Function2 {
    final /* synthetic */ PerseusEvent $event;
    final /* synthetic */ Function1<PerseusEvent, Boolean> $predicate;
    final /* synthetic */ int $priority;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HitEventFactory$evaluatePredicate$2(Function1<? super PerseusEvent, Boolean> function1, PerseusEvent perseusEvent, int i10, Continuation<? super HitEventFactory$evaluatePredicate$2> continuation) {
        super(2, continuation);
        this.$predicate = function1;
        this.$event = perseusEvent;
        this.$priority = i10;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HitEventFactory$evaluatePredicate$2 hitEventFactory$evaluatePredicate$2 = new HitEventFactory$evaluatePredicate$2(this.$predicate, this.$event, this.$priority, continuation);
        hitEventFactory$evaluatePredicate$2.L$0 = obj;
        return hitEventFactory$evaluatePredicate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Boolean> continuation) {
        return ((HitEventFactory$evaluatePredicate$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        PerseusLogger perseusLogger;
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        Function1<PerseusEvent, Boolean> function1 = this.$predicate;
        PerseusEvent perseusEvent = this.$event;
        try {
            Result.Companion companion = Result.INSTANCE;
            Boolean invoke = function1.invoke(perseusEvent);
            invoke.booleanValue();
            m66constructorimpl = Result.m66constructorimpl(invoke);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        int i10 = this.$priority;
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(m66constructorimpl);
        if (m69exceptionOrNullimpl != null) {
            perseusLogger = HitEventFactory.logger;
            HitEventFactoryKt.logPredicateFailure(perseusLogger, HitEventFactory.TAG, C.j(i10, "[Priority=", "] Failed to evaluate predicate"), m69exceptionOrNullimpl);
        }
        return Result.m72isFailureimpl(m66constructorimpl) ? Boolean.FALSE : m66constructorimpl;
    }
}
