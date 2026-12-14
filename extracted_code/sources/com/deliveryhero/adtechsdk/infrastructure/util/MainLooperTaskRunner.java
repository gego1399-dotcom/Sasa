package com.deliveryhero.adtechsdk.infrastructure.util;

import dl.AbstractC3026C;
import dl.J;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/util/MainLooperTaskRunner;", "", "Ldl/C;", "mainDispatcher", "<init>", "(Ldl/C;)V", "T", "Lkotlin/Function0;", "block", "runWhenIdle", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldl/C;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class MainLooperTaskRunner {
    private final AbstractC3026C mainDispatcher;

    public MainLooperTaskRunner(AbstractC3026C mainDispatcher) {
        Intrinsics.d(mainDispatcher, "mainDispatcher");
        this.mainDispatcher = mainDispatcher;
    }

    public final <T> Object runWhenIdle(Function0<? extends T> function0, Continuation<? super T> continuation) {
        return J.C(this.mainDispatcher, new MainLooperTaskRunner$runWhenIdle$2(function0, null), continuation);
    }
}
