package com.adjust.sdk.flutter;

import Oh.b;
import Ph.a;
import Sh.q;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAdRevenue;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.AdjustDeeplink;
import com.adjust.sdk.AdjustEvent;
import com.adjust.sdk.AdjustPlayStorePurchase;
import com.adjust.sdk.AdjustRemoteTrigger;
import com.adjust.sdk.AdjustStoreInfo;
import com.adjust.sdk.AdjustTestOptions;
import com.adjust.sdk.AdjustThirdPartySharing;
import com.adjust.sdk.Constants;
import com.adjust.sdk.LogLevel;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.C4782a;
import s5.C4783b;
import s5.c;
import s5.e;
import s5.f;
import s5.g;
import s5.h;
import s5.i;
import s5.j;
import s5.k;
import s5.l;
import s5.m;
import s5.n;
import s5.o;
import s5.p;
import s5.r;
import s5.s;

/* loaded from: classes.dex */
public class AdjustSdk implements b, d, a, q {
    private static String DIRECT_DEEPLINK_CALLBACK_NAME = "adj-direct-deeplink";
    private static String TAG = "AdjustBridge";
    private static boolean isDeferredDeeplinkOpeningEnabled = true;
    private ActivityPluginBinding activityPluginBinding;
    private Context applicationContext;
    private MethodChannel channel;
    private boolean isSdkInitialized = false;
    private final ArrayList<HashMap<String, String>> cachedDirectDeeplinks = new ArrayList<>();

