package com.deliveryhero.perseus.di;

import com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl;
import com.deliveryhero.perseus.logger.DatabaseInfoLogger;
import com.deliveryhero.perseus.logger.PerseusLogger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/deliveryhero/perseus/di/LoggerModule;", "", "<init>", "()V", "perseusLogger", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "getPerseusLogger", "()Lcom/deliveryhero/perseus/logger/PerseusLogger;", "perseusLogger$delegate", "Lkotlin/Lazy;", "databaseInfoLogger", "Lcom/deliveryhero/perseus/logger/DatabaseInfoLogger;", "getDatabaseInfoLogger", "()Lcom/deliveryhero/perseus/logger/DatabaseInfoLogger;", "databaseInfoLogger$delegate", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LoggerModule {
    public static final LoggerModule INSTANCE = new LoggerModule();

    /* renamed from: perseusLogger$delegate, reason: from kotlin metadata */
    private static final Lazy perseusLogger = LazyKt.lazy(new a(0));

    /* renamed from: databaseInfoLogger$delegate, reason: from kotlin metadata */
    private static final Lazy databaseInfoLogger = LazyKt.lazy(new a(1));

    private LoggerModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatabaseInfoLogger databaseInfoLogger_delegate$lambda$0() {
        DataModule dataModule = DataModule.INSTANCE;
        PerseusHitsLocalDataStoreImpl perseusHitsLocalDataStore = dataModule.getPerseusHitsLocalDataStore();
        return new DatabaseInfoLogger(CoreModule.INSTANCE.getAppSessionManager(), dataModule.getPerseusUserLocalDataStore(), dataModule.getPerseusConfigLocalDataStore(), perseusHitsLocalDataStore, INSTANCE.getPerseusLogger());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PerseusLogger perseusLogger_delegate$lambda$0() {
        return new PerseusLogger();
    }

    public final DatabaseInfoLogger getDatabaseInfoLogger() {
        return (DatabaseInfoLogger) databaseInfoLogger.getValue();
    }

    public final PerseusLogger getPerseusLogger() {
        return (PerseusLogger) perseusLogger.getValue();
    }
}
