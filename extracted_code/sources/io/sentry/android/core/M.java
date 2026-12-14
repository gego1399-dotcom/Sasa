package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.appcompat.widget.C1243n0;
import ci.C1636m;
import com.google.android.gms.internal.measurement.H6;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.protocol.C3879a;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final H6 f48186a = new H6(new C1243n0(21));

    /* renamed from: b, reason: collision with root package name */
    public static final H6 f48187b = new H6(new C1243n0(22));

    /* renamed from: c, reason: collision with root package name */
    public static final H6 f48188c = new H6(new C1243n0(23));

    /* renamed from: d, reason: collision with root package name */
    public static final H6 f48189d = new H6(new C1243n0(24));

    /* renamed from: e, reason: collision with root package name */
    public static final H6 f48190e = new H6(new C1243n0(25));

    public static /* synthetic */ ApplicationInfo a(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ PackageInfo b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String c(ILogger iLogger) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th2) {
            iLogger.j(SentryLevel.ERROR, "Error getting device family.", th2);
            return null;
        }
    }

    public static ActivityManager.MemoryInfo d(Context context, ILogger iLogger) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            iLogger.n(SentryLevel.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th2) {
            iLogger.j(SentryLevel.ERROR, "Error getting MemoryInfo.", th2);
            return null;
        }
    }

    public static PackageInfo e(Context context, ILogger iLogger, N n) {
        try {
            n.getClass();
            return Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(4096)) : context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
        } catch (Throwable th2) {
            iLogger.j(SentryLevel.ERROR, "Error getting package info.", th2);
            return null;
        }
    }

    public static PackageInfo f(Context context, N n) {
        n.getClass();
        return Build.VERSION.SDK_INT >= 33 ? (PackageInfo) f48186a.a(context) : (PackageInfo) f48187b.a(context);
    }

    public static String g(PackageInfo packageInfo, N n) {
        n.getClass();
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }

    public static boolean h() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            return runningAppProcessInfo.importance == 100;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void i(PackageInfo packageInfo, N n, S s6, C3879a c3879a) {
        c3879a.f49286a = packageInfo.packageName;
        c3879a.f49291f = packageInfo.versionName;
        c3879a.f49292g = g(packageInfo, n);
        HashMap hashMap = new HashMap();
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && strArr.length > 0 && iArr != null && iArr.length > 0) {
            for (int i10 = 0; i10 < strArr.length; i10++) {
                String str = strArr[i10];
                hashMap.put(str.substring(str.lastIndexOf(46) + 1), (iArr[i10] & 2) == 2 ? "granted" : "not_granted");
            }
        }
        c3879a.f49293h = hashMap;
        if (s6 != null) {
            try {
                C1636m c1636m = s6.f48211f;
                if (c1636m != null) {
                    c3879a.f49297l = Boolean.valueOf(c1636m.f23980b);
                    String[] strArr2 = (String[]) c1636m.f23981c;
                    if (strArr2 != null) {
                        c3879a.m = Arrays.asList(strArr2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
