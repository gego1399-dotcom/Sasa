package com.deliveryhero.perseus.di;

import Bj.h;
import android.content.Context;
import com.deliveryhero.perseus.core.session.AppSessionManager;
import com.deliveryhero.perseus.core.session.ClientIdProvider;
import com.deliveryhero.perseus.hits.usecase.DeleteStaleEventsUseCase;
import com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase;
import com.deliveryhero.perseus.logger.DatabaseInfoLogger;
import dl.J;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u0010!J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020)R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013¨\u0006*"}, d2 = {"Lcom/deliveryhero/perseus/di/PerseusAppComponent;", "", "<init>", "()V", "applicationContext", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "setApplicationContext", "(Landroid/content/Context;)V", "androidId", "", "getAndroidId", "()Ljava/lang/String;", "setAndroidId", "(Ljava/lang/String;)V", "initializationDone", "", "getInitializationDone", "()Z", "setInitializationDone", "(Z)V", "isInitialized", "isAndroidIdInitialized", "initializeComponent", "", "updateBatchDispatchHitsDelay", "batchDispatchHitsDelay", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBatchDispatchHitsDelaySync", "getPerseusSaveHitUseCase", "Lcom/deliveryhero/perseus/hits/usecase/PerseusSaveHitUseCase;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeleteStaleEventsUseCase", "Lcom/deliveryhero/perseus/hits/usecase/DeleteStaleEventsUseCase;", "getAppSessionProvider", "Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "getClientIdProvider", "Lcom/deliveryhero/perseus/core/session/ClientIdProvider;", "getDatabaseInfoLogger", "Lcom/deliveryhero/perseus/logger/DatabaseInfoLogger;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusAppComponent {
    public static final PerseusAppComponent INSTANCE = new PerseusAppComponent();
    public static String androidId;
    public static Context applicationContext;
    private static boolean initializationDone;

    private PerseusAppComponent() {
    }

    public final String getAndroidId() {
        String str = androidId;
        if (str != null) {
            return str;
        }
        Intrinsics.k("androidId");
        throw null;
    }

    public final AppSessionManager getAppSessionProvider() {
        return CoreModule.INSTANCE.getAppSessionManager();
    }

    public final Context getApplicationContext() {
        Context context = applicationContext;
        if (context != null) {
            return context;
        }
        Intrinsics.k("applicationContext");
        throw null;
    }

    public final ClientIdProvider getClientIdProvider() {
        return CoreModule.INSTANCE.getClientIdProvider();
    }

    public final DatabaseInfoLogger getDatabaseInfoLogger() {
        return LoggerModule.INSTANCE.getDatabaseInfoLogger();
    }

    public final DeleteStaleEventsUseCase getDeleteStaleEventsUseCase() {
        return HitsModule.INSTANCE.getDeleteStaleEventsUseCase();
    }

    public final boolean getInitializationDone() {
        return initializationDone;
    }

    public final Object getPerseusSaveHitUseCase(Continuation<? super PerseusSaveHitUseCase> continuation) {
        return HitsModule.INSTANCE.getPerseusSaveHitUseCase(continuation);
    }

    public final void initializeComponent(Context applicationContext2) {
        Intrinsics.d(applicationContext2, "applicationContext");
        setApplicationContext(applicationContext2);
        J.x(J.b(CoreModule.INSTANCE.getScheduler().plus(J.d())), null, null, new PerseusAppComponent$initializeComponent$1(applicationContext2, null), 3);
    }

    public final boolean isAndroidIdInitialized() {
        return androidId != null;
    }

    public final boolean isInitialized() {
        return applicationContext != null;
    }

    public final void setAndroidId(String str) {
        Intrinsics.d(str, "<set-?>");
        androidId = str;
    }

    public final void setApplicationContext(Context context) {
        Intrinsics.d(context, "<set-?>");
        applicationContext = context;
    }

    public final void setInitializationDone(boolean z5) {
        initializationDone = z5;
    }

    public final Object updateBatchDispatchHitsDelay(long j10, Continuation<? super Unit> continuation) {
        Object putBatchDispatchHitsDelay = DataModule.INSTANCE.getPerseusConfigLocalDataStore().putBatchDispatchHitsDelay(j10, continuation);
        return putBatchDispatchHitsDelay == h.getCOROUTINE_SUSPENDED() ? putBatchDispatchHitsDelay : Unit.INSTANCE;
    }

    public final void updateBatchDispatchHitsDelaySync(long batchDispatchHitsDelay) {
        DataModule.INSTANCE.getPerseusConfigLocalDataStore().putBatchDispatchHitsDelaySync(batchDispatchHitsDelay);
    }
}
