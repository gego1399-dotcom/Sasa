package com.deliveryhero.adtechsdk.infrastructure.util;

import dl.InterfaceC3054m;
import dl.N0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a:\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001a\b\u0004\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0086H¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "", "timeoutMillis", "Lkotlin/Function1;", "Ldl/m;", "", "block", "suspendCoroutineWithTimeout", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ContinuationWithTimeoutKt {
    public static final <T> Object suspendCoroutineWithTimeout(long j10, Function1<? super InterfaceC3054m, Unit> function1, Continuation<? super T> continuation) {
        return N0.b(j10, new ContinuationWithTimeoutKt$suspendCoroutineWithTimeout$2(function1, null), continuation);
    }
}
