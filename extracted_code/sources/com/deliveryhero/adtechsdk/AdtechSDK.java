package com.deliveryhero.adtechsdk;

import Jf.a;
import android.content.Context;
import android.util.Log;
import android.view.View;
import com.deliveryhero.adtechsdk.di.AdtechMediaModules;
import com.deliveryhero.adtechsdk.di.CoreDependencies;
import com.deliveryhero.adtechsdk.di.MediaModule;
import com.deliveryhero.adtechsdk.di.Services;
import com.deliveryhero.adtechsdk.domain.model.AdRequestParameters;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstruction;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import com.deliveryhero.adtechsdk.domain.processor.BackoffOptions;
import com.deliveryhero.adtechsdk.domain.usecase.AddFriendlyObstructionUseCase;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import com.deliveryhero.adtechsdk.infrastructure.util.ExcludeFromCoverage;
import com.deliveryhero.adtechsdk.infrastructure.util.ObservableCollection;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.SentryEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\u00020\u0001:\u00014B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014H\u0086@¢\u0006\u0002\u0010\u001cJ2\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u001e\u001a\u00020\t2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014H\u0086@¢\u0006\u0002\u0010\u001fJ\"\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\tJ\u000e\u0010'\u001a\u00020(2\u0006\u0010\"\u001a\u00020#J\u000e\u0010)\u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0006\u0010*\u001a\u00020!J>\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00142\u0006\u0010.\u001a\u00020/2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014H\u0082@¢\u0006\u0002\u00100J.\u00101\u001a\u0004\u0018\u00010\u00152\u0006\u00102\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014H\u0082@¢\u0006\u0002\u00103R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u00065"}, d2 = {"Lcom/deliveryhero/adtechsdk/AdtechSDK;", "", "services", "Lcom/deliveryhero/adtechsdk/di/Services;", "<init>", "(Lcom/deliveryhero/adtechsdk/di/Services;)V", "getServices$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/di/Services;", "newValue", "", "locale", "getLocale", "()Ljava/lang/String;", "setLocale", "(Ljava/lang/String;)V", "globalEntityId", "getGlobalEntityId", "setGlobalEntityId", "getDisplayAds", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "Lcom/deliveryhero/adtechsdk/DisplayAd;", "requestParams", "Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;", "backoffOptions", "Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "adOptions", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "(Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDisplayAdsFromJson", "jsonString", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addGlobalFriendlyObstruction", "", "friendlyObstruction", "Landroid/view/View;", "type", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", Param.REASON, "isGlobalFriendlyObstructionRegistered", "", "removeGlobalFriendlyObstruction", "removeAllGlobalFriendlyObstructions", "createDisplayAds", "creatives", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "(Ljava/util/List;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDisplayAd", "creative", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdtechSDK {
    private static JsSandboxProvider sandboxProvider;
    private static volatile AdtechSDK shared;
    private final Services services;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String version = BuildConfig.SDK_VERSION;

    @ExcludeFromCoverage
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/deliveryhero/adtechsdk/AdtechSDK$Companion;", "", "<init>", "()V", "sandboxProvider", "Lcom/deliveryhero/adtechsdk/JsSandboxProvider;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/deliveryhero/adtechsdk/AdtechSDK;", "shared", "getShared", "()Lcom/deliveryhero/adtechsdk/AdtechSDK;", "version", "", "getVersion", "()Ljava/lang/String;", "setVersion", "(Ljava/lang/String;)V", "init", "context", "Landroid/content/Context;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "registerMediaModule", "", "module", "Lcom/deliveryhero/adtechsdk/di/MediaModule;", "warmUpJsRuntime", "setJsSandboxProvider", "provider", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdtechSDK getShared() {
            return AdtechSDK.shared;
        }

        public final String getVersion() {
            return AdtechSDK.version;
        }

        public final synchronized AdtechSDK init(Context context, AdtechSDKSettings settings, AdtechSDKLogger logger) {
            Intrinsics.d(context, "context");
            Intrinsics.d(settings, "settings");
            Intrinsics.d(logger, "logger");
            AdtechSDK shared = getShared();
            if (shared != null) {
                Log.w("AdtechSDK", "⚠️ Warning: The Adtech SDK is already initialized. Returning the already initialized instance.");
                return shared;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.c(applicationContext, "getApplicationContext(...)");
            Services services = new Services(applicationContext, settings, logger, AdtechSDK.sandboxProvider);
            AdtechSDK.sandboxProvider = null;
            AdtechSDK adtechSDK = new AdtechSDK(services);
            List<MediaModule> all = AdtechMediaModules.INSTANCE.all();
            if (!all.isEmpty()) {
                CoreDependencies coreDependencies$adtechsdk_core_release = services.getCoreDependencies$adtechsdk_core_release();
                Iterator<T> it = all.iterator();
                while (it.hasNext()) {
                    ((MediaModule) it.next()).initModule(coreDependencies$adtechsdk_core_release);
                }
            }
            AdtechSDK.shared = adtechSDK;
            return adtechSDK;
        }

        public final void registerMediaModule(MediaModule module) {
            CoreDependencies coreDependencies$adtechsdk_core_release;
            Services services;
            Intrinsics.d(module, "module");
            synchronized (this) {
                AdtechMediaModules.INSTANCE.register(module);
                AdtechSDK shared = AdtechSDK.INSTANCE.getShared();
                coreDependencies$adtechsdk_core_release = (shared == null || (services = shared.getServices()) == null) ? null : services.getCoreDependencies$adtechsdk_core_release();
            }
            if (coreDependencies$adtechsdk_core_release != null) {
                module.initModule(coreDependencies$adtechsdk_core_release);
            }
        }

        public final synchronized void setJsSandboxProvider(JsSandboxProvider provider) {
            Intrinsics.d(provider, "provider");
            AdtechSDK.sandboxProvider = provider;
        }

        public final void setVersion(String str) {
            Intrinsics.d(str, "<set-?>");
            AdtechSDK.version = str;
        }

        public final void warmUpJsRuntime(Context context) {
            Intrinsics.d(context, "context");
            a.a(context.getApplicationContext());
        }

        private Companion() {
        }
    }

    public AdtechSDK(Services services) {
        Intrinsics.d(services, "services");
        this.services = services;
    }

    public static /* synthetic */ void addGlobalFriendlyObstruction$default(AdtechSDK adtechSDK, View view, FriendlyObstructionType friendlyObstructionType, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        adtechSDK.addGlobalFriendlyObstruction(view, friendlyObstructionType, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r9 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0047, code lost:
    
        if (r9 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createDisplayAd(com.deliveryhero.adtechsdk.domain.model.Creative r6, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r7, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r8, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.DisplayAd> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.deliveryhero.adtechsdk.AdtechSDK$createDisplayAd$1
            if (r0 == 0) goto L13
            r0 = r9
            com.deliveryhero.adtechsdk.AdtechSDK$createDisplayAd$1 r0 = (com.deliveryhero.adtechsdk.AdtechSDK$createDisplayAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.AdtechSDK$createDisplayAd$1 r0 = new com.deliveryhero.adtechsdk.AdtechSDK$createDisplayAd$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r9)
            goto L6d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.a(r9)
            goto L4a
        L38:
            kotlin.ResultKt.a(r9)
            com.deliveryhero.adtechsdk.di.Services r9 = r5.services
            com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase r9 = r9.getCreateOpenMeasurementSessionUseCase$adtechsdk_core_release()
            r0.label = r4
            java.lang.Object r9 = r9.invoke(r6, r7, r8, r0)
            if (r9 != r1) goto L4a
            goto L6c
        L4a:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r9 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r9
            boolean r6 = r9 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Success
            r7 = 0
            if (r6 == 0) goto L70
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Success r9 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Success) r9
            java.lang.Object r6 = r9.getData()
            com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession r6 = (com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession) r6
            com.deliveryhero.adtechsdk.di.Services r8 = r5.services
            dl.C r8 = r8.getMainDispatcher$adtechsdk_core_release()
            com.deliveryhero.adtechsdk.AdtechSDK$createDisplayAd$2$1 r9 = new com.deliveryhero.adtechsdk.AdtechSDK$createDisplayAd$2$1
            r9.<init>(r5, r6, r7)
            r0.label = r3
            java.lang.Object r9 = dl.J.C(r8, r9, r0)
            if (r9 != r1) goto L6d
        L6c:
            return r1
        L6d:
            com.deliveryhero.adtechsdk.DisplayAdImpl r9 = (com.deliveryhero.adtechsdk.DisplayAdImpl) r9
            return r9
        L70:
            boolean r6 = r9 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure
            if (r6 == 0) goto L7a
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r9 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure) r9
            r9.getError()
            return r7
        L7a:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.AdtechSDK.createDisplayAd(com.deliveryhero.adtechsdk.domain.model.Creative, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
    
        if (dl.J.C(r9, r10, r0) != r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088 A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #2 {all -> 0x008c, blocks: (B:22:0x0084, B:24:0x0088), top: B:21:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:18:0x0049, B:26:0x0063, B:28:0x0069), top: B:17:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0080 -> B:20:0x004f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createDisplayAds(java.util.List<com.deliveryhero.adtechsdk.domain.model.Creative> r7, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r8, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r9, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<java.util.List<com.deliveryhero.adtechsdk.DisplayAd>>> r10) {
        /*
            Method dump skipped, instructions count: 199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.AdtechSDK.createDisplayAds(java.util.List, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getDisplayAds$default(AdtechSDK adtechSDK, AdRequestParameters adRequestParameters, BackoffOptions backoffOptions, List list, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            backoffOptions = BackoffOptions.INSTANCE.getDefault();
        }
        if ((i10 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return adtechSDK.getDisplayAds(adRequestParameters, backoffOptions, list, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getDisplayAdsFromJson$default(AdtechSDK adtechSDK, String str, List list, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return adtechSDK.getDisplayAdsFromJson(str, list, continuation);
    }

    public final void addGlobalFriendlyObstruction(View friendlyObstruction, FriendlyObstructionType type, String reason) {
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        Intrinsics.d(type, "type");
        AddFriendlyObstructionUseCase.invoke$default(this.services.getAddFriendlyObstructionUseCase$adtechsdk_core_release(), friendlyObstruction, type, reason, null, 8, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
    
        if (r12 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getDisplayAds(com.deliveryhero.adtechsdk.domain.model.AdRequestParameters r9, com.deliveryhero.adtechsdk.domain.processor.BackoffOptions r10, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r11, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<java.util.List<com.deliveryhero.adtechsdk.DisplayAd>>> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAds$1
            if (r0 == 0) goto L14
            r0 = r12
            com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAds$1 r0 = (com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAds$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAds$1 r0 = new com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAds$1
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L3f
            if (r1 == r2) goto L36
            if (r1 != r7) goto L2e
            kotlin.ResultKt.a(r12)
            goto L85
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r6.L$0
            r11 = r9
            java.util.List r11 = (java.util.List) r11
            kotlin.ResultKt.a(r12)
            goto L61
        L3f:
            kotlin.ResultKt.a(r12)
            com.deliveryhero.adtechsdk.di.Services r12 = r8.services
            com.deliveryhero.adtechsdk.domain.usecase.GetCreativesUseCase r1 = r12.getGetCreativesUseCase$adtechsdk_core_release()
            com.deliveryhero.adtechsdk.di.Services r12 = r8.services
            com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase r12 = r12.getGetSettingsUseCase$adtechsdk_core_release()
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r4 = r12.invoke()
            r6.L$0 = r11
            r6.label = r2
            r2 = r9
            r3 = r10
            r5 = r11
            java.lang.Object r12 = r1.invoke(r2, r3, r4, r5, r6)
            if (r12 != r0) goto L60
            goto L84
        L60:
            r11 = r5
        L61:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r12 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r12
            boolean r9 = r12 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Success
            if (r9 == 0) goto L88
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Success r12 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Success) r12
            java.lang.Object r9 = r12.getData()
            java.util.List r9 = (java.util.List) r9
            com.deliveryhero.adtechsdk.di.Services r10 = r8.services
            com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase r10 = r10.getGetSettingsUseCase$adtechsdk_core_release()
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r10 = r10.invoke()
            r12 = 0
            r6.L$0 = r12
            r6.label = r7
            java.lang.Object r12 = r8.createDisplayAds(r9, r10, r11, r6)
            if (r12 != r0) goto L85
        L84:
            return r0
        L85:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r12 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r12
            return r12
        L88:
            boolean r9 = r12 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure
            if (r9 == 0) goto L98
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r12 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure) r12
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKError r9 = r12.getError()
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r10 = new com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure
            r10.<init>(r9)
            return r10
        L98:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.AdtechSDK.getDisplayAds(com.deliveryhero.adtechsdk.domain.model.AdRequestParameters, com.deliveryhero.adtechsdk.domain.processor.BackoffOptions, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
    
        if (r8 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004e, code lost:
    
        if (r8 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getDisplayAdsFromJson(java.lang.String r6, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r7, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<java.util.List<com.deliveryhero.adtechsdk.DisplayAd>>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAdsFromJson$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAdsFromJson$1 r0 = (com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAdsFromJson$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAdsFromJson$1 r0 = new com.deliveryhero.adtechsdk.AdtechSDK$getDisplayAdsFromJson$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r8)
            goto L75
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$0
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.a(r8)
            goto L51
        L3d:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.adtechsdk.di.Services r8 = r5.services
            com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase r8 = r8.getGetCreativesFromJsonUseCase$adtechsdk_core_release()
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.invoke(r6, r7, r0)
            if (r8 != r1) goto L51
            goto L74
        L51:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r8 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r8
            boolean r6 = r8 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Success
            if (r6 == 0) goto L78
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Success r8 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Success) r8
            java.lang.Object r6 = r8.getData()
            java.util.List r6 = (java.util.List) r6
            com.deliveryhero.adtechsdk.di.Services r8 = r5.services
            com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase r8 = r8.getGetSettingsUseCase$adtechsdk_core_release()
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r8 = r8.invoke()
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r8 = r5.createDisplayAds(r6, r8, r7, r0)
            if (r8 != r1) goto L75
        L74:
            return r1
        L75:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r8 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r8
            return r8
        L78:
            boolean r6 = r8 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure
            if (r6 == 0) goto L88
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r8 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure) r8
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKError r6 = r8.getError()
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r7 = new com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure
            r7.<init>(r6)
            return r7
        L88:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.AdtechSDK.getDisplayAdsFromJson(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String getGlobalEntityId() {
        return this.services.getGetSettingsUseCase$adtechsdk_core_release().invoke().getGlobalEntityId();
    }

    public final String getLocale() {
        return this.services.getGetSettingsUseCase$adtechsdk_core_release().invoke().getLocale();
    }

    /* renamed from: getServices$adtechsdk_core_release, reason: from getter */
    public final Services getServices() {
        return this.services;
    }

    public final boolean isGlobalFriendlyObstructionRegistered(View friendlyObstruction) {
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        ObservableCollection<FriendlyObstruction> invoke = this.services.getGetFriendlyObstructionsUseCase$adtechsdk_core_release().invoke();
        if (invoke != null && invoke.isEmpty()) {
            return false;
        }
        for (FriendlyObstruction friendlyObstruction2 : invoke) {
            if (friendlyObstruction2.getView$adtechsdk_core_release() == friendlyObstruction && friendlyObstruction2.isGlobal$adtechsdk_core_release()) {
                return true;
            }
        }
        return false;
    }

    public final void removeAllGlobalFriendlyObstructions() {
        this.services.getRemoveAllGlobalFriendlyObstructionsUseCase$adtechsdk_core_release().invoke();
    }

    public final void removeGlobalFriendlyObstruction(View friendlyObstruction) {
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        this.services.getRemoveFriendlyObstructionUseCase$adtechsdk_core_release().invoke(friendlyObstruction);
    }

    public final void setGlobalEntityId(String newValue) {
        Intrinsics.d(newValue, "newValue");
        this.services.getUpdateSettingsUseCase$adtechsdk_core_release().invoke(AdtechSDKSettings.copy$default(this.services.getGetSettingsUseCase$adtechsdk_core_release().invoke(), false, newValue, null, null, null, false, null, 0L, 253, null));
    }

    public final void setLocale(String newValue) {
        Intrinsics.d(newValue, "newValue");
        this.services.getUpdateSettingsUseCase$adtechsdk_core_release().invoke(AdtechSDKSettings.copy$default(this.services.getGetSettingsUseCase$adtechsdk_core_release().invoke(), false, null, newValue, null, null, false, null, 0L, 251, null));
    }
}
