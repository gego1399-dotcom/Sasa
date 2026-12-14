package com.deliveryhero.adtechsdk.data.model;

import A.B;
import Rh.C;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/DeviceData;", "", User.JsonKeys.GEO, "Lcom/deliveryhero/adtechsdk/data/model/GeoData;", "locale", "", SentryBaseEvent.JsonKeys.PLATFORM, "deviceId", "appId", "appVersionCode", "<init>", "(Lcom/deliveryhero/adtechsdk/data/model/GeoData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGeo", "()Lcom/deliveryhero/adtechsdk/data/model/GeoData;", "getLocale", "()Ljava/lang/String;", "getPlatform", "getDeviceId", "getAppId", "getAppVersionCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DeviceData {
    private final String appId;
    private final String appVersionCode;
    private final String deviceId;
    private final GeoData geo;
    private final String locale;
    private final String platform;

    public DeviceData(GeoData geo, String locale, String platform, String deviceId, String appId, String appVersionCode) {
        Intrinsics.d(geo, "geo");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(platform, "platform");
        Intrinsics.d(deviceId, "deviceId");
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appVersionCode, "appVersionCode");
        this.geo = geo;
        this.locale = locale;
        this.platform = platform;
        this.deviceId = deviceId;
        this.appId = appId;
        this.appVersionCode = appVersionCode;
    }

    public static /* synthetic */ DeviceData copy$default(DeviceData deviceData, GeoData geoData, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            geoData = deviceData.geo;
        }
        if ((i10 & 2) != 0) {
            str = deviceData.locale;
        }
        if ((i10 & 4) != 0) {
            str2 = deviceData.platform;
        }
        if ((i10 & 8) != 0) {
            str3 = deviceData.deviceId;
        }
        if ((i10 & 16) != 0) {
            str4 = deviceData.appId;
        }
        if ((i10 & 32) != 0) {
            str5 = deviceData.appVersionCode;
        }
        String str6 = str4;
        String str7 = str5;
        return deviceData.copy(geoData, str, str2, str3, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final GeoData getGeo() {
        return this.geo;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAppVersionCode() {
        return this.appVersionCode;
    }

    public final DeviceData copy(GeoData geo, String locale, String platform, String deviceId, String appId, String appVersionCode) {
        Intrinsics.d(geo, "geo");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(platform, "platform");
        Intrinsics.d(deviceId, "deviceId");
        Intrinsics.d(appId, "appId");
        Intrinsics.d(appVersionCode, "appVersionCode");
        return new DeviceData(geo, locale, platform, deviceId, appId, appVersionCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceData)) {
            return false;
        }
        DeviceData deviceData = (DeviceData) other;
        return Intrinsics.areEqual(this.geo, deviceData.geo) && Intrinsics.areEqual(this.locale, deviceData.locale) && Intrinsics.areEqual(this.platform, deviceData.platform) && Intrinsics.areEqual(this.deviceId, deviceData.deviceId) && Intrinsics.areEqual(this.appId, deviceData.appId) && Intrinsics.areEqual(this.appVersionCode, deviceData.appVersionCode);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppVersionCode() {
        return this.appVersionCode;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final GeoData getGeo() {
        return this.geo;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public int hashCode() {
        return this.appVersionCode.hashCode() + C.e(C.e(C.e(C.e(this.geo.hashCode() * 31, 31, this.locale), 31, this.platform), 31, this.deviceId), 31, this.appId);
    }

    public String toString() {
        GeoData geoData = this.geo;
        String str = this.locale;
        String str2 = this.platform;
        String str3 = this.deviceId;
        String str4 = this.appId;
        String str5 = this.appVersionCode;
        StringBuilder sb2 = new StringBuilder("DeviceData(geo=");
        sb2.append(geoData);
        sb2.append(", locale=");
        sb2.append(str);
        sb2.append(", platform=");
        B.z(sb2, str2, ", deviceId=", str3, ", appId=");
        return B.r(sb2, str4, ", appVersionCode=", str5, ")");
    }
}
