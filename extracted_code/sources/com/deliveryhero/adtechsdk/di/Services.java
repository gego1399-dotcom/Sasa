package com.deliveryhero.adtechsdk.di;

import C5.i;
import He.C0436q;
import Rh.C;
import android.content.Context;
import com.deliveryhero.adtechsdk.DisplayAdFactory;
import com.deliveryhero.adtechsdk.JsSandboxProvider;
import com.deliveryhero.adtechsdk.data.data_source.AppInfoDataSource;
import com.deliveryhero.adtechsdk.data.data_source.BaseUrlDataSource;
import com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource;
import com.deliveryhero.adtechsdk.data.data_source.DebuggerDataSource;
import com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource;
import com.deliveryhero.adtechsdk.data.data_source.OmSdkDataSource;
import com.deliveryhero.adtechsdk.data.data_source.SettingsDataSource;
import com.deliveryhero.adtechsdk.data.data_source.TrackingRemoteDataSource;
import com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl;
import com.deliveryhero.adtechsdk.data.repository.DebuggerRepositoryImpl;
import com.deliveryhero.adtechsdk.data.repository.FriendlyObstructionRepositoryImpl;
import com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter;
import com.deliveryhero.adtechsdk.data.repository.LoggingRepositoryImpl;
import com.deliveryhero.adtechsdk.data.repository.OpenMeasurementRepositoryImpl;
import com.deliveryhero.adtechsdk.data.repository.SettingsRepositoryImpl;
import com.deliveryhero.adtechsdk.data.repository.TrackingRepositoryImpl;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory;
import com.deliveryhero.adtechsdk.domain.repository.CreativesRepository;
import com.deliveryhero.adtechsdk.domain.repository.DebuggerRepository;
import com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository;
import com.deliveryhero.adtechsdk.domain.repository.LoggingRepository;
import com.deliveryhero.adtechsdk.domain.repository.OpenMeasurementRepository;
import com.deliveryhero.adtechsdk.domain.repository.SettingsRepository;
import com.deliveryhero.adtechsdk.domain.repository.TrackingRepository;
import com.deliveryhero.adtechsdk.domain.usecase.AddFriendlyObstructionUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetCreativesUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetFriendlyObstructionsUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.RemoveAllGlobalFriendlyObstructionsUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.RemoveFriendlyObstructionUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.UpdateSettingsUseCase;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import com.deliveryhero.adtechsdk.infrastructure.logging.OmidLoggerAdapter;
import com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient;
import com.deliveryhero.adtechsdk.infrastructure.networking.HttpUrlFactory;
import com.deliveryhero.adtechsdk.infrastructure.util.ExcludeFromCoverage;
import com.deliveryhero.adtechsdk.infrastructure.util.MainLooperTaskRunner;
import dl.AbstractC3026C;
import dl.C3027D;
import dl.G;
import dl.InterfaceC3028E;
import dl.J;
import dl.W;
import il.d;
import il.o;
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ExcludeFromCoverage
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/deliveryhero/adtechsdk/di/Services;", "", "Landroid/content/Context;", "applicationContext", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "settings", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/adtechsdk/JsSandboxProvider;", "jsSandboxProvider", "<init>", "(Landroid/content/Context;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;Lcom/deliveryhero/adtechsdk/JsSandboxProvider;)V", "sandboxProvider", "", "registerServices", "Lcom/deliveryhero/adtechsdk/di/ServiceLocator;", "serviceLocator", "Lcom/deliveryhero/adtechsdk/di/ServiceLocator;", "Ldl/G;", "getSdkScope$adtechsdk_core_release", "()Ldl/G;", "sdkScope", "Lcom/deliveryhero/adtechsdk/domain/usecase/GetSettingsUseCase;", "getGetSettingsUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/GetSettingsUseCase;", "getSettingsUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/UpdateSettingsUseCase;", "getUpdateSettingsUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/UpdateSettingsUseCase;", "updateSettingsUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/GetCreativesUseCase;", "getGetCreativesUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/GetCreativesUseCase;", "getCreativesUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/GetCreativesFromJsonUseCase;", "getGetCreativesFromJsonUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/GetCreativesFromJsonUseCase;", "getCreativesFromJsonUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/GetFriendlyObstructionsUseCase;", "getGetFriendlyObstructionsUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/GetFriendlyObstructionsUseCase;", "getFriendlyObstructionsUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/AddFriendlyObstructionUseCase;", "getAddFriendlyObstructionUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/AddFriendlyObstructionUseCase;", "addFriendlyObstructionUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/RemoveFriendlyObstructionUseCase;", "getRemoveFriendlyObstructionUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/RemoveFriendlyObstructionUseCase;", "removeFriendlyObstructionUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/RemoveAllGlobalFriendlyObstructionsUseCase;", "getRemoveAllGlobalFriendlyObstructionsUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/RemoveAllGlobalFriendlyObstructionsUseCase;", "removeAllGlobalFriendlyObstructionsUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/CreateOpenMeasurementSessionUseCase;", "getCreateOpenMeasurementSessionUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/CreateOpenMeasurementSessionUseCase;", "createOpenMeasurementSessionUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/SendDebuggerMessageUseCase;", "getSendDebuggerMessageUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/SendDebuggerMessageUseCase;", "sendDebuggerMessageUseCase", "Lcom/deliveryhero/adtechsdk/DisplayAdFactory;", "getDisplayAdFactory$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/DisplayAdFactory;", "displayAdFactory", "Lcom/deliveryhero/adtechsdk/domain/usecase/FireTrackingUseCase;", "getFireTrackingUseCase$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/usecase/FireTrackingUseCase;", "fireTrackingUseCase", "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "getLoggingRepository$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "loggingRepository", "Ldl/C;", "getMainDispatcher$adtechsdk_core_release", "()Ldl/C;", "mainDispatcher", "Lcom/deliveryhero/adtechsdk/di/CoreDependencies;", "getCoreDependencies$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/di/CoreDependencies;", "coreDependencies", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Services {
    private final ServiceLocator serviceLocator;

    public Services(Context applicationContext, AdtechSDKSettings settings, AdtechSDKLogger logger, JsSandboxProvider jsSandboxProvider) {
        OmJsSdkDataSource omJsSdkDataSource;
        Intrinsics.d(applicationContext, "applicationContext");
        Intrinsics.d(settings, "settings");
        Intrinsics.d(logger, "logger");
        ServiceLocator serviceLocator = new ServiceLocator();
        this.serviceLocator = serviceLocator;
        registerServices(applicationContext, settings, logger, jsSandboxProvider);
        String name = OmJsSdkDataSource.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource");
            }
            omJsSdkDataSource = (OmJsSdkDataSource) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
            try {
                Object o3 = y.o(name, serviceLocator.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource");
                }
                omJsSdkDataSource = (OmJsSdkDataSource) o3;
            } finally {
                w6.unlock();
            }
        }
        omJsSdkDataSource.init();
    }

    private final void registerServices(Context applicationContext, AdtechSDKSettings settings, final AdtechSDKLogger logger, JsSandboxProvider sandboxProvider) {
        ServiceLocator serviceLocator = this.serviceLocator;
        serviceLocator.singletonInstances.put(Context.class.getName(), applicationContext);
        ServiceLocator serviceLocator2 = this.serviceLocator;
        serviceLocator2.singletonInstances.put(AdtechSDKLogger.class.getName(), logger);
        ServiceLocator serviceLocator3 = this.serviceLocator;
        d b7 = J.b(J.d());
        serviceLocator3.singletonInstances.put(G.class.getName(), b7);
        ServiceLocator serviceLocator4 = this.serviceLocator;
        C4061e c4061e = W.f42970a;
        serviceLocator4.singletonInstances.put("IODispatcher", ExecutorC4060d.f50774b);
        if (sandboxProvider != null) {
            ServiceLocator serviceLocator5 = this.serviceLocator;
            serviceLocator5.singletonInstances.put(JsSandboxProvider.class.getName(), sandboxProvider);
        }
        ServiceLocator serviceLocator6 = this.serviceLocator;
        serviceLocator6.singletonInstances.put("MainDispatcher", o.f47249a);
        ServiceLocator serviceLocator7 = this.serviceLocator;
        Services$registerServices$$inlined$CoroutineExceptionHandler$1 services$registerServices$$inlined$CoroutineExceptionHandler$1 = new Services$registerServices$$inlined$CoroutineExceptionHandler$1(C3027D.f42929a, logger);
        serviceLocator7.singletonInstances.put(InterfaceC3028E.class.getName(), services$registerServices$$inlined$CoroutineExceptionHandler$1);
        ServiceLocator serviceLocator8 = this.serviceLocator;
        C0436q c0436q = new C0436q(11);
        serviceLocator8.singletonFactories.put(MainLooperTaskRunner.class.getName(), c0436q);
        ServiceLocator serviceLocator9 = this.serviceLocator;
        C0436q c0436q2 = new C0436q(13);
        serviceLocator9.singletonFactories.put(HttpUrlFactory.class.getName(), c0436q2);
        ServiceLocator serviceLocator10 = this.serviceLocator;
        C0436q c0436q3 = new C0436q(25);
        serviceLocator10.singletonFactories.put(HttpClient.class.getName(), c0436q3);
        ServiceLocator serviceLocator11 = this.serviceLocator;
        C0436q c0436q4 = new C0436q(29);
        serviceLocator11.singletonFactories.put(ProcessorFactory.class.getName(), c0436q4);
        ServiceLocator serviceLocator12 = this.serviceLocator;
        int i10 = 7;
        i iVar = new i(i10, this);
        serviceLocator12.singletonFactories.put(DisplayAdFactory.class.getName(), iVar);
        ServiceLocator serviceLocator13 = this.serviceLocator;
        int i11 = 8;
        i iVar2 = new i(i11, settings);
        serviceLocator13.singletonFactories.put(SettingsDataSource.class.getName(), iVar2);
        ServiceLocator serviceLocator14 = this.serviceLocator;
        final int i12 = 0;
        b bVar = new b(i12);
        serviceLocator14.singletonFactories.put(AppInfoDataSource.class.getName(), bVar);
        ServiceLocator serviceLocator15 = this.serviceLocator;
        b bVar2 = new b(2);
        serviceLocator15.singletonFactories.put(BaseUrlDataSource.class.getName(), bVar2);
        ServiceLocator serviceLocator16 = this.serviceLocator;
        Function1 function1 = new Function1() { // from class: com.deliveryhero.adtechsdk.di.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Wf.a registerServices$lambda$9;
                LoggingRepository registerServices$lambda$18;
                switch (i12) {
                    case 0:
                        registerServices$lambda$9 = Services.registerServices$lambda$9(logger, (ServiceLocator) obj);
                        return registerServices$lambda$9;
                    default:
                        registerServices$lambda$18 = Services.registerServices$lambda$18(logger, (ServiceLocator) obj);
                        return registerServices$lambda$18;
                }
            }
        };
        serviceLocator16.singletonFactories.put(Wf.a.class.getName(), function1);
        ServiceLocator serviceLocator17 = this.serviceLocator;
        b bVar3 = new b(3);
        serviceLocator17.singletonFactories.put(OmSdkDataSource.class.getName(), bVar3);
        ServiceLocator serviceLocator18 = this.serviceLocator;
        C0436q c0436q5 = new C0436q(22);
        serviceLocator18.singletonFactories.put(OmJsSdkDataSource.class.getName(), c0436q5);
        ServiceLocator serviceLocator19 = this.serviceLocator;
        final int i13 = 1;
        b bVar4 = new b(i13);
        serviceLocator19.singletonFactories.put(TrackingRemoteDataSource.class.getName(), bVar4);
        ServiceLocator serviceLocator20 = this.serviceLocator;
        b bVar5 = new b(4);
        serviceLocator20.singletonFactories.put(CreativesRemoteDataSource.class.getName(), bVar5);
        ServiceLocator serviceLocator21 = this.serviceLocator;
        b bVar6 = new b(5);
        serviceLocator21.singletonFactories.put(DebuggerDataSource.class.getName(), bVar6);
        ServiceLocator serviceLocator22 = this.serviceLocator;
        b bVar7 = new b(6);
        serviceLocator22.singletonFactories.put(CreativesRepository.class.getName(), bVar7);
        ServiceLocator serviceLocator23 = this.serviceLocator;
        b bVar8 = new b(i10);
        serviceLocator23.singletonFactories.put(FriendlyObstructionRepository.class.getName(), bVar8);
        ServiceLocator serviceLocator24 = this.serviceLocator;
        Function1 function12 = new Function1() { // from class: com.deliveryhero.adtechsdk.di.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Wf.a registerServices$lambda$9;
                LoggingRepository registerServices$lambda$18;
                switch (i13) {
                    case 0:
                        registerServices$lambda$9 = Services.registerServices$lambda$9(logger, (ServiceLocator) obj);
                        return registerServices$lambda$9;
                    default:
                        registerServices$lambda$18 = Services.registerServices$lambda$18(logger, (ServiceLocator) obj);
                        return registerServices$lambda$18;
                }
            }
        };
        serviceLocator24.singletonFactories.put(LoggingRepository.class.getName(), function12);
        ServiceLocator serviceLocator25 = this.serviceLocator;
        b bVar9 = new b(i11);
        serviceLocator25.singletonFactories.put(SettingsRepository.class.getName(), bVar9);
        ServiceLocator serviceLocator26 = this.serviceLocator;
        b bVar10 = new b(9);
        serviceLocator26.singletonFactories.put(TrackingRepository.class.getName(), bVar10);
        ServiceLocator serviceLocator27 = this.serviceLocator;
        C0436q c0436q6 = new C0436q(12);
        serviceLocator27.singletonFactories.put(JavaScriptSandboxProviderAdapter.class.getName(), c0436q6);
        ServiceLocator serviceLocator28 = this.serviceLocator;
        C0436q c0436q7 = new C0436q(14);
        serviceLocator28.singletonFactories.put(OpenMeasurementRepository.class.getName(), c0436q7);
        ServiceLocator serviceLocator29 = this.serviceLocator;
        C0436q c0436q8 = new C0436q(15);
        serviceLocator29.singletonFactories.put(DebuggerRepository.class.getName(), c0436q8);
        ServiceLocator serviceLocator30 = this.serviceLocator;
        C0436q c0436q9 = new C0436q(16);
        serviceLocator30.transientFactories.put(AddFriendlyObstructionUseCase.class.getName(), c0436q9);
        ServiceLocator serviceLocator31 = this.serviceLocator;
        C0436q c0436q10 = new C0436q(17);
        serviceLocator31.transientFactories.put(CreateOpenMeasurementSessionUseCase.class.getName(), c0436q10);
        ServiceLocator serviceLocator32 = this.serviceLocator;
        C0436q c0436q11 = new C0436q(18);
        serviceLocator32.transientFactories.put(FireTrackingUseCase.class.getName(), c0436q11);
        ServiceLocator serviceLocator33 = this.serviceLocator;
        C0436q c0436q12 = new C0436q(19);
        serviceLocator33.transientFactories.put(GetCreativesUseCase.class.getName(), c0436q12);
        ServiceLocator serviceLocator34 = this.serviceLocator;
        C0436q c0436q13 = new C0436q(20);
        serviceLocator34.transientFactories.put(GetCreativesFromJsonUseCase.class.getName(), c0436q13);
        ServiceLocator serviceLocator35 = this.serviceLocator;
        C0436q c0436q14 = new C0436q(21);
        serviceLocator35.transientFactories.put(GetFriendlyObstructionsUseCase.class.getName(), c0436q14);
        ServiceLocator serviceLocator36 = this.serviceLocator;
        C0436q c0436q15 = new C0436q(23);
        serviceLocator36.transientFactories.put(GetSettingsUseCase.class.getName(), c0436q15);
        ServiceLocator serviceLocator37 = this.serviceLocator;
        C0436q c0436q16 = new C0436q(24);
        serviceLocator37.transientFactories.put(RemoveFriendlyObstructionUseCase.class.getName(), c0436q16);
        ServiceLocator serviceLocator38 = this.serviceLocator;
        C0436q c0436q17 = new C0436q(26);
        serviceLocator38.transientFactories.put(RemoveAllGlobalFriendlyObstructionsUseCase.class.getName(), c0436q17);
        ServiceLocator serviceLocator39 = this.serviceLocator;
        C0436q c0436q18 = new C0436q(27);
        serviceLocator39.transientFactories.put(UpdateSettingsUseCase.class.getName(), c0436q18);
        ServiceLocator serviceLocator40 = this.serviceLocator;
        C0436q c0436q19 = new C0436q(28);
        serviceLocator40.transientFactories.put(SendDebuggerMessageUseCase.class.getName(), c0436q19);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MainLooperTaskRunner registerServices$lambda$1(ServiceLocator it) {
        AbstractC3026C abstractC3026C;
        Intrinsics.d(it, "it");
        Function1 function1 = (Function1) it.transientFactories.get("MainDispatcher");
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            }
            abstractC3026C = (AbstractC3026C) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o("MainDispatcher", it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                }
                abstractC3026C = (AbstractC3026C) o3;
            } finally {
                w6.unlock();
            }
        }
        return new MainLooperTaskRunner(abstractC3026C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmSdkDataSource registerServices$lambda$10(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        Context context;
        Wf.a aVar;
        Intrinsics.d(it, "it");
        String name = Context.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
            }
            context = (Context) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
                }
                context = (Context) o3;
            } finally {
            }
        }
        String name2 = Wf.a.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.iab.omid.library.deliveryhero3.utils.OmidLogger");
            }
            aVar = (Wf.a) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.iab.omid.library.deliveryhero3.utils.OmidLogger");
                }
                aVar = (Wf.a) o10;
            } finally {
            }
        }
        return new OmSdkDataSource(context, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmJsSdkDataSource registerServices$lambda$11(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        Context context;
        G g8;
        AbstractC3026C abstractC3026C;
        Intrinsics.d(it, "it");
        String name = Context.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
            }
            context = (Context) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
                }
                context = (Context) o3;
            } finally {
            }
        }
        String name2 = G.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
            }
            g8 = (G) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
                }
                g8 = (G) o10;
            } finally {
            }
        }
        Function1 function13 = (Function1) it.transientFactories.get("IODispatcher");
        if (function13 != null) {
            Object invoke3 = function13.invoke(it);
            if (invoke3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            }
            abstractC3026C = (AbstractC3026C) invoke3;
        } else {
            w6 = C.w(it);
            try {
                Object o11 = y.o("IODispatcher", it.singletonInstances);
                if (o11 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                }
                abstractC3026C = (AbstractC3026C) o11;
            } finally {
            }
        }
        return new OmJsSdkDataSource(context, g8, abstractC3026C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TrackingRemoteDataSource registerServices$lambda$12(ServiceLocator it) {
        HttpClient httpClient;
        Intrinsics.d(it, "it");
        String name = HttpClient.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient");
            }
            httpClient = (HttpClient) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient");
                }
                httpClient = (HttpClient) o3;
            } finally {
                w6.unlock();
            }
        }
        return new TrackingRemoteDataSource(httpClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreativesRemoteDataSource registerServices$lambda$13(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        HttpClient httpClient;
        AbstractC3026C abstractC3026C;
        Intrinsics.d(it, "it");
        String name = HttpClient.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient");
            }
            httpClient = (HttpClient) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient");
                }
                httpClient = (HttpClient) o3;
            } finally {
            }
        }
        Function1 function12 = (Function1) it.transientFactories.get("IODispatcher");
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            }
            abstractC3026C = (AbstractC3026C) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o("IODispatcher", it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                }
                abstractC3026C = (AbstractC3026C) o10;
            } finally {
            }
        }
        return new CreativesRemoteDataSource(httpClient, abstractC3026C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DebuggerDataSource registerServices$lambda$14(ServiceLocator it) {
        HttpClient httpClient;
        Intrinsics.d(it, "it");
        String name = HttpClient.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient");
            }
            httpClient = (HttpClient) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient");
                }
                httpClient = (HttpClient) o3;
            } finally {
                w6.unlock();
            }
        }
        return new DebuggerDataSource(httpClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreativesRepository registerServices$lambda$16(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        CreativesRemoteDataSource creativesRemoteDataSource;
        BaseUrlDataSource baseUrlDataSource;
        AppInfoDataSource appInfoDataSource;
        Intrinsics.d(it, "it");
        String name = CreativesRemoteDataSource.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource");
            }
            creativesRemoteDataSource = (CreativesRemoteDataSource) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource");
                }
                creativesRemoteDataSource = (CreativesRemoteDataSource) o3;
            } finally {
            }
        }
        String name2 = BaseUrlDataSource.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.BaseUrlDataSource");
            }
            baseUrlDataSource = (BaseUrlDataSource) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.BaseUrlDataSource");
                }
                baseUrlDataSource = (BaseUrlDataSource) o10;
            } finally {
            }
        }
        String name3 = AppInfoDataSource.class.getName();
        Function1 function13 = (Function1) it.transientFactories.get(name3);
        if (function13 != null) {
            Object invoke3 = function13.invoke(it);
            if (invoke3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.AppInfoDataSource");
            }
            appInfoDataSource = (AppInfoDataSource) invoke3;
        } else {
            w6 = C.w(it);
            try {
                Object o11 = y.o(name3, it.singletonInstances);
                if (o11 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.AppInfoDataSource");
                }
                appInfoDataSource = (AppInfoDataSource) o11;
            } finally {
            }
        }
        List<MediaModule> all = AdtechMediaModules.INSTANCE.all();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = all.iterator();
        while (it2.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((MediaModule) it2.next()).getMappers());
        }
        return new CreativesRepositoryImpl(creativesRemoteDataSource, baseUrlDataSource, appInfoDataSource, CollectionsKt.K0(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FriendlyObstructionRepository registerServices$lambda$17(ServiceLocator it) {
        Intrinsics.d(it, "it");
        return new FriendlyObstructionRepositoryImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoggingRepository registerServices$lambda$18(AdtechSDKLogger adtechSDKLogger, ServiceLocator it) {
        Intrinsics.d(it, "it");
        return new LoggingRepositoryImpl(adtechSDKLogger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SettingsRepository registerServices$lambda$19(ServiceLocator it) {
        SettingsDataSource settingsDataSource;
        Intrinsics.d(it, "it");
        String name = SettingsDataSource.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.SettingsDataSource");
            }
            settingsDataSource = (SettingsDataSource) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.SettingsDataSource");
                }
                settingsDataSource = (SettingsDataSource) o3;
            } finally {
                w6.unlock();
            }
        }
        return new SettingsRepositoryImpl(settingsDataSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpUrlFactory registerServices$lambda$2(ServiceLocator it) {
        Intrinsics.d(it, "it");
        return new HttpUrlFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TrackingRepository registerServices$lambda$20(ServiceLocator it) {
        TrackingRemoteDataSource trackingRemoteDataSource;
        Intrinsics.d(it, "it");
        String name = TrackingRemoteDataSource.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.TrackingRemoteDataSource");
            }
            trackingRemoteDataSource = (TrackingRemoteDataSource) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.TrackingRemoteDataSource");
                }
                trackingRemoteDataSource = (TrackingRemoteDataSource) o3;
            } finally {
                w6.unlock();
            }
        }
        return new TrackingRepositoryImpl(trackingRemoteDataSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter registerServices$lambda$21(com.deliveryhero.adtechsdk.di.ServiceLocator r4) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            java.lang.Class<com.deliveryhero.adtechsdk.JsSandboxProvider> r0 = com.deliveryhero.adtechsdk.JsSandboxProvider.class
            java.lang.String r1 = r0.getName()
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = Rh.C.w(r4)
            java.util.Map r3 = com.deliveryhero.adtechsdk.di.ServiceLocator.access$getTransientFactories$p(r4)     // Catch: java.lang.Throwable -> L30
            boolean r3 = r3.containsKey(r1)     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L32
            java.util.Map r3 = com.deliveryhero.adtechsdk.di.ServiceLocator.access$getSingletonFactories$p(r4)     // Catch: java.lang.Throwable -> L30
            boolean r3 = r3.containsKey(r1)     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L32
            java.util.Map r3 = com.deliveryhero.adtechsdk.di.ServiceLocator.access$getSingletonInstances$p(r4)     // Catch: java.lang.Throwable -> L30
            boolean r1 = r3.containsKey(r1)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L2e
            goto L32
        L2e:
            r1 = 0
            goto L33
        L30:
            r4 = move-exception
            goto L80
        L32:
            r1 = 1
        L33:
            r2.unlock()
            if (r1 == 0) goto L79
            java.lang.String r0 = r0.getName()
            java.util.Map r1 = com.deliveryhero.adtechsdk.di.ServiceLocator.access$getTransientFactories$p(r4)
            java.lang.Object r1 = r1.get(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.String r2 = "null cannot be cast to non-null type com.deliveryhero.adtechsdk.JsSandboxProvider"
            if (r1 == 0) goto L59
            java.lang.Object r4 = r1.invoke(r4)
            if (r4 == 0) goto L53
            com.deliveryhero.adtechsdk.JsSandboxProvider r4 = (com.deliveryhero.adtechsdk.JsSandboxProvider) r4
            goto L7a
        L53:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            r4.<init>(r2)
            throw r4
        L59:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = Rh.C.w(r4)
            java.util.Map r4 = com.deliveryhero.adtechsdk.di.ServiceLocator.access$getSingletonInstances$p(r4)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r4 = kotlin.collections.y.o(r0, r4)     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L6f
            com.deliveryhero.adtechsdk.JsSandboxProvider r4 = (com.deliveryhero.adtechsdk.JsSandboxProvider) r4     // Catch: java.lang.Throwable -> L6d
            r1.unlock()
            goto L7a
        L6d:
            r4 = move-exception
            goto L75
        L6f:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L6d
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L6d
            throw r4     // Catch: java.lang.Throwable -> L6d
        L75:
            r1.unlock()
            throw r4
        L79:
            r4 = 0
        L7a:
            com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter r0 = new com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter
            r0.<init>(r4)
            return r0
        L80:
            r2.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.di.Services.registerServices$lambda$21(com.deliveryhero.adtechsdk.di.ServiceLocator):com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenMeasurementRepository registerServices$lambda$22(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        OmJsSdkDataSource omJsSdkDataSource;
        OmSdkDataSource omSdkDataSource;
        MainLooperTaskRunner mainLooperTaskRunner;
        AbstractC3026C abstractC3026C;
        JavaScriptSandboxProviderAdapter javaScriptSandboxProviderAdapter;
        Intrinsics.d(it, "it");
        String name = OmJsSdkDataSource.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource");
            }
            omJsSdkDataSource = (OmJsSdkDataSource) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource");
                }
                omJsSdkDataSource = (OmJsSdkDataSource) o3;
            } finally {
                w6.unlock();
            }
        }
        OmJsSdkDataSource omJsSdkDataSource2 = omJsSdkDataSource;
        String name2 = OmSdkDataSource.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.OmSdkDataSource");
            }
            omSdkDataSource = (OmSdkDataSource) invoke2;
        } else {
            ReentrantReadWriteLock.ReadLock w10 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.OmSdkDataSource");
                }
                omSdkDataSource = (OmSdkDataSource) o10;
            } finally {
                w10.unlock();
            }
        }
        OmSdkDataSource omSdkDataSource2 = omSdkDataSource;
        String name3 = MainLooperTaskRunner.class.getName();
        Function1 function13 = (Function1) it.transientFactories.get(name3);
        if (function13 != null) {
            Object invoke3 = function13.invoke(it);
            if (invoke3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.util.MainLooperTaskRunner");
            }
            mainLooperTaskRunner = (MainLooperTaskRunner) invoke3;
        } else {
            ReentrantReadWriteLock.ReadLock w11 = C.w(it);
            try {
                Object o11 = y.o(name3, it.singletonInstances);
                if (o11 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.util.MainLooperTaskRunner");
                }
                mainLooperTaskRunner = (MainLooperTaskRunner) o11;
                w11.unlock();
            } finally {
                w11.unlock();
            }
        }
        MainLooperTaskRunner mainLooperTaskRunner2 = mainLooperTaskRunner;
        Function1 function14 = (Function1) it.transientFactories.get("MainDispatcher");
        if (function14 != null) {
            Object invoke4 = function14.invoke(it);
            if (invoke4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            }
            abstractC3026C = (AbstractC3026C) invoke4;
        } else {
            ReentrantReadWriteLock.ReadLock w12 = C.w(it);
            try {
                Object o12 = y.o("MainDispatcher", it.singletonInstances);
                if (o12 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                }
                abstractC3026C = (AbstractC3026C) o12;
                w12.unlock();
            } finally {
                w12.unlock();
            }
        }
        AbstractC3026C abstractC3026C2 = abstractC3026C;
        String name4 = JavaScriptSandboxProviderAdapter.class.getName();
        Function1 function15 = (Function1) it.transientFactories.get(name4);
        if (function15 != null) {
            Object invoke5 = function15.invoke(it);
            if (invoke5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter");
            }
            javaScriptSandboxProviderAdapter = (JavaScriptSandboxProviderAdapter) invoke5;
        } else {
            w6 = C.w(it);
            try {
                Object o13 = y.o(name4, it.singletonInstances);
                if (o13 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter");
                }
                javaScriptSandboxProviderAdapter = (JavaScriptSandboxProviderAdapter) o13;
                w6.unlock();
            } finally {
                w6.unlock();
            }
        }
        return new OpenMeasurementRepositoryImpl(omSdkDataSource2, omJsSdkDataSource2, mainLooperTaskRunner2, abstractC3026C2, javaScriptSandboxProviderAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DebuggerRepository registerServices$lambda$23(ServiceLocator it) {
        DebuggerDataSource debuggerDataSource;
        Intrinsics.d(it, "it");
        String name = DebuggerDataSource.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.DebuggerDataSource");
            }
            debuggerDataSource = (DebuggerDataSource) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.data.data_source.DebuggerDataSource");
                }
                debuggerDataSource = (DebuggerDataSource) o3;
            } finally {
                w6.unlock();
            }
        }
        return new DebuggerRepositoryImpl(debuggerDataSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddFriendlyObstructionUseCase registerServices$lambda$24(ServiceLocator it) {
        FriendlyObstructionRepository friendlyObstructionRepository;
        Intrinsics.d(it, "it");
        String name = FriendlyObstructionRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository");
            }
            friendlyObstructionRepository = (FriendlyObstructionRepository) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository");
                }
                friendlyObstructionRepository = (FriendlyObstructionRepository) o3;
            } finally {
                w6.unlock();
            }
        }
        return new AddFriendlyObstructionUseCase(friendlyObstructionRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreateOpenMeasurementSessionUseCase registerServices$lambda$25(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        OpenMeasurementRepository openMeasurementRepository;
        LoggingRepository loggingRepository;
        Intrinsics.d(it, "it");
        String name = OpenMeasurementRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.OpenMeasurementRepository");
            }
            openMeasurementRepository = (OpenMeasurementRepository) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.OpenMeasurementRepository");
                }
                openMeasurementRepository = (OpenMeasurementRepository) o3;
            } finally {
            }
        }
        String name2 = LoggingRepository.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
            }
            loggingRepository = (LoggingRepository) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
                }
                loggingRepository = (LoggingRepository) o10;
            } finally {
            }
        }
        return new CreateOpenMeasurementSessionUseCase(openMeasurementRepository, loggingRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FireTrackingUseCase registerServices$lambda$26(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        TrackingRepository trackingRepository;
        ProcessorFactory processorFactory;
        Intrinsics.d(it, "it");
        String name = TrackingRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.TrackingRepository");
            }
            trackingRepository = (TrackingRepository) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.TrackingRepository");
                }
                trackingRepository = (TrackingRepository) o3;
            } finally {
            }
        }
        String name2 = ProcessorFactory.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory");
            }
            processorFactory = (ProcessorFactory) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory");
                }
                processorFactory = (ProcessorFactory) o10;
            } finally {
            }
        }
        return new FireTrackingUseCase(trackingRepository, processorFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetCreativesUseCase registerServices$lambda$27(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        CreativesRepository creativesRepository;
        ProcessorFactory processorFactory;
        Intrinsics.d(it, "it");
        String name = CreativesRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.CreativesRepository");
            }
            creativesRepository = (CreativesRepository) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.CreativesRepository");
                }
                creativesRepository = (CreativesRepository) o3;
            } finally {
            }
        }
        String name2 = ProcessorFactory.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory");
            }
            processorFactory = (ProcessorFactory) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory");
                }
                processorFactory = (ProcessorFactory) o10;
            } finally {
            }
        }
        return new GetCreativesUseCase(creativesRepository, processorFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetCreativesFromJsonUseCase registerServices$lambda$28(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        CreativesRepository creativesRepository;
        LoggingRepository loggingRepository;
        Intrinsics.d(it, "it");
        String name = CreativesRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.CreativesRepository");
            }
            creativesRepository = (CreativesRepository) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.CreativesRepository");
                }
                creativesRepository = (CreativesRepository) o3;
            } finally {
            }
        }
        String name2 = LoggingRepository.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
            }
            loggingRepository = (LoggingRepository) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
                }
                loggingRepository = (LoggingRepository) o10;
            } finally {
            }
        }
        return new GetCreativesFromJsonUseCase(creativesRepository, loggingRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetFriendlyObstructionsUseCase registerServices$lambda$29(ServiceLocator it) {
        FriendlyObstructionRepository friendlyObstructionRepository;
        Intrinsics.d(it, "it");
        String name = FriendlyObstructionRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository");
            }
            friendlyObstructionRepository = (FriendlyObstructionRepository) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository");
                }
                friendlyObstructionRepository = (FriendlyObstructionRepository) o3;
            } finally {
                w6.unlock();
            }
        }
        return new GetFriendlyObstructionsUseCase(friendlyObstructionRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpClient registerServices$lambda$3(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        AbstractC3026C abstractC3026C;
        HttpUrlFactory httpUrlFactory;
        Intrinsics.d(it, "it");
        Function1 function1 = (Function1) it.transientFactories.get("IODispatcher");
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            }
            abstractC3026C = (AbstractC3026C) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o("IODispatcher", it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                }
                AbstractC3026C abstractC3026C2 = (AbstractC3026C) o3;
                w6.unlock();
                abstractC3026C = abstractC3026C2;
            } finally {
            }
        }
        String name = HttpUrlFactory.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.networking.HttpUrlFactory");
            }
            httpUrlFactory = (HttpUrlFactory) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.networking.HttpUrlFactory");
                }
                httpUrlFactory = (HttpUrlFactory) o10;
            } finally {
            }
        }
        return new HttpClient(abstractC3026C, httpUrlFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetSettingsUseCase registerServices$lambda$30(ServiceLocator it) {
        SettingsRepository settingsRepository;
        Intrinsics.d(it, "it");
        String name = SettingsRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.SettingsRepository");
            }
            settingsRepository = (SettingsRepository) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.SettingsRepository");
                }
                settingsRepository = (SettingsRepository) o3;
            } finally {
                w6.unlock();
            }
        }
        return new GetSettingsUseCase(settingsRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoveFriendlyObstructionUseCase registerServices$lambda$31(ServiceLocator it) {
        FriendlyObstructionRepository friendlyObstructionRepository;
        Intrinsics.d(it, "it");
        String name = FriendlyObstructionRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository");
            }
            friendlyObstructionRepository = (FriendlyObstructionRepository) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository");
                }
                friendlyObstructionRepository = (FriendlyObstructionRepository) o3;
            } finally {
                w6.unlock();
            }
        }
        return new RemoveFriendlyObstructionUseCase(friendlyObstructionRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoveAllGlobalFriendlyObstructionsUseCase registerServices$lambda$32(ServiceLocator it) {
        FriendlyObstructionRepository friendlyObstructionRepository;
        Intrinsics.d(it, "it");
        String name = FriendlyObstructionRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository");
            }
            friendlyObstructionRepository = (FriendlyObstructionRepository) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository");
                }
                friendlyObstructionRepository = (FriendlyObstructionRepository) o3;
            } finally {
                w6.unlock();
            }
        }
        return new RemoveAllGlobalFriendlyObstructionsUseCase(friendlyObstructionRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateSettingsUseCase registerServices$lambda$33(ServiceLocator it) {
        SettingsRepository settingsRepository;
        Intrinsics.d(it, "it");
        String name = SettingsRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.SettingsRepository");
            }
            settingsRepository = (SettingsRepository) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.SettingsRepository");
                }
                settingsRepository = (SettingsRepository) o3;
            } finally {
                w6.unlock();
            }
        }
        return new UpdateSettingsUseCase(settingsRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SendDebuggerMessageUseCase registerServices$lambda$34(ServiceLocator it) {
        ReentrantReadWriteLock.ReadLock w6;
        DebuggerRepository debuggerRepository;
        LoggingRepository loggingRepository;
        Intrinsics.d(it, "it");
        String name = DebuggerRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.DebuggerRepository");
            }
            debuggerRepository = (DebuggerRepository) invoke;
        } else {
            w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.DebuggerRepository");
                }
                debuggerRepository = (DebuggerRepository) o3;
            } finally {
            }
        }
        String name2 = LoggingRepository.class.getName();
        Function1 function12 = (Function1) it.transientFactories.get(name2);
        if (function12 != null) {
            Object invoke2 = function12.invoke(it);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
            }
            loggingRepository = (LoggingRepository) invoke2;
        } else {
            w6 = C.w(it);
            try {
                Object o10 = y.o(name2, it.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
                }
                loggingRepository = (LoggingRepository) o10;
            } finally {
            }
        }
        return new SendDebuggerMessageUseCase(debuggerRepository, loggingRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProcessorFactory registerServices$lambda$4(ServiceLocator it) {
        LoggingRepository loggingRepository;
        Intrinsics.d(it, "it");
        String name = LoggingRepository.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
            }
            loggingRepository = (LoggingRepository) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
                }
                loggingRepository = (LoggingRepository) o3;
            } finally {
                w6.unlock();
            }
        }
        return new ProcessorFactory(loggingRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayAdFactory registerServices$lambda$5(Services services, ServiceLocator it) {
        Intrinsics.d(it, "it");
        return new DisplayAdFactory(services);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SettingsDataSource registerServices$lambda$6(AdtechSDKSettings adtechSDKSettings, ServiceLocator it) {
        Intrinsics.d(it, "it");
        return new SettingsDataSource(adtechSDKSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppInfoDataSource registerServices$lambda$7(ServiceLocator it) {
        Context context;
        Intrinsics.d(it, "it");
        String name = Context.class.getName();
        Function1 function1 = (Function1) it.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(it);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
            }
            context = (Context) invoke;
        } else {
            ReentrantReadWriteLock.ReadLock w6 = C.w(it);
            try {
                Object o3 = y.o(name, it.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
                }
                context = (Context) o3;
            } finally {
                w6.unlock();
            }
        }
        return new AppInfoDataSource(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseUrlDataSource registerServices$lambda$8(ServiceLocator it) {
        Intrinsics.d(it, "it");
        return new BaseUrlDataSource();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Wf.a registerServices$lambda$9(AdtechSDKLogger adtechSDKLogger, ServiceLocator it) {
        Intrinsics.d(it, "it");
        return new OmidLoggerAdapter(adtechSDKLogger);
    }

    public final AddFriendlyObstructionUseCase getAddFriendlyObstructionUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = AddFriendlyObstructionUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (AddFriendlyObstructionUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.AddFriendlyObstructionUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (AddFriendlyObstructionUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.AddFriendlyObstructionUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final CoreDependencies getCoreDependencies$adtechsdk_core_release() {
        ReentrantReadWriteLock.ReadLock w6;
        Context context;
        AbstractC3026C abstractC3026C;
        G g8;
        InterfaceC3028E interfaceC3028E;
        AdtechSDKLogger adtechSDKLogger;
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = Context.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
            }
            context = (Context) invoke;
        } else {
            w6 = C.w(serviceLocator);
            try {
                Object o3 = y.o(name, serviceLocator.singletonInstances);
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
                }
                context = (Context) o3;
            } finally {
            }
        }
        Context context2 = context;
        ServiceLocator serviceLocator2 = this.serviceLocator;
        Function1 function12 = (Function1) serviceLocator2.transientFactories.get("IODispatcher");
        if (function12 != null) {
            Object invoke2 = function12.invoke(serviceLocator2);
            if (invoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            }
            abstractC3026C = (AbstractC3026C) invoke2;
        } else {
            w6 = C.w(serviceLocator2);
            try {
                Object o10 = y.o("IODispatcher", serviceLocator2.singletonInstances);
                if (o10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                }
                abstractC3026C = (AbstractC3026C) o10;
            } finally {
            }
        }
        AbstractC3026C abstractC3026C2 = abstractC3026C;
        ServiceLocator serviceLocator3 = this.serviceLocator;
        String name2 = G.class.getName();
        Function1 function13 = (Function1) serviceLocator3.transientFactories.get(name2);
        if (function13 != null) {
            Object invoke3 = function13.invoke(serviceLocator3);
            if (invoke3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
            }
            g8 = (G) invoke3;
        } else {
            w6 = C.w(serviceLocator3);
            try {
                Object o11 = y.o(name2, serviceLocator3.singletonInstances);
                if (o11 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
                }
                g8 = (G) o11;
            } finally {
            }
        }
        G g9 = g8;
        ServiceLocator serviceLocator4 = this.serviceLocator;
        String name3 = InterfaceC3028E.class.getName();
        Function1 function14 = (Function1) serviceLocator4.transientFactories.get(name3);
        if (function14 != null) {
            Object invoke4 = function14.invoke(serviceLocator4);
            if (invoke4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineExceptionHandler");
            }
            interfaceC3028E = (InterfaceC3028E) invoke4;
        } else {
            w6 = C.w(serviceLocator4);
            try {
                Object o12 = y.o(name3, serviceLocator4.singletonInstances);
                if (o12 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineExceptionHandler");
                }
                interfaceC3028E = (InterfaceC3028E) o12;
            } finally {
            }
        }
        InterfaceC3028E interfaceC3028E2 = interfaceC3028E;
        long videoCacheSize = getGetSettingsUseCase$adtechsdk_core_release().invoke().getVideoCacheSize();
        ServiceLocator serviceLocator5 = this.serviceLocator;
        String name4 = AdtechSDKLogger.class.getName();
        Function1 function15 = (Function1) serviceLocator5.transientFactories.get(name4);
        if (function15 != null) {
            Object invoke5 = function15.invoke(serviceLocator5);
            if (invoke5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger");
            }
            adtechSDKLogger = (AdtechSDKLogger) invoke5;
        } else {
            w6 = C.w(serviceLocator5);
            try {
                Object o13 = y.o(name4, serviceLocator5.singletonInstances);
                if (o13 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger");
                }
                adtechSDKLogger = (AdtechSDKLogger) o13;
            } finally {
            }
        }
        return new CoreDependencies(context2, abstractC3026C2, g9, interfaceC3028E2, videoCacheSize, adtechSDKLogger);
    }

    public final CreateOpenMeasurementSessionUseCase getCreateOpenMeasurementSessionUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = CreateOpenMeasurementSessionUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (CreateOpenMeasurementSessionUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (CreateOpenMeasurementSessionUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final DisplayAdFactory getDisplayAdFactory$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = DisplayAdFactory.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (DisplayAdFactory) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.DisplayAdFactory");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (DisplayAdFactory) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.DisplayAdFactory");
        } finally {
            w6.unlock();
        }
    }

    public final FireTrackingUseCase getFireTrackingUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = FireTrackingUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (FireTrackingUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (FireTrackingUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final GetCreativesFromJsonUseCase getGetCreativesFromJsonUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = GetCreativesFromJsonUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (GetCreativesFromJsonUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (GetCreativesFromJsonUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final GetCreativesUseCase getGetCreativesUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = GetCreativesUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (GetCreativesUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.GetCreativesUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (GetCreativesUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.GetCreativesUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final GetFriendlyObstructionsUseCase getGetFriendlyObstructionsUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = GetFriendlyObstructionsUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (GetFriendlyObstructionsUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.GetFriendlyObstructionsUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (GetFriendlyObstructionsUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.GetFriendlyObstructionsUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final GetSettingsUseCase getGetSettingsUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = GetSettingsUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (GetSettingsUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (GetSettingsUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final LoggingRepository getLoggingRepository$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = LoggingRepository.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (LoggingRepository) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (LoggingRepository) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.repository.LoggingRepository");
        } finally {
            w6.unlock();
        }
    }

    public final AbstractC3026C getMainDispatcher$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        Function1 function1 = (Function1) serviceLocator.transientFactories.get("MainDispatcher");
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (AbstractC3026C) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o("MainDispatcher", serviceLocator.singletonInstances);
            if (o3 != null) {
                return (AbstractC3026C) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        } finally {
            w6.unlock();
        }
    }

    public final RemoveAllGlobalFriendlyObstructionsUseCase getRemoveAllGlobalFriendlyObstructionsUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = RemoveAllGlobalFriendlyObstructionsUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (RemoveAllGlobalFriendlyObstructionsUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.RemoveAllGlobalFriendlyObstructionsUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (RemoveAllGlobalFriendlyObstructionsUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.RemoveAllGlobalFriendlyObstructionsUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final RemoveFriendlyObstructionUseCase getRemoveFriendlyObstructionUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = RemoveFriendlyObstructionUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (RemoveFriendlyObstructionUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.RemoveFriendlyObstructionUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (RemoveFriendlyObstructionUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.RemoveFriendlyObstructionUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final G getSdkScope$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = G.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (G) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (G) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
        } finally {
            w6.unlock();
        }
    }

    public final SendDebuggerMessageUseCase getSendDebuggerMessageUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = SendDebuggerMessageUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (SendDebuggerMessageUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (SendDebuggerMessageUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase");
        } finally {
            w6.unlock();
        }
    }

    public final UpdateSettingsUseCase getUpdateSettingsUseCase$adtechsdk_core_release() {
        ServiceLocator serviceLocator = this.serviceLocator;
        String name = UpdateSettingsUseCase.class.getName();
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(name);
        if (function1 != null) {
            Object invoke = function1.invoke(serviceLocator);
            if (invoke != null) {
                return (UpdateSettingsUseCase) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.UpdateSettingsUseCase");
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            Object o3 = y.o(name, serviceLocator.singletonInstances);
            if (o3 != null) {
                return (UpdateSettingsUseCase) o3;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.usecase.UpdateSettingsUseCase");
        } finally {
            w6.unlock();
        }
    }
}
