package com.deliveryhero.perseus.hits;

import A.B;
import Em.r;
import O4.EnumC0646m;
import Rh.C;
import com.adjust.sdk.Constants;
import com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.perseus.repository.PerseusHitsRepository;
import com.deliveryhero.perseus.utils.BackoffTimer;
import io.sentry.SentryEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ,\u0010\"\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140 H\u0086@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/deliveryhero/perseus/hits/PerseusWorkFinishedCallback;", "", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "perseusHitsRepository", "Lcom/deliveryhero/perseus/hits/WorkerStarter;", "workerStarter", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "perseusLogger", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "configLocalDataStore", "<init>", "(Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;Lcom/deliveryhero/perseus/hits/WorkerStarter;Lcom/deliveryhero/perseus/logger/PerseusLogger;Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;)V", "", "code", "", "isBadRequest", "(I)Z", "", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "hitEvents", "", "onSuccess", "(Ljava/util/List;)V", "LEm/r;", SentryEvent.JsonKeys.EXCEPTION, "onBadRequestError", "(Ljava/util/List;LEm/r;)V", "", "onUnknownError", "(Ljava/lang/Throwable;)V", "enqueueWorker", "()V", "Lkotlin/Result;", "result", "onWorkFinished", "(Ljava/util/List;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "Lcom/deliveryhero/perseus/hits/WorkerStarter;", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "nonRetryHttpCodes", "Ljava/util/List;", "Lcom/deliveryhero/perseus/utils/BackoffTimer;", "timer", "Lcom/deliveryhero/perseus/utils/BackoffTimer;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusWorkFinishedCallback {
    private final PerseusConfigLocalDataStore configLocalDataStore;
    private final List<Integer> nonRetryHttpCodes;
    private final PerseusHitsRepository perseusHitsRepository;
    private final PerseusLogger perseusLogger;
    private BackoffTimer timer;
    private final WorkerStarter workerStarter;

    public PerseusWorkFinishedCallback(PerseusHitsRepository perseusHitsRepository, WorkerStarter workerStarter, PerseusLogger perseusLogger, PerseusConfigLocalDataStore configLocalDataStore) {
        Intrinsics.d(perseusHitsRepository, "perseusHitsRepository");
        Intrinsics.d(workerStarter, "workerStarter");
        Intrinsics.d(perseusLogger, "perseusLogger");
        Intrinsics.d(configLocalDataStore, "configLocalDataStore");
        this.perseusHitsRepository = perseusHitsRepository;
        this.workerStarter = workerStarter;
        this.perseusLogger = perseusLogger;
        this.configLocalDataStore = configLocalDataStore;
        this.nonRetryHttpCodes = o.h(Integer.valueOf(Constants.MINIMAL_ERROR_STATUS_CODE));
    }

    private final void enqueueWorker() {
        WorkerStarter workerStarter = this.workerStarter;
        BackoffTimer backoffTimer = this.timer;
        workerStarter.startWorker(backoffTimer != null ? backoffTimer.getCurrentDelay() : 10L, EnumC0646m.f11138d);
    }

    private final boolean isBadRequest(int code) {
        return this.nonRetryHttpCodes.contains(Integer.valueOf(code));
    }

    private final void onBadRequestError(List<HitEvent> hitEvents, r exception) {
        PerseusLogger.w$default(this.perseusLogger, B.B("Failed to send events to remote because: ", exception.f4457b, ". Will delete these events: ", CoreModule.INSTANCE.getGson().h(hitEvents)), exception, false, 4, null);
        this.perseusHitsRepository.deleteHits(hitEvents);
    }

    private final void onSuccess(List<HitEvent> hitEvents) {
        PerseusLogger.i$default(this.perseusLogger, C.j(hitEvents.size(), "Successfully sent ", " events"), null, false, 6, null);
        this.perseusHitsRepository.deleteHits(hitEvents);
        BackoffTimer backoffTimer = this.timer;
        if (backoffTimer != null) {
            backoffTimer.resetDelay$perseus_release();
        }
    }

    private final void onUnknownError(Throwable exception) {
        PerseusLogger.w$default(this.perseusLogger, B.m("Failed to send events to remote because: ", exception != null ? exception.getMessage() : null, ". Will retry later"), exception, false, 4, null);
        BackoffTimer backoffTimer = this.timer;
        if (backoffTimer != null) {
            backoffTimer.updateCurrentDelay$perseus_release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onWorkFinished(java.util.List<com.deliveryhero.perseus.data.local.db.entity.HitEvent> r14, java.lang.Object r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback.onWorkFinished(java.util.List, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
