package com.deliveryhero.adtechsdk.domain.usecase;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.repository.LoggingRepository;
import com.deliveryhero.adtechsdk.domain.repository.OpenMeasurementRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0086B¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/CreateOpenMeasurementSessionUseCase;", "", "openMeasurementRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/OpenMeasurementRepository;", "loggingRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/OpenMeasurementRepository;Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;)V", "invoke", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "creative", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "adOptions", "", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CreateOpenMeasurementSessionUseCase {
    private final LoggingRepository loggingRepository;
    private final OpenMeasurementRepository openMeasurementRepository;

    public CreateOpenMeasurementSessionUseCase(OpenMeasurementRepository openMeasurementRepository, LoggingRepository loggingRepository) {
        Intrinsics.d(openMeasurementRepository, "openMeasurementRepository");
        Intrinsics.d(loggingRepository, "loggingRepository");
        this.openMeasurementRepository = openMeasurementRepository;
        this.loggingRepository = loggingRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object invoke$default(CreateOpenMeasurementSessionUseCase createOpenMeasurementSessionUseCase, Creative creative, AdtechSDKSettings adtechSDKSettings, List list, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return createOpenMeasurementSessionUseCase.invoke(creative, adtechSDKSettings, list, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(CreateOpenMeasurementSessionUseCase createOpenMeasurementSessionUseCase, AdtechSDKError it) {
        Intrinsics.d(it, "it");
        LoggingRepository.DefaultImpls.error$default(createOpenMeasurementSessionUseCase.loggingRepository, "Create Open Measurement Session Error", it, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(com.deliveryhero.adtechsdk.domain.model.Creative r6, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r7, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r8, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession>> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase$invoke$1
            if (r0 == 0) goto L13
            r0 = r9
            com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase$invoke$1 r0 = (com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase$invoke$1 r0 = new com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase$invoke$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r9)
            goto L6c
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.a(r9)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        L3f:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r8.next()
            boolean r4 = r2 instanceof com.deliveryhero.adtechsdk.domain.model.OpenMeasurementOptions
            if (r4 == 0) goto L3f
            r9.add(r2)
            goto L3f
        L51:
            java.lang.Object r8 = kotlin.collections.CollectionsKt.L(r9)
            com.deliveryhero.adtechsdk.domain.model.AdOptions r8 = (com.deliveryhero.adtechsdk.domain.model.AdOptions) r8
            com.deliveryhero.adtechsdk.domain.model.OpenMeasurementOptions r8 = (com.deliveryhero.adtechsdk.domain.model.OpenMeasurementOptions) r8
            if (r8 == 0) goto L60
            boolean r8 = r8.getCreateSessionWhenMainLooperIsIdle()
            goto L61
        L60:
            r8 = 0
        L61:
            com.deliveryhero.adtechsdk.domain.repository.OpenMeasurementRepository r9 = r5.openMeasurementRepository
            r0.label = r3
            java.lang.Object r9 = r9.createSession(r6, r7, r8, r0)
            if (r9 != r1) goto L6c
            return r1
        L6c:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r9 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r9
            W7.p r6 = new W7.p
            r7 = 7
            r6.<init>(r7, r5)
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r6 = r9.onFailure(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase.invoke(com.deliveryhero.adtechsdk.domain.model.Creative, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