    private void addGlobalCallbackParameter(MethodCall methodCall, MethodChannel.Result result) {
        String str;
        String str2;
        if (methodCall.b("key") && methodCall.b(AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
            str2 = (String) methodCall.a("key");
            str = (String) methodCall.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        } else {
            str = null;
            str2 = null;
        }
        Adjust.addGlobalCallbackParameter(str2, str);
        result.success(null);
    }

    private void addGlobalPartnerParameter(MethodCall methodCall, MethodChannel.Result result) {
        String str;
        String str2;
        if (methodCall.b("key") && methodCall.b(AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
            str2 = (String) methodCall.a("key");
            str = (String) methodCall.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        } else {
            str = null;
            str2 = null;
        }
        Adjust.addGlobalPartnerParameter(str2, str);
        result.success(null);
    }

    private void detachFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.activityPluginBinding;
        if (activityPluginBinding != null) {
            activityPluginBinding.f(this);
            this.activityPluginBinding = null;
        }
    }

    private void disable(MethodChannel.Result result) {
        Adjust.disable();
        result.success(null);
    }

    private void disableCoppaComplianceInDelay(MethodCall methodCall, MethodChannel.Result result) {
        Adjust.disableCoppaComplianceInDelay();
    }

    private void disablePlayStoreKidsComplianceInDelay(MethodCall methodCall, MethodChannel.Result result) {
        Adjust.disablePlayStoreKidsComplianceInDelay();
    }

    private void dispatchOrCacheDirectDeeplink(Uri uri, Uri uri2) {
        MethodChannel methodChannel;
        if (uri == null) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(Constants.DEEPLINK, uri.toString());
        if (uri2 != null) {
            hashMap.put(Constants.REFERRER, uri2.toString());
        }
        if (!this.isSdkInitialized || (methodChannel = this.channel) == null) {
            this.cachedDirectDeeplinks.add(hashMap);
        } else {
            methodChannel.a(DIRECT_DEEPLINK_CALLBACK_NAME, hashMap, null);
        }
    }

    private void enable(MethodChannel.Result result) {
        Adjust.enable();
        result.success(null);
    }

    private void enableCoppaComplianceInDelay(MethodCall methodCall, MethodChannel.Result result) {
        Adjust.enableCoppaComplianceInDelay();
    }

    private void enablePlayStoreKidsComplianceInDelay(MethodCall methodCall, MethodChannel.Result result) {
        Adjust.enablePlayStoreKidsComplianceInDelay();
    }

    private void endFirstSessionDelay(MethodCall methodCall, MethodChannel.Result result) {
        Adjust.endFirstSessionDelay();
    }

    private void flushCachedDirectDeeplinks() {
        if (!this.isSdkInitialized || this.channel == null || this.cachedDirectDeeplinks.isEmpty()) {
            return;
        }
        Iterator<HashMap<String, String>> it = this.cachedDirectDeeplinks.iterator();
        while (it.hasNext()) {
            this.channel.a(DIRECT_DEEPLINK_CALLBACK_NAME, it.next(), null);
        }
        this.cachedDirectDeeplinks.clear();
    }

    private void gdprForgetMe(MethodChannel.Result result) {
        Adjust.gdprForgetMe(this.applicationContext);
        result.success(null);
    }

    private void getAdid(MethodChannel.Result result) {
        Adjust.getAdid(new C4782a(result));
    }

    private void getAdidWithTimeout(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.f47338b;
        if (map == null || !map.containsKey("timeoutInMilliseconds")) {
            result.error("INVALID_ARGUMENT", "timeoutInMilliseconds is required", null);
            return;
        }
        try {
            Adjust.getAdidWithTimeout(this.applicationContext, Long.parseLong(map.get("timeoutInMilliseconds").toString()), new C4783b(result));
        } catch (NumberFormatException unused) {
            result.error("INVALID_ARGUMENT", "timeoutInMilliseconds must be a valid number", null);
        }
    }

    private void getAmazonAdId(MethodChannel.Result result) {
        Adjust.getAmazonAdId(this.applicationContext, new j(result));
    }

    private void getAppTrackingAuthorizationStatus(MethodCall methodCall, MethodChannel.Result result) {
        result.success(-1);
    }

    private void getAttribution(MethodChannel.Result result) {
        Adjust.getAttribution(new c(result));
    }

    private void getAttributionWithTimeout(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.f47338b;
        if (map == null || !map.containsKey("timeoutInMilliseconds")) {
            result.error("INVALID_ARGUMENT", "timeoutInMilliseconds is required", null);
            return;
        }
        try {
            Adjust.getAttributionWithTimeout(this.applicationContext, Long.parseLong(map.get("timeoutInMilliseconds").toString()), new s5.d(result));
        } catch (NumberFormatException unused) {
            result.error("INVALID_ARGUMENT", "timeoutInMilliseconds must be a valid number", null);
        }
    }

    private void getGoogleAdId(MethodChannel.Result result) {
        Adjust.getGoogleAdId(this.applicationContext, new i(result));
    }

    private void getIdfa(MethodChannel.Result result) {
        result.success("Error. No getIdfa on Android platform!");
    }

    private void getIdfv(MethodChannel.Result result) {
        result.success("Error. No getIdfv on Android platform!");
    }

    private void getLastDeeplink(MethodChannel.Result result) {
        Adjust.getLastDeeplink(this.applicationContext, new e(result));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, String> getRemoteTriggerMap(AdjustRemoteTrigger adjustRemoteTrigger) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (adjustRemoteTrigger == null) {
            hashMap.put("label", "");
            hashMap.put("payloadJson", "{}");
            return hashMap;
        }
        hashMap.put("label", adjustRemoteTrigger.getLabel() != null ? adjustRemoteTrigger.getLabel() : "");
        hashMap.put("payloadJson", adjustRemoteTrigger.getPayload() != null ? adjustRemoteTrigger.getPayload().toString() : "{}");
        return hashMap;
    }

    private void getSdkVersion(MethodChannel.Result result) {
        Adjust.getSdkVersion(new f(result));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void initSdk(MethodCall methodCall, MethodChannel.Result result) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Map map = (Map) methodCall.f47338b;
        if (map == null) {
            return;
        }
        AdjustConfig adjustConfig = new AdjustConfig(this.applicationContext, map.containsKey("appToken") ? (String) map.get("appToken") : null, map.containsKey(SentryBaseEvent.JsonKeys.ENVIRONMENT) ? (String) map.get(SentryBaseEvent.JsonKeys.ENVIRONMENT) : null, map.containsKey("logLevel") && (str9 = (String) map.get("logLevel")) != null && str9.equals("suppress"));
        if (map.containsKey("sdkPrefix")) {
            adjustConfig.setSdkPrefix((String) map.get("sdkPrefix"));
        }
        if (map.containsKey("logLevel") && (str8 = (String) map.get("logLevel")) != null) {
            switch (str8.hashCode()) {
                case -1663129931:
                    if (str8.equals("suppress")) {
                        adjustConfig.setLogLevel(LogLevel.SUPPRESS);
                        break;
                    }
                    adjustConfig.setLogLevel(LogLevel.INFO);
                    break;
                case -1408208058:
                    if (str8.equals("assert")) {
                        adjustConfig.setLogLevel(LogLevel.ASSERT);
                        break;
                    }
                    adjustConfig.setLogLevel(LogLevel.INFO);
                    break;
                case 3237038:
                    str8.equals("info");
                    adjustConfig.setLogLevel(LogLevel.INFO);
                    break;
                case 3641990:
                    if (str8.equals("warn")) {
                        adjustConfig.setLogLevel(LogLevel.WARN);
                        break;
                    }
                    adjustConfig.setLogLevel(LogLevel.INFO);
                    break;
                case 95458899:
                    if (str8.equals("debug")) {
                        adjustConfig.setLogLevel(LogLevel.DEBUG);
                        break;
                    }
                    adjustConfig.setLogLevel(LogLevel.INFO);
                    break;
                case 96784904:
                    if (str8.equals(UiComponentContainer.RESULT_ERROR)) {
                        adjustConfig.setLogLevel(LogLevel.ERROR);
                        break;
                    }
                    adjustConfig.setLogLevel(LogLevel.INFO);
                    break;
                case 351107458:
                    if (str8.equals("verbose")) {
                        adjustConfig.setLogLevel(LogLevel.VERBOSE);
                        break;
                    }
                    adjustConfig.setLogLevel(LogLevel.INFO);
                    break;
                default:
                    adjustConfig.setLogLevel(LogLevel.INFO);
                    break;
            }
        }
        if (map.containsKey("isFirstSessionDelayEnabled") && Boolean.parseBoolean((String) map.get("isFirstSessionDelayEnabled"))) {
            adjustConfig.enableFirstSessionDelay();
        }
        if (map.containsKey("isCoppaComplianceEnabled") && Boolean.parseBoolean((String) map.get("isCoppaComplianceEnabled"))) {
            adjustConfig.enableCoppaCompliance();
        }
        if (map.containsKey("isPlayStoreKidsComplianceEnabled") && Boolean.parseBoolean((String) map.get("isPlayStoreKidsComplianceEnabled"))) {
            adjustConfig.enablePlayStoreKidsCompliance();
        }
        if (map.containsKey("isDeviceIdsReadingOnceEnabled") && Boolean.parseBoolean((String) map.get("isDeviceIdsReadingOnceEnabled"))) {
            adjustConfig.enableDeviceIdsReadingOnce();
        }
        if (map.containsKey("isAppSetIdReadingEnabled") && !Boolean.parseBoolean((String) map.get("isAppSetIdReadingEnabled"))) {
            adjustConfig.disableAppSetIdReading();
        }
        if (map.containsKey("eventDeduplicationIdsMaxSize")) {
            try {
                Integer valueOf = Integer.valueOf((String) map.get("eventDeduplicationIdsMaxSize"));
                valueOf.getClass();
                adjustConfig.setEventDeduplicationIdsMaxSize(valueOf);
            } catch (Exception unused) {
            }
        }
        if (map.containsKey("storeInfo")) {
            try {
                JSONObject jSONObject = new JSONObject((String) map.get("storeInfo"));
                if (jSONObject.has("storeName") && !jSONObject.isNull("storeName")) {
                    AdjustStoreInfo adjustStoreInfo = new AdjustStoreInfo(jSONObject.getString("storeName"));
                    if (jSONObject.has("storeAppId") && !jSONObject.isNull("storeAppId")) {
                        adjustStoreInfo.setStoreAppId(jSONObject.getString("storeAppId"));
                    }
                    adjustConfig.setStoreInfo(adjustStoreInfo);
                }
            } catch (JSONException unused2) {
            }
        }
        if (map.containsKey("urlStrategyDomains") && map.containsKey("useSubdomains") && map.containsKey("isDataResidency")) {
            try {
                JSONArray jSONArray = new JSONArray((String) map.get("urlStrategyDomains"));
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    arrayList.add((String) jSONArray.get(i10));
                }
                adjustConfig.setUrlStrategy(arrayList, Boolean.parseBoolean((String) map.get("useSubdomains")), Boolean.parseBoolean((String) map.get("isDataResidency")));
            } catch (JSONException unused3) {
            }
        }
        if (map.containsKey("processName")) {
            adjustConfig.setProcessName((String) map.get("processName"));
        }
        if (map.containsKey("defaultTracker")) {
            adjustConfig.setDefaultTracker((String) map.get("defaultTracker"));
        }
        if (map.containsKey("externalDeviceId")) {
            adjustConfig.setExternalDeviceId((String) map.get("externalDeviceId"));
        }
        if (map.containsKey("preinstallFilePath")) {
            adjustConfig.setPreinstallFilePath((String) map.get("preinstallFilePath"));
        }
        if (map.containsKey("fbAppId")) {
            adjustConfig.setFbAppId((String) map.get("fbAppId"));
        }
        if (map.containsKey("isSendingInBackgroundEnabled") && Boolean.parseBoolean((String) map.get("isSendingInBackgroundEnabled"))) {
            adjustConfig.enableSendingInBackground();
        }
        if (map.containsKey("isCostDataInAttributionEnabled") && Boolean.parseBoolean((String) map.get("isCostDataInAttributionEnabled"))) {
            adjustConfig.enableCostDataInAttribution();
        }
        if (map.containsKey("isPreinstallTrackingEnabled") && Boolean.parseBoolean((String) map.get("isPreinstallTrackingEnabled"))) {
            adjustConfig.enablePreinstallTracking();
        }
        if (map.containsKey("isDeferredDeeplinkOpeningEnabled")) {
            isDeferredDeeplinkOpeningEnabled = ((String) map.get("isDeferredDeeplinkOpeningEnabled")).equals("true");
        }
        if (map.containsKey("attributionCallback") && (str7 = (String) map.get("attributionCallback")) != null) {
            adjustConfig.setOnAttributionChangedListener(new k(this, str7));
        }
        if (map.containsKey("sessionSuccessCallback") && (str6 = (String) map.get("sessionSuccessCallback")) != null) {
            adjustConfig.setOnSessionTrackingSucceededListener(new l(this, str6));
        }
        if (map.containsKey("sessionFailureCallback") && (str5 = (String) map.get("sessionFailureCallback")) != null) {
            adjustConfig.setOnSessionTrackingFailedListener(new m(this, str5));
        }
        if (map.containsKey("eventSuccessCallback") && (str4 = (String) map.get("eventSuccessCallback")) != null) {
            adjustConfig.setOnEventTrackingSucceededListener(new n(this, str4));
        }
        if (map.containsKey("eventFailureCallback") && (str3 = (String) map.get("eventFailureCallback")) != null) {
            adjustConfig.setOnEventTrackingFailedListener(new o(this, str3));
        }
        if (map.containsKey("deferredDeeplinkCallback") && (str2 = (String) map.get("deferredDeeplinkCallback")) != null) {
            adjustConfig.setOnDeferredDeeplinkResponseListener(new p(this, str2));
        }
        if (map.containsKey("remoteTriggerCallback") && (str = (String) map.get("remoteTriggerCallback")) != null) {
            adjustConfig.setOnRemoteTriggerListener(new s5.q(this, str));
        }
        Adjust.initSdk(adjustConfig);
        this.isSdkInitialized = true;
        flushCachedDirectDeeplinks();
        result.success(null);
    }

