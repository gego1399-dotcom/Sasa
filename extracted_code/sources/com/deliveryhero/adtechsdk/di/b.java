package com.deliveryhero.adtechsdk.di;

import Aj.i;
import com.deliveryhero.adtechsdk.data.data_source.AppInfoDataSource;
import com.deliveryhero.adtechsdk.data.data_source.BaseUrlDataSource;
import com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource;
import com.deliveryhero.adtechsdk.data.data_source.DebuggerDataSource;
import com.deliveryhero.adtechsdk.data.data_source.OmSdkDataSource;
import com.deliveryhero.adtechsdk.data.data_source.TrackingRemoteDataSource;
import com.deliveryhero.adtechsdk.domain.repository.CreativesRepository;
import com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository;
import com.deliveryhero.adtechsdk.domain.repository.SettingsRepository;
import com.deliveryhero.adtechsdk.domain.repository.TrackingRepository;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusEvent;
import com.deliveryhero.perseus.Predicates;
import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl;
import com.deliveryhero.perseus.data.remote.api.model.HitDetails;
import com.deliveryhero.perseus.di.TelemetryModule;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dl.AbstractC3026C;
import io.sentry.Integration;
import io.sentry.flutter.SentryFlutterPlugin;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26650a;

    public /* synthetic */ b(int i10) {
        this.f26650a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppInfoDataSource registerServices$lambda$7;
        TrackingRemoteDataSource registerServices$lambda$12;
        BaseUrlDataSource registerServices$lambda$8;
        OmSdkDataSource registerServices$lambda$10;
        CreativesRemoteDataSource registerServices$lambda$13;
        DebuggerDataSource registerServices$lambda$14;
        CreativesRepository registerServices$lambda$16;
        FriendlyObstructionRepository registerServices$lambda$17;
        SettingsRepository registerServices$lambda$19;
        TrackingRepository registerServices$lambda$20;
        Unit eventBatcher_delegate$lambda$0$0;
        Unit init$lambda$0;
        boolean isGlobalHighPriorityEvent$lambda$0;
        boolean isNonGtmEvent$lambda$0;
        boolean isGtmEvent$lambda$0;
        Unit persistenceWorker$lambda$1;
        Unit persistenceWorker$lambda$12;
        Unit clientIdPersistenceWorker$lambda$1;
        Unit completionHandler$lambda$0;
        Unit runTelemetryUseCase_delegate$lambda$0$0;
        Unit runTelemetryUseCase_delegate$lambda$0$2;
        boolean z5;
        int sizeOfBacklog$lambda$0;
        List databaseEventInfoMetadata$lambda$0;
        long oldestEventTimestamp$lambda$0;
        switch (this.f26650a) {
            case 0:
                registerServices$lambda$7 = Services.registerServices$lambda$7((ServiceLocator) obj);
                return registerServices$lambda$7;
            case 1:
                registerServices$lambda$12 = Services.registerServices$lambda$12((ServiceLocator) obj);
                return registerServices$lambda$12;
            case 2:
                registerServices$lambda$8 = Services.registerServices$lambda$8((ServiceLocator) obj);
                return registerServices$lambda$8;
            case 3:
                registerServices$lambda$10 = Services.registerServices$lambda$10((ServiceLocator) obj);
                return registerServices$lambda$10;
            case 4:
                registerServices$lambda$13 = Services.registerServices$lambda$13((ServiceLocator) obj);
                return registerServices$lambda$13;
            case 5:
                registerServices$lambda$14 = Services.registerServices$lambda$14((ServiceLocator) obj);
                return registerServices$lambda$14;
            case 6:
                registerServices$lambda$16 = Services.registerServices$lambda$16((ServiceLocator) obj);
                return registerServices$lambda$16;
            case 7:
                registerServices$lambda$17 = Services.registerServices$lambda$17((ServiceLocator) obj);
                return registerServices$lambda$17;
            case 8:
                registerServices$lambda$19 = Services.registerServices$lambda$19((ServiceLocator) obj);
                return registerServices$lambda$19;
            case 9:
                registerServices$lambda$20 = Services.registerServices$lambda$20((ServiceLocator) obj);
                return registerServices$lambda$20;
            case 10:
                eventBatcher_delegate$lambda$0$0 = PerseusApp.eventBatcher_delegate$lambda$0$0((Throwable) obj);
                return eventBatcher_delegate$lambda$0$0;
            case 11:
                init$lambda$0 = PerseusApp.init$lambda$0((Throwable) obj);
                return init$lambda$0;
            case 12:
                isGlobalHighPriorityEvent$lambda$0 = Predicates.isGlobalHighPriorityEvent$lambda$0((PerseusEvent) obj);
                return Boolean.valueOf(isGlobalHighPriorityEvent$lambda$0);
            case 13:
                isNonGtmEvent$lambda$0 = Predicates.isNonGtmEvent$lambda$0((HitDetails) obj);
                return Boolean.valueOf(isNonGtmEvent$lambda$0);
            case 14:
                isGtmEvent$lambda$0 = Predicates.isGtmEvent$lambda$0((HitDetails) obj);
                return Boolean.valueOf(isGtmEvent$lambda$0);
            case 15:
                persistenceWorker$lambda$1 = DefaultPerseusConfigProvider.persistenceWorker$lambda$1((Throwable) obj);
                return persistenceWorker$lambda$1;
            case 16:
                persistenceWorker$lambda$12 = PerseusConfigLocalDataStoreImpl.persistenceWorker$lambda$1((Throwable) obj);
                return persistenceWorker$lambda$12;
            case 17:
                clientIdPersistenceWorker$lambda$1 = PerseusUserLocalDataStoreImpl.clientIdPersistenceWorker$lambda$1((Throwable) obj);
                return clientIdPersistenceWorker$lambda$1;
            case 18:
                completionHandler$lambda$0 = TelemetryModule.completionHandler$lambda$0((Throwable) obj);
                return completionHandler$lambda$0;
            case 19:
                runTelemetryUseCase_delegate$lambda$0$0 = TelemetryModule.runTelemetryUseCase_delegate$lambda$0$0((Integer) obj);
                return runTelemetryUseCase_delegate$lambda$0$0;
            case 20:
                runTelemetryUseCase_delegate$lambda$0$2 = TelemetryModule.runTelemetryUseCase_delegate$lambda$0$2((Throwable) obj);
                return runTelemetryUseCase_delegate$lambda$0$2;
            case 21:
                i iVar = (i) obj;
                if (iVar instanceof AbstractC3026C) {
                    return (AbstractC3026C) iVar;
                }
                return null;
            case 22:
                Function0 block = (Function0) obj;
                Intrinsics.d(block, "block");
                Thread thread = new Thread(new A2.a(14, block), "AnrExitInfoReader");
                thread.setDaemon(true);
                thread.start();
                return Unit.INSTANCE;
            case 23:
                return 400L;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                z5 = SentryFlutterPlugin.Companion.setupReplay$lambda$5((Integration) obj);
                return Boolean.valueOf(z5);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                sizeOfBacklog$lambda$0 = CachedHitEventsDao_Impl.sizeOfBacklog$lambda$0("SELECT COUNT(payloadTimeStamp) FROM tracking_perseus_events", (InterfaceC4643a) obj);
                return Integer.valueOf(sizeOfBacklog$lambda$0);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                databaseEventInfoMetadata$lambda$0 = CachedHitEventsDao_Impl.getDatabaseEventInfoMetadata$lambda$0("SELECT COUNT(1) as totalEventCount, priority, eventAction FROM tracking_perseus_events group by eventAction, priority", (InterfaceC4643a) obj);
                return databaseEventInfoMetadata$lambda$0;
            default:
                oldestEventTimestamp$lambda$0 = CachedHitEventsDao_Impl.oldestEventTimestamp$lambda$0("SELECT timestamp FROM tracking_perseus_events ORDER BY timestamp ASC LIMIT 1", (InterfaceC4643a) obj);
                return Long.valueOf(oldestEventTimestamp$lambda$0);
        }
    }
}
