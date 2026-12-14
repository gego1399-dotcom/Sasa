package com.google.android.gms.common.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Objects;
import io.sentry.SentryBaseEvent;

/* loaded from: classes.dex */
public final class DeviceProperties {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f29238a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f29239b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f29240c;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f29241d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f29242e;

    /* renamed from: f, reason: collision with root package name */
    public static Boolean f29243f;

    /* renamed from: g, reason: collision with root package name */
    public static Boolean f29244g;

    /* renamed from: h, reason: collision with root package name */
    public static Boolean f29245h;

    /* renamed from: i, reason: collision with root package name */
    public static Boolean f29246i;

    /* renamed from: j, reason: collision with root package name */
    public static Boolean f29247j;

    /* renamed from: k, reason: collision with root package name */
    public static Boolean f29248k;

    /* renamed from: l, reason: collision with root package name */
    public static Boolean f29249l;
    public static Boolean m;
    public static Boolean n;

    /* renamed from: o, reason: collision with root package name */
    public static Boolean f29250o;

    /* renamed from: p, reason: collision with root package name */
    public static Boolean f29251p;

    /* renamed from: q, reason: collision with root package name */
    public static Boolean f29252q;

    /* renamed from: r, reason: collision with root package name */
    public static Boolean f29253r;

    private DeviceProperties() {
    }