    private void isEnabled(MethodChannel.Result result) {
        Adjust.isEnabled(this.applicationContext, new s(result));
    }

    private void onPause(MethodChannel.Result result) {
        Adjust.onPause();
        result.success(null);
    }

    private void onResume(MethodChannel.Result result) {
        Adjust.onResume();
        result.success(null);
    }

    private void processAndResolveDeeplink(MethodCall methodCall, MethodChannel.Result result) {
        AdjustDeeplink adjustDeeplink;
        Map map = (Map) methodCall.f47338b;
        if (map == null) {
            return;
        }
        if (map.containsKey(Constants.DEEPLINK)) {
            adjustDeeplink = new AdjustDeeplink(Uri.parse((String) map.get(Constants.DEEPLINK)));
            if (map.containsKey(Constants.REFERRER)) {
                adjustDeeplink.setReferrer(Uri.parse((String) map.get(Constants.REFERRER)));
            }
        } else {
            adjustDeeplink = null;
        }
        Adjust.processAndResolveDeeplink(adjustDeeplink, this.applicationContext, new r(result));
    }

    private void processDeeplink(MethodCall methodCall, MethodChannel.Result result) {
        AdjustDeeplink adjustDeeplink;
        Map map = (Map) methodCall.f47338b;
        if (map == null) {
            return;
        }
        if (map.containsKey(Constants.DEEPLINK)) {
            adjustDeeplink = new AdjustDeeplink(Uri.parse((String) map.get(Constants.DEEPLINK)));
            if (map.containsKey(Constants.REFERRER)) {
                adjustDeeplink.setReferrer(Uri.parse((String) map.get(Constants.REFERRER)));
            }
        } else {
            adjustDeeplink = null;
        }
        Adjust.processDeeplink(adjustDeeplink, this.applicationContext);
        result.success(null);
    }

