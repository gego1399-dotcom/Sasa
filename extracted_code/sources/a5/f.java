package A5;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import xj.C5222f;
import xj.C5226j;

/* loaded from: classes.dex */
public final class f {
    public static final String a(Context context) {
        String f6 = f(context, "app_version_code");
        if (f6 != null) {
            return f6;
        }
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT < 33) {
            return String.valueOf(packageManager.getPackageInfo(context.getPackageName(), 0).versionCode);
        }
        PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        Intrinsics.c(packageInfo, "getPackageInfo(...)");
        return String.valueOf(packageInfo.getLongVersionCode());
    }

    public static final String b(Context context) {
        String f6 = f(context, "app_version");
        if (f6 != null) {
            return f6;
        }
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
            Intrinsics.c(packageInfo, "getPackageInfo(...)");
            String str = packageInfo.versionName;
            if (str != null) {
                return str;
            }
        } else {
            String str2 = packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
            if (str2 != null) {
                return str2;
            }
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c6, code lost:
    
        if (android.provider.Settings.Secure.getInt(r7.getContentResolver(), "location_mode") != 0) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(int r6, android.content.Context r7, A5.a r8, A5.a r9) {
        /*
            if (r7 != 0) goto Ld
            io.flutter.plugin.common.a r6 = r9.f641a
            r7 = 0
            java.lang.String r8 = "PermissionHandler.ServiceManager"
            java.lang.String r9 = "Android context cannot be null."
            r6.error(r8, r9, r7)
            return
        Ld:
            r9 = 3
            r0 = 1
            r1 = 0
            if (r6 == r9) goto La5
            r9 = 4
            if (r6 == r9) goto La5
            r9 = 5
            if (r6 != r9) goto L1a
            goto La5
        L1a:
            r2 = 21
            if (r6 != r2) goto L32
            java.lang.String r6 = "bluetooth"
            java.lang.Object r6 = r7.getSystemService(r6)
            android.bluetooth.BluetoothManager r6 = (android.bluetooth.BluetoothManager) r6
            android.bluetooth.BluetoothAdapter r6 = r6.getAdapter()
            boolean r6 = r6.isEnabled()
            r8.a(r6)
            return
        L32:
            r2 = 8
            r3 = 2
            if (r6 != r2) goto L99
            android.content.pm.PackageManager r6 = r7.getPackageManager()
            java.lang.String r2 = "android.hardware.telephony"
            boolean r2 = r6.hasSystemFeature(r2)
            if (r2 != 0) goto L47
            r8.a(r3)
            return
        L47:
            java.lang.String r2 = "phone"
            java.lang.Object r7 = r7.getSystemService(r2)
            android.telephony.TelephonyManager r7 = (android.telephony.TelephonyManager) r7
            if (r7 == 0) goto L95
            int r2 = r7.getPhoneType()
            if (r2 != 0) goto L58
            goto L95
        L58:
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r4 = "android.intent.action.CALL"
            r2.<init>(r4)
            java.lang.String r4 = "tel:123123"
            android.net.Uri r4 = android.net.Uri.parse(r4)
            r2.setData(r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L79
            r4 = 0
            android.content.pm.PackageManager$ResolveInfoFlags r4 = android.content.pm.PackageManager.ResolveInfoFlags.of(r4)
            java.util.List r6 = r6.queryIntentActivities(r2, r4)
            goto L7d
        L79:
            java.util.List r6 = r6.queryIntentActivities(r2, r1)
        L7d:
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L87
            r8.a(r3)
            return
        L87:
            int r6 = r7.getSimState()
            if (r6 == r9) goto L91
            r8.a(r1)
            return
        L91:
            r8.a(r0)
            return
        L95:
            r8.a(r3)
            return
        L99:
            r7 = 16
            if (r6 != r7) goto La1
            r8.a(r0)
            return
        La1:
            r8.a(r3)
            return
        La5:
            int r6 = android.os.Build.VERSION.SDK_INT
            r9 = 28
            if (r6 < r9) goto Lbc
            java.lang.Class<android.location.LocationManager> r6 = android.location.LocationManager.class
            java.lang.Object r6 = r7.getSystemService(r6)
            android.location.LocationManager r6 = (android.location.LocationManager) r6
            if (r6 != 0) goto Lb7
        Lb5:
            r0 = r1
            goto Lce
        Lb7:
            boolean r0 = r6.isLocationEnabled()
            goto Lce
        Lbc:
            android.content.ContentResolver r6 = r7.getContentResolver()     // Catch: android.provider.Settings.SettingNotFoundException -> Lc9
            java.lang.String r7 = "location_mode"
            int r6 = android.provider.Settings.Secure.getInt(r6, r7)     // Catch: android.provider.Settings.SettingNotFoundException -> Lc9
            if (r6 == 0) goto Lb5
            goto Lce
        Lc9:
            r6 = move-exception
            r6.printStackTrace()
            goto Lb5
        Lce:
            r8.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A5.f.c(int, android.content.Context, A5.a, A5.a):void");
    }

    public static C5226j d(List list) {
        C5226j c5226j = new C5226j(new C5222f(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String packageName = ((ResolveInfo) it.next()).activityInfo.packageName;
            Intrinsics.c(packageName, "packageName");
            c5226j.add(packageName);
        }
        return o.b(c5226j);
    }

    public static List e(PackageManager packageManager, Intent intent) {
        if (Build.VERSION.SDK_INT >= 33) {
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(131072));
            Intrinsics.checkNotNull(queryIntentActivities);
            return queryIntentActivities;
        }
        List<ResolveInfo> queryIntentActivities2 = packageManager.queryIntentActivities(intent, 131072);
        Intrinsics.checkNotNull(queryIntentActivities2);
        return queryIntentActivities2;
    }

    public static String f(Context context, String str) {
        try {
            int identifier = context.getResources().getIdentifier(str, "string", context.getPackageName());
            if (identifier != 0) {
                return context.getString(identifier);
            }
            throw new IllegalArgumentException(String.format("The 'R.string.%s' value it's not defined in your project's resources file.", Arrays.copyOf(new Object[]{str}, 1)).toString());
        } catch (Exception unused) {
            return null;
        }
    }
}
