package com.deliveryhero.perseus.hits.usecase;

import Bj.h;
import com.deliveryhero.perseus.PerseusEvent;
import com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceItem;
import com.deliveryhero.perseus.hits.WorkerStarter;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.perseus.repository.PerseusHitsRepository;
import dl.AbstractC3026C;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0083@¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJJ\u0010\"\u001a\u00020\u00122\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00172\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\"\u0010#J\u001e\u0010$\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0086@¢\u0006\u0004\b$\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010*¨\u0006,"}, d2 = {"Lcom/deliveryhero/perseus/hits/usecase/PerseusSaveHitUseCase;", "", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "perseusHitsRepository", "Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProvider;", "perseusHitsRequestProvider", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "configLocalDataStore", "Lcom/deliveryhero/perseus/hits/WorkerStarter;", "workerStarter", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "perseusLogger", "Ldl/C;", "scheduler", "<init>", "(Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProvider;Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;Lcom/deliveryhero/perseus/hits/WorkerStarter;Lcom/deliveryhero/perseus/logger/PerseusLogger;Ldl/C;)V", "Lcom/deliveryhero/perseus/PerseusEvent;", "event", "", "appendHitMatchId", "(Lcom/deliveryhero/perseus/PerseusEvent;)V", "runWithImmediateDispatch", "(Lcom/deliveryhero/perseus/PerseusEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "events", "runWithBatchDispatch", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "params", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "ecommerceItems", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "ecommerceComponents", "run", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runBatch", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProvider;", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "Lcom/deliveryhero/perseus/hits/WorkerStarter;", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "Ldl/C;", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusSaveHitUseCase {
    private static final String HIT_MATCH_ID = "hitMatchId";
    private final PerseusConfigLocalDataStore configLocalDataStore;
    private final PerseusHitsRepository perseusHitsRepository;
    private final PerseusHitsRequestProvider perseusHitsRequestProvider;
    private final PerseusLogger perseusLogger;
    private final AbstractC3026C scheduler;
    private final WorkerStarter workerStarter;

    public PerseusSaveHitUseCase(PerseusHitsRepository perseusHitsRepository, PerseusHitsRequestProvider perseusHitsRequestProvider, PerseusConfigLocalDataStore configLocalDataStore, WorkerStarter workerStarter, PerseusLogger perseusLogger, AbstractC3026C scheduler) {
        Intrinsics.d(perseusHitsRepository, "perseusHitsRepository");
        Intrinsics.d(perseusHitsRequestProvider, "perseusHitsRequestProvider");
        Intrinsics.d(configLocalDataStore, "configLocalDataStore");
        Intrinsics.d(workerStarter, "workerStarter");
        Intrinsics.d(perseusLogger, "perseusLogger");
        Intrinsics.d(scheduler, "scheduler");
        this.perseusHitsRepository = perseusHitsRepository;
        this.perseusHitsRequestProvider = perseusHitsRequestProvider;
        this.configLocalDataStore = configLocalDataStore;
        this.workerStarter = workerStarter;
        this.perseusLogger = perseusLogger;
        this.scheduler = scheduler;
    }

    private final void appendHitMatchId(PerseusEvent event) {
        if (event.getParams().containsKey(HIT_MATCH_ID)) {
            return;
        }
        String str = event.getParams().get("perseusHitMatchId");
        if (str == null) {
            PerseusLogger.w$default(this.perseusLogger, "perseusHitMatchId is missing from perseusEventPayLoad", null, false, 6, null);
        } else {
            event.appending(HIT_MATCH_ID, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object run$default(PerseusSaveHitUseCase perseusSaveHitUseCase, Map map, List list, List list2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        return perseusSaveHitUseCase.run(map, list, list2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|8|(1:(1:(1:(8:13|14|15|16|(4:19|20|(2:22|23)(1:25)|17)|27|28|29)(2:33|34))(6:35|36|37|38|28|29))(2:48|49))(3:54|55|(2:57|23))|50|(4:52|38|28|29)|23))|60|6|7|8|(0)(0)|50|(0)|23|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x006f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0070, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0118 -> B:16:0x00f1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runWithBatchDispatch(java.util.List<com.deliveryhero.perseus.PerseusEvent> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase.runWithBatchDispatch(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|26|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        com.deliveryhero.perseus.logger.PerseusLogger.e$default(r6.perseusLogger, "Error happened while sending hit to remote from Worker! With the following params:" + r7.getParams(), r0, false, 4, null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runWithImmediateDispatch(com.deliveryhero.perseus.PerseusEvent r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$1 r0 = (com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$1 r0 = new com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.L$0
            com.deliveryhero.perseus.PerseusEvent r7 = (com.deliveryhero.perseus.PerseusEvent) r7
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L2d
            goto L69
        L2d:
            r0 = move-exception
            r8 = r0
            r2 = r8
            goto L4f
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.a(r8)
            dl.C r8 = r6.scheduler     // Catch: java.lang.Throwable -> L2d
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$2 r2 = new com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$2     // Catch: java.lang.Throwable -> L2d
            r4 = 0
            r2.<init>(r6, r7, r4)     // Catch: java.lang.Throwable -> L2d
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L2d
            r0.label = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r7 = dl.J.C(r8, r2, r0)     // Catch: java.lang.Throwable -> L2d
            if (r7 != r1) goto L69
            return r1
        L4f:
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r6.perseusLogger
            java.util.Map r7 = r7.getParams()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "Error happened while sending hit to remote from Worker! With the following params:"
            r8.<init>(r1)
            r8.append(r7)
            java.lang.String r1 = r8.toString()
            r4 = 4
            r5 = 0
            r3 = 0
            com.deliveryhero.perseus.logger.PerseusLogger.e$default(r0, r1, r2, r3, r4, r5)
        L69:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase.runWithImmediateDispatch(com.deliveryhero.perseus.PerseusEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object run(Map<String, String> map, List<EcommerceItem> list, List<EcommerceComponent> list2, Continuation<? super Unit> continuation) {
        String str = map.get("eventAction");
        if (str == null) {
            str = "";
        }
        Object runBatch = runBatch(o.h(new PerseusEvent(null, str, null, map, list, list2, 5, null)), continuation);
        return runBatch == h.getCOROUTINE_SUSPENDED() ? runBatch : Unit.INSTANCE;
    }

    public final Object runBatch(List<PerseusEvent> list, Continuation<? super Unit> continuation) {
        if (list.isEmpty()) {
            return Unit.INSTANCE;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            appendHitMatchId((PerseusEvent) it.next());
        }
        Object runWithBatchDispatch = runWithBatchDispatch(list, continuation);
        return runWithBatchDispatch == h.getCOROUTINE_SUSPENDED() ? runWithBatchDispatch : Unit.INSTANCE;
    }
}