    private void processDeeplinkFromIntent(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        dispatchOrCacheDirectDeeplink(data, null);
    }

    private void removeGlobalCallbackParameter(MethodCall methodCall, MethodChannel.Result result) {
        Adjust.removeGlobalCallbackParameter(methodCall.b("key") ? (String) methodCall.a("key") : null);
        result.success(null);
    }

    private void removeGlobalCallbackParameters(MethodChannel.Result result) {
        Adjust.removeGlobalCallbackParameters();
        result.success(null);
    }

    private void removeGlobalPartnerParameter(MethodCall methodCall, MethodChannel.Result result) {
        Adjust.removeGlobalPartnerParameter(methodCall.b("key") ? (String) methodCall.a("key") : null);
        result.success(null);
    }

    private void removeGlobalPartnerParameters(MethodChannel.Result result) {
        Adjust.removeGlobalPartnerParameters();
        result.success(null);
    }

    private void requestAppTrackingAuthorization(MethodChannel.Result result) {
        result.success(-1);
    }

    private void setExternalDeviceIdInDelay(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.f47338b;
        Adjust.setExternalDeviceIdInDelay(map.containsKey("externalDeviceId") ? map.get("externalDeviceId").toString() : null);
        result.success(null);
    }

    private void setPushToken(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.f47338b;
        Adjust.setPushToken(map.containsKey("pushToken") ? map.get("pushToken").toString() : null, this.applicationContext);
        result.success(null);
    }

