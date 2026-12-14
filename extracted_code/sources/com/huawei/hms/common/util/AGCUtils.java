package com.huawei.hms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidException;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import java.util.ArrayList;
import java.util.HashMap;
import uf.c;
import wf.C5110b;
import yf.C5347c;

/* loaded from: classes4.dex */
public class AGCUtils {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0073 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(android.content.Context r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "AGCUtils"
            java.lang.String r1 = "Get "
            java.lang.String r2 = ""
            r3 = 0
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> L32 java.lang.NullPointerException -> L34 java.io.IOException -> L36
            r4.<init>()     // Catch: java.lang.Throwable -> L32 java.lang.NullPointerException -> L34 java.io.IOException -> L36
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L32 java.lang.NullPointerException -> L34 java.io.IOException -> L36
            r5.<init>()     // Catch: java.lang.Throwable -> L32 java.lang.NullPointerException -> L34 java.io.IOException -> L36
            android.content.res.Resources r6 = r8.getResources()     // Catch: java.lang.Throwable -> L32 java.lang.NullPointerException -> L34 java.io.IOException -> L36
            android.content.res.AssetManager r6 = r6.getAssets()     // Catch: java.lang.Throwable -> L32 java.lang.NullPointerException -> L34 java.io.IOException -> L36
            java.lang.String r7 = "agconnect-services.json"
            java.io.InputStream r6 = r6.open(r7)     // Catch: java.lang.Throwable -> L32 java.lang.NullPointerException -> L34 java.io.IOException -> L36
            wf.b r7 = new wf.b     // Catch: java.lang.Throwable -> L29 java.lang.NullPointerException -> L2c java.io.IOException -> L2f
            r7.<init>(r8, r6, r4, r5)     // Catch: java.lang.Throwable -> L29 java.lang.NullPointerException -> L2c java.io.IOException -> L2f
            java.lang.String r8 = r7.getString(r9, r3)     // Catch: java.lang.Throwable -> L29 java.lang.NullPointerException -> L2c java.io.IOException -> L2f
            goto L6a
        L29:
            r8 = move-exception
            r3 = r6
            goto L8b
        L2c:
            r8 = move-exception
            r3 = r6
            goto L38
        L2f:
            r8 = move-exception
            r3 = r6
            goto L52
        L32:
            r8 = move-exception
            goto L8b
        L34:
            r8 = move-exception
            goto L38
        L36:
            r8 = move-exception
            goto L52
        L38:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L32
            r4.append(r9)     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = " with AGConnectServicesConfig failed: "
            r4.append(r1)     // Catch: java.lang.Throwable -> L32
            r4.append(r8)     // Catch: java.lang.Throwable -> L32
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Throwable -> L32
            com.huawei.hms.support.log.HMSLog.e(r0, r8)     // Catch: java.lang.Throwable -> L32
        L4f:
            r8 = r2
            r6 = r3
            goto L6a
        L52:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L32
            r4.append(r9)     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = " failed: "
            r4.append(r1)     // Catch: java.lang.Throwable -> L32
            r4.append(r8)     // Catch: java.lang.Throwable -> L32
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Throwable -> L32
            com.huawei.hms.support.log.HMSLog.e(r0, r8)     // Catch: java.lang.Throwable -> L32
            goto L4f
        L6a:
            com.huawei.hms.utils.IOUtils.closeQuietly(r6)
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 != 0) goto L74
            return r8
        L74:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "The "
            r8.<init>(r1)
            r8.append(r9)
            java.lang.String r9 = " is null."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.huawei.hms.support.log.HMSLog.e(r0, r8)
            return r2
        L8b:
            com.huawei.hms.utils.IOUtils.closeQuietly(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.common.util.AGCUtils.a(android.content.Context, java.lang.String):java.lang.String");
    }

    private static String b(Context context) {
        Bundle bundle;
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("com.huawei.hms.client.cpid")) == null) {
                HMSLog.i("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
                return "";
            }
            String valueOf = String.valueOf(obj);
            return valueOf.startsWith("cpid=") ? valueOf.substring(5) : valueOf;
        } catch (AndroidException unused) {
            HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
            return "";
        } catch (RuntimeException e10) {
            HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.", e10);
            return "";
        }
    }

    private static boolean c(Context context) {
        return context.getPackageName().equals(HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService());
    }

    public static String getAppId(Context context) {
        String str;
        if (context == null) {
            HMSLog.w("AGCUtils", "getAppId context is null");
            return "";
        }
        if (c(context)) {
            str = a(context, "client/app_id");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        } else {
            str = null;
        }
        try {
            c a2 = c.a();
            if (((C5347c) a2).f58530a.getContext() != context) {
                a2 = C5347c.d(new C5110b(context, null, new HashMap(), new ArrayList()), false);
            }
            str = ((C5347c) a2).f58530a.getString("client/app_id");
        } catch (NullPointerException unused) {
            HMSLog.e("AGCUtils", "Get appId with AGConnectServicesConfig failed");
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String a10 = a(context);
        return !TextUtils.isEmpty(a10) ? a10 : a(context, "client/app_id");
    }

    public static String getCpId(Context context) {
        if (context == null) {
            HMSLog.w("AGCUtils", "getCpId context is null");
            return "";
        }
        if (c(context)) {
            return a(context, "client/cp_id");
        }
        String str = null;
        try {
            c a2 = c.a();
            if (((C5347c) a2).f58530a.getContext() != context) {
                a2 = C5347c.d(new C5110b(context, null, new HashMap(), new ArrayList()), false);
            }
            str = ((C5347c) a2).f58530a.getString("client/cp_id");
        } catch (NullPointerException unused) {
            HMSLog.e("AGCUtils", "Get cpid with AGConnectServicesConfig failed");
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String b7 = b(context);
        return !TextUtils.isEmpty(b7) ? b7 : a(context, "client/cp_id");
    }

    private static String a(Context context) {
        Bundle bundle;
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get("com.huawei.hms.client.appid")) != null) {
                String valueOf = String.valueOf(obj);
                return valueOf.startsWith("appid=") ? valueOf.substring(6) : valueOf;
            }
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        } catch (AndroidException unused) {
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        } catch (RuntimeException e10) {
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.", e10);
            return "";
        }
    }
}
