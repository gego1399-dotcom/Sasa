package com.deliveryhero.adtechsdk.domain.usecase;

import com.deliveryhero.adtechsdk.domain.repository.DebuggerRepository;
import com.deliveryhero.adtechsdk.domain.repository.LoggingRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086B¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/SendDebuggerMessageUseCase;", "", "repository", "Lcom/deliveryhero/adtechsdk/domain/repository/DebuggerRepository;", "loggingRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/DebuggerRepository;Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;)V", "invoke", "", "message", "Lcom/deliveryhero/adtechsdk/domain/model/DebuggerMessage;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "(Lcom/deliveryhero/adtechsdk/domain/model/DebuggerMessage;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SendDebuggerMessageUseCase {
    private final LoggingRepository loggingRepository;
    private final DebuggerRepository repository;

    public SendDebuggerMessageUseCase(DebuggerRepository repository, LoggingRepository loggingRepository) {
        Intrinsics.d(repository, "repository");
        Intrinsics.d(loggingRepository, "loggingRepository");
        this.repository = repository;
        this.loggingRepository = loggingRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(com.deliveryhero.adtechsdk.domain.model.DebuggerMessage r7, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase$invoke$1
            if (r0 == 0) goto L13
            r0 = r9
            com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase$invoke$1 r0 = (com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase$invoke$1 r0 = new com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase$invoke$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r9)
            goto L3f
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            kotlin.ResultKt.a(r9)
            com.deliveryhero.adtechsdk.domain.repository.DebuggerRepository r9 = r6.repository
            r0.label = r3
            java.lang.Object r9 = r9.sendMessage(r7, r8, r0)
            if (r9 != r1) goto L3f
            return r1
        L3f:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r9 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r9
            boolean r7 = r9 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Success
            if (r7 == 0) goto L4e
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Success r9 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Success) r9
            java.lang.Object r7 = r9.getData()
            kotlin.Unit r7 = (kotlin.Unit) r7
            goto L62
        L4e:
            boolean r7 = r9 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure
            if (r7 == 0) goto L65
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r9 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure) r9
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKError r2 = r9.getError()
            com.deliveryhero.adtechsdk.domain.repository.LoggingRepository r0 = r6.loggingRepository
            r4 = 4
            r5 = 0
            java.lang.String r1 = "Error sending debugger message"
            r3 = 0
            com.deliveryhero.adtechsdk.domain.repository.LoggingRepository.DefaultImpls.error$default(r0, r1, r2, r3, r4, r5)
        L62:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L65:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase.invoke(com.deliveryhero.adtechsdk.domain.model.DebuggerMessage, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