    private void setReferrer(MethodCall methodCall, MethodChannel.Result result) {
        Adjust.setReferrer(methodCall.b(Constants.REFERRER) ? (String) methodCall.a(Constants.REFERRER) : null, this.applicationContext);
        result.success(null);
    }

    private void setTestOptions(MethodCall methodCall, MethodChannel.Result result) {
        AdjustTestOptions adjustTestOptions = new AdjustTestOptions();
        Map map = (Map) methodCall.f47338b;
        if (map.containsKey("baseUrl")) {
            adjustTestOptions.baseUrl = (String) map.get("baseUrl");
        }
        if (map.containsKey("gdprUrl")) {
            adjustTestOptions.gdprUrl = (String) map.get("gdprUrl");
        }
        if (map.containsKey("subscriptionUrl")) {
            adjustTestOptions.subscriptionUrl = (String) map.get("subscriptionUrl");
        }
        if (map.containsKey("purchaseVerificationUrl")) {
            adjustTestOptions.purchaseVerificationUrl = (String) map.get("purchaseVerificationUrl");
        }
        if (map.containsKey("basePath")) {
            adjustTestOptions.basePath = (String) map.get("basePath");
        }
        if (map.containsKey("gdprPath")) {
            adjustTestOptions.gdprPath = (String) map.get("gdprPath");
        }
        if (map.containsKey("subscriptionPath")) {
            adjustTestOptions.subscriptionPath = (String) map.get("subscriptionPath");
        }
        if (map.containsKey("purchaseVerificationPath")) {
            adjustTestOptions.purchaseVerificationPath = (String) map.get("purchaseVerificationPath");
        }
        if (map.containsKey("noBackoffWait")) {
            adjustTestOptions.noBackoffWait = Boolean.valueOf(map.get("noBackoffWait").toString().equals("true"));
        }
        if (map.containsKey("teardown")) {
            adjustTestOptions.teardown = Boolean.valueOf(map.get("teardown").toString().equals("true"));
        }
        if (map.containsKey("tryInstallReferrer")) {
            adjustTestOptions.tryInstallReferrer = Boolean.valueOf(map.get("tryInstallReferrer").toString().equals("true"));
        }
        if (map.containsKey("timerIntervalInMilliseconds")) {
            adjustTestOptions.timerIntervalInMilliseconds = Long.valueOf(Long.parseLong(map.get("timerIntervalInMilliseconds").toString()));
        }
        if (map.containsKey("timerStartInMilliseconds")) {
            adjustTestOptions.timerStartInMilliseconds = Long.valueOf(Long.parseLong(map.get("timerStartInMilliseconds").toString()));
        }
        if (map.containsKey("sessionIntervalInMilliseconds")) {
            adjustTestOptions.sessionIntervalInMilliseconds = Long.valueOf(Long.parseLong(map.get("sessionIntervalInMilliseconds").toString()));
        }
        if (map.containsKey("subsessionIntervalInMilliseconds")) {
            adjustTestOptions.subsessionIntervalInMilliseconds = Long.valueOf(Long.parseLong(map.get("subsessionIntervalInMilliseconds").toString()));
        }
        if (map.containsKey("deleteState")) {
            adjustTestOptions.context = this.applicationContext;
        }
        if (map.containsKey("ignoreSystemLifecycleBootstrap")) {
            adjustTestOptions.ignoreSystemLifecycleBootstrap = Boolean.valueOf(map.get("ignoreSystemLifecycleBootstrap").toString().equals("true"));
        }
        Adjust.setTestOptions(adjustTestOptions);
    }

    private void switchBackToOnlineMode(MethodChannel.Result result) {
        Adjust.switchBackToOnlineMode();
        result.success(null);
    }

    private void switchToOfflineMode(MethodChannel.Result result) {
        Adjust.switchToOfflineMode();
        result.success(null);
    }

