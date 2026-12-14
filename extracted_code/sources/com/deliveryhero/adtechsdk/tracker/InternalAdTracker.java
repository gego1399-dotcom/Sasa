package com.deliveryhero.adtechsdk.tracker;

import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.DebuggerMessage;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase;
import dl.G;
import dl.J;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.z;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J&\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0086@¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*¨\u0006+"}, d2 = {"Lcom/deliveryhero/adtechsdk/tracker/InternalAdTracker;", "", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "creative", "Ldl/G;", "sdkScope", "Lcom/deliveryhero/adtechsdk/domain/usecase/GetSettingsUseCase;", "getSettingsUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/FireTrackingUseCase;", "fireTrackingUseCase", "Lcom/deliveryhero/adtechsdk/domain/usecase/SendDebuggerMessageUseCase;", "sendDebuggerMessageUseCase", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;Ldl/G;Lcom/deliveryhero/adtechsdk/domain/usecase/GetSettingsUseCase;Lcom/deliveryhero/adtechsdk/domain/usecase/FireTrackingUseCase;Lcom/deliveryhero/adtechsdk/domain/usecase/SendDebuggerMessageUseCase;)V", "Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "trackerType", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "executeTracker", "(Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "settings", "", "messageType", "", "data", "sendDebuggerMessage", "(Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Ljava/lang/String;Ljava/util/Map;)V", "", "results", "mergeTrackingResults", "(Ljava/util/List;)Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "presentationMode", "track", "(Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;)V", "trackWithResult", "(Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "Ldl/G;", "Lcom/deliveryhero/adtechsdk/domain/usecase/GetSettingsUseCase;", "Lcom/deliveryhero/adtechsdk/domain/usecase/FireTrackingUseCase;", "Lcom/deliveryhero/adtechsdk/domain/usecase/SendDebuggerMessageUseCase;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InternalAdTracker {
    private final Creative creative;
    private final FireTrackingUseCase fireTrackingUseCase;
    private final GetSettingsUseCase getSettingsUseCase;
    private final G sdkScope;
    private final SendDebuggerMessageUseCase sendDebuggerMessageUseCase;

    public InternalAdTracker(Creative creative, G sdkScope, GetSettingsUseCase getSettingsUseCase, FireTrackingUseCase fireTrackingUseCase, SendDebuggerMessageUseCase sendDebuggerMessageUseCase) {
        Intrinsics.d(creative, "creative");
        Intrinsics.d(sdkScope, "sdkScope");
        Intrinsics.d(getSettingsUseCase, "getSettingsUseCase");
        Intrinsics.d(fireTrackingUseCase, "fireTrackingUseCase");
        Intrinsics.d(sendDebuggerMessageUseCase, "sendDebuggerMessageUseCase");
        this.creative = creative;
        this.sdkScope = sdkScope;
        this.getSettingsUseCase = getSettingsUseCase;
        this.fireTrackingUseCase = fireTrackingUseCase;
        this.sendDebuggerMessageUseCase = sendDebuggerMessageUseCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeTracker(com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType r11, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<kotlin.Unit>> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.deliveryhero.adtechsdk.tracker.InternalAdTracker$executeTracker$1
            if (r0 == 0) goto L13
            r0 = r12
            com.deliveryhero.adtechsdk.tracker.InternalAdTracker$executeTracker$1 r0 = (com.deliveryhero.adtechsdk.tracker.InternalAdTracker$executeTracker$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.tracker.InternalAdTracker$executeTracker$1 r0 = new com.deliveryhero.adtechsdk.tracker.InternalAdTracker$executeTracker$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r11 = r0.L$1
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r11 = (com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings) r11
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType r0 = (com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType) r0
            kotlin.ResultKt.a(r12)
            r4 = r10
            goto L69
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            kotlin.ResultKt.a(r12)
            com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase r12 = r10.getSettingsUseCase
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r5 = r12.invoke()
            boolean r12 = r5.isDebuggerEnabled()
            if (r12 == 0) goto L55
            java.lang.String r6 = r11.name()
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r10
            sendDebuggerMessage$default(r4, r5, r6, r7, r8, r9)
            goto L56
        L55:
            r4 = r10
        L56:
            com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase r12 = r4.fireTrackingUseCase
            com.deliveryhero.adtechsdk.domain.model.Creative r2 = r4.creative
            r0.L$0 = r11
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r12 = r12.invoke(r2, r11, r0)
            if (r12 != r1) goto L67
            return r1
        L67:
            r0 = r11
            r11 = r5
        L69:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r12 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r12
            B.a r1 = new B.a
            r2 = 15
            r1.<init>(r11, r10, r0, r2)
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r11 = r12.onFailure(r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.tracker.InternalAdTracker.executeTracker(com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeTracker$lambda$0(AdtechSDKSettings adtechSDKSettings, InternalAdTracker internalAdTracker, InternalAdTrackerType internalAdTrackerType, AdtechSDKError it) {
        Intrinsics.d(it, "it");
        if (adtechSDKSettings.isDebuggerEnabled()) {
            internalAdTracker.sendDebuggerMessage(adtechSDKSettings, internalAdTrackerType.getErrorName(), z.m(new Pair("message", it.getMessage())));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdtechResult<Unit> mergeTrackingResults(List<? extends AdtechResult<Unit>> results) {
        int collectionSizeOrDefault;
        ArrayList arrayList = new ArrayList();
        for (Object obj : results) {
            if (obj instanceof AdtechResult.Failure) {
                arrayList.add(obj);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AdtechResult.Failure) it.next()).getError());
        }
        return !arrayList2.isEmpty() ? new AdtechResult.Failure(new AdtechSDKError.AggregatedError(arrayList2)) : new AdtechResult.Success(Unit.INSTANCE);
    }

    private final void sendDebuggerMessage(AdtechSDKSettings settings, String messageType, Map<String, String> data) {
        J.x(this.sdkScope, null, null, new InternalAdTracker$sendDebuggerMessage$1(this, new DebuggerMessage(this.creative.getCreativeUuid(), new Date(), messageType, data), settings, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendDebuggerMessage$default(InternalAdTracker internalAdTracker, AdtechSDKSettings adtechSDKSettings, String str, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = null;
        }
        internalAdTracker.sendDebuggerMessage(adtechSDKSettings, str, map);
    }

    public final void track(InternalAdTrackerType trackerType, PresentationMode presentationMode) {
        Intrinsics.d(trackerType, "trackerType");
        Intrinsics.d(presentationMode, "presentationMode");
        J.x(this.sdkScope, null, null, new InternalAdTracker$track$1(this, trackerType, presentationMode, null), 3);
    }

    public final Object trackWithResult(InternalAdTrackerType internalAdTrackerType, PresentationMode presentationMode, Continuation<? super AdtechResult<Unit>> continuation) {
        return J.k(new InternalAdTracker$trackWithResult$2(internalAdTrackerType, this, presentationMode, null), continuation);
    }
}
