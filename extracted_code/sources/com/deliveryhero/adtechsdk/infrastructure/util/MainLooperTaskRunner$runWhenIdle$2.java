package com.deliveryhero.adtechsdk.infrastructure.util;

import Bj.g;
import Bj.h;
import Cj.e;
import Cj.i;
import android.os.Looper;
import android.os.MessageQueue;
import dl.C3056n;
import dl.G;
import dl.InterfaceC3054m;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Ldl/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.infrastructure.util.MainLooperTaskRunner$runWhenIdle$2", f = "MainLooperTaskRunner.kt", l = {36}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class MainLooperTaskRunner$runWhenIdle$2 extends i implements Function2 {
    final /* synthetic */ Function0<T> $block;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MainLooperTaskRunner$runWhenIdle$2(Function0<? extends T> function0, Continuation<? super MainLooperTaskRunner$runWhenIdle$2> continuation) {
        super(2, continuation);
        this.$block = function0;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainLooperTaskRunner$runWhenIdle$2(this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super T> continuation) {
        return ((MainLooperTaskRunner$runWhenIdle$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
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
        final Function0<T> function0 = this.$block;
        this.L$0 = function0;
        this.label = 1;
        final C3056n c3056n = new C3056n(1, g.intercepted(this));
        c3056n.s();
        final MessageQueue myQueue = Looper.myQueue();
        Intrinsics.c(myQueue, "myQueue(...)");
        final MessageQueue.IdleHandler idleHandler = new MessageQueue.IdleHandler() { // from class: com.deliveryhero.adtechsdk.infrastructure.util.MainLooperTaskRunner$runWhenIdle$2$1$idleHandler$1
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                try {
                    if (!InterfaceC3054m.this.i()) {
                        return false;
                    }
                    InterfaceC3054m interfaceC3054m = InterfaceC3054m.this;
                    Result.Companion companion = Result.INSTANCE;
                    interfaceC3054m.resumeWith(Result.m66constructorimpl(function0.invoke()));
                    return false;
                } catch (Throwable th2) {
                    InterfaceC3054m interfaceC3054m2 = InterfaceC3054m.this;
                    Result.Companion companion2 = Result.INSTANCE;
                    interfaceC3054m2.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th2)));
                    return false;
                }
            }
        };
        myQueue.addIdleHandler(idleHandler);
        c3056n.u(new Function1<Throwable, Unit>() { // from class: com.deliveryhero.adtechsdk.infrastructure.util.MainLooperTaskRunner$runWhenIdle$2$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                myQueue.removeIdleHandler(idleHandler);
            }
        });
        Object r5 = c3056n.r();
        h.getCOROUTINE_SUSPENDED();
        return r5 == coroutine_suspended ? coroutine_suspended : r5;
    }
}