    private void trackAdRevenue(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.f47338b;
        if (map == null) {
            return;
        }
        AdjustAdRevenue adjustAdRevenue = new AdjustAdRevenue(map.containsKey("source") ? (String) map.get("source") : null);
        if (map.containsKey("revenue") || map.containsKey("currency")) {
            try {
                adjustAdRevenue.setRevenue(Double.valueOf(Double.parseDouble((String) map.get("revenue"))), (String) map.get("currency"));
            } catch (NumberFormatException unused) {
            }
        }
        if (map.containsKey("adImpressionsCount")) {
            adjustAdRevenue.setAdImpressionsCount(Integer.valueOf(Integer.parseInt((String) map.get("adImpressionsCount"))));
        }
        if (map.containsKey("adRevenueNetwork")) {
            adjustAdRevenue.setAdRevenueNetwork((String) map.get("adRevenueNetwork"));
        }
        if (map.containsKey("adRevenueUnit")) {
            adjustAdRevenue.setAdRevenueUnit((String) map.get("adRevenueUnit"));
        }
        if (map.containsKey("adRevenuePlacement")) {
            adjustAdRevenue.setAdRevenuePlacement((String) map.get("adRevenuePlacement"));
        }
        if (map.containsKey("callbackParameters")) {
            try {
                JSONObject jSONObject = new JSONObject((String) map.get("callbackParameters"));
                JSONArray names = jSONObject.names();
                for (int i10 = 0; i10 < names.length(); i10++) {
                    String string = names.getString(i10);
                    adjustAdRevenue.addCallbackParameter(string, jSONObject.getString(string));
                }
            } catch (JSONException e10) {
                Log.e(TAG, "Failed to parse ad revenue callback parameter! Details: " + e10);
            }
        }
        if (map.containsKey("partnerParameters")) {
            try {
                JSONObject jSONObject2 = new JSONObject((String) map.get("partnerParameters"));
                JSONArray names2 = jSONObject2.names();
                for (int i11 = 0; i11 < names2.length(); i11++) {
                    String string2 = names2.getString(i11);
                    adjustAdRevenue.addPartnerParameter(string2, jSONObject2.getString(string2));
                }
            } catch (JSONException e11) {
                Log.e(TAG, "Failed to parse ad revenue partner parameter! Details: " + e11);
            }
        }
        Adjust.trackAdRevenue(adjustAdRevenue);
        result.success(null);
    }

    private void trackAppStoreSubscription(MethodChannel.Result result) {
        result.success("Error. No trackAppStoreSubscription on Android platform!");
    }

    private void trackEvent(MethodCall methodCall, MethodChannel.Result result) {
        double d7;
        Map map = (Map) methodCall.f47338b;
        if (map == null) {
            return;
        }
        AdjustEvent adjustEvent = new AdjustEvent(map.containsKey("eventToken") ? (String) map.get("eventToken") : null);
        if (map.containsKey("revenue") || map.containsKey("currency")) {
            try {
                d7 = Double.parseDouble((String) map.get("revenue"));
            } catch (NumberFormatException unused) {
                d7 = -1.0d;
            }
            adjustEvent.setRevenue(d7, (String) map.get("currency"));
        }
        if (map.containsKey("deduplicationId")) {
            adjustEvent.setDeduplicationId((String) map.get("deduplicationId"));
        }
        if (map.containsKey("productId")) {
            adjustEvent.setProductId((String) map.get("productId"));
        }
        if (map.containsKey("purchaseToken")) {
            adjustEvent.setPurchaseToken((String) map.get("purchaseToken"));
        }
        if (map.containsKey("callbackId")) {
            adjustEvent.setCallbackId((String) map.get("callbackId"));
        }
        if (map.containsKey("callbackParameters")) {
            try {
                JSONObject jSONObject = new JSONObject((String) map.get("callbackParameters"));
                JSONArray names = jSONObject.names();
                for (int i10 = 0; i10 < names.length(); i10++) {
                    String string = names.getString(i10);
                    adjustEvent.addCallbackParameter(string, jSONObject.getString(string));
                }
            } catch (JSONException e10) {
                Log.e(TAG, "Failed to parse event callback parameter! Details: " + e10);
            }
        }
        if (map.containsKey("partnerParameters")) {
            try {
                JSONObject jSONObject2 = new JSONObject((String) map.get("partnerParameters"));
                JSONArray names2 = jSONObject2.names();
                for (int i11 = 0; i11 < names2.length(); i11++) {
                    String string2 = names2.getString(i11);
                    adjustEvent.addPartnerParameter(string2, jSONObject2.getString(string2));
                }
            } catch (JSONException e11) {
                Log.e(TAG, "Failed to parse event partner parameter! Details: " + e11);
            }
        }
        Adjust.trackEvent(adjustEvent);
        result.success(null);
    }

