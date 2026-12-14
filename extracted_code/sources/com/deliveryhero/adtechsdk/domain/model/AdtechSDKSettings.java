package com.deliveryhero.adtechsdk.domain.model;

import A.B;
import Rh.C;
import com.checkout.components.wallet.BuildConfig;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011¨\u0006("}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "", "isStaging", "", "globalEntityId", "", "locale", "deviceId", "appVersionCode", "isDebuggerEnabled", "debuggerAddress", "videoCacheSize", "", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;J)V", "()Z", "getGlobalEntityId", "()Ljava/lang/String;", "getLocale", "getDeviceId", "getAppVersionCode", "getDebuggerAddress", "getVideoCacheSize", "()J", SentryBaseEvent.JsonKeys.PLATFORM, "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class AdtechSDKSettings {
    private final String appVersionCode;
    private final String debuggerAddress;
    private final String deviceId;
    private final String globalEntityId;
    private final boolean isDebuggerEnabled;
    private final boolean isStaging;
    private final String locale;
    private final String platform;
    private final long videoCacheSize;

    public AdtechSDKSettings(boolean z5, String globalEntityId, String locale, String deviceId, String appVersionCode, boolean z6, String debuggerAddress, long j10) {
        Intrinsics.d(globalEntityId, "globalEntityId");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(deviceId, "deviceId");
        Intrinsics.d(appVersionCode, "appVersionCode");
        Intrinsics.d(debuggerAddress, "debuggerAddress");
        this.isStaging = z5;
        this.globalEntityId = globalEntityId;
        this.locale = locale;
        this.deviceId = deviceId;
        this.appVersionCode = appVersionCode;
        this.isDebuggerEnabled = z6;
        this.debuggerAddress = debuggerAddress;
        this.videoCacheSize = j10;
        this.platform = BuildConfig.PLATFORM_TYPE;
    }

    public static /* synthetic */ AdtechSDKSettings copy$default(AdtechSDKSettings adtechSDKSettings, boolean z5, String str, String str2, String str3, String str4, boolean z6, String str5, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z5 = adtechSDKSettings.isStaging;
        }
        if ((i10 & 2) != 0) {
            str = adtechSDKSettings.globalEntityId;
        }
        if ((i10 & 4) != 0) {
            str2 = adtechSDKSettings.locale;
        }
        if ((i10 & 8) != 0) {
            str3 = adtechSDKSettings.deviceId;
        }
        if ((i10 & 16) != 0) {
            str4 = adtechSDKSettings.appVersionCode;
        }
        if ((i10 & 32) != 0) {
            z6 = adtechSDKSettings.isDebuggerEnabled;
        }
        if ((i10 & 64) != 0) {
            str5 = adtechSDKSettings.debuggerAddress;
        }
        if ((i10 & 128) != 0) {
            j10 = adtechSDKSettings.videoCacheSize;
        }
        long j11 = j10;
        boolean z10 = z6;
        String str6 = str5;
        String str7 = str4;
        String str8 = str2;
        return adtechSDKSettings.copy(z5, str, str8, str3, str7, z10, str6, j11);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsStaging() {
        return this.isStaging;
    }

    /* renamed from: component2, reason: from getter */
    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAppVersionCode() {
        return this.appVersionCode;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsDebuggerEnabled() {
        return this.isDebuggerEnabled;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDebuggerAddress() {
        return this.debuggerAddress;
    }

    /* renamed from: component8, reason: from getter */
    public final long getVideoCacheSize() {
        return this.videoCacheSize;
    }

    public final AdtechSDKSettings copy(boolean isStaging, String globalEntityId, String locale, String deviceId, String appVersionCode, boolean isDebuggerEnabled, String debuggerAddress, long videoCacheSize) {
        Intrinsics.d(globalEntityId, "globalEntityId");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(deviceId, "deviceId");
        Intrinsics.d(appVersionCode, "appVersionCode");
        Intrinsics.d(debuggerAddress, "debuggerAddress");
        return new AdtechSDKSettings(isStaging, globalEntityId, locale, deviceId, appVersionCode, isDebuggerEnabled, debuggerAddress, videoCacheSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdtechSDKSettings)) {
            return false;
        }
        AdtechSDKSettings adtechSDKSettings = (AdtechSDKSettings) other;
        return this.isStaging == adtechSDKSettings.isStaging && Intrinsics.areEqual(this.globalEntityId, adtechSDKSettings.globalEntityId) && Intrinsics.areEqual(this.locale, adtechSDKSettings.locale) && Intrinsics.areEqual(this.deviceId, adtechSDKSettings.deviceId) && Intrinsics.areEqual(this.appVersionCode, adtechSDKSettings.appVersionCode) && this.isDebuggerEnabled == adtechSDKSettings.isDebuggerEnabled && Intrinsics.areEqual(this.debuggerAddress, adtechSDKSettings.debuggerAddress) && this.videoCacheSize == adtechSDKSettings.videoCacheSize;
    }

    public final String getAppVersionCode() {
        return this.appVersionCode;
    }

    public final String getDebuggerAddress() {
        return this.debuggerAddress;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final long getVideoCacheSize() {
        return this.videoCacheSize;
    }

    public int hashCode() {
        return Long.hashCode(this.videoCacheSize) + C.e(B.h(C.e(C.e(C.e(C.e(Boolean.hashCode(this.isStaging) * 31, 31, this.globalEntityId), 31, this.locale), 31, this.deviceId), 31, this.appVersionCode), 31, this.isDebuggerEnabled), 31, this.debuggerAddress);
    }

    public final boolean isDebuggerEnabled() {
        return this.isDebuggerEnabled;
    }

    public final boolean isStaging() {
        return this.isStaging;
    }

    public String toString() {
        boolean z5 = this.isStaging;
        String str = this.globalEntityId;
        String str2 = this.locale;
        String str3 = this.deviceId;
        String str4 = this.appVersionCode;
        boolean z6 = this.isDebuggerEnabled;
        String str5 = this.debuggerAddress;
        long j10 = this.videoCacheSize;
        StringBuilder sb2 = new StringBuilder("AdtechSDKSettings(isStaging=");
        sb2.append(z5);
        sb2.append(", globalEntityId=");
        sb2.append(str);
        sb2.append(", locale=");
        B.z(sb2, str2, ", deviceId=", str3, ", appVersionCode=");
        sb2.append(str4);
        sb2.append(", isDebuggerEnabled=");
        sb2.append(z6);
        sb2.append(", debuggerAddress=");
        sb2.append(str5);
        sb2.append(", videoCacheSize=");
        sb2.append(j10);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ AdtechSDKSettings(boolean z5, String str, String str2, String str3, String str4, boolean z6, String str5, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, str, str2, str3, str4, (i10 & 32) != 0 ? false : z6, (i10 & 64) != 0 ? "" : str5, (i10 & 128) != 0 ? 157286400L : j10);
    }
}
