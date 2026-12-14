package com.deliveryhero.perseus.hits.usecase;

import com.deliveryhero.perseus.repository.PerseusHitsRepository;
import dl.AbstractC3026C;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/perseus/hits/usecase/PerseusSendHitUseCase;", "", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "perseusHitsRepository", "Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProvider;", "perseusHitsRequestProvider", "Ldl/C;", "scheduler", "<init>", "(Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProvider;Ldl/C;)V", "", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "hitEvents", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;", "run", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProvider;", "Ldl/C;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusSendHitUseCase {
    private final PerseusHitsRepository perseusHitsRepository;
    private final PerseusHitsRequestProvider perseusHitsRequestProvider;
    private final AbstractC3026C scheduler;

    public PerseusSendHitUseCase(PerseusHitsRepository perseusHitsRepository, PerseusHitsRequestProvider perseusHitsRequestProvider, AbstractC3026C scheduler) {
        Intrinsics.d(perseusHitsRepository, "perseusHitsRepository");
        Intrinsics.d(perseusHitsRequestProvider, "perseusHitsRequestProvider");
        Intrinsics.d(scheduler, "scheduler");
        this.perseusHitsRepository = perseusHitsRepository;
        this.perseusHitsRequestProvider = perseusHitsRequestProvider;
        this.scheduler = scheduler;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r8 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object run(java.util.List<com.deliveryhero.perseus.data.local.db.entity.HitEvent> r7, kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.data.remote.api.model.HitsResponse> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase$run$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase$run$1 r0 = (com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase$run$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase$run$1 r0 = new com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase$run$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r7 = r0.L$1
            com.deliveryhero.perseus.data.remote.api.model.HitsRequest r7 = (com.deliveryhero.perseus.data.remote.api.model.HitsRequest) r7
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.a(r8)
            return r8
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.a(r8)
            goto L55
        L45:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProvider r8 = r6.perseusHitsRequestProvider
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r8 = r8.provideRequestParams(r7, r0)
            if (r8 != r1) goto L55
            goto L6a
        L55:
            com.deliveryhero.perseus.data.remote.api.model.HitsRequest r8 = (com.deliveryhero.perseus.data.remote.api.model.HitsRequest) r8
            dl.C r7 = r6.scheduler
            com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase$run$2 r2 = new com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase$run$2
            r2.<init>(r6, r8, r5)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = dl.J.C(r7, r2, r0)
            if (r7 != r1) goto L6b
        L6a:
            return r1
        L6b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase.run(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