    private void trackMeasurementConsent(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.f47338b;
        if (!map.containsKey("measurementConsent")) {
            result.error("0", "Arguments null or wrong (missing argument of 'trackMeasurementConsent' method.", null);
        } else {
            Adjust.trackMeasurementConsent(((Boolean) map.get("measurementConsent")).booleanValue());
            result.success(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void trackPlayStoreSubscription(io.flutter.plugin.common.MethodCall r12, io.flutter.plugin.common.MethodChannel.Result r13) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adjust.sdk.flutter.AdjustSdk.trackPlayStoreSubscription(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private void trackThirdPartySharing(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.f47338b;
        if (map == null) {
            return;
        }
        AdjustThirdPartySharing adjustThirdPartySharing = new AdjustThirdPartySharing(map.containsKey("isEnabled") ? (Boolean) map.get("isEnabled") : null);
        if (map.containsKey("granularOptions")) {
            String[] split = ((String) map.get("granularOptions")).split("__ADJ__", -1);
            for (int i10 = 0; i10 < split.length; i10 += 3) {
                adjustThirdPartySharing.addGranularOption(split[i10], split[i10 + 1], split[i10 + 2]);
            }
        }
        if (map.containsKey("partnerSharingSettings")) {
            String[] split2 = ((String) map.get("partnerSharingSettings")).split("__ADJ__", -1);
            for (int i11 = 0; i11 < split2.length; i11 += 3) {
                adjustThirdPartySharing.addPartnerSharingSetting(split2[i11], split2[i11 + 1], Boolean.parseBoolean(split2[i11 + 2]));
            }
        }
        Adjust.trackThirdPartySharing(adjustThirdPartySharing);
        result.success(null);
    }

    private void updateSkanConversionValue(MethodChannel.Result result) {
        result.success("Error. No updateSkanConversionValue on Android platform!");
    }

    private void verifyAndTrackAppStorePurchase(MethodCall methodCall, MethodChannel.Result result) {
        result.success("Error. No verifyAndTrackAppStorePurchase on Android platform!");
    }

    private void verifyAndTrackPlayStorePurchase(MethodCall methodCall, MethodChannel.Result result) {
        double d7;
        Map map = (Map) methodCall.f47338b;
        if (map == null) {
            return;
        }
        AdjustEvent adjustEvent = new AdjustEvent(map.containsKey("eventToken") ? (String) map.get("eventToken") : null);
        if (map.containsKey("revenue") || map.containsKey("currency")) {
            try {
                d7 = Double.parseDouble((String) map.get("revenue"));
            } catch (NumberFormatException unused) {
                d7 = -1.0d;
            }
            adjustEvent.setRevenue(d7, (String) map.get("currency"));
        }
        if (map.containsKey("deduplicationId")) {
            adjustEvent.setDeduplicationId((String) map.get("deduplicationId"));
        }
        if (map.containsKey("productId")) {
            adjustEvent.setProductId((String) map.get("productId"));
        }
        if (map.containsKey("purchaseToken")) {
            adjustEvent.setPurchaseToken((String) map.get("purchaseToken"));
        }
        if (map.containsKey("callbackId")) {
            adjustEvent.setCallbackId((String) map.get("callbackId"));
        }
        if (map.containsKey("callbackParameters")) {
            try {
                JSONObject jSONObject = new JSONObject((String) map.get("callbackParameters"));
                JSONArray names = jSONObject.names();
                for (int i10 = 0; i10 < names.length(); i10++) {
                    String string = names.getString(i10);
                    adjustEvent.addCallbackParameter(string, jSONObject.getString(string));
                }
            } catch (JSONException e10) {
                Log.e(TAG, "Failed to parse event callback parameter! Details: " + e10);
            }
        }
        if (map.containsKey("partnerParameters")) {
            try {
                JSONObject jSONObject2 = new JSONObject((String) map.get("partnerParameters"));
                JSONArray names2 = jSONObject2.names();
                for (int i11 = 0; i11 < names2.length(); i11++) {
                    String string2 = names2.getString(i11);
                    adjustEvent.addPartnerParameter(string2, jSONObject2.getString(string2));
                }
            } catch (JSONException e11) {
                Log.e(TAG, "Failed to parse event partner parameter! Details: " + e11);
            }
        }
        Adjust.verifyAndTrackPlayStorePurchase(adjustEvent, new h(result));
    }

    private void verifyAppStorePurchase(MethodCall methodCall, MethodChannel.Result result) {
        result.success("Error. No verifyAppStorePurchase on Android platform!");
    }

    private void verifyPlayStorePurchase(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.f47338b;
        if (map == null) {
            return;
        }
        Adjust.verifyPlayStorePurchase(new AdjustPlayStorePurchase(map.containsKey("productId") ? (String) map.get("productId") : null, map.containsKey("purchaseToken") ? (String) map.get("purchaseToken") : null), new g(result));
    }

    @Override // Ph.a
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.activityPluginBinding = activityPluginBinding;
        activityPluginBinding.c(this);
        processDeeplinkFromIntent(this.activityPluginBinding.getActivity().getIntent());
    }

    @Override // Oh.b
    public void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.applicationContext = flutterPlugin$FlutterPluginBinding.f47276a;
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f47278c, "com.adjust.sdk/api");
        this.channel = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public void onDetachedFromActivity() {
        detachFromActivity();
    }

    @Override // Ph.a
    public void onDetachedFromActivityForConfigChanges() {
        detachFromActivity();
    }

    @Override // Oh.b
    public void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        detachFromActivity();
        this.isSdkInitialized = false;
        this.cachedDirectDeeplinks.clear();
        this.applicationContext = null;
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.b(null);
        }
        this.channel = null;
    }

