package com.deliveryhero.perseus.data.local;

import android.os.Trace;
import com.deliveryhero.perseus.data.local.db.TrackingDatabase;
import com.deliveryhero.perseus.data.local.db.entity.DatabaseEventInfo;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import com.deliveryhero.perseus.internal.DiskIoGuard;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0097@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0017J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0017J\b\u0010\u0013\u001a\u00020\u0014H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStoreImpl;", "Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;", "trackingDatabase", "Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase;", "<init>", "(Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase;)V", "getNextEvents", "", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHitEvents", "", "events", "deleteEventsOlderThan", "", "utcTimestamp", "", "insertHitEvents", "hitEvents", "databaseEventInfo", "Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfo;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusHitsLocalDataStoreImpl implements PerseusHitsLocalDataStore {
    private final TrackingDatabase trackingDatabase;

    public PerseusHitsLocalDataStoreImpl(TrackingDatabase trackingDatabase) {
        Intrinsics.d(trackingDatabase, "trackingDatabase");
        this.trackingDatabase = trackingDatabase;
    }

    @Override // com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore
    public DatabaseEventInfo databaseEventInfo() {
        DiskIoGuard.INSTANCE.assertNotMainThread("Perseus.hits.databaseEventInfo");
        Trace.beginSection("Perseus.hits.databaseEventInfo");
        try {
            return this.trackingDatabase.cachedHitEventsDao().loggingInformation();
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore
    public int deleteEventsOlderThan(long utcTimestamp) {
        DiskIoGuard.INSTANCE.assertNotMainThread("Perseus.hits.deleteEventsOlderThan");
        Trace.beginSection("Perseus.hits.deleteEventsOlderThan");
        try {
            return this.trackingDatabase.cachedHitEventsDao().deleteEventsOlderThan(utcTimestamp);
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore
    public void deleteHitEvents(List<HitEvent> events) {
        Intrinsics.d(events, "events");
        DiskIoGuard.INSTANCE.assertNotMainThread("Perseus.hits.deleteHitEvents");
        Trace.beginSection("Perseus.hits.deleteHitEvents");
        try {
            this.trackingDatabase.cachedHitEventsDao().deleteHitEvents(events);
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        if (r8 == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getNextEvents(kotlin.coroutines.Continuation<? super java.util.List<com.deliveryhero.perseus.data.local.db.entity.HitEvent>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl$getNextEvents$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl$getNextEvents$1 r0 = (com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl$getNextEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl$getNextEvents$1 r0 = new com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl$getNextEvents$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L51
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r0 = (com.deliveryhero.perseus.internal.DiskIoGuard) r0
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L36
            goto La6
        L36:
            r8 = move-exception
            goto Lac
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L41:
            int r2 = r0.I$1
            int r4 = r0.I$0
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r6 = (com.deliveryhero.perseus.internal.DiskIoGuard) r6
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L36
            goto L82
        L51:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.internal.DiskIoGuard r8 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r2 = "Perseus.hits.getNextEvents"
            r8.assertNotMainThread(r2)
            android.os.Trace.beginSection(r2)
            com.deliveryhero.perseus.di.CoreModule r8 = com.deliveryhero.perseus.di.CoreModule.INSTANCE     // Catch: java.lang.Throwable -> L36
            com.deliveryhero.perseus.core.config.PerseusConfigProvider r2 = r8.getPerseusConfigProvider()     // Catch: java.lang.Throwable -> L36
            boolean r2 = r2.isConfigurationInitialized()     // Catch: java.lang.Throwable -> L36
            r6 = 0
            if (r2 == 0) goto L8a
            com.deliveryhero.perseus.core.config.PerseusConfigProvider r8 = r8.getPerseusConfigProvider()     // Catch: java.lang.Throwable -> L36
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L36
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L36
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L36
            r0.I$1 = r6     // Catch: java.lang.Throwable -> L36
            r0.label = r4     // Catch: java.lang.Throwable -> L36
            java.lang.Object r8 = r8.getConfig(r0)     // Catch: java.lang.Throwable -> L36
            if (r8 != r1) goto L80
            goto La5
        L80:
            r2 = r6
            r4 = r2
        L82:
            com.deliveryhero.perseus.PerseusParamsConfig r8 = (com.deliveryhero.perseus.PerseusParamsConfig) r8     // Catch: java.lang.Throwable -> L36
            int r8 = r8.getBatchSize()     // Catch: java.lang.Throwable -> L36
            r6 = r4
            goto L8d
        L8a:
            r8 = 10
            r2 = r6
        L8d:
            com.deliveryhero.perseus.data.local.db.TrackingDatabase r4 = r7.trackingDatabase     // Catch: java.lang.Throwable -> L36
            com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao r4 = r4.cachedHitEventsDao()     // Catch: java.lang.Throwable -> L36
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L36
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L36
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L36
            r0.I$1 = r2     // Catch: java.lang.Throwable -> L36
            r0.I$2 = r8     // Catch: java.lang.Throwable -> L36
            r0.label = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r8 = r4.getHitEvents(r8, r0)     // Catch: java.lang.Throwable -> L36
            if (r8 != r1) goto La6
        La5:
            return r1
        La6:
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Throwable -> L36
            android.os.Trace.endSection()
            return r8
        Lac:
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl.getNextEvents(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore
    public List<Long> insertHitEvents(List<HitEvent> hitEvents) {
        Intrinsics.d(hitEvents, "hitEvents");
        DiskIoGuard.INSTANCE.assertNotMainThread("Perseus.hits.insertHitEvents");
        Trace.beginSection("Perseus.hits.insertHitEvents");
        try {
            return this.trackingDatabase.cachedHitEventsDao().insertEventTimestamps(hitEvents);
        } finally {
            Trace.endSection();
        }
    }
}
