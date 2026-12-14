package com.deliveryhero.perseus;

import Bj.h;
import Cj.i;
import com.deliveryhero.perseus.common.Coroutines;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.Perseus$updateAsync$updaterByChecker$1$18", f = "Perseus.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class Perseus$updateAsync$updaterByChecker$1$18 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Long $batchDispatchHitsDelay;
    int label;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @Cj.e(c = "com.deliveryhero.perseus.Perseus$updateAsync$updaterByChecker$1$18$1", f = "Perseus.kt", l = {457}, m = "invokeSuspend", v = 1)
    /* renamed from: com.deliveryhero.perseus.Perseus$updateAsync$updaterByChecker$1$18$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Long $batchDispatchHitsDelay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Long l10, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$batchDispatchHitsDelay = l10;
        }

        @Override // Cj.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$batchDispatchHitsDelay, continuation);
        }

        @Override // Cj.a
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.a(obj);
                PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
                Long l10 = this.$batchDispatchHitsDelay;
                Intrinsics.checkNotNull(l10);
                long longValue = l10.longValue();
                this.label = 1;
                if (perseusAppComponent.updateBatchDispatchHitsDelay(longValue, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Perseus$updateAsync$updaterByChecker$1$18(Long l10, Continuation<? super Perseus$updateAsync$updaterByChecker$1$18> continuation) {
        super(1, continuation);
        this.$batchDispatchHitsDelay = l10;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Perseus$updateAsync$updaterByChecker$1$18(this.$batchDispatchHitsDelay, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        Coroutines.INSTANCE.enqueue(new AnonymousClass1(this.$batchDispatchHitsDelay, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((Perseus$updateAsync$updaterByChecker$1$18) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