    @Override // io.flutter.plugin.common.d
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "processDeeplink":
                processDeeplink(methodCall, result);
                break;
            case "endFirstSessionDelay":
                endFirstSessionDelay(methodCall, result);
                break;
            case "removeGlobalCallbackParameters":
                removeGlobalCallbackParameters(result);
                break;
            case "getGoogleAdId":
                getGoogleAdId(result);
                break;
            case "getAttributionWithTimeout":
                getAttributionWithTimeout(methodCall, result);
                break;
            case "enablePlayStoreKidsComplianceInDelay":
                enablePlayStoreKidsComplianceInDelay(methodCall, result);
                break;
            case "removeGlobalPartnerParameter":
                removeGlobalPartnerParameter(methodCall, result);
                break;
            case "onPause":
                onPause(result);
                break;
            case "enable":
                enable(result);
                break;
            case "addGlobalCallbackParameter":
                addGlobalCallbackParameter(methodCall, result);
                break;
            case "removeGlobalPartnerParameters":
                removeGlobalPartnerParameters(result);
                break;
            case "trackPlayStoreSubscription":
                trackPlayStoreSubscription(methodCall, result);
                break;
            case "addGlobalPartnerParameter":
                addGlobalPartnerParameter(methodCall, result);
                break;
            case "getAttribution":
                getAttribution(result);
                break;
            case "processAndResolveDeeplink":
                processAndResolveDeeplink(methodCall, result);
                break;
            case "switchToOfflineMode":
                switchToOfflineMode(result);
                break;
            case "setExternalDeviceIdInDelay":
                setExternalDeviceIdInDelay(methodCall, result);
                break;
            case "removeGlobalCallbackParameter":
                removeGlobalCallbackParameter(methodCall, result);
                break;
            case "updateSkanConversionValue":
                updateSkanConversionValue(result);
                break;
            case "getAmazonAdId":
                getAmazonAdId(result);
                break;
            case "getAppTrackingAuthorizationStatus":
                getAppTrackingAuthorizationStatus(methodCall, result);
                break;
            case "switchBackToOnlineMode":
                switchBackToOnlineMode(result);
                break;
            case "getAdid":
                getAdid(result);
                break;
            case "getIdfa":
                getIdfa(result);
                break;
            case "getIdfv":
                getIdfv(result);
                break;
            case "verifyPlayStorePurchase":
                verifyPlayStorePurchase(methodCall, result);
                break;
            case "trackAdRevenue":
                trackAdRevenue(methodCall, result);
                break;
            case "setTestOptions":
                setTestOptions(methodCall, result);
                break;
            case "verifyAndTrackPlayStorePurchase":
                verifyAndTrackPlayStorePurchase(methodCall, result);
                break;
            case "disablePlayStoreKidsComplianceInDelay":
                disablePlayStoreKidsComplianceInDelay(methodCall, result);
                break;
            case "getLastDeeplink":
                getLastDeeplink(result);
                break;
            case "setPushToken":
                setPushToken(methodCall, result);
                break;
            case "trackMeasurementConsent":
                trackMeasurementConsent(methodCall, result);
                break;
            case "getAdidWithTimeout":
                getAdidWithTimeout(methodCall, result);
                break;
            case "trackEvent":
                trackEvent(methodCall, result);
                break;
            case "gdprForgetMe":
                gdprForgetMe(result);
                break;
            case "enableCoppaComplianceInDelay":
                enableCoppaComplianceInDelay(methodCall, result);
                break;
            case "requestAppTrackingAuthorization":
                requestAppTrackingAuthorization(result);
                break;
            case "disableCoppaComplianceInDelay":
                disableCoppaComplianceInDelay(methodCall, result);
                break;
            case "onResume":
                onResume(result);
                break;
            case "disable":
                disable(result);
                break;
            case "verifyAppStorePurchase":
                verifyAppStorePurchase(methodCall, result);
                break;
            case "verifyAndTrackAppStorePurchase":
                verifyAndTrackAppStorePurchase(methodCall, result);
                break;
            case "trackAppStoreSubscription":
                trackAppStoreSubscription(result);
                break;
            case "initSdk":
                initSdk(methodCall, result);
                break;
            case "getSdkVersion":
                getSdkVersion(result);
                break;
            case "isEnabled":
                isEnabled(result);
                break;
            case "trackThirdPartySharing":
                trackThirdPartySharing(methodCall, result);
                break;
            default:
                Log.e(TAG, "Not implemented method: " + methodCall.f47337a);
                result.notImplemented();
                break;
        }
    }

    @Override // Sh.q
    public boolean onNewIntent(Intent intent) {
        processDeeplinkFromIntent(intent);
        return false;
    }

    @Override // Ph.a
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
