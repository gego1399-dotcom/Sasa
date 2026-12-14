package com.deliveryhero.adtechsdk.data.model;

import com.deliveryhero.adtechsdk.domain.model.AdRequestParameters;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.User;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u0001H\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0000\u001a\u0012\u0010\u0007\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002\u001a\u0018\u0010\u0007\u001a\u00020\b*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\fH\u0002\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\rH\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u000eH\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u000fH\u0000¨\u0006\u0010"}, d2 = {"toCreativesRequest", "Lcom/deliveryhero/adtechsdk/data/model/CreativesRequest;", "Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "appId", "", "toJson", "Lorg/json/JSONObject;", "Lcom/deliveryhero/adtechsdk/data/model/PlacementData;", "Lorg/json/JSONArray;", "", "", "Lcom/deliveryhero/adtechsdk/data/model/DeviceData;", "Lcom/deliveryhero/adtechsdk/data/model/UserData;", "Lcom/deliveryhero/adtechsdk/data/model/GeoData;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreativesRequestKt {
    public static final CreativesRequest toCreativesRequest(AdRequestParameters adRequestParameters, AdtechSDKSettings settings, String appId) {
        Intrinsics.d(adRequestParameters, "<this>");
        Intrinsics.d(settings, "settings");
        Intrinsics.d(appId, "appId");
        return new CreativesRequest(new DeviceData(new GeoData(adRequestParameters.getLatitude(), adRequestParameters.getLongitude()), settings.getLocale(), settings.getPlatform(), settings.getDeviceId(), appId, settings.getAppVersionCode()), settings.getGlobalEntityId(), new PlacementData(adRequestParameters.getAdTypes(), adRequestParameters.getCount(), adRequestParameters.getExt()), new UserData(adRequestParameters.getExternalReferenceId(), adRequestParameters.getPerseusSessionId()));
    }

    public static final JSONObject toJson(CreativesRequest creativesRequest) {
        Intrinsics.d(creativesRequest, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("device", toJson(creativesRequest.getDevice()));
        jSONObject.put("global_entity_id", creativesRequest.getGlobalEntityId());
        jSONObject.put("placement", toJson(creativesRequest.getPlacement()));
        jSONObject.put(SentryBaseEvent.JsonKeys.USER, toJson(creativesRequest.getUser()));
        return jSONObject;
    }

    public static final JSONObject toJson(PlacementData placementData) {
        Intrinsics.d(placementData, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ad_types", toJson(placementData.getAdTypes()));
        jSONObject.put("count", placementData.getCount());
        Map<String, String> ext = placementData.getExt();
        jSONObject.put("ext", ext != null ? toJson(ext) : null);
        return jSONObject;
    }

    private static final JSONArray toJson(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        return jSONArray;
    }

    private static final JSONObject toJson(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public static final JSONObject toJson(DeviceData deviceData) {
        Intrinsics.d(deviceData, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(User.JsonKeys.GEO, toJson(deviceData.getGeo()));
        jSONObject.put("locale", deviceData.getLocale());
        jSONObject.put(SentryBaseEvent.JsonKeys.PLATFORM, deviceData.getPlatform());
        jSONObject.put("device_id", deviceData.getDeviceId());
        jSONObject.put(HiAnalyticsConstant.BI_KEY_APP_ID, deviceData.getAppId());
        jSONObject.put("app_version_code", deviceData.getAppVersionCode());
        return jSONObject;
    }

    public static final JSONObject toJson(UserData userData) {
        Intrinsics.d(userData, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("external_reference_id", userData.getExternalReferenceId());
        jSONObject.put(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY, userData.getSessionId());
        return jSONObject;
    }

    public static final JSONObject toJson(GeoData geoData) {
        Intrinsics.d(geoData, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Param.LATITUDE, geoData.getLatitude());
        jSONObject.put(Param.LONGITUDE, geoData.getLongitude());
        return jSONObject;
    }
}
