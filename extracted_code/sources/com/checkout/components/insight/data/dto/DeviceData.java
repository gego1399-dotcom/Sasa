package com.checkout.components.insight.data.dto;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import io.sentry.SentryBaseEvent;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4630b;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0081\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJn\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\u0015R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001c\u0010\u0015R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u0012\u0004\b \u0010\u0017\u001a\u0004\b\u001f\u0010\u0015R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u0013\u0012\u0004\b#\u0010\u0017\u001a\u0004\b\"\u0010\u0015R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u0013\u0012\u0004\b&\u0010\u0017\u001a\u0004\b%\u0010\u0015¨\u0006'"}, d2 = {"Lcom/checkout/components/insight/data/dto/DeviceData;", "", "", "productVersion", SentryBaseEvent.JsonKeys.PLATFORM, "osVersion", "deviceName", "appInstallId", "appPackageName", "appPackageNameVersion", "Lcom/checkout/components/insight/data/dto/Accessibility;", "accessibility", "Lcom/checkout/components/insight/data/dto/FrameworkData;", "framework", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/insight/data/dto/Accessibility;Lcom/checkout/components/insight/data/dto/FrameworkData;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/insight/data/dto/Accessibility;Lcom/checkout/components/insight/data/dto/FrameworkData;)Lcom/checkout/components/insight/data/dto/DeviceData;", "a", "Ljava/lang/String;", "getProductVersion", "()Ljava/lang/String;", "getProductVersion$annotations", "()V", "c", "getOsVersion", "getOsVersion$annotations", "d", "getDeviceName", "getDeviceName$annotations", "e", "getAppInstallId", "getAppInstallId$annotations", "f", "getAppPackageName", "getAppPackageName$annotations", "g", "getAppPackageNameVersion", "getAppPackageNameVersion$annotations", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DeviceData {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String productVersion;

    /* renamed from: b, reason: collision with root package name */
    public final String f25872b;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String osVersion;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String deviceName;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String appInstallId;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final String appPackageName;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final String appPackageNameVersion;

    /* renamed from: h, reason: collision with root package name */
    public final Accessibility f25878h;

    /* renamed from: i, reason: collision with root package name */
    public final FrameworkData f25879i;

    public DeviceData(@InterfaceC0529o(name = "product_version") String productVersion, String platform, @InterfaceC0529o(name = "os_version") String osVersion, @InterfaceC0529o(name = "device_name") String deviceName, @InterfaceC0529o(name = "app_install_id") String appInstallId, @InterfaceC0529o(name = "app_package_name") String appPackageName, @InterfaceC0529o(name = "app_package_version") String appPackageNameVersion, Accessibility accessibility, FrameworkData frameworkData) {
        Intrinsics.d(productVersion, "productVersion");
        Intrinsics.d(platform, "platform");
        Intrinsics.d(osVersion, "osVersion");
        Intrinsics.d(deviceName, "deviceName");
        Intrinsics.d(appInstallId, "appInstallId");
        Intrinsics.d(appPackageName, "appPackageName");
        Intrinsics.d(appPackageNameVersion, "appPackageNameVersion");
        this.productVersion = productVersion;
        this.f25872b = platform;
        this.osVersion = osVersion;
        this.deviceName = deviceName;
        this.appInstallId = appInstallId;
        this.appPackageName = appPackageName;
        this.appPackageNameVersion = appPackageNameVersion;
        this.f25878h = accessibility;
        this.f25879i = frameworkData;
    }

    @InterfaceC0529o(name = "app_install_id")
    public static /* synthetic */ void getAppInstallId$annotations() {
    }

    @InterfaceC0529o(name = "app_package_name")
    public static /* synthetic */ void getAppPackageName$annotations() {
    }

    @InterfaceC0529o(name = "app_package_version")
    public static /* synthetic */ void getAppPackageNameVersion$annotations() {
    }

    @InterfaceC0529o(name = "device_name")
    public static /* synthetic */ void getDeviceName$annotations() {
    }

    @InterfaceC0529o(name = "os_version")
    public static /* synthetic */ void getOsVersion$annotations() {
    }

    @InterfaceC0529o(name = "product_version")
    public static /* synthetic */ void getProductVersion$annotations() {
    }

    public final DeviceData copy(@InterfaceC0529o(name = "product_version") String productVersion, String platform, @InterfaceC0529o(name = "os_version") String osVersion, @InterfaceC0529o(name = "device_name") String deviceName, @InterfaceC0529o(name = "app_install_id") String appInstallId, @InterfaceC0529o(name = "app_package_name") String appPackageName, @InterfaceC0529o(name = "app_package_version") String appPackageNameVersion, Accessibility accessibility, FrameworkData framework) {
        Intrinsics.d(productVersion, "productVersion");
        Intrinsics.d(platform, "platform");
        Intrinsics.d(osVersion, "osVersion");
        Intrinsics.d(deviceName, "deviceName");
        Intrinsics.d(appInstallId, "appInstallId");
        Intrinsics.d(appPackageName, "appPackageName");
        Intrinsics.d(appPackageNameVersion, "appPackageNameVersion");
        return new DeviceData(productVersion, platform, osVersion, deviceName, appInstallId, appPackageName, appPackageNameVersion, accessibility, framework);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceData)) {
            return false;
        }
        DeviceData deviceData = (DeviceData) obj;
        return Intrinsics.areEqual(this.productVersion, deviceData.productVersion) && Intrinsics.areEqual(this.f25872b, deviceData.f25872b) && Intrinsics.areEqual(this.osVersion, deviceData.osVersion) && Intrinsics.areEqual(this.deviceName, deviceData.deviceName) && Intrinsics.areEqual(this.appInstallId, deviceData.appInstallId) && Intrinsics.areEqual(this.appPackageName, deviceData.appPackageName) && Intrinsics.areEqual(this.appPackageNameVersion, deviceData.appPackageNameVersion) && Intrinsics.areEqual(this.f25878h, deviceData.f25878h) && Intrinsics.areEqual(this.f25879i, deviceData.f25879i);
    }

    public final int hashCode() {
        int c2 = AbstractC4630b.c(this.appPackageNameVersion, AbstractC4630b.c(this.appPackageName, AbstractC4630b.c(this.appInstallId, AbstractC4630b.c(this.deviceName, AbstractC4630b.c(this.osVersion, AbstractC4630b.c(this.f25872b, this.productVersion.hashCode() * 31))))));
        Accessibility accessibility = this.f25878h;
        int hashCode = (c2 + (accessibility == null ? 0 : Boolean.hashCode(accessibility.largeText))) * 31;
        FrameworkData frameworkData = this.f25879i;
        return hashCode + (frameworkData != null ? frameworkData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = f.p("DeviceData(productVersion=", this.productVersion, ", platform=", this.f25872b, ", osVersion=");
        B.z(p10, this.osVersion, ", deviceName=", this.deviceName, ", appInstallId=");
        B.z(p10, this.appInstallId, ", appPackageName=", this.appPackageName, ", appPackageNameVersion=");
        p10.append(this.appPackageNameVersion);
        p10.append(", accessibility=");
        p10.append(this.f25878h);
        p10.append(", framework=");
        p10.append(this.f25879i);
        p10.append(")");
        return p10.toString();
    }

    public /* synthetic */ DeviceData(String str, String str2, String str3, String str4, String str5, String str6, String str7, Accessibility accessibility, FrameworkData frameworkData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, accessibility, (i10 & 256) != 0 ? null : frameworkData);
    }
}
