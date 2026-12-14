package com.deliveryhero.perseus.data.remote.api.model;

import com.deliveryhero.perseus.Consent;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceItem;
import io.sentry.SentryBaseEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B·\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001f\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010!\u0012\u0006\u0010%\u001a\u00020&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/api/model/HitRequest;", "Lcom/deliveryhero/perseus/data/remote/api/model/HitDetails;", SentryBaseEvent.JsonKeys.PLATFORM, "", "payloadTimestamp", "clientSentTimestamp", "country", "advertisingId", "appId", "appName", "appVersionCode", "adjustId", "userAgent", "userId", "uaId", "clientId", "sessionId", "sdkVersion", "globalEntityId", "consent", "Lcom/deliveryhero/perseus/Consent;", "hitNumber", "", "deviceInfo", "operatingSystemVersion", "screenResolution", "marketingName", "deviceModel", "deviceBrand", "deviceLanguage", "eventVariables", "", "ecommerceItems", "", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "ecommerceComponents", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "isDebug", "", "appBuildVersion", "firebaseInstanceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/deliveryhero/perseus/Consent;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HitRequest extends HitDetails {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HitRequest(String platform, String payloadTimestamp, String clientSentTimestamp, String country, String str, String appId, String appName, String appVersionCode, String str2, String userAgent, String userId, String str3, String clientId, String sessionId, String sdkVersion, String str4, Consent consent, Long l10, String deviceInfo, String operatingSystemVersion, String screenResolution, String marketingName, String deviceModel, String deviceBrand, String deviceLanguage, Map<String, String> eventVariables, List<EcommerceItem> list, List<EcommerceComponent> list2, boolean z5, String str5, String firebaseInstanceId) {
        super(platform, payloadTimestamp, clientSentTimestamp, country, str, appId, appName, appVersionCode, str2, userAgent, userId, str3, clientId, sessionId, sdkVersion, str4, consent, l10, deviceInfo, operatingSystemVersion, screenResolution, marketingName, deviceModel, deviceBrand, deviceLanguage, eventVariables, list, list2, z5, str5, null, firebaseInstanceId, null, 1073741824, 1, null);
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
    }

    public /* synthetic */ HitRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Consent consent, Long l10, String str17, String str18, String str19, String str20, String str21, String str22, String str23, Map map, List list, List list2, boolean z5, String str24, String str25, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, (i10 & 32768) != 0 ? null : str16, (i10 & 65536) != 0 ? null : consent, (i10 & 131072) != 0 ? null : l10, str17, str18, str19, str20, str21, str22, str23, map, (i10 & 67108864) != 0 ? null : list, (i10 & 134217728) != 0 ? null : list2, z5, (i10 & 536870912) != 0 ? "" : str24, (i10 & 1073741824) != 0 ? "" : str25);
    }
}
