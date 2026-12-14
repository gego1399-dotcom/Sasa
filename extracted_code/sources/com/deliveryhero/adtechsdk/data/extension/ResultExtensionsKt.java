package com.deliveryhero.adtechsdk.data.extension;

import com.deliveryhero.adtechsdk.data.repository.UnsupportedTrackerTagTypeException;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.infrastructure.networking.HttpException;
import com.deliveryhero.adtechsdk.infrastructure.networking.NetworkTransportException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u0080@¢\u0006\u0002\u0010\u0006\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0000¨\u0006\n"}, d2 = {"awaitResult", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toAdtechSDKError", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ResultExtensionsKt {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object awaitResult(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<T>> r5) {
        /*
            boolean r0 = r5 instanceof com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt$awaitResult$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt$awaitResult$1 r0 = (com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt$awaitResult$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt$awaitResult$1 r0 = new com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt$awaitResult$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)     // Catch: java.lang.Throwable -> L43
            goto L3d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.a(r5)
            r0.label = r3     // Catch: java.lang.Throwable -> L43
            java.lang.Object r5 = r4.invoke(r0)     // Catch: java.lang.Throwable -> L43
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Success r4 = new com.deliveryhero.adtechsdk.domain.model.AdtechResult$Success     // Catch: java.lang.Throwable -> L43
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L43
            return r4
        L43:
            r4 = move-exception
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r5 = new com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKError r4 = toAdtechSDKError(r4)
            r5.<init>(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt.awaitResult(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final AdtechSDKError toAdtechSDKError(Throwable th2) {
        Intrinsics.d(th2, "<this>");
        return th2 instanceof HttpException ? new AdtechSDKError.HttpError(((HttpException) th2).getStatusCode(), th2) : th2 instanceof NetworkTransportException ? new AdtechSDKError.NetworkTransportError(th2) : th2 instanceof CancellationException ? new AdtechSDKError.OperationCancelledError(th2) : th2 instanceof UnsupportedTrackerTagTypeException ? new AdtechSDKError.UnsupportedTrackerTagTypeError(((UnsupportedTrackerTagTypeException) th2).getTagType(), th2) : new AdtechSDKError.Error(th2);
    }
}
