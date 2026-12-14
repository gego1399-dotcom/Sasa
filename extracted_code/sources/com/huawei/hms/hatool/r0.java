package com.huawei.hms.hatool;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.huawei.hms.android.SystemUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class r0 {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f34332a = {1, 6, 7, 9};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f34333b = {0, 2, 3, 4, 5};

    /* renamed from: c, reason: collision with root package name */
    private static final Map<Integer, String> f34334c = new a();

    public static class a extends HashMap<Integer, String> {
        public a() {
            put(1, "2G");
            put(2, "2G");
            put(4, "2G");
            put(7, "2G");
            put(11, "2G");
            put(3, "3G");
            put(8, "3G");
            put(9, "3G");
            put(10, "3G");
            put(15, "3G");
            put(5, "3G");
            put(6, "3G");
            put(12, "3G");
            put(14, "3G");
            put(13, "4G");
            if (Build.VERSION.SDK_INT >= 29) {
                put(20, "5G");
            }
        }
    }

    private static NetworkInfo a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable th2) {
            v.b("hmsSdk", "cannot get network state, ensure permission android.permission.ACCESS_NETWORK_STATE in the manifest: " + th2.getMessage());
            return null;
        }
    }

    public static String b(Context context) {
        NetworkInfo a2;
        if (context == null) {
            return SystemUtils.UNKNOWN;
        }
        try {
            a2 = a(context);
        } catch (Throwable unused) {
        }
        if (!b(a2)) {
            return "none";
        }
        if (c(a2)) {
            return "WIFI";
        }
        if (a(a2)) {
            return a(a2.getSubtype());
        }
        return SystemUtils.UNKNOWN;
    }

    private static boolean c(NetworkInfo networkInfo) {
        return (networkInfo == null || Arrays.binarySearch(f34332a, networkInfo.getType()) == -1) ? false : true;
    }

    private static String a(int i10) {
        Map<Integer, String> map = f34334c;
        String str = map.containsKey(Integer.valueOf(i10)) ? map.get(Integer.valueOf(i10)) : SystemUtils.UNKNOWN;
        return SystemUtils.UNKNOWN.equals(str) ? i10 != 16 ? i10 != 17 ? SystemUtils.UNKNOWN : "3G" : "2G" : str;
    }

    private static boolean b(NetworkInfo networkInfo) {
        return networkInfo != null && networkInfo.isConnected();
    }

    private static boolean a(NetworkInfo networkInfo) {
        return (networkInfo == null || Arrays.binarySearch(f34333b, networkInfo.getType()) == -1) ? false : true;
    }
}
