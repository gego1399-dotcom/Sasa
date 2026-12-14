package com.deliveryhero.adtechsdk.data.repository;

import Kf.b;
import Kf.f;
import Kf.h;
import Kf.i;
import Kf.j;
import Kf.k;
import android.os.Trace;
import com.deliveryhero.adtechsdk.BuildConfig;
import com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource;
import com.deliveryhero.adtechsdk.data.data_source.OmSdkDataSource;
import com.deliveryhero.adtechsdk.data.extension.AdTrackerExtensionsKt;
import com.deliveryhero.adtechsdk.data.model.OpenMeasurementAdTrackerImpl;
import com.deliveryhero.adtechsdk.data.model.OpenMeasurementMediaTrackerImpl;
import com.deliveryhero.adtechsdk.data.model.OpenMeasurementSessionImpl;
import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import com.deliveryhero.adtechsdk.domain.repository.OpenMeasurementRepository;
import com.deliveryhero.adtechsdk.infrastructure.util.MainLooperTaskRunner;
import dl.AbstractC3026C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019*\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ.\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\"2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)¨\u0006*"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/OpenMeasurementRepositoryImpl;", "Lcom/deliveryhero/adtechsdk/domain/repository/OpenMeasurementRepository;", "Lcom/deliveryhero/adtechsdk/data/data_source/OmSdkDataSource;", "omSdkDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/OmJsSdkDataSource;", "omJsSdkDataSource", "Lcom/deliveryhero/adtechsdk/infrastructure/util/MainLooperTaskRunner;", "mainLooperTaskRunner", "Ldl/C;", "mainDispatcher", "Lcom/deliveryhero/adtechsdk/data/repository/JavaScriptSandboxProviderAdapter;", "sandboxProviderAdapter", "<init>", "(Lcom/deliveryhero/adtechsdk/data/data_source/OmSdkDataSource;Lcom/deliveryhero/adtechsdk/data/data_source/OmJsSdkDataSource;Lcom/deliveryhero/adtechsdk/infrastructure/util/MainLooperTaskRunner;Ldl/C;Lcom/deliveryhero/adtechsdk/data/repository/JavaScriptSandboxProviderAdapter;)V", "", "script", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "creative", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult$Success;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "createOpenMeasurementSession", "(Ljava/lang/String;Lcom/deliveryhero/adtechsdk/domain/model/Creative;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;)Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult$Success;", "creativeUuid", "", "LKf/k;", "getVerificationScriptResources", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Ljava/lang/String;)Ljava/util/List;", "LKf/f;", "getCreativeType", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;)LKf/f;", "", "createWhenMainLooperIsIdle", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "createSession", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/adtechsdk/data/data_source/OmSdkDataSource;", "Lcom/deliveryhero/adtechsdk/data/data_source/OmJsSdkDataSource;", "Lcom/deliveryhero/adtechsdk/infrastructure/util/MainLooperTaskRunner;", "Ldl/C;", "Lcom/deliveryhero/adtechsdk/data/repository/JavaScriptSandboxProviderAdapter;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OpenMeasurementRepositoryImpl implements OpenMeasurementRepository {
    private final AbstractC3026C mainDispatcher;
    private final MainLooperTaskRunner mainLooperTaskRunner;
    private final OmJsSdkDataSource omJsSdkDataSource;
    private final OmSdkDataSource omSdkDataSource;
    private final JavaScriptSandboxProviderAdapter sandboxProviderAdapter;

    public OpenMeasurementRepositoryImpl(OmSdkDataSource omSdkDataSource, OmJsSdkDataSource omJsSdkDataSource, MainLooperTaskRunner mainLooperTaskRunner, AbstractC3026C mainDispatcher, JavaScriptSandboxProviderAdapter sandboxProviderAdapter) {
        Intrinsics.d(omSdkDataSource, "omSdkDataSource");
        Intrinsics.d(omJsSdkDataSource, "omJsSdkDataSource");
        Intrinsics.d(mainLooperTaskRunner, "mainLooperTaskRunner");
        Intrinsics.d(mainDispatcher, "mainDispatcher");
        Intrinsics.d(sandboxProviderAdapter, "sandboxProviderAdapter");
        this.omSdkDataSource = omSdkDataSource;
        this.omJsSdkDataSource = omJsSdkDataSource;
        this.mainLooperTaskRunner = mainLooperTaskRunner;
        this.mainDispatcher = mainDispatcher;
        this.sandboxProviderAdapter = sandboxProviderAdapter;
    }

    private final AdtechResult.Success<OpenMeasurementSession> createOpenMeasurementSession(String script, Creative creative, AdtechSDKSettings settings) {
        this.omSdkDataSource.ensureOmidIsActivated(this.sandboxProviderAdapter);
        j createPartner = this.omSdkDataSource.createPartner(BuildConfig.OMID_PARTNER_NAME, BuildConfig.SDK_VERSION);
        OmSdkDataSource omSdkDataSource = this.omSdkDataSource;
        f creativeType = getCreativeType(creative);
        i iVar = i.NATIVE;
        b createAdDisplaySession = this.omSdkDataSource.createAdDisplaySession(omSdkDataSource.createAdSessionConfiguration(creativeType, h.LOADED, iVar, iVar, false), this.omSdkDataSource.createAdSessionContext(createPartner, script, getVerificationScriptResources(creative, settings, creative.getCreativeUuid()), creative.getMediaUrl(), null));
        return new AdtechResult.Success<>(new OpenMeasurementSessionImpl(creative, createAdDisplaySession, new OpenMeasurementAdTrackerImpl(this.omSdkDataSource.createAdEvents(createAdDisplaySession)), new OpenMeasurementMediaTrackerImpl(this.omSdkDataSource.createMediaEvents(createAdDisplaySession))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdtechResult.Success createSession$lambda$1(OpenMeasurementRepositoryImpl openMeasurementRepositoryImpl, String str, Creative creative, AdtechSDKSettings adtechSDKSettings) {
        Trace.beginSection("createOpenMeasurementSession");
        try {
            return openMeasurementRepositoryImpl.createOpenMeasurementSession(str, creative, adtechSDKSettings);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdtechResult.Success createSession$lambda$2(Function0 function0) {
        return (AdtechResult.Success) function0.invoke();
    }

    private final f getCreativeType(Creative creative) {
        String creativeType = creative.getCreativeType();
        return (Intrinsics.areEqual(creativeType, "video") || Intrinsics.areEqual(creativeType, "story")) ? f.VIDEO : f.NATIVE_DISPLAY;
    }

    private final List<k> getVerificationScriptResources(Creative creative, AdtechSDKSettings adtechSDKSettings, String str) {
        Map<InternalAdTrackerType, List<AdTracker>> openMeasurementTrackers$adtechsdk_core_release = creative.getOpenMeasurementTrackers$adtechsdk_core_release();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<InternalAdTrackerType, List<AdTracker>> entry : openMeasurementTrackers$adtechsdk_core_release.entrySet()) {
            InternalAdTrackerType key = entry.getKey();
            List<AdTracker> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                k tryCreateVerificationScriptResource = AdTrackerExtensionsKt.tryCreateVerificationScriptResource((AdTracker) it.next(), key, adtechSDKSettings, str);
                if (tryCreateVerificationScriptResource != null) {
                    arrayList2.add(tryCreateVerificationScriptResource);
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x007c, code lost:
    
        if (r15 == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d4, code lost:
    
        if (r15 == r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3 A[Catch: all -> 0x00be, TryCatch #2 {all -> 0x00be, blocks: (B:31:0x00d7, B:27:0x00bb, B:22:0x009d, B:24:0x00a3, B:29:0x00c1), top: B:21:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1 A[Catch: all -> 0x00be, TryCatch #2 {all -> 0x00be, blocks: (B:31:0x00d7, B:27:0x00bb, B:22:0x009d, B:24:0x00a3, B:29:0x00c1), top: B:21:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006b  */
    @Override // com.deliveryhero.adtechsdk.domain.repository.OpenMeasurementRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createSession(com.deliveryhero.adtechsdk.domain.model.Creative r12, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r13, boolean r14, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession>> r15) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.repository.OpenMeasurementRepositoryImpl.createSession(com.deliveryhero.adtechsdk.domain.model.Creative, com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
