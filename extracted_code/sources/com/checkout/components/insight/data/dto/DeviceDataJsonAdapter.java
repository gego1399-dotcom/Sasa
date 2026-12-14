package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import io.sentry.SentryBaseEvent;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/DeviceDataJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/DeviceData;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeviceDataJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25880o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25881p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25882q;

    /* renamed from: r, reason: collision with root package name */
    public volatile Constructor f25883r;

    public DeviceDataJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("product_version", SentryBaseEvent.JsonKeys.PLATFORM, "os_version", "device_name", "app_install_id", "app_package_name", "app_package_version", "accessibility", "framework");
        u uVar = u.f50854a;
        this.f25880o = moshi.b(String.class, uVar, "productVersion");
        this.f25881p = moshi.b(Accessibility.class, uVar, "accessibility");
        this.f25882q = moshi.b(FrameworkData.class, uVar, "framework");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        String str;
        Intrinsics.d(reader, "reader");
        reader.D();
        int i10 = -1;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Accessibility accessibility = null;
        FrameworkData frameworkData = null;
        while (true) {
            String str9 = str2;
            String str10 = str3;
            String str11 = str4;
            String str12 = str5;
            String str13 = str6;
            String str14 = str7;
            String str15 = str8;
            Accessibility accessibility2 = accessibility;
            FrameworkData frameworkData2 = frameworkData;
            if (!reader.hasNext()) {
                reader.F();
                if (i10 == -257) {
                    if (str9 == null) {
                        throw f.g("productVersion", "product_version", reader);
                    }
                    if (str10 == null) {
                        throw f.g(SentryBaseEvent.JsonKeys.PLATFORM, SentryBaseEvent.JsonKeys.PLATFORM, reader);
                    }
                    if (str11 == null) {
                        throw f.g("osVersion", "os_version", reader);
                    }
                    if (str12 == null) {
                        throw f.g("deviceName", "device_name", reader);
                    }
                    if (str13 == null) {
                        throw f.g("appInstallId", "app_install_id", reader);
                    }
                    if (str14 == null) {
                        throw f.g("appPackageName", "app_package_name", reader);
                    }
                    if (str15 != null) {
                        return new DeviceData(str9, str10, str11, str12, str13, str14, str15, accessibility2, frameworkData2);
                    }
                    throw f.g("appPackageNameVersion", "app_package_version", reader);
                }
                int i11 = i10;
                Constructor constructor = this.f25883r;
                if (constructor == null) {
                    str = "product_version";
                    constructor = DeviceData.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class, String.class, Accessibility.class, FrameworkData.class, Integer.TYPE, f.f9238c);
                    this.f25883r = constructor;
                    Intrinsics.c(constructor, "also(...)");
                } else {
                    str = "product_version";
                }
                if (str9 == null) {
                    throw f.g("productVersion", str, reader);
                }
                if (str10 == null) {
                    throw f.g(SentryBaseEvent.JsonKeys.PLATFORM, SentryBaseEvent.JsonKeys.PLATFORM, reader);
                }
                if (str11 == null) {
                    throw f.g("osVersion", "os_version", reader);
                }
                if (str12 == null) {
                    throw f.g("deviceName", "device_name", reader);
                }
                if (str13 == null) {
                    throw f.g("appInstallId", "app_install_id", reader);
                }
                if (str14 == null) {
                    throw f.g("appPackageName", "app_package_name", reader);
                }
                if (str15 == null) {
                    throw f.g("appPackageNameVersion", "app_package_version", reader);
                }
                Object newInstance = constructor.newInstance(str9, str10, str11, str12, str13, str14, str15, accessibility2, frameworkData2, Integer.valueOf(i11), null);
                Intrinsics.c(newInstance, "newInstance(...)");
                return (DeviceData) newInstance;
            }
            int i12 = i10;
            switch (reader.h(this.n)) {
                case -1:
                    reader.j();
                    reader.N();
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
                case 0:
                    str2 = (String) this.f25880o.fromJson(reader);
                    if (str2 == null) {
                        throw f.m("productVersion", "product_version", reader);
                    }
                    i10 = i12;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
                case 1:
                    str3 = (String) this.f25880o.fromJson(reader);
                    if (str3 == null) {
                        throw f.m(SentryBaseEvent.JsonKeys.PLATFORM, SentryBaseEvent.JsonKeys.PLATFORM, reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
                case 2:
                    str4 = (String) this.f25880o.fromJson(reader);
                    if (str4 == null) {
                        throw f.m("osVersion", "os_version", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
                case 3:
                    str5 = (String) this.f25880o.fromJson(reader);
                    if (str5 == null) {
                        throw f.m("deviceName", "device_name", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
                case 4:
                    str6 = (String) this.f25880o.fromJson(reader);
                    if (str6 == null) {
                        throw f.m("appInstallId", "app_install_id", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str7 = str14;
                    str8 = str15;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
                case 5:
                    String str16 = (String) this.f25880o.fromJson(reader);
                    if (str16 == null) {
                        throw f.m("appPackageName", "app_package_name", reader);
                    }
                    str7 = str16;
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str8 = str15;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
                case 6:
                    String str17 = (String) this.f25880o.fromJson(reader);
                    if (str17 == null) {
                        throw f.m("appPackageNameVersion", "app_package_version", reader);
                    }
                    str8 = str17;
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
                case 7:
                    accessibility = (Accessibility) this.f25881p.fromJson(reader);
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    frameworkData = frameworkData2;
                case 8:
                    frameworkData = (FrameworkData) this.f25882q.fromJson(reader);
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    accessibility = accessibility2;
                    i10 = -257;
                default:
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    accessibility = accessibility2;
                    frameworkData = frameworkData2;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        DeviceData deviceData = (DeviceData) obj;
        Intrinsics.d(writer, "writer");
        if (deviceData == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("product_version");
        String str = deviceData.productVersion;
        r rVar = this.f25880o;
        rVar.toJson(writer, str);
        writer.g(SentryBaseEvent.JsonKeys.PLATFORM);
        rVar.toJson(writer, deviceData.f25872b);
        writer.g("os_version");
        rVar.toJson(writer, deviceData.osVersion);
        writer.g("device_name");
        rVar.toJson(writer, deviceData.deviceName);
        writer.g("app_install_id");
        rVar.toJson(writer, deviceData.appInstallId);
        writer.g("app_package_name");
        rVar.toJson(writer, deviceData.appPackageName);
        writer.g("app_package_version");
        rVar.toJson(writer, deviceData.appPackageNameVersion);
        writer.g("accessibility");
        this.f25881p.toJson(writer, deviceData.f25878h);
        writer.g("framework");
        this.f25882q.toJson(writer, deviceData.f25879i);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(32, "GeneratedJsonAdapter(DeviceData)");
    }
}
