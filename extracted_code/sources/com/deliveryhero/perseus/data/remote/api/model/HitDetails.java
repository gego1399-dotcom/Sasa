package com.deliveryhero.perseus.data.remote.api.model;

import Rh.C;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.deliveryhero.perseus.Consent;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.SentryBaseEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@c
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u0001BÏ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001f\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010!\u0012\u0006\u0010%\u001a\u00020&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\r\u00108\u001a\u00020\u0003H\u0000¢\u0006\u0002\b9J\b\u0010:\u001a\u00020\u0003H\u0016R*\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R&\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R&\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00103\"\u0004\b7\u00105¨\u0006;"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/api/model/HitDetails;", "Lcom/deliveryhero/perseus/data/remote/api/model/BaseHitDetails;", SentryBaseEvent.JsonKeys.PLATFORM, "", "payloadTimestamp", "clientSentTimestamp", "country", "advertisingId", "appId", "appName", "appVersionCode", "adjustId", "userAgent", "userId", "uaId", "clientId", "sessionId", "sdkVersion", "globalEntityId", "consent", "Lcom/deliveryhero/perseus/Consent;", "hitNumber", "", "deviceInfo", "operatingSystemVersion", "screenResolution", "marketingName", "deviceModel", "deviceBrand", "deviceLanguage", "eventVariables", "", "ecommerceItems", "", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "ecommerceComponents", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "isDebug", "", "appBuildVersion", "rechargeTo", "firebaseInstanceId", RemoteMessageConst.Notification.PRIORITY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/deliveryhero/perseus/Consent;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getEventVariables", "()Ljava/util/Map;", "setEventVariables", "(Ljava/util/Map;)V", "getEcommerceItems", "()Ljava/util/List;", "setEcommerceItems", "(Ljava/util/List;)V", "getEcommerceComponents", "setEcommerceComponents", "getHitMatchId", "getHitMatchId$perseus_release", "toString", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class HitDetails extends BaseHitDetails {

    @Ne.c("ecommerceComponents")
    private List<EcommerceComponent> ecommerceComponents;

    @Ne.c("ecommerceItems")
    private List<EcommerceItem> ecommerceItems;

    @Ne.c("eventVariables")
    private Map<String, String> eventVariables;

    public /* synthetic */ HitDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Consent consent, Long l10, String str17, String str18, String str19, String str20, String str21, String str22, String str23, Map map, List list, List list2, boolean z5, String str24, String str25, String str26, Integer num, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, (i10 & 32768) != 0 ? null : str16, (i10 & 65536) != 0 ? null : consent, (i10 & 131072) != 0 ? null : l10, str17, str18, str19, str20, str21, str22, str23, map, (i10 & 67108864) != 0 ? null : list, (i10 & 134217728) != 0 ? null : list2, z5, (i10 & 536870912) != 0 ? "" : str24, (i10 & 1073741824) != 0 ? "" : str25, (i10 & LinearLayoutManager.INVALID_OFFSET) != 0 ? "" : str26, (i11 & 1) != 0 ? null : num);
    }

    public final List<EcommerceComponent> getEcommerceComponents() {
        return this.ecommerceComponents;
    }

    public final List<EcommerceItem> getEcommerceItems() {
        return this.ecommerceItems;
    }

    public final Map<String, String> getEventVariables() {
        return this.eventVariables;
    }

    public final String getHitMatchId$perseus_release() {
        String str = this.eventVariables.get("hitMatchId");
        return str == null ? "" : str;
    }

    public final void setEcommerceComponents(List<EcommerceComponent> list) {
        this.ecommerceComponents = list;
    }

    public final void setEcommerceItems(List<EcommerceItem> list) {
        this.ecommerceItems = list;
    }

    public final void setEventVariables(Map<String, String> map) {
        Intrinsics.d(map, "<set-?>");
        this.eventVariables = map;
    }

    public String toString() {
        return ArraysKt.S(new String[]{C.p("platform = ", getPlatform()), C.p("payloadTimestamp = ", getPayloadTimestamp()), C.p("clientSentTimestamp = ", getClientSentTimestamp()), C.p("country = ", getCountry()), C.p("advertisingId = ", getAdvertisingId()), C.p("appId = ", getAppId()), C.p("appName = ", getAppName()), C.p("appVersionCode = ", getAppVersionCode()), C.p("adjustId = ", getAdjustId()), C.p("userAgent = ", getUserAgent()), C.p("userId = ", getUserId()), C.p("uaId = ", getUaId()), C.p("clientId = ", getClientId()), C.p("sessionId = ", getSessionId()), C.p("sdkVersion = ", getSdkVersion()), C.p("globalEntityId = ", getGlobalEntityId()), C.p("consent = ", getConsent()), "hitNumber = " + getHitNumber(), C.p("deviceInfo = ", getDeviceInfo()), C.p("operatingSystemVersion = ", getOperatingSystemVersion()), C.p("screenResolution = ", getScreenResolution()), C.p("marketingName = ", getMarketingName()), C.p("deviceModel = ", getDeviceModel()), C.p("deviceBrand = ", getDeviceBrand()), C.p("deviceLanguage = ", getDeviceLanguage()), "eventVariables = " + this.eventVariables, "ecommerceItems = " + this.ecommerceItems, "ecommerceComponents = " + this.ecommerceComponents, "isDebug = " + getIsDebug(), C.p("appBuildVersion = ", getAppBuildVersion()), C.p("rechargeTo = ", getRechargeTo())}, ", ", null, null, null, 62);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HitDetails(String platform, String payloadTimestamp, String clientSentTimestamp, String country, String str, String appId, String appName, String appVersionCode, String str2, String userAgent, String userId, String str3, String clientId, String sessionId, String sdkVersion, String str4, Consent consent, Long l10, String deviceInfo, String operatingSystemVersion, String screenResolution, String marketingName, String deviceModel, String deviceBrand, String deviceLanguage, Map<String, String> eventVariables, List<EcommerceItem> list, List<EcommerceComponent> list2, boolean z5, String str5, String str6, String firebaseInstanceId, Integer num) {
        super(platform, payloadTimestamp, clientSentTimestamp, country, str, appId, appName, appVersionCode, str2, userAgent, userId, str3, clientId, sessionId, str4, consent != null ? consent.getStringRepresentation() : null, sdkVersion, l10, deviceInfo, operatingSystemVersion, screenResolution, marketingName, deviceModel, deviceBrand, deviceLanguage, z5, null, str5, str6, firebaseInstanceId, num, 67108864, null);
        Intrinsics.d(platform, "platform");
        Intrinsics.d(payloadTimestamp, "payloadTimestamp");
        Intrinsics.d(clientSentTimestamp, "clientSentTimestamp");
        Intrinsics.d(country, "country");
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionCode, "appVersionCode");
        Intrinsics.d(userAgent, "userAgent");
        Intrinsics.d(userId, "userId");
        Intrinsics.d(clientId, "clientId");
        Intrinsics.d(sessionId, "sessionId");
        Intrinsics.d(sdkVersion, "sdkVersion");
        Intrinsics.d(deviceInfo, "deviceInfo");
        Intrinsics.d(operatingSystemVersion, "operatingSystemVersion");
        Intrinsics.d(screenResolution, "screenResolution");
        Intrinsics.d(marketingName, "marketingName");
        Intrinsics.d(deviceModel, "deviceModel");
        Intrinsics.d(deviceBrand, "deviceBrand");
        Intrinsics.d(deviceLanguage, "deviceLanguage");
        Intrinsics.d(eventVariables, "eventVariables");
        Intrinsics.d(firebaseInstanceId, "firebaseInstanceId");
        this.eventVariables = eventVariables;
        this.ecommerceItems = list;
        this.ecommerceComponents = list2;
    }
}
