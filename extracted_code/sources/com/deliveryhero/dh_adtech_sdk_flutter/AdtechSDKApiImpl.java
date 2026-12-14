package com.deliveryhero.dh_adtech_sdk_flutter;

import android.content.Context;
import com.deliveryhero.adtechsdk.AdtechSDK;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdOptions;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdRequestParameters;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdTrackerType;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKLoggerApi;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.BackoffOptions;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.Creative;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.PlatformSDKSettings;
import com.deliveryhero.dh_adtech_sdk_flutter.logger.AdtechSDKLoggerAdapter;
import dl.G;
import dl.J;
import dl.W;
import il.o;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kl.C4061e;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010\u001fJ\u0017\u0010%\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\"J\u001f\u0010)\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J9\u0010.\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0018\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180,\u0012\u0004\u0012\u00020\u00180+H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u0010\"JE\u00104\u001a\u00020\u00182\u0006\u00101\u001a\u00020\f2\f\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00112\u001e\u0010-\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110,\u0012\u0004\u0012\u00020\u00180+H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u0004\u0018\u00010\r2\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u00107JM\u0010<\u001a\u00020\u00182\u0006\u00109\u001a\u0002082\f\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00112\u0006\u0010;\u001a\u00020:2\u001e\u0010-\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110,\u0012\u0004\u0012\u00020\u00180+H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010\u001fJ\r\u0010?\u001a\u00020\u0018¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010AR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010BR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010CR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010DR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/AdtechSDKApiImpl;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKApi;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/DisplayAdProvider;", "Landroid/content/Context;", "context", "Ldl/G;", "coroutineScope", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKLoggerApi;", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/dh_adtech_sdk_flutter/SDKFactory;", "sdkFactory", "", "", "Lcom/deliveryhero/adtechsdk/DisplayAd;", "displayAds", "<init>", "(Landroid/content/Context;Ldl/G;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKLoggerApi;Lcom/deliveryhero/dh_adtech_sdk_flutter/SDKFactory;Ljava/util/Map;)V", "", "ads", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/Creative;", "createFlutterCreatives", "(Ljava/util/List;)Ljava/util/List;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/PlatformSDKSettings;", "settings", "", "init", "(Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/PlatformSDKSettings;)V", "", "bindToSharedInstance", "()Z", "getGlobalEntityId", "()Ljava/lang/String;", "globalEntityId", "setGlobalEntityId", "(Ljava/lang/String;)V", "getLocale", "locale", "setLocale", "instanceId", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdTrackerType;", "trackerType", "track", "(Ljava/lang/String;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdTrackerType;)V", "Lkotlin/Function1;", "Lkotlin/Result;", "callback", "trackWithResult", "(Ljava/lang/String;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdTrackerType;Lkotlin/jvm/functions/Function1;)V", "disposeDisplayAd", "jsonString", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptions;", "adOptions", "getCreativesFromJson", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getDisplayAd", "(Ljava/lang/String;)Lcom/deliveryhero/adtechsdk/DisplayAd;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdRequestParameters;", "params", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/BackoffOptions;", "backoffOptions", "getCreatives", "(Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdRequestParameters;Ljava/util/List;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/BackoffOptions;Lkotlin/jvm/functions/Function1;)V", "getSdkVersion", "disposeDisplayAds", "()V", "Landroid/content/Context;", "Ldl/G;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKLoggerApi;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/SDKFactory;", "Ljava/util/Map;", "Lcom/deliveryhero/adtechsdk/AdtechSDK;", SentryBaseEvent.JsonKeys.SDK, "Lcom/deliveryhero/adtechsdk/AdtechSDK;", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdtechSDKApiImpl implements AdtechSDKApi, DisplayAdProvider {
    private final Context context;
    private final G coroutineScope;
    private final Map<String, DisplayAd> displayAds;
    private final AdtechSDKLoggerApi logger;
    private AdtechSDK sdk;
    private final SDKFactory sdkFactory;

    public AdtechSDKApiImpl(Context context, G coroutineScope, AdtechSDKLoggerApi logger, SDKFactory sdkFactory, Map<String, DisplayAd> displayAds) {
        Intrinsics.d(context, "context");
        Intrinsics.d(coroutineScope, "coroutineScope");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(sdkFactory, "sdkFactory");
        Intrinsics.d(displayAds, "displayAds");
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.logger = logger;
        this.sdkFactory = sdkFactory;
        this.displayAds = displayAds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Creative> createFlutterCreatives(List<? extends DisplayAd> ads) {
        int collectionSizeOrDefault;
        List<? extends DisplayAd> list = ads;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (DisplayAd displayAd : list) {
            String uuid = UUID.randomUUID().toString();
            Intrinsics.c(uuid, "toString(...)");
            this.displayAds.put(uuid, displayAd);
            arrayList.add(ExtensionsKt.toFlutterCreative(displayAd.getCreative(), uuid));
        }
        return arrayList;
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public boolean bindToSharedInstance() {
        AdtechSDK shared = this.sdkFactory.shared();
        if (shared == null) {
            return false;
        }
        this.sdk = shared;
        return true;
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public void disposeDisplayAd(String instanceId) {
        Intrinsics.d(instanceId, "instanceId");
        DisplayAd remove = this.displayAds.remove(instanceId);
        if (remove != null) {
            remove.dispose();
        }
    }

    public final void disposeDisplayAds() {
        Iterator<DisplayAd> it = this.displayAds.values().iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.displayAds.clear();
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public void getCreatives(AdRequestParameters params, List<AdOptions> adOptions, BackoffOptions backoffOptions, Function1<? super Result<? extends List<Creative>>, Unit> callback) {
        Intrinsics.d(params, "params");
        Intrinsics.d(adOptions, "adOptions");
        Intrinsics.d(backoffOptions, "backoffOptions");
        Intrinsics.d(callback, "callback");
        G g8 = this.coroutineScope;
        C4061e c4061e = W.f42970a;
        J.x(g8, o.f47249a, null, new AdtechSDKApiImpl$getCreatives$1(this, params, backoffOptions, adOptions, callback, null), 2);
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public void getCreativesFromJson(String jsonString, List<AdOptions> adOptions, Function1<? super Result<? extends List<Creative>>, Unit> callback) {
        Intrinsics.d(jsonString, "jsonString");
        Intrinsics.d(adOptions, "adOptions");
        Intrinsics.d(callback, "callback");
        G g8 = this.coroutineScope;
        C4061e c4061e = W.f42970a;
        J.x(g8, o.f47249a, null, new AdtechSDKApiImpl$getCreativesFromJson$1(this, jsonString, adOptions, callback, null), 2);
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.DisplayAdProvider
    public DisplayAd getDisplayAd(String instanceId) {
        Intrinsics.d(instanceId, "instanceId");
        return this.displayAds.get(instanceId);
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public String getGlobalEntityId() {
        AdtechSDK adtechSDK = this.sdk;
        if (adtechSDK != null) {
            return adtechSDK.getGlobalEntityId();
        }
        Intrinsics.k(SentryBaseEvent.JsonKeys.SDK);
        throw null;
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public String getLocale() {
        AdtechSDK adtechSDK = this.sdk;
        if (adtechSDK != null) {
            return adtechSDK.getLocale();
        }
        Intrinsics.k(SentryBaseEvent.JsonKeys.SDK);
        throw null;
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public String getSdkVersion() {
        return AdtechSDK.INSTANCE.getVersion();
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public void init(PlatformSDKSettings settings) {
        Intrinsics.d(settings, "settings");
        this.sdk = this.sdkFactory.create(ExtensionsKt.toNativeAdtechSDKSettings(settings), new AdtechSDKLoggerAdapter(this.coroutineScope, this.logger), this.context);
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public void setGlobalEntityId(String globalEntityId) {
        Intrinsics.d(globalEntityId, "globalEntityId");
        AdtechSDK adtechSDK = this.sdk;
        if (adtechSDK != null) {
            adtechSDK.setGlobalEntityId(globalEntityId);
        } else {
            Intrinsics.k(SentryBaseEvent.JsonKeys.SDK);
            throw null;
        }
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public void setLocale(String locale) {
        Intrinsics.d(locale, "locale");
        AdtechSDK adtechSDK = this.sdk;
        if (adtechSDK != null) {
            adtechSDK.setLocale(locale);
        } else {
            Intrinsics.k(SentryBaseEvent.JsonKeys.SDK);
            throw null;
        }
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public void track(String instanceId, AdTrackerType trackerType) {
        Intrinsics.d(instanceId, "instanceId");
        Intrinsics.d(trackerType, "trackerType");
        DisplayAd displayAd = this.displayAds.get(instanceId);
        if (displayAd != null) {
            displayAd.track(ExtensionsKt.toNativeAdTrackerType(trackerType));
        }
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi
    public void trackWithResult(String instanceId, AdTrackerType trackerType, Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.d(instanceId, "instanceId");
        Intrinsics.d(trackerType, "trackerType");
        Intrinsics.d(callback, "callback");
        DisplayAd displayAd = this.displayAds.get(instanceId);
        if (displayAd == null) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new DisplayAdDisposedException()))));
        } else {
            G g8 = this.coroutineScope;
            C4061e c4061e = W.f42970a;
            J.x(g8, o.f47249a, null, new AdtechSDKApiImpl$trackWithResult$1(displayAd, trackerType, callback, null), 2);
        }
    }

    public /* synthetic */ AdtechSDKApiImpl(Context context, G g8, AdtechSDKLoggerApi adtechSDKLoggerApi, SDKFactory sDKFactory, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, g8, adtechSDKLoggerApi, (i10 & 8) != 0 ? new SDKFactory() : sDKFactory, (i10 & 16) != 0 ? new LinkedHashMap() : map);
    }
}
