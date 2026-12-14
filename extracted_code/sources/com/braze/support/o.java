package com.braze.support;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import c6.C1591d;
import c6.C1594g;
import com.braze.support.BrazeLogger;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f25346a = new o();

    public static final boolean a(Context context) {
        Intrinsics.d(context, "context");
        int isGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context);
        if (isGooglePlayServicesAvailable == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25346a, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1591d(29), 7, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25346a, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new I5.a(isGooglePlayServicesAvailable, 15), 7, (Object) null);
        return false;
    }

    public static final String b() {
        return "Google Play Services is available.";
    }

    public static final String c() {
        return "Unexpected exception while checking for com.google.android.gsf";
    }

    public static final boolean b(Context context) {
        Intrinsics.d(context, "context");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.getPackageManager().getPackageInfo(GooglePlayServicesUtilLight.GOOGLE_SERVICES_FRAMEWORK_PACKAGE, PackageManager.PackageInfoFlags.of(0L));
                return true;
            }
            context.getPackageManager().getPackageInfo(GooglePlayServicesUtilLight.GOOGLE_SERVICES_FRAMEWORK_PACKAGE, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25346a, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new C1594g(0), 4, (Object) null);
            return false;
        }
    }

    public static final String a(int i10) {
        return j0.f.f(i10, "Google Play Services is unavailable. Connection result: ");
    }
}