    public static boolean a(Resources resources) {
        boolean z5 = false;
        if (resources == null) {
            return false;
        }
        if (f29242e == null) {
            Configuration configuration = resources.getConfiguration();
            if ((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600) {
                z5 = true;
            }
            f29242e = Boolean.valueOf(z5);
        }
        return f29242e.booleanValue();
    }

    public static boolean b(Context context) {
        if (f29247j == null) {
            f29247j = Boolean.valueOf(PlatformVersion.isAtLeastO() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f29247j.booleanValue();
    }

    public static boolean isAuto(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f29249l == null) {
            boolean z5 = false;
            if (PlatformVersion.isAtLeastO() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z5 = true;
            }
            f29249l = Boolean.valueOf(z5);
        }
        return f29249l.booleanValue();
    }

    public static boolean isBstar(Context context) {
        if (f29250o == null) {
            boolean z5 = false;
            if (PlatformVersion.isAtLeastR() && context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")) {
                z5 = true;
            }
            f29250o = Boolean.valueOf(z5);
        }
        return f29250o.booleanValue();
    }

    public static boolean isFoldable(Context context) {
        if (f29241d == null) {
            boolean z5 = false;
            if (PlatformVersion.isAtLeastR() && context.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle")) {
                z5 = true;
            }
            f29241d = Boolean.valueOf(z5);
        }
        return f29241d.booleanValue();
    }

    public static boolean isLatchsky(Context context) {
        if (f29245h == null) {
            PackageManager packageManager = context.getPackageManager();
            boolean z5 = false;
            if (packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services")) {
                z5 = true;
            }
            f29245h = Boolean.valueOf(z5);
        }
        return f29245h.booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        if (r0.charAt(0) <= 'C') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c9, code lost:
    
        if (com.google.android.gms.common.util.DeviceProperties.f29253r.booleanValue() == false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isPhone(android.content.Context r5) {
        /*
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.f29238a
            if (r0 != 0) goto Ld3
            boolean r0 = isFoldable(r5)
            r1 = 1
            if (r0 != 0) goto Lcd
            boolean r0 = isTablet(r5)
            r2 = 0
            if (r0 != 0) goto Lcc
            boolean r0 = isWearable(r5)
            if (r0 != 0) goto Lcc
            boolean r0 = b(r5)
            if (r0 != 0) goto Lcc
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.f29248k
            if (r0 != 0) goto L32
            android.content.pm.PackageManager r0 = r5.getPackageManager()
            java.lang.String r3 = "org.chromium.arc"
            boolean r0 = r0.hasSystemFeature(r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.DeviceProperties.f29248k = r0
        L32:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.f29248k
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lcc
            boolean r0 = isAuto(r5)
            if (r0 != 0) goto Lcc
            boolean r0 = isTv(r5)
            if (r0 != 0) goto Lcc
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.n
            if (r0 != 0) goto L5a
            android.content.pm.PackageManager r0 = r5.getPackageManager()
            java.lang.String r3 = "com.google.android.feature.AMATI_EXPERIENCE"
            boolean r0 = r0.hasSystemFeature(r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.DeviceProperties.n = r0
        L5a:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.n
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lcc
            boolean r0 = isBstar(r5)
            if (r0 != 0) goto Lcc
            boolean r0 = isXr(r5)
            if (r0 != 0) goto Lcc
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.f29252q
            if (r0 != 0) goto L82
            android.content.pm.PackageManager r0 = r5.getPackageManager()
            java.lang.String r3 = "com.google.desktop.gms"
            boolean r0 = r0.hasSystemFeature(r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.DeviceProperties.f29252q = r0
        L82:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.f29252q
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lcc
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.f29253r
            if (r0 != 0) goto Lc3
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastV()
            if (r0 != 0) goto L9a
        L98:
            r5 = r2
            goto Lbd
        L9a:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 36
            if (r0 < r3) goto La1
            goto Lb4
        La1:
            java.lang.String r0 = android.os.Build.VERSION.CODENAME
            char r3 = r0.charAt(r2)
            r4 = 66
            if (r3 < r4) goto L98
            char r0 = r0.charAt(r2)
            r3 = 67
            if (r0 <= r3) goto Lb4
            goto L98
        Lb4:
            java.lang.String r0 = "android.hardware.type.xr_peripheral"
            boolean r5 = r5.hasSystemFeature(r0)
            if (r5 == 0) goto L98
            r5 = r1
        Lbd:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            com.google.android.gms.common.util.DeviceProperties.f29253r = r5
        Lc3:
            java.lang.Boolean r5 = com.google.android.gms.common.util.DeviceProperties.f29253r
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto Lcc
            goto Lcd
        Lcc:
            r1 = r2
        Lcd:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.f29238a = r5
        Ld3:
            java.lang.Boolean r5 = com.google.android.gms.common.util.DeviceProperties.f29238a
            boolean r5 = r5.booleanValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isPhone(android.content.Context):boolean");
    }

    public static boolean isPhoneGo(Context context) {
        ActivityManager activityManager;
        boolean z5 = false;
        if (context == null) {
            return false;
        }
        if (f29239b == null) {
            if (isPhone(context)) {
                if (f29246i == null && (activityManager = (ActivityManager) context.getSystemService("activity")) != null) {
                    f29246i = Boolean.valueOf(activityManager.isLowRamDevice());
                }
                if (Objects.equal(f29246i, Boolean.TRUE) && Build.VERSION.SDK_INT >= 27) {
                    z5 = true;
                }
            }
            f29239b = Boolean.valueOf(z5);
        }
        return f29239b.booleanValue();
    }

    public static boolean isSevenInchTablet(Context context) {
        return a(context.getResources());
    }

    public static boolean isSidewinder(Context context) {
        if (f29244g == null) {
            f29244g = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f29244g.booleanValue();
    }

    public static boolean isTablet(Context context) {
        return isTablet(context.getResources());
    }

    public static boolean isTv(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (m == null) {
            boolean z5 = true;
            if (!packageManager.hasSystemFeature("com.google.android.tv") && !packageManager.hasSystemFeature("android.hardware.type.television") && !packageManager.hasSystemFeature("android.software.leanback") && !packageManager.hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE")) {
                z5 = false;
            }
            m = Boolean.valueOf(z5);
        }
        return m.booleanValue();
    }

    public static boolean isUserBuild() {
        int i10 = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        return SentryBaseEvent.JsonKeys.USER.equals(Build.TYPE);
    }

    public static boolean isWearable(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f29243f == null) {
            f29243f = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f29243f.booleanValue();
    }

    public static boolean isWearableWithoutPlayStore(Context context) {
        if (isWearable(context) && !PlatformVersion.isAtLeastN()) {
            return true;
        }
        if (f29244g == null) {
            f29244g = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f29244g.booleanValue()) {
            return !PlatformVersion.isAtLeastO() || PlatformVersion.isAtLeastR();
        }
        return false;
    }

    public static boolean isXr(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f29251p == null) {
            f29251p = Boolean.valueOf(packageManager.hasSystemFeature("android.software.xr.api.spatial"));
        }
        return f29251p.booleanValue();
    }

    public static boolean isTablet(Resources resources) {
        if (resources == null) {
            return false;
        }
        if (f29240c == null) {
            f29240c = Boolean.valueOf((resources.getConfiguration().screenLayout & 15) > 3 || a(resources));
        }
        return f29240c.booleanValue();
    }
}
