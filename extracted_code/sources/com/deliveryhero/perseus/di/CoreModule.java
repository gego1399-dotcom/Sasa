package com.deliveryhero.perseus.di;

import androidx.appcompat.widget.C1243n0;
import c6.C1594g;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import com.deliveryhero.perseus.core.config.PerseusConfigProvider;
import com.deliveryhero.perseus.core.defaulteventvariable.DefaultEventVariablesProvider;
import com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider;
import com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProviderImpl;
import com.deliveryhero.perseus.core.session.AppSessionManager;
import com.deliveryhero.perseus.core.session.AppSessionManagerImpl;
import com.deliveryhero.perseus.core.session.ClientIdProvider;
import com.deliveryhero.perseus.core.session.ClientIdProviderImpl;
import com.google.gson.i;
import com.google.gson.j;
import dl.AbstractC3026C;
import dl.W;
import java.util.List;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/deliveryhero/perseus/di/CoreModule;", "", "<init>", "()V", "Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "appSessionManager$delegate", "Lkotlin/Lazy;", "getAppSessionManager", "()Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "appSessionManager", "Lcom/deliveryhero/perseus/core/session/ClientIdProvider;", "clientIdProvider$delegate", "getClientIdProvider", "()Lcom/deliveryhero/perseus/core/session/ClientIdProvider;", "clientIdProvider", "Lcom/deliveryhero/perseus/core/deviceinfo/DeviceInfoProvider;", "deviceInfoProvider$delegate", "getDeviceInfoProvider", "()Lcom/deliveryhero/perseus/core/deviceinfo/DeviceInfoProvider;", "deviceInfoProvider", "Lcom/deliveryhero/perseus/core/config/PerseusConfigProvider;", "perseusConfigProvider", "Lcom/deliveryhero/perseus/core/config/PerseusConfigProvider;", "getPerseusConfigProvider", "()Lcom/deliveryhero/perseus/core/config/PerseusConfigProvider;", "setPerseusConfigProvider", "(Lcom/deliveryhero/perseus/core/config/PerseusConfigProvider;)V", "Lcom/deliveryhero/perseus/core/defaulteventvariable/DefaultEventVariablesProvider;", "defaultEventVariablesProvider", "Lcom/deliveryhero/perseus/core/defaulteventvariable/DefaultEventVariablesProvider;", "getDefaultEventVariablesProvider", "()Lcom/deliveryhero/perseus/core/defaulteventvariable/DefaultEventVariablesProvider;", "Ldl/C;", "scheduler", "Ldl/C;", "getScheduler", "()Ldl/C;", "setScheduler", "(Ldl/C;)V", "Lcom/google/gson/i;", "gson$delegate", "getGson", "()Lcom/google/gson/i;", "gson", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CoreModule {

    /* renamed from: gson$delegate, reason: from kotlin metadata */
    private static final Lazy gson;
    private static AbstractC3026C scheduler;
    public static final CoreModule INSTANCE = new CoreModule();

    /* renamed from: appSessionManager$delegate, reason: from kotlin metadata */
    private static final Lazy appSessionManager = LazyKt.lazy(new C1594g(21));

    /* renamed from: clientIdProvider$delegate, reason: from kotlin metadata */
    private static final Lazy clientIdProvider = LazyKt.lazy(new C1594g(22));

    /* renamed from: deviceInfoProvider$delegate, reason: from kotlin metadata */
    private static final Lazy deviceInfoProvider = LazyKt.lazy(new C1594g(23));
    private static PerseusConfigProvider perseusConfigProvider = DefaultPerseusConfigProvider.INSTANCE;
    private static final DefaultEventVariablesProvider defaultEventVariablesProvider = DefaultEventVariablesProvider.INSTANCE;

    static {
        C4061e c4061e = W.f42970a;
        scheduler = ExecutorC4060d.f50774b;
        gson = LazyKt.lazy(new C1594g(24));
    }

    private CoreModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppSessionManagerImpl appSessionManager_delegate$lambda$0() {
        return new AppSessionManagerImpl(DataModule.INSTANCE.getPerseusUserLocalDataStore(), new C1243n0(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List appSessionManager_delegate$lambda$0$0() {
        return PerseusApp.INSTANCE.getSessionChangedListeners$perseus_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClientIdProviderImpl clientIdProvider_delegate$lambda$0() {
        return new ClientIdProviderImpl(DataModule.INSTANCE.getPerseusUserLocalDataStore());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeviceInfoProviderImpl deviceInfoProvider_delegate$lambda$0() {
        return new DeviceInfoProviderImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i gson_delegate$lambda$0() {
        return new j().a();
    }

    public final AppSessionManager getAppSessionManager() {
        return (AppSessionManager) appSessionManager.getValue();
    }

    public final ClientIdProvider getClientIdProvider() {
        return (ClientIdProvider) clientIdProvider.getValue();
    }

    public final DefaultEventVariablesProvider getDefaultEventVariablesProvider() {
        return defaultEventVariablesProvider;
    }

    public final DeviceInfoProvider getDeviceInfoProvider() {
        return (DeviceInfoProvider) deviceInfoProvider.getValue();
    }

    public final i getGson() {
        Object value = gson.getValue();
        Intrinsics.c(value, "getValue(...)");
        return (i) value;
    }

    public final PerseusConfigProvider getPerseusConfigProvider() {
        return perseusConfigProvider;
    }

    public final AbstractC3026C getScheduler() {
        return scheduler;
    }

    public final void setPerseusConfigProvider(PerseusConfigProvider perseusConfigProvider2) {
        Intrinsics.d(perseusConfigProvider2, "<set-?>");
        perseusConfigProvider = perseusConfigProvider2;
    }

    public final void setScheduler(AbstractC3026C abstractC3026C) {
        Intrinsics.d(abstractC3026C, "<set-?>");
        scheduler = abstractC3026C;
    }
}
