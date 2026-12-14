package com.braze.managers;

import A.B;
import B5.C0182h;
import android.app.ActivityManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.support.BrazeLogger;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class x implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f24797a;

    /* renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f24798b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24799c;

    /* renamed from: d, reason: collision with root package name */
    public final SharedPreferences f24800d;

    /* renamed from: e, reason: collision with root package name */
    public PackageInfo f24801e;

    public x(Context context, BrazeConfigurationProvider configurationProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(configurationProvider, "configurationProvider");
        this.f24797a = context;
        this.f24798b = configurationProvider;
        PackageInfo j10 = j();
        this.f24799c = j10 != null ? j10.versionName : null;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.managers.device_data_provider", 0);
        Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
        this.f24800d = sharedPreferences;
    }

    public static final String a() {
        return "App version code could not be read. Returning null";
    }

    public static final String g() {
        return "Failed to collect background restriction information from Activity Manager";
    }

    public static final String i() {
        return "Caught exception while reading the phone carrier name.";
    }

    public final com.braze.models.outgoing.h b() {
        BrazeConfigurationProvider configurationProvider = this.f24798b;
        Intrinsics.d(configurationProvider, "configurationProvider");
        String valueOf = String.valueOf(Build.VERSION.SDK_INT);
        String h6 = h();
        String str = Build.BRAND;
        if (str == null || StringsKt.G1(str)) {
            str = null;
        }
        String str2 = Build.MODEL;
        Locale locale = Locale.getDefault();
        Intrinsics.c(locale, "getDefault(...)");
        String locale2 = locale.toString();
        Intrinsics.c(locale2, "toString(...)");
        TimeZone timeZone = TimeZone.getDefault();
        Intrinsics.c(timeZone, "getDefault(...)");
        return new com.braze.models.outgoing.h(configurationProvider, valueOf, h6, str, str2, locale2, timeZone.getID(), Boolean.valueOf(d()), Boolean.valueOf(f()), this.f24800d.getString("google_ad_id", null), this.f24800d.contains("ad_tracking_enabled") ? Boolean.valueOf(this.f24800d.getBoolean("ad_tracking_enabled", true)) : null);
    }

    public final String c() {
        PackageInfo j10 = j();
        if (j10 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.s(11), 7, (Object) null);
            return null;
        }
        return (Build.VERSION.SDK_INT >= 28 ? j10.getLongVersionCode() : za.f.W(j10)) + ".0.0.0";
    }

    public final boolean d() {
        Object systemService = this.f24797a.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return ((NotificationManager) systemService).areNotificationsEnabled();
    }

    public final boolean f() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            Object systemService = this.f24797a.getSystemService("activity");
            Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return ((ActivityManager) systemService).isBackgroundRestricted();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new M5.s(10), 4, (Object) null);
            return false;
        }
    }

    public final String h() {
        try {
            Object systemService = this.f24797a.getSystemService("phone");
            Intrinsics.b(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
            if (networkOperatorName != null) {
                return StringsKt.g2(networkOperatorName).toString();
            }
            return null;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new M5.s(9), 4, (Object) null);
            return null;
        }
    }

    public final PackageInfo j() {
        PackageInfo packageInfo = this.f24801e;
        if (packageInfo != null) {
            return packageInfo;
        }
        String packageName = this.f24797a.getPackageName();
        try {
            PackageInfo packageInfo2 = Build.VERSION.SDK_INT >= 33 ? this.f24797a.getPackageManager().getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L)) : this.f24797a.getPackageManager().getPackageInfo(packageName, 0);
            this.f24801e = packageInfo2;
            return packageInfo2;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0182h(packageName, 12), 4, (Object) null);
            ApplicationInfo applicationInfo = this.f24797a.getApplicationInfo();
            PackageInfo packageArchiveInfo = Build.VERSION.SDK_INT >= 33 ? this.f24797a.getPackageManager().getPackageArchiveInfo(applicationInfo.sourceDir, PackageManager.PackageInfoFlags.of(0L)) : this.f24797a.getPackageManager().getPackageArchiveInfo(applicationInfo.sourceDir, 0);
            this.f24801e = packageArchiveInfo;
            return packageArchiveInfo;
        }
    }

    public final void a(boolean z5) {
        this.f24800d.edit().putBoolean("ad_tracking_enabled", !z5).apply();
    }

    public static final String a(String str) {
        return B.m("Unable to inspect package [", str, "]");
    }

    public final void b(String str) {
        if (str == null || StringsKt.G1(str)) {
            str = "";
        }
        this.f24800d.edit().putString("google_ad_id", str).apply();
    }
}
