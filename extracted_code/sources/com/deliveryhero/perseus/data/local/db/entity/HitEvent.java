package com.deliveryhero.perseus.data.local.db.entity;

import A.B;
import Rh.C;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.protocol.User;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bD\b\u0081\b\u0018\u0000 b2\u00020\u0001:\u0001bBÿ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0006HÆ\u0003J\t\u0010E\u001a\u00020\u0006HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010G\u001a\u00020\u0006HÆ\u0003J\t\u0010H\u001a\u00020\u0006HÆ\u0003J\t\u0010I\u001a\u00020\u0006HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010K\u001a\u00020\u0006HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010M\u001a\u00020\u0006HÆ\u0003J\t\u0010N\u001a\u00020\u0006HÆ\u0003J\t\u0010O\u001a\u00020\u0006HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0006HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010V\u001a\u00020\u0019HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010X\u001a\u00020\u0006HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010>J¨\u0002\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÆ\u0001¢\u0006\u0002\u0010]J\u0013\u0010^\u001a\u00020\u00192\b\u0010_\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010`\u001a\u00020\u001fHÖ\u0001J\t\u0010a\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0011\u0010\u0015\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u00108R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0011\u0010\u001b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b:\u0010&R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006c"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "", User.JsonKeys.ID, "", "timestamp", "payloadTimeStamp", "", "country", "advertisingId", "appId", "appName", "appVersionCode", "adjustId", "userId", "uaId", "clientId", "sessionId", "sdkVersionName", "globalEntityId", "consent", "sessionOffset", "eventVariables", "ecommerceItems", "ecommerceComponents", "isDebug", "", "eventAction", "appBuildVersion", "rechargeTo", "firebaseInstanceId", RemoteMessageConst.Notification.PRIORITY, "", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getId", "()J", "getTimestamp", "getPayloadTimeStamp", "()Ljava/lang/String;", "getCountry", "getAdvertisingId", "getAppId", "getAppName", "getAppVersionCode", "getAdjustId", "getUserId", "getUaId", "getClientId", "getSessionId", "getSdkVersionName", "getGlobalEntityId", "getConsent", "getSessionOffset", "getEventVariables", "getEcommerceItems", "getEcommerceComponents", "()Z", "getEventAction", "getAppBuildVersion", "getRechargeTo", "getFirebaseInstanceId", "getPriority", "()Ljava/lang/Integer;", "setPriority", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "equals", "other", "hashCode", "toString", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class HitEvent {
    public static final String TABLE_NAME = "tracking_perseus_events";
    private final String adjustId;
    private final String advertisingId;
    private final String appBuildVersion;
    private final String appId;
    private final String appName;
    private final String appVersionCode;
    private final String clientId;
    private final String consent;
    private final String country;
    private final String ecommerceComponents;
    private final String ecommerceItems;
    private final String eventAction;
    private final String eventVariables;
    private final String firebaseInstanceId;
    private final String globalEntityId;
    private final long id;
    private final boolean isDebug;
    private final String payloadTimeStamp;
    private Integer priority;
    private final String rechargeTo;
    private final String sdkVersionName;
    private final String sessionId;
    private final long sessionOffset;
    private final long timestamp;
    private final String uaId;
    private final String userId;

    public HitEvent(long j10, long j11, String payloadTimeStamp, String country, String str, String appId, String appName, String appVersionCode, String str2, String userId, String str3, String clientId, String sessionId, String sdkVersionName, String str4, String str5, long j12, String eventVariables, String str6, String str7, boolean z5, String str8, String appBuildVersion, String str9, String str10, Integer num) {
        Intrinsics.d(payloadTimeStamp, "payloadTimeStamp");
        Intrinsics.d(country, "country");
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionCode, "appVersionCode");
        Intrinsics.d(userId, "userId");
        Intrinsics.d(clientId, "clientId");
        Intrinsics.d(sessionId, "sessionId");
        Intrinsics.d(sdkVersionName, "sdkVersionName");
        Intrinsics.d(eventVariables, "eventVariables");
        Intrinsics.d(appBuildVersion, "appBuildVersion");
        this.id = j10;
        this.timestamp = j11;
        this.payloadTimeStamp = payloadTimeStamp;
        this.country = country;
        this.advertisingId = str;
        this.appId = appId;
        this.appName = appName;
        this.appVersionCode = appVersionCode;
        this.adjustId = str2;
        this.userId = userId;
        this.uaId = str3;
        this.clientId = clientId;
        this.sessionId = sessionId;
        this.sdkVersionName = sdkVersionName;
        this.globalEntityId = str4;
        this.consent = str5;
        this.sessionOffset = j12;
        this.eventVariables = eventVariables;
        this.ecommerceItems = str6;
        this.ecommerceComponents = str7;
        this.isDebug = z5;
        this.eventAction = str8;
        this.appBuildVersion = appBuildVersion;
        this.rechargeTo = str9;
        this.firebaseInstanceId = str10;
        this.priority = num;
    }

    public static /* synthetic */ HitEvent copy$default(HitEvent hitEvent, long j10, long j11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, long j12, String str15, String str16, String str17, boolean z5, String str18, String str19, String str20, String str21, Integer num, int i10, Object obj) {
        Integer num2;
        String str22;
        long j13 = (i10 & 1) != 0 ? hitEvent.id : j10;
        long j14 = (i10 & 2) != 0 ? hitEvent.timestamp : j11;
        String str23 = (i10 & 4) != 0 ? hitEvent.payloadTimeStamp : str;
        String str24 = (i10 & 8) != 0 ? hitEvent.country : str2;
        String str25 = (i10 & 16) != 0 ? hitEvent.advertisingId : str3;
        String str26 = (i10 & 32) != 0 ? hitEvent.appId : str4;
        String str27 = (i10 & 64) != 0 ? hitEvent.appName : str5;
        String str28 = (i10 & 128) != 0 ? hitEvent.appVersionCode : str6;
        String str29 = (i10 & 256) != 0 ? hitEvent.adjustId : str7;
        String str30 = (i10 & 512) != 0 ? hitEvent.userId : str8;
        String str31 = (i10 & 1024) != 0 ? hitEvent.uaId : str9;
        String str32 = (i10 & 2048) != 0 ? hitEvent.clientId : str10;
        long j15 = j13;
        String str33 = (i10 & 4096) != 0 ? hitEvent.sessionId : str11;
        String str34 = (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? hitEvent.sdkVersionName : str12;
        String str35 = str33;
        String str36 = (i10 & 16384) != 0 ? hitEvent.globalEntityId : str13;
        String str37 = (i10 & 32768) != 0 ? hitEvent.consent : str14;
        String str38 = str36;
        long j16 = (i10 & 65536) != 0 ? hitEvent.sessionOffset : j12;
        String str39 = (i10 & 131072) != 0 ? hitEvent.eventVariables : str15;
        String str40 = (i10 & 262144) != 0 ? hitEvent.ecommerceItems : str16;
        String str41 = str39;
        String str42 = (i10 & 524288) != 0 ? hitEvent.ecommerceComponents : str17;
        boolean z6 = (i10 & 1048576) != 0 ? hitEvent.isDebug : z5;
        String str43 = (i10 & 2097152) != 0 ? hitEvent.eventAction : str18;
        String str44 = (i10 & 4194304) != 0 ? hitEvent.appBuildVersion : str19;
        String str45 = (i10 & 8388608) != 0 ? hitEvent.rechargeTo : str20;
        String str46 = (i10 & 16777216) != 0 ? hitEvent.firebaseInstanceId : str21;
        if ((i10 & 33554432) != 0) {
            str22 = str46;
            num2 = hitEvent.priority;
        } else {
            num2 = num;
            str22 = str46;
        }
        return hitEvent.copy(j15, j14, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str35, str34, str38, str37, j16, str41, str40, str42, z6, str43, str44, str45, str22, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: component11, reason: from getter */
    public final String getUaId() {
        return this.uaId;
    }

    /* renamed from: component12, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* renamed from: component13, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: component14, reason: from getter */
    public final String getSdkVersionName() {
        return this.sdkVersionName;
    }

    /* renamed from: component15, reason: from getter */
    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    /* renamed from: component16, reason: from getter */
    public final String getConsent() {
        return this.consent;
    }

    /* renamed from: component17, reason: from getter */
    public final long getSessionOffset() {
        return this.sessionOffset;
    }

    /* renamed from: component18, reason: from getter */
    public final String getEventVariables() {
        return this.eventVariables;
    }

    /* renamed from: component19, reason: from getter */
    public final String getEcommerceItems() {
        return this.ecommerceItems;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component20, reason: from getter */
    public final String getEcommerceComponents() {
        return this.ecommerceComponents;
    }

    /* renamed from: component21, reason: from getter */
    public final boolean getIsDebug() {
        return this.isDebug;
    }

    /* renamed from: component22, reason: from getter */
    public final String getEventAction() {
        return this.eventAction;
    }

    /* renamed from: component23, reason: from getter */
    public final String getAppBuildVersion() {
        return this.appBuildVersion;
    }

    /* renamed from: component24, reason: from getter */
    public final String getRechargeTo() {
        return this.rechargeTo;
    }

    /* renamed from: component25, reason: from getter */
    public final String getFirebaseInstanceId() {
        return this.firebaseInstanceId;
    }

    /* renamed from: component26, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPayloadTimeStamp() {
        return this.payloadTimeStamp;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAppVersionCode() {
        return this.appVersionCode;
    }

    /* renamed from: component9, reason: from getter */
    public final String getAdjustId() {
        return this.adjustId;
    }

    public final HitEvent copy(long id2, long timestamp, String payloadTimeStamp, String country, String advertisingId, String appId, String appName, String appVersionCode, String adjustId, String userId, String uaId, String clientId, String sessionId, String sdkVersionName, String globalEntityId, String consent, long sessionOffset, String eventVariables, String ecommerceItems, String ecommerceComponents, boolean isDebug, String eventAction, String appBuildVersion, String rechargeTo, String firebaseInstanceId, Integer priority) {
        Intrinsics.d(payloadTimeStamp, "payloadTimeStamp");
        Intrinsics.d(country, "country");
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appName, "appName");
        Intrinsics.d(appVersionCode, "appVersionCode");
        Intrinsics.d(userId, "userId");
        Intrinsics.d(clientId, "clientId");
        Intrinsics.d(sessionId, "sessionId");
        Intrinsics.d(sdkVersionName, "sdkVersionName");
        Intrinsics.d(eventVariables, "eventVariables");
        Intrinsics.d(appBuildVersion, "appBuildVersion");
        return new HitEvent(id2, timestamp, payloadTimeStamp, country, advertisingId, appId, appName, appVersionCode, adjustId, userId, uaId, clientId, sessionId, sdkVersionName, globalEntityId, consent, sessionOffset, eventVariables, ecommerceItems, ecommerceComponents, isDebug, eventAction, appBuildVersion, rechargeTo, firebaseInstanceId, priority);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HitEvent)) {
            return false;
        }
        HitEvent hitEvent = (HitEvent) other;
        return this.id == hitEvent.id && this.timestamp == hitEvent.timestamp && Intrinsics.areEqual(this.payloadTimeStamp, hitEvent.payloadTimeStamp) && Intrinsics.areEqual(this.country, hitEvent.country) && Intrinsics.areEqual(this.advertisingId, hitEvent.advertisingId) && Intrinsics.areEqual(this.appId, hitEvent.appId) && Intrinsics.areEqual(this.appName, hitEvent.appName) && Intrinsics.areEqual(this.appVersionCode, hitEvent.appVersionCode) && Intrinsics.areEqual(this.adjustId, hitEvent.adjustId) && Intrinsics.areEqual(this.userId, hitEvent.userId) && Intrinsics.areEqual(this.uaId, hitEvent.uaId) && Intrinsics.areEqual(this.clientId, hitEvent.clientId) && Intrinsics.areEqual(this.sessionId, hitEvent.sessionId) && Intrinsics.areEqual(this.sdkVersionName, hitEvent.sdkVersionName) && Intrinsics.areEqual(this.globalEntityId, hitEvent.globalEntityId) && Intrinsics.areEqual(this.consent, hitEvent.consent) && this.sessionOffset == hitEvent.sessionOffset && Intrinsics.areEqual(this.eventVariables, hitEvent.eventVariables) && Intrinsics.areEqual(this.ecommerceItems, hitEvent.ecommerceItems) && Intrinsics.areEqual(this.ecommerceComponents, hitEvent.ecommerceComponents) && this.isDebug == hitEvent.isDebug && Intrinsics.areEqual(this.eventAction, hitEvent.eventAction) && Intrinsics.areEqual(this.appBuildVersion, hitEvent.appBuildVersion) && Intrinsics.areEqual(this.rechargeTo, hitEvent.rechargeTo) && Intrinsics.areEqual(this.firebaseInstanceId, hitEvent.firebaseInstanceId) && Intrinsics.areEqual(this.priority, hitEvent.priority);
    }

    public final String getAdjustId() {
        return this.adjustId;
    }

    public final String getAdvertisingId() {
        return this.advertisingId;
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

    public final String getConsent() {
        return this.consent;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getEcommerceComponents() {
        return this.ecommerceComponents;
    }

    public final String getEcommerceItems() {
        return this.ecommerceItems;
    }

    public final String getEventAction() {
        return this.eventAction;
    }

    public final String getEventVariables() {
        return this.eventVariables;
    }

    public final String getFirebaseInstanceId() {
        return this.firebaseInstanceId;
    }

    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    public final long getId() {
        return this.id;
    }

    public final String getPayloadTimeStamp() {
        return this.payloadTimeStamp;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getRechargeTo() {
        return this.rechargeTo;
    }

    public final String getSdkVersionName() {
        return this.sdkVersionName;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getSessionOffset() {
        return this.sessionOffset;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getUaId() {
        return this.uaId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int e10 = C.e(C.e(B.f(Long.hashCode(this.id) * 31, 31, this.timestamp), 31, this.payloadTimeStamp), 31, this.country);
        String str = this.advertisingId;
        int e11 = C.e(C.e(C.e((e10 + (str == null ? 0 : str.hashCode())) * 31, 31, this.appId), 31, this.appName), 31, this.appVersionCode);
        String str2 = this.adjustId;
        int e12 = C.e((e11 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.userId);
        String str3 = this.uaId;
        int e13 = C.e(C.e(C.e((e12 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.clientId), 31, this.sessionId), 31, this.sdkVersionName);
        String str4 = this.globalEntityId;
        int hashCode = (e13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.consent;
        int e14 = C.e(B.f((hashCode + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.sessionOffset), 31, this.eventVariables);
        String str6 = this.ecommerceItems;
        int hashCode2 = (e14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ecommerceComponents;
        int h6 = B.h((hashCode2 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.isDebug);
        String str8 = this.eventAction;
        int e15 = C.e((h6 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.appBuildVersion);
        String str9 = this.rechargeTo;
        int hashCode3 = (e15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.firebaseInstanceId;
        int hashCode4 = (hashCode3 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num = this.priority;
        return hashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public String toString() {
        long j10 = this.id;
        long j11 = this.timestamp;
        String str = this.payloadTimeStamp;
        String str2 = this.country;
        String str3 = this.advertisingId;
        String str4 = this.appId;
        String str5 = this.appName;
        String str6 = this.appVersionCode;
        String str7 = this.adjustId;
        String str8 = this.userId;
        String str9 = this.uaId;
        String str10 = this.clientId;
        String str11 = this.sessionId;
        String str12 = this.sdkVersionName;
        String str13 = this.globalEntityId;
        String str14 = this.consent;
        long j12 = this.sessionOffset;
        String str15 = this.eventVariables;
        String str16 = this.ecommerceItems;
        String str17 = this.ecommerceComponents;
        boolean z5 = this.isDebug;
        String str18 = this.eventAction;
        String str19 = this.appBuildVersion;
        String str20 = this.rechargeTo;
        String str21 = this.firebaseInstanceId;
        Integer num = this.priority;
        StringBuilder n = f.n("HitEvent(id=", j10, ", timestamp=");
        n.append(j11);
        n.append(", payloadTimeStamp=");
        n.append(str);
        B.z(n, ", country=", str2, ", advertisingId=", str3);
        B.z(n, ", appId=", str4, ", appName=", str5);
        B.z(n, ", appVersionCode=", str6, ", adjustId=", str7);
        B.z(n, ", userId=", str8, ", uaId=", str9);
        B.z(n, ", clientId=", str10, ", sessionId=", str11);
        B.z(n, ", sdkVersionName=", str12, ", globalEntityId=", str13);
        n.append(", consent=");
        n.append(str14);
        n.append(", sessionOffset=");
        n.append(j12);
        n.append(", eventVariables=");
        n.append(str15);
        B.z(n, ", ecommerceItems=", str16, ", ecommerceComponents=", str17);
        n.append(", isDebug=");
        n.append(z5);
        n.append(", eventAction=");
        n.append(str18);
        B.z(n, ", appBuildVersion=", str19, ", rechargeTo=", str20);
        n.append(", firebaseInstanceId=");
        n.append(str21);
        n.append(", priority=");
        n.append(num);
        n.append(")");
        return n.toString();
    }

    public /* synthetic */ HitEvent(long j10, long j11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, long j12, String str15, String str16, String str17, boolean z5, String str18, String str19, String str20, String str21, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, j11, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, (i10 & 65536) != 0 ? 0L : j12, str15, (i10 & 262144) != 0 ? null : str16, (i10 & 524288) != 0 ? null : str17, (i10 & 1048576) != 0 ? false : z5, (i10 & 2097152) != 0 ? "" : str18, (i10 & 4194304) != 0 ? "" : str19, (i10 & 8388608) != 0 ? "" : str20, (i10 & 16777216) != 0 ? "" : str21, num);
    }
}
