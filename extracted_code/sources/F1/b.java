package F1;

import A.B;
import A0.AbstractC0071o;
import H1.l;
import T2.i;
import T2.o;
import T2.v;
import T2.x;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.media.MediaCodecInfo;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.common.util.PlatformVersion;
import hd.J;
import hd.l0;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;
import tc.C4874j;
import z2.C5387m;
import z2.E;

/* loaded from: classes.dex */
public abstract class b {
    public static void a(Context context, boolean z5, C4874j c4874j) {
        try {
            if (!(Binder.getCallingUid() == context.getApplicationInfo().uid)) {
                Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                return;
            }
            SharedPreferences.Editor edit = Vb.c.D(context).edit();
            edit.putBoolean("proxy_notification_initialized", true);
            edit.apply();
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (z5) {
                notificationManager.setNotificationDelegate("com.google.android.gms");
            } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                notificationManager.setNotificationDelegate(null);
            }
        } finally {
            c4874j.d(null);
        }
    }

    public static int b(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d7) {
        boolean z5;
        int i12;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i10, i11, (int) d7);
            int i13 = 0;
            while (true) {
                z5 = true;
                if (i13 >= supportedPerformancePoints.size()) {
                    i12 = 1;
                    break;
                }
                if (i.c(supportedPerformancePoints.get(i13)).covers(performancePoint)) {
                    i12 = 2;
                    break;
                }
                i13++;
            }
            if (i12 == 1 && K0.c.f8783a == null) {
                int d8 = Build.VERSION.SDK_INT >= 35 ? 2 : d(false);
                int d10 = d(true);
                if (d8 != 0 && (d10 != 0 ? !(d8 != 2 || d10 != 2) : d8 == 2)) {
                    z5 = false;
                }
                K0.c.f8783a = Boolean.valueOf(z5);
                if (z5) {
                }
            }
            return i12;
        }
        return 0;
    }

    public static int c(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : NotificationManagerCompat.from(context).areNotificationsEnabled() ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    public static int d(boolean z5) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            C5387m c5387m = new C5387m();
            c5387m.m = E.p("video/avc");
            androidx.media3.common.b bVar = new androidx.media3.common.b(c5387m);
            String str = bVar.n;
            if (str != null) {
                List e10 = x.e(str, z5, false);
                String c2 = x.c(bVar);
                Iterable e11 = c2 == null ? l0.f46302e : x.e(c2, z5, false);
                hd.E z6 = J.z();
                z6.d(e10);
                z6.d(e11);
                l0 g8 = z6.g();
                for (int i10 = 0; i10 < g8.f46304d; i10++) {
                    if (((o) g8.get(i10)).f15551d != null && (videoCapabilities = ((o) g8.get(i10)).f15551d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        AbstractC0071o.m();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint e12 = AbstractC0071o.e();
                        for (int i11 = 0; i11 < supportedPerformancePoints.size(); i11++) {
                            if (i.c(supportedPerformancePoints.get(i11)).covers(e12)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (v unused) {
        }
        return 0;
    }

    public static ColorStateList e(Context context, int i10) {
        return l.a(context.getResources(), i10, context.getTheme());
    }

    public static Executor f(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? a.e(context) : k.r(new Handler(context.getMainLooper()));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g(android.content.Context r4) {
        /*
            android.content.SharedPreferences r0 = Vb.c.D(r4)
            java.lang.String r1 = "proxy_notification_initialized"
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            if (r0 == 0) goto Le
            goto L51
        Le:
            java.lang.String r0 = "firebase_messaging_notification_delegation_enabled"
            android.content.Context r1 = r4.getApplicationContext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L37
            android.content.pm.PackageManager r2 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L37
            if (r2 == 0) goto L37
            java.lang.String r1 = r1.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L37
            r3 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r1 = r2.getApplicationInfo(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L37
            if (r1 == 0) goto L37
            android.os.Bundle r2 = r1.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L37
            if (r2 == 0) goto L37
            boolean r2 = r2.containsKey(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L37
            if (r2 == 0) goto L37
            android.os.Bundle r1 = r1.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L37
            boolean r0 = r1.getBoolean(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L37
            goto L38
        L37:
            r0 = 1
        L38:
            boolean r1 = com.google.android.gms.common.util.PlatformVersion.isAtLeastQ()
            if (r1 != 0) goto L43
            r4 = 0
            androidx.room.I.Y0(r4)
            goto L51
        L43:
            tc.j r1 = new tc.j
            r1.<init>()
            Fh.a r2 = new Fh.a
            r3 = 2
            r2.<init>(r4, r0, r1, r3)
            r2.run()
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.b.g(android.content.Context):void");
    }

    public static boolean h(Context context) {
        if (!PlatformVersion.isAtLeastQ()) {
            Log.isLoggable("FirebaseMessaging", 3);
            return false;
        }
        if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
            if (!"com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
                return false;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        }
        Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
        return false;
    }

    public static String i(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (Ol.l.o(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (Ol.l.o(context, str) == 0) {
                return str;
            }
        }
        throw new RuntimeException(B.m("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    public static void j(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i10) {
        int i11 = i10 & 2;
        if (i11 == 0 && (i10 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i11 != 0 && (i10 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        if (Build.VERSION.SDK_INT >= 33) {
            Ol.d.J(context, broadcastReceiver, intentFilter, i10);
        } else {
            Mj.a.O(context, broadcastReceiver, intentFilter, i10);
        }
    }
}
