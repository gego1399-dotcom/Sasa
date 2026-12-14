package com.deliveryhero.perseus.data.remote.api.model;

import Ne.c;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b;\b\u0017\u0018\u00002\u00020\u0001B\u009d\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0004\b%\u0010&R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010(\"\u0004\b4\u0010*R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010(\"\u0004\b8\u0010*R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010(\"\u0004\b:\u0010*R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010(\"\u0004\b<\u0010*R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010(\"\u0004\b@\u0010*R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010(\"\u0004\bB\u0010*R\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010(\"\u0004\bD\u0010*R \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010(\"\u0004\bF\u0010*R \u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010(\"\u0004\bH\u0010*R\u001e\u0010\u0013\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010(\"\u0004\bJ\u0010*R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010O\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010(R\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010(R\u0016\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010(R\u0016\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010(R\u0016\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010(R\u0016\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010(R\u0016\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010(R\u0016\u0010\u001d\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010WR\u0016\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010(R\u0018\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010(R\u0018\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010(R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010(R\u001a\u0010#\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010^\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/api/model/BaseHitDetails;", "", SentryBaseEvent.JsonKeys.PLATFORM, "", "payloadTimestamp", "clientSentTimestamp", "country", "advertisingId", "appId", "appName", "appVersionCode", "adjustId", "userAgent", "userId", "uaId", "clientId", "sessionId", "globalEntityId", "consent", "sdkVersion", "hitNumber", "", "deviceInfo", "operatingSystemVersion", "screenResolution", "marketingName", "deviceModel", "deviceBrand", "deviceLanguage", "isDebug", "", "androidId", "appBuildVersion", "rechargeTo", "firebaseInstanceId", RemoteMessageConst.Notification.PRIORITY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getPlatform", "()Ljava/lang/String;", "setPlatform", "(Ljava/lang/String;)V", "getPayloadTimestamp", "setPayloadTimestamp", "getClientSentTimestamp", "setClientSentTimestamp", "getCountry", "setCountry", "getAdvertisingId", "setAdvertisingId", "getAppId", "setAppId", "getAppName", "setAppName", "getAppVersionCode", "setAppVersionCode", "getAdjustId", "setAdjustId", "getUserAgent", "setUserAgent", "getUserId", "setUserId", "getUaId", "setUaId", "getClientId", "setClientId", "getSessionId", "setSessionId", "getGlobalEntityId", "setGlobalEntityId", "getConsent", "setConsent", "getSdkVersion", "setSdkVersion", "getHitNumber", "()Ljava/lang/Long;", "setHitNumber", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getDeviceInfo", "getOperatingSystemVersion", "getScreenResolution", "getMarketingName", "getDeviceModel", "getDeviceBrand", "getDeviceLanguage", "()Z", "getAndroidId", "getAppBuildVersion", "getRechargeTo", "getFirebaseInstanceId", "getPriority", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class BaseHitDetails {

    @c("adjustId")
    private String adjustId;

    @c("advertisingId")
    private String advertisingId;

    @c("androidId")
    private final String androidId;

    @c("appBuildVersion")
    private final String appBuildVersion;

    @c("appId")
    private String appId;

    @c("appName")
    private String appName;

    @c("appVersionCode")
    private String appVersionCode;

    @c("clientId")
    private String clientId;

    @c("clientSentTimestamp")
    private String clientSentTimestamp;

    @c("consent")
    private String consent;

    @c("country")
    private String country;

    @c("mobileDeviceBranding")
    private final String deviceBrand;

    @c("deviceMobileDeviceInfo")
    private final String deviceInfo;

    @c("deviceLanguage")
    private final String deviceLanguage;

    @c("mobileDeviceModel")
    private final String deviceModel;

    @c("firebaseInstanceId")
    private final String firebaseInstanceId;

    @c("globalEntityId")
    private String globalEntityId;

    @c("hitNumber")
    private Long hitNumber;

    @c("isDebug")
    private final boolean isDebug;

    @c("mobileDeviceMarketingName")
    private final String marketingName;

    @c("deviceOperatingSystemVersion")
    private final String operatingSystemVersion;

    @c("payloadTimestamp")
    private String payloadTimestamp;

    @c(SentryBaseEvent.JsonKeys.PLATFORM)
    private String platform;

    @c(RemoteMessageConst.Notification.PRIORITY)
    private final Integer priority;

    @c("rechargeTo")
    private final String rechargeTo;

    @c("deviceScreenResolution")
    private final String screenResolution;

    @c("sdkVersion")
    private String sdkVersion;

    @c("sessionId")
    private String sessionId;

    @c("uaId")
    private String uaId;

    @c("userAgent")
    private String userAgent;

    @c("userId")
    private String userId;

    public BaseHitDetails(String platform, String payloadTimestamp, String clientSentTimestamp, String country, String str, String appId, String appName, String appVersionCode, String str2, String userAgent, String userId, String str3, String clientId, String sessionId, String str4, String str5, String sdkVersion, Long l10, String deviceInfo, String operatingSystemVersion, String screenResolution, String marketingName, String deviceModel, String deviceBrand, String deviceLanguage, boolean z5, String androidId, String str6, String str7, String str8, Integer num) {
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
        Intrinsics.d(androidId, "androidId");
        this.platform = platform;
        this.payloadTimestamp = payloadTimestamp;
        this.clientSentTimestamp = clientSentTimestamp;
        this.country = country;
        this.advertisingId = str;
        this.appId = appId;
        this.appName = appName;
        this.appVersionCode = appVersionCode;
        this.adjustId = str2;
        this.userAgent = userAgent;
        this.userId = userId;
        this.uaId = str3;
        this.clientId = clientId;
        this.sessionId = sessionId;
        this.globalEntityId = str4;
        this.consent = str5;
        this.sdkVersion = sdkVersion;
        this.hitNumber = l10;
        this.deviceInfo = deviceInfo;
        this.operatingSystemVersion = operatingSystemVersion;
        this.screenResolution = screenResolution;
        this.marketingName = marketingName;
        this.deviceModel = deviceModel;
        this.deviceBrand = deviceBrand;
        this.deviceLanguage = deviceLanguage;
        this.isDebug = z5;
        this.androidId = androidId;
        this.appBuildVersion = str6;
        this.rechargeTo = str7;
        this.firebaseInstanceId = str8;
        this.priority = num;
    }

    public final String getAdjustId() {
        return this.adjustId;
    }

    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    public final String getAndroidId() {
        return this.androidId;
    }

    public final String getAppBuildVersion() {
        return this.appBuildVersion;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppVersionCode() {
        return this.appVersionCode;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientSentTimestamp() {
        return this.clientSentTimestamp;
    }

    public final String getConsent() {
        return this.consent;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDeviceBrand() {
        return this.deviceBrand;
    }

    public final String getDeviceInfo() {
        return this.deviceInfo;
    }

    public final String getDeviceLanguage() {
        return this.deviceLanguage;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getFirebaseInstanceId() {
        return this.firebaseInstanceId;
    }

    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    public final Long getHitNumber() {
        return this.hitNumber;
    }

    public final String getMarketingName() {
        return this.marketingName;
    }

    public final String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    public final String getPayloadTimestamp() {
        return this.payloadTimestamp;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getRechargeTo() {
        return this.rechargeTo;
    }

    public final String getScreenResolution() {
        return this.screenResolution;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getUaId() {
        return this.uaId;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: isDebug, reason: from getter */
    public final boolean getIsDebug() {
        return this.isDebug;
    }

    public final void setAdjustId(String str) {
        this.adjustId = str;
    }

    public final void setAdvertisingId(String str) {
        this.advertisingId = str;
    }

    public final void setAppId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.appId = str;
    }

    public final void setAppName(String str) {
        Intrinsics.d(str, "<set-?>");
        this.appName = str;
    }

    public final void setAppVersionCode(String str) {
        Intrinsics.d(str, "<set-?>");
        this.appVersionCode = str;
    }

    public final void setClientId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.clientId = str;
    }

    public final void setClientSentTimestamp(String str) {
        Intrinsics.d(str, "<set-?>");
        this.clientSentTimestamp = str;
    }

    public final void setConsent(String str) {
        this.consent = str;
    }

    public final void setCountry(String str) {
        Intrinsics.d(str, "<set-?>");
        this.country = str;
    }

    public final void setGlobalEntityId(String str) {
        this.globalEntityId = str;
    }

    public final void setHitNumber(Long l10) {
        this.hitNumber = l10;
    }

    public final void setPayloadTimestamp(String str) {
        Intrinsics.d(str, "<set-?>");
        this.payloadTimestamp = str;
    }

    public final void setPlatform(String str) {
        Intrinsics.d(str, "<set-?>");
        this.platform = str;
    }

    public final void setSdkVersion(String str) {
        Intrinsics.d(str, "<set-?>");
        this.sdkVersion = str;
    }

    public final void setSessionId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.sessionId = str;
    }

    public final void setUaId(String str) {
        this.uaId = str;
    }

    public final void setUserAgent(String str) {
        Intrinsics.d(str, "<set-?>");
        this.userAgent = str;
    }

    public final void setUserId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.userId = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ BaseHitDetails(java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, java.lang.Long r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, java.lang.String r56, java.lang.String r57, java.lang.String r58, java.lang.String r59, boolean r60, java.lang.String r61, java.lang.String r62, java.lang.String r63, java.lang.String r64, java.lang.Integer r65, int r66, kotlin.jvm.internal.DefaultConstructorMarker r67) {
        /*
            r34 = this;
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            r0 = r66 & r0
            java.lang.String r1 = ""
            if (r0 == 0) goto L19
            com.deliveryhero.perseus.di.PerseusAppComponent r0 = com.deliveryhero.perseus.di.PerseusAppComponent.INSTANCE
            boolean r2 = r0.isAndroidIdInitialized()
            if (r2 == 0) goto L15
            java.lang.String r0 = r0.getAndroidId()
            goto L16
        L15:
            r0 = r1
        L16:
            r29 = r0
            goto L1b
        L19:
            r29 = r61
        L1b:
            r0 = 134217728(0x8000000, float:3.85186E-34)
            r0 = r66 & r0
            if (r0 == 0) goto L24
            r30 = r1
            goto L26
        L24:
            r30 = r62
        L26:
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r0 = r66 & r0
            if (r0 == 0) goto L2f
            r31 = r1
            goto L31
        L2f:
            r31 = r63
        L31:
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r66 & r0
            if (r0 == 0) goto L3a
            r32 = r1
            goto L3c
        L3a:
            r32 = r64
        L3c:
            r0 = 1073741824(0x40000000, float:2.0)
            r0 = r66 & r0
            if (r0 == 0) goto L7c
            r0 = 0
            r33 = r0
        L45:
            r2 = r34
            r3 = r35
            r4 = r36
            r5 = r37
            r6 = r38
            r7 = r39
            r8 = r40
            r9 = r41
            r10 = r42
            r11 = r43
            r12 = r44
            r13 = r45
            r14 = r46
            r15 = r47
            r16 = r48
            r17 = r49
            r18 = r50
            r19 = r51
            r20 = r52
            r21 = r53
            r22 = r54
            r23 = r55
            r24 = r56
            r25 = r57
            r26 = r58
            r27 = r59
            r28 = r60
            goto L7f
        L7c:
            r33 = r65
            goto L45
        L7f:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.remote.api.model.BaseHitDetails.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
