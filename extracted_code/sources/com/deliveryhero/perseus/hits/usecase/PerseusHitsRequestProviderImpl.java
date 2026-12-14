package com.deliveryhero.perseus.hits.usecase;

import A.B;
import android.os.Build;
import com.deliveryhero.perseus.Consent;
import com.deliveryhero.perseus.common.TimeHelperKt;
import com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider;
import com.deliveryhero.perseus.core.session.AppSessionManager;
import com.deliveryhero.perseus.core.session.ClientIdProvider;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceItem;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import com.deliveryhero.perseus.data.local.db.entity.HitEventFactory;
import com.deliveryhero.perseus.data.remote.api.model.HitDetails;
import com.deliveryhero.perseus.data.remote.api.model.HitsRequest;
import com.deliveryhero.perseus.utils.EcommerceComponentsJsonSerializer;
import com.deliveryhero.perseus.utils.EcommerceItemsJsonSerializer;
import com.deliveryhero.perseus.utils.EventVariablesJsonSerializer;
import com.deliveryhero.perseus.utils.Provider;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0096@¢\u0006\u0002\u0010\u0014JB\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00122\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0012H\u0096@¢\u0006\u0002\u0010\u001cJD\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00122\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0012H\u0002J\u0010\u0010!\u001a\u0004\u0018\u00010\"*\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProviderImpl;", "Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProvider;", "appSessionManager", "Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "clientIdProvider", "Lcom/deliveryhero/perseus/core/session/ClientIdProvider;", "deviceInfoProvider", "Lcom/deliveryhero/perseus/core/deviceinfo/DeviceInfoProvider;", "factory", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEventFactory;", "clock", "Lcom/deliveryhero/perseus/utils/Provider;", "Ljava/util/Calendar;", "<init>", "(Lcom/deliveryhero/perseus/core/session/AppSessionManager;Lcom/deliveryhero/perseus/core/session/ClientIdProvider;Lcom/deliveryhero/perseus/core/deviceinfo/DeviceInfoProvider;Lcom/deliveryhero/perseus/data/local/db/entity/HitEventFactory;Lcom/deliveryhero/perseus/utils/Provider;)V", "provideRequestParams", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;", "hits", "", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "params", "", "", "ecommerceItems", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "ecommerceComponents", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createHitDetails", "Lcom/deliveryhero/perseus/data/remote/api/model/HitDetails;", "hitEvent", "eventVariables", "fromStringRepresentation", "Lcom/deliveryhero/perseus/Consent;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusHitsRequestProviderImpl implements PerseusHitsRequestProvider {
    private final AppSessionManager appSessionManager;
    private final ClientIdProvider clientIdProvider;
    private final Provider<Calendar> clock;
    private final DeviceInfoProvider deviceInfoProvider;
    private final HitEventFactory factory;

    public PerseusHitsRequestProviderImpl(AppSessionManager appSessionManager, ClientIdProvider clientIdProvider, DeviceInfoProvider deviceInfoProvider, HitEventFactory factory, Provider<Calendar> clock) {
        Intrinsics.d(appSessionManager, "appSessionManager");
        Intrinsics.d(clientIdProvider, "clientIdProvider");
        Intrinsics.d(deviceInfoProvider, "deviceInfoProvider");
        Intrinsics.d(factory, "factory");
        Intrinsics.d(clock, "clock");
        this.appSessionManager = appSessionManager;
        this.clientIdProvider = clientIdProvider;
        this.deviceInfoProvider = deviceInfoProvider;
        this.factory = factory;
        this.clock = clock;
    }

    private final HitDetails createHitDetails(HitEvent hitEvent, Map<String, String> eventVariables, List<EcommerceItem> ecommerceItems, List<EcommerceComponent> ecommerceComponents) {
        String payloadTimeStamp = hitEvent.getPayloadTimeStamp();
        String createTimeStamp = TimeHelperKt.createTimeStamp(this.clock.get());
        String country = hitEvent.getCountry();
        String advertisingId = hitEvent.getAdvertisingId();
        String appId = hitEvent.getAppId();
        String appName = hitEvent.getAppName();
        String appVersionCode = hitEvent.getAppVersionCode();
        String adjustId = hitEvent.getAdjustId();
        int i10 = Build.VERSION.SDK_INT;
        String str = Build.BRAND;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(".");
        sb2.append(str);
        sb2.append(".");
        sb2.append(str2);
        String q5 = B.q(sb2, ".", str3);
        String userId = hitEvent.getUserId();
        String uaId = hitEvent.getUaId();
        String clientId = hitEvent.getClientId();
        String sessionId = hitEvent.getSessionId();
        String sdkVersionName = hitEvent.getSdkVersionName();
        String globalEntityId = hitEvent.getGlobalEntityId();
        String globalEntityId2 = (globalEntityId == null || globalEntityId.length() == 0) ? null : hitEvent.getGlobalEntityId();
        String consent = hitEvent.getConsent();
        Consent fromStringRepresentation = consent != null ? fromStringRepresentation(consent) : null;
        Long valueOf = hitEvent.getSessionOffset() != 0 ? Long.valueOf(hitEvent.getSessionOffset()) : null;
        Consent consent2 = fromStringRepresentation;
        String deviceInfo = this.deviceInfoProvider.getDeviceInfo();
        String operatingSystemVersion = this.deviceInfoProvider.getOperatingSystemVersion();
        String screenResolution = this.deviceInfoProvider.getScreenResolution();
        String marketingName = this.deviceInfoProvider.getMarketingName();
        String deviceModel = this.deviceInfoProvider.getDeviceModel();
        String deviceBrand = this.deviceInfoProvider.getDeviceBrand();
        String deviceLanguage = this.deviceInfoProvider.getDeviceLanguage();
        boolean isDebug = hitEvent.isDebug();
        String appBuildVersion = hitEvent.getAppBuildVersion();
        String rechargeTo = hitEvent.getRechargeTo();
        String firebaseInstanceId = hitEvent.getFirebaseInstanceId();
        if (firebaseInstanceId == null) {
            firebaseInstanceId = "";
        }
        return new HitDetails("Android", payloadTimeStamp, createTimeStamp, country, advertisingId, appId, appName, appVersionCode, adjustId, q5, userId, uaId, clientId, sessionId, sdkVersionName, globalEntityId2, consent2, valueOf, deviceInfo, operatingSystemVersion, screenResolution, marketingName, deviceModel, deviceBrand, deviceLanguage, eventVariables, ecommerceItems, ecommerceComponents, isDebug, appBuildVersion, rechargeTo, firebaseInstanceId, null, 0, 1, null);
    }

    private final Consent fromStringRepresentation(String str) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        Iterator it = ArraysKt.o(Consent.values()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Consent) next).getStringRepresentation(), str)) {
                obj = next;
                break;
            }
        }
        return (Consent) obj;
    }

    @Override // com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProvider
    public Object provideRequestParams(List<HitEvent> list, Continuation<? super HitsRequest> continuation) {
        ArrayList arrayList = new ArrayList();
        for (HitEvent hitEvent : list) {
            arrayList.add(createHitDetails(hitEvent, EventVariablesJsonSerializer.INSTANCE.fromJson(hitEvent.getEventVariables()), EcommerceItemsJsonSerializer.INSTANCE.fromJson(hitEvent.getEcommerceItems()), EcommerceComponentsJsonSerializer.INSTANCE.fromJson(hitEvent.getEcommerceComponents())));
        }
        return new HitsRequest(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object provideRequestParams(java.util.Map<java.lang.String, java.lang.String> r10, java.util.List<com.deliveryhero.perseus.data.local.db.entity.EcommerceItem> r11, java.util.List<com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent> r12, kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.data.remote.api.model.HitsRequest> r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl$provideRequestParams$3
            if (r0 == 0) goto L14
            r0 = r13
            com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl$provideRequestParams$3 r0 = (com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl$provideRequestParams$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r8 = r0
            goto L1a
        L14:
            com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl$provideRequestParams$3 r0 = new com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl$provideRequestParams$3
            r0.<init>(r9, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r8.result
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L63
            if (r1 == r3) goto L4b
            if (r1 != r2) goto L43
            java.lang.Object r10 = r8.L$4
            com.deliveryhero.perseus.PerseusParamsConfig r10 = (com.deliveryhero.perseus.PerseusParamsConfig) r10
            java.lang.Object r10 = r8.L$3
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r8.L$2
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r8.L$1
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r0 = r8.L$0
            java.util.Map r0 = (java.util.Map) r0
            kotlin.ResultKt.a(r13)
            goto La6
        L43:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L4b:
            java.lang.Object r10 = r8.L$3
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r8.L$2
            r12 = r11
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r11 = r8.L$1
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r1 = r8.L$0
            java.util.Map r1 = (java.util.Map) r1
            kotlin.ResultKt.a(r13)
            r5 = r1
        L60:
            r6 = r11
            r7 = r12
            goto L86
        L63:
            kotlin.ResultKt.a(r13)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            com.deliveryhero.perseus.di.CoreModule r1 = com.deliveryhero.perseus.di.CoreModule.INSTANCE
            com.deliveryhero.perseus.core.config.PerseusConfigProvider r1 = r1.getPerseusConfigProvider()
            r8.L$0 = r10
            r8.L$1 = r11
            r8.L$2 = r12
            r8.L$3 = r13
            r8.label = r3
            java.lang.Object r1 = r1.getConfig(r8)
            if (r1 != r0) goto L82
            goto La2
        L82:
            r5 = r10
            r10 = r13
            r13 = r1
            goto L60
        L86:
            com.deliveryhero.perseus.PerseusParamsConfig r13 = (com.deliveryhero.perseus.PerseusParamsConfig) r13
            com.deliveryhero.perseus.data.local.db.entity.HitEventFactory r1 = r9.factory
            com.deliveryhero.perseus.core.session.AppSessionManager r3 = r9.appSessionManager
            com.deliveryhero.perseus.core.session.ClientIdProvider r4 = r9.clientIdProvider
            r8.L$0 = r5
            r8.L$1 = r6
            r8.L$2 = r7
            r8.L$3 = r10
            r11 = 0
            r8.L$4 = r11
            r8.label = r2
            r2 = r13
            java.lang.Object r13 = r1.createEventHit(r2, r3, r4, r5, r6, r7, r8)
            if (r13 != r0) goto La3
        La2:
            return r0
        La3:
            r0 = r5
            r12 = r6
            r11 = r7
        La6:
            com.deliveryhero.perseus.data.local.db.entity.HitEvent r13 = (com.deliveryhero.perseus.data.local.db.entity.HitEvent) r13
            com.deliveryhero.perseus.data.remote.api.model.HitDetails r11 = r9.createHitDetails(r13, r0, r12, r11)
            r10.add(r11)
            com.deliveryhero.perseus.data.remote.api.model.HitsRequest r11 = new com.deliveryhero.perseus.data.remote.api.model.HitsRequest
            r11.<init>(r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl.provideRequestParams(java.util.Map, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
