package com.huawei.hms.support.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.AndroidException;
import com.huawei.hms.base.log.a;
import com.huawei.hms.base.log.b;

/* loaded from: classes.dex */
public class HMSLog {

    /* renamed from: a, reason: collision with root package name */
    private static final b f35022a = new b();

    private static String a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 16384);
                return "HMS-" + packageInfo.versionName + "(" + packageInfo.versionCode + ")";
            } catch (AndroidException | RuntimeException unused) {
            }
        }
        return "HMS-[unknown-version]";
    }

    public static void d(String str, String str2) {
        f35022a.a(3, str, str2);
    }

    public static void e(String str, String str2) {
        f35022a.a(6, str, str2);
    }

    public static void i(String str, String str2) {
        f35022a.a(4, str, str2);
    }

    public static void init(Context context, int i10, String str) {
        b bVar = f35022a;
        bVar.a(context, i10, str);
        bVar.a(str, "============================================================================\n====== " + a(context) + "\n============================================================================");
    }

    public static boolean isErrorEnable() {
        return f35022a.a(6);
    }

    public static boolean isInfoEnable() {
        return f35022a.a(4);
    }

    public static boolean isWarnEnable() {
        return f35022a.a(5);
    }

    public static void setExtLogger(HMSExtLogger hMSExtLogger, boolean z5) throws IllegalArgumentException {
        if (hMSExtLogger == null) {
            throw new IllegalArgumentException("extLogger is not able to be null");
        }
        a aVar = new a(hMSExtLogger);
        if (z5) {
            f35022a.a(aVar);
        } else {
            f35022a.a().a(aVar);
        }
    }

    public static void w(String str, String str2) {
        f35022a.a(5, str, str2);
    }

    public static void e(String str, String str2, Throwable th2) {
        f35022a.b(6, str, str2, th2);
    }

    public static void e(String str, long j10, String str2) {
        f35022a.a(6, str, "[" + j10 + "] " + str2);
    }

    public static void e(String str, long j10, String str2, Throwable th2) {
        f35022a.b(6, str, "[" + j10 + "] " + str2, th2);
    }
}
