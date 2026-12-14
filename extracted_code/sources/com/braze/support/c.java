package com.braze.support;

import A.B;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import c6.C1591d;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f25333a = new c();

    public static final com.braze.enums.e a(Intent intent, ConnectivityManager connectivityManager) {
        Intrinsics.d(intent, "intent");
        Intrinsics.d(connectivityManager, "connectivityManager");
        String action = intent.getAction();
        if (!Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", action)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25333a, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new b6.m(action, 27), 6, (Object) null);
            return com.braze.enums.e.f24448a;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (activeNetworkInfo == null || booleanExtra) {
                return com.braze.enums.e.f24448a;
            }
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                return (type == 1 || type == 6) ? com.braze.enums.e.f24451d : type != 9 ? com.braze.enums.e.f24448a : com.braze.enums.e.f24450c;
            }
            int subtype = activeNetworkInfo.getSubtype();
            return subtype != 3 ? (subtype == 13 || subtype == 20) ? com.braze.enums.e.f24451d : com.braze.enums.e.f24449b : com.braze.enums.e.f24450c;
        } catch (SecurityException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25333a, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1591d(24), 4, (Object) null);
            return com.braze.enums.e.f24448a;
        }
    }

    public static final String a() {
        return "Failed to get active network information. Ensure the permission android.permission.ACCESS_NETWORK_STATE is defined in your AndroidManifest.xml";
    }

    public static final String a(String str) {
        return B.m("Unexpected system broadcast received [", str, "]");
    }

    public static final com.braze.enums.e a(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return com.braze.enums.e.f24448a;
        }
        int min = Math.min(networkCapabilities.getLinkDownstreamBandwidthKbps(), networkCapabilities.getLinkUpstreamBandwidthKbps());
        if (min > 14000) {
            return com.braze.enums.e.f24451d;
        }
        if (min > 4000) {
            return com.braze.enums.e.f24450c;
        }
        return com.braze.enums.e.f24449b;
    }
}
