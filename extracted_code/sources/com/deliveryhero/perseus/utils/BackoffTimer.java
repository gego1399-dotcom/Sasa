package com.deliveryhero.perseus.utils;

import A.B;
import com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore;
import com.deliveryhero.perseus.logger.PerseusLogger;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0017J\r\u0010\u0018\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/deliveryhero/perseus/utils/BackoffTimer;", "", "perseusLogger", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "configLocalDataStore", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "<init>", "(Lcom/deliveryhero/perseus/logger/PerseusLogger;Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;)V", "currentDelay", "", "getCurrentDelay$perseus_release", "()J", "setCurrentDelay$perseus_release", "(J)V", "maxBackoffTime", "dispatchDelay", "delayExponent", "", "refreshConfig", "", "refreshConfig$perseus_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCurrentDelay", "updateCurrentDelay$perseus_release", "resetDelay", "resetDelay$perseus_release", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BackoffTimer {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PerseusConfigLocalDataStore configLocalDataStore;
    private long currentDelay;
    private int delayExponent;
    private long dispatchDelay;
    private long maxBackoffTime;
    private final PerseusLogger perseusLogger;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0080@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/perseus/utils/BackoffTimer$Companion;", "", "<init>", "()V", "getInstance", "Lcom/deliveryhero/perseus/utils/BackoffTimer;", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "configStore", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "getInstance$perseus_release", "(Lcom/deliveryhero/perseus/logger/PerseusLogger;Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object getInstance$perseus_release(com.deliveryhero.perseus.logger.PerseusLogger r9, com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore r10, kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.utils.BackoffTimer> r11) {
            /*
                r8 = this;
                boolean r0 = r11 instanceof com.deliveryhero.perseus.utils.BackoffTimer$Companion$getInstance$1
                if (r0 == 0) goto L13
                r0 = r11
                com.deliveryhero.perseus.utils.BackoffTimer$Companion$getInstance$1 r0 = (com.deliveryhero.perseus.utils.BackoffTimer$Companion$getInstance$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.deliveryhero.perseus.utils.BackoffTimer$Companion$getInstance$1 r0 = new com.deliveryhero.perseus.utils.BackoffTimer$Companion$getInstance$1
                r0.<init>(r8, r11)
            L18:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L59
                if (r2 == r4) goto L45
                if (r2 != r3) goto L3d
                java.lang.Object r9 = r0.L$3
                com.deliveryhero.perseus.utils.BackoffTimer r9 = (com.deliveryhero.perseus.utils.BackoffTimer) r9
                java.lang.Object r10 = r0.L$2
                com.deliveryhero.perseus.utils.BackoffTimer r10 = (com.deliveryhero.perseus.utils.BackoffTimer) r10
                java.lang.Object r1 = r0.L$1
                com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore r1 = (com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore) r1
                java.lang.Object r0 = r0.L$0
                com.deliveryhero.perseus.logger.PerseusLogger r0 = (com.deliveryhero.perseus.logger.PerseusLogger) r0
                kotlin.ResultKt.a(r11)
                goto L98
            L3d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L45:
                java.lang.Object r9 = r0.L$3
                com.deliveryhero.perseus.utils.BackoffTimer r9 = (com.deliveryhero.perseus.utils.BackoffTimer) r9
                java.lang.Object r10 = r0.L$2
                com.deliveryhero.perseus.utils.BackoffTimer r10 = (com.deliveryhero.perseus.utils.BackoffTimer) r10
                java.lang.Object r2 = r0.L$1
                com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore r2 = (com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore) r2
                java.lang.Object r4 = r0.L$0
                com.deliveryhero.perseus.logger.PerseusLogger r4 = (com.deliveryhero.perseus.logger.PerseusLogger) r4
                kotlin.ResultKt.a(r11)
                goto L76
            L59:
                kotlin.ResultKt.a(r11)
                com.deliveryhero.perseus.utils.BackoffTimer r11 = new com.deliveryhero.perseus.utils.BackoffTimer
                r11.<init>(r9, r10)
                r0.L$0 = r5
                r0.L$1 = r10
                r0.L$2 = r11
                r0.L$3 = r11
                r0.label = r4
                java.lang.Object r9 = r10.getBatchDispatchHitsDelay(r0)
                if (r9 != r1) goto L72
                goto L96
            L72:
                r2 = r10
                r10 = r11
                r11 = r9
                r9 = r10
            L76:
                java.lang.Number r11 = (java.lang.Number) r11
                long r6 = r11.longValue()
                r9.setCurrentDelay$perseus_release(r6)
                long r6 = r10.getCurrentDelay()
                com.deliveryhero.perseus.utils.BackoffTimer.access$setDispatchDelay$p(r10, r6)
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r10
                r0.L$3 = r10
                r0.label = r3
                java.lang.Object r11 = r2.getMaxBackoffTime(r0)
                if (r11 != r1) goto L97
            L96:
                return r1
            L97:
                r9 = r10
            L98:
                java.lang.Number r11 = (java.lang.Number) r11
                long r0 = r11.longValue()
                com.deliveryhero.perseus.utils.BackoffTimer.access$setMaxBackoffTime$p(r9, r0)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.utils.BackoffTimer.Companion.getInstance$perseus_release(com.deliveryhero.perseus.logger.PerseusLogger, com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore, kotlin.coroutines.Continuation):java.lang.Object");
        }

        private Companion() {
        }
    }

    public BackoffTimer(PerseusLogger perseusLogger, PerseusConfigLocalDataStore configLocalDataStore) {
        Intrinsics.d(perseusLogger, "perseusLogger");
        Intrinsics.d(configLocalDataStore, "configLocalDataStore");
        this.perseusLogger = perseusLogger;
        this.configLocalDataStore = configLocalDataStore;
        this.currentDelay = -1L;
        this.maxBackoffTime = 60L;
        this.delayExponent = -1;
    }

    /* renamed from: getCurrentDelay$perseus_release, reason: from getter */
    public final long getCurrentDelay() {
        return this.currentDelay;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshConfig$perseus_release(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.utils.BackoffTimer$refreshConfig$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.utils.BackoffTimer$refreshConfig$1 r0 = (com.deliveryhero.perseus.utils.BackoffTimer$refreshConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.utils.BackoffTimer$refreshConfig$1 r0 = new com.deliveryhero.perseus.utils.BackoffTimer$refreshConfig$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.utils.BackoffTimer r0 = (com.deliveryhero.perseus.utils.BackoffTimer) r0
            kotlin.ResultKt.a(r7)
            goto L67
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            java.lang.Object r2 = r0.L$0
            com.deliveryhero.perseus.utils.BackoffTimer r2 = (com.deliveryhero.perseus.utils.BackoffTimer) r2
            kotlin.ResultKt.a(r7)
            goto L51
        L40:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore r7 = r6.configLocalDataStore
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.getBatchDispatchHitsDelay(r0)
            if (r7 != r1) goto L50
            goto L65
        L50:
            r2 = r6
        L51:
            java.lang.Number r7 = (java.lang.Number) r7
            long r4 = r7.longValue()
            r2.dispatchDelay = r4
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore r7 = r6.configLocalDataStore
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.getMaxBackoffTime(r0)
            if (r7 != r1) goto L66
        L65:
            return r1
        L66:
            r0 = r6
        L67:
            java.lang.Number r7 = (java.lang.Number) r7
            long r1 = r7.longValue()
            r0.maxBackoffTime = r1
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.utils.BackoffTimer.refreshConfig$perseus_release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void resetDelay$perseus_release() {
        this.currentDelay = this.dispatchDelay;
        this.delayExponent = -1;
    }

    public final void setCurrentDelay$perseus_release(long j10) {
        this.currentDelay = j10;
    }

    public final void updateCurrentDelay$perseus_release() {
        long min = Math.min(this.dispatchDelay + (2 << this.delayExponent), this.maxBackoffTime);
        this.currentDelay = min;
        if (min < this.maxBackoffTime) {
            this.delayExponent++;
        }
        PerseusLogger.i$default(this.perseusLogger, B.k(min, "Increasing delay to next request to "), null, false, 6, null);
    }
}
