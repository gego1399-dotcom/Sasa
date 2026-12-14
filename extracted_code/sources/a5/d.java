package A5;

import Sh.p;
import Sh.r;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class d implements p, r {

    /* renamed from: a, reason: collision with root package name */
    public final Context f647a;

    /* renamed from: b, reason: collision with root package name */
    public a f648b;

    /* renamed from: c, reason: collision with root package name */
    public Activity f649c;

    /* renamed from: d, reason: collision with root package name */
    public int f650d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f651e;

    public d(Context context) {
        this.f647a = context;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // Sh.r
    public final boolean a(int i10, String[] strArr, int[] iArr) {
        int i11;
        int i12 = 8;
        if (i10 != 24) {
            this.f650d = 0;
            return false;
        }
        if (this.f651e == null) {
            return false;
        }
        if (strArr.length == 0 && iArr.length == 0) {
            this.f650d = 0;
            Log.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List asList = Arrays.asList(strArr);
        int indexOf = asList.indexOf("android.permission.WRITE_CALENDAR");
        if (indexOf >= 0) {
            int i13 = e.i(this.f649c, iArr[indexOf], "android.permission.WRITE_CALENDAR");
            this.f651e.put(36, Integer.valueOf(i13));
            int indexOf2 = asList.indexOf("android.permission.READ_CALENDAR");
            if (indexOf2 >= 0) {
                int i14 = e.i(this.f649c, iArr[indexOf2], "android.permission.READ_CALENDAR");
                Integer valueOf = Integer.valueOf(i13);
                Integer valueOf2 = Integer.valueOf(i14);
                HashSet hashSet = new HashSet();
                hashSet.add(valueOf);
                hashSet.add(valueOf2);
                Integer h6 = e.h(hashSet);
                this.f651e.put(37, h6);
                this.f651e.put(0, h6);
            }
        }
        int i15 = 0;
        while (i15 < strArr.length) {
            String str = strArr[i15];
            if (!str.equals("android.permission.WRITE_CALENDAR") && !str.equals("android.permission.READ_CALENDAR")) {
                int i16 = -1;
                switch (str.hashCode()) {
                    case -2062386608:
                        if (str.equals("android.permission.READ_SMS")) {
                            i16 = 0;
                            break;
                        }
                        break;
                    case -1928411001:
                        if (str.equals("android.permission.READ_CALENDAR")) {
                            i16 = 1;
                            break;
                        }
                        break;
                    case -1925850455:
                        if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                            i16 = 2;
                            break;
                        }
                        break;
                    case -1921431796:
                        if (str.equals("android.permission.READ_CALL_LOG")) {
                            i16 = 3;
                            break;
                        }
                        break;
                    case -1888586689:
                        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                            i16 = 4;
                            break;
                        }
                        break;
                    case -1813079487:
                        if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                            i16 = 5;
                            break;
                        }
                        break;
                    case -1783097621:
                        if (str.equals("android.permission.ACCESS_NOTIFICATION_POLICY")) {
                            i16 = 6;
                            break;
                        }
                        break;
                    case -1561629405:
                        if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                            i16 = 7;
                            break;
                        }
                        break;
                    case -1479758289:
                        if (str.equals("android.permission.RECEIVE_WAP_PUSH")) {
                            i16 = i12;
                            break;
                        }
                        break;
                    case -1238066820:
                        if (str.equals("android.permission.BODY_SENSORS")) {
                            i16 = 9;
                            break;
                        }
                        break;
                    case -1164582768:
                        if (str.equals("android.permission.READ_PHONE_NUMBERS")) {
                            i16 = 10;
                            break;
                        }
                        break;
                    case -909527021:
                        if (str.equals("android.permission.NEARBY_WIFI_DEVICES")) {
                            i16 = 11;
                            break;
                        }
                        break;
                    case -895679497:
                        if (str.equals("android.permission.RECEIVE_MMS")) {
                            i16 = 12;
                            break;
                        }
                        break;
                    case -895673731:
                        if (str.equals("android.permission.RECEIVE_SMS")) {
                            i16 = 13;
                            break;
                        }
                        break;
                    case -798669607:
                        if (str.equals("android.permission.BLUETOOTH_CONNECT")) {
                            i16 = 14;
                            break;
                        }
                        break;
                    case -406040016:
                        if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                            i16 = 15;
                            break;
                        }
                        break;
                    case -63024214:
                        if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                            i16 = 16;
                            break;
                        }
                        break;
                    case -5573545:
                        if (str.equals("android.permission.READ_PHONE_STATE")) {
                            i16 = 17;
                            break;
                        }
                        break;
                    case 52602690:
                        if (str.equals("android.permission.SEND_SMS")) {
                            i16 = 18;
                            break;
                        }
                        break;
                    case 112197485:
                        if (str.equals("android.permission.CALL_PHONE")) {
                            i16 = 19;
                            break;
                        }
                        break;
                    case 175802396:
                        if (str.equals("android.permission.READ_MEDIA_IMAGES")) {
                            i16 = 20;
                            break;
                        }
                        break;
                    case 214526995:
                        if (str.equals("android.permission.WRITE_CONTACTS")) {
                            i16 = 21;
                            break;
                        }
                        break;
                    case 361658321:
                        if (str.equals("android.permission.BODY_SENSORS_BACKGROUND")) {
                            i16 = 22;
                            break;
                        }
                        break;
                    case 463403621:
                        if (str.equals("android.permission.CAMERA")) {
                            i16 = 23;
                            break;
                        }
                        break;
                    case 603653886:
                        if (str.equals("android.permission.WRITE_CALENDAR")) {
                            i16 = 24;
                            break;
                        }
                        break;
                    case 610633091:
                        if (str.equals("android.permission.WRITE_CALL_LOG")) {
                            i16 = 25;
                            break;
                        }
                        break;
                    case 691260818:
                        if (str.equals("android.permission.READ_MEDIA_AUDIO")) {
                            i16 = 26;
                            break;
                        }
                        break;
                    case 710297143:
                        if (str.equals("android.permission.READ_MEDIA_VIDEO")) {
                            i16 = 27;
                            break;
                        }
                        break;
                    case 784519842:
                        if (str.equals("android.permission.USE_SIP")) {
                            i16 = 28;
                            break;
                        }
                        break;
                    case 970694249:
                        if (str.equals("android.permission.SCHEDULE_EXACT_ALARM")) {
                            i16 = 29;
                            break;
                        }
                        break;
                    case 1166454870:
                        if (str.equals("android.permission.BLUETOOTH_ADVERTISE")) {
                            i16 = 30;
                            break;
                        }
                        break;
                    case 1271781903:
                        if (str.equals("android.permission.GET_ACCOUNTS")) {
                            i16 = 31;
                            break;
                        }
                        break;
                    case 1365911975:
                        if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            i16 = 32;
                            break;
                        }
                        break;
                    case 1777263169:
                        if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                            i16 = 33;
                            break;
                        }
                        break;
                    case 1780337063:
                        if (str.equals("android.permission.ACTIVITY_RECOGNITION")) {
                            i16 = 34;
                            break;
                        }
                        break;
                    case 1831139720:
                        if (str.equals("android.permission.RECORD_AUDIO")) {
                            i16 = 35;
                            break;
                        }
                        break;
                    case 1977429404:
                        if (str.equals("android.permission.READ_CONTACTS")) {
                            i16 = 36;
                            break;
                        }
                        break;
                    case 2024715147:
                        if (str.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                            i16 = 37;
                            break;
                        }
                        break;
                    case 2062356686:
                        if (str.equals("android.permission.BLUETOOTH_SCAN")) {
                            i16 = 38;
                            break;
                        }
                        break;
                    case 2114579147:
                        if (str.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                            i16 = 39;
                            break;
                        }
                        break;
                    case 2133799037:
                        if (str.equals("com.android.voicemail.permission.ADD_VOICEMAIL")) {
                            i16 = 40;
                            break;
                        }
                        break;
                }
                switch (i16) {
                    case 0:
                    case 8:
                    case 12:
                    case 13:
                    case 18:
                        i11 = 13;
                        break;
                    case 1:
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        i11 = 0;
                        break;
                    case 2:
                        i11 = 17;
                        break;
                    case 3:
                    case 10:
                    case 17:
                    case 19:
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    case 40:
                        i11 = i12;
                        break;
                    case 4:
                    case 16:
                        i11 = 3;
                        break;
                    case 5:
                        i11 = 22;
                        break;
                    case 6:
                        i11 = 27;
                        break;
                    case 7:
                        i11 = 23;
                        break;
                    case 9:
                        i11 = 12;
                        break;
                    case 11:
                        i11 = 31;
                        break;
                    case 14:
                        i11 = 30;
                        break;
                    case 15:
                    case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                        i11 = 15;
                        break;
                    case 20:
                        i11 = 9;
                        break;
                    case 21:
                    case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    case 36:
                        i11 = 2;
                        break;
                    case 22:
                        i11 = 35;
                        break;
                    case 23:
                        i11 = 1;
                        break;
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        i11 = 33;
                        break;
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        i11 = 32;
                        break;
                    case AvailableCode.HMS_IS_SPOOF /* 29 */:
                        i11 = 34;
                        break;
                    case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                        i11 = 29;
                        break;
                    case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                        i11 = 24;
                        break;
                    case 34:
                        i11 = 19;
                        break;
                    case 35:
                        i11 = 7;
                        break;
                    case 37:
                        i11 = 4;
                        break;
                    case 38:
                        i11 = 28;
                        break;
                    case 39:
                        i11 = 18;
                        break;
                    default:
                        i11 = 20;
                        break;
                }
                if (i11 != 20) {
                    int i17 = iArr[i15];
                    if (i11 == i12) {
                        Integer num = (Integer) this.f651e.get(8);
                        Integer valueOf3 = Integer.valueOf(e.i(this.f649c, i17, str));
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(num);
                        hashSet2.add(valueOf3);
                        this.f651e.put(8, e.h(hashSet2));
                    } else if (i11 == 7) {
                        if (!this.f651e.containsKey(7)) {
                            this.f651e.put(7, Integer.valueOf(e.i(this.f649c, i17, str)));
                        }
                        if (!this.f651e.containsKey(14)) {
                            this.f651e.put(14, Integer.valueOf(e.i(this.f649c, i17, str)));
                        }
                    } else if (i11 == 4) {
                        int i18 = e.i(this.f649c, i17, str);
                        if (!this.f651e.containsKey(4)) {
                            this.f651e.put(4, Integer.valueOf(i18));
                        }
                    } else if (i11 == 3) {
                        int i19 = e.i(this.f649c, i17, str);
                        if (Build.VERSION.SDK_INT < 29 && !this.f651e.containsKey(4)) {
                            this.f651e.put(4, Integer.valueOf(i19));
                        }
                        if (!this.f651e.containsKey(5)) {
                            this.f651e.put(5, Integer.valueOf(i19));
                        }
                        this.f651e.put(Integer.valueOf(i11), Integer.valueOf(i19));
                    } else if (i11 == 9 || i11 == 32) {
                        this.f651e.put(Integer.valueOf(i11), Integer.valueOf(b(i11)));
                    } else if (!this.f651e.containsKey(Integer.valueOf(i11))) {
                        this.f651e.put(Integer.valueOf(i11), Integer.valueOf(e.i(this.f649c, i17, str)));
                    }
                }
            }
            i15++;
            i12 = 8;
        }
        int length = this.f650d - iArr.length;
        this.f650d = length;
        a aVar = this.f648b;
        if (aVar != null && length == 0) {
            aVar.f641a.success(this.f651e);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (androidx.core.app.NotificationManagerCompat.from(r6).areNotificationsEnabled() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(int r18) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A5.d.b(int):int");
    }

    public final boolean c() {
        ArrayList c2 = e.c(this.f647a, 37);
        return (c2 != null && c2.contains("android.permission.WRITE_CALENDAR")) && (c2 != null && c2.contains("android.permission.READ_CALENDAR"));
    }

    public final void d(int i10, String str) {
        if (this.f649c == null) {
            return;
        }
        Intent intent = new Intent(str);
        if (!str.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent.setData(Uri.parse("package:" + this.f649c.getPackageName()));
        }
        this.f649c.startActivityForResult(intent, i10);
        this.f650d++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        int i12;
        int i13;
        Activity activity = this.f649c;
        boolean z5 = false;
        z5 = false;
        if (activity != null) {
            if (this.f651e == null) {
                this.f650d = 0;
                return false;
            }
            if (i10 == 209) {
                Context context = this.f647a;
                String packageName = context.getPackageName();
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                    z5 = true;
                }
                i12 = 16;
                i13 = z5;
            } else if (i10 == 210) {
                if (Build.VERSION.SDK_INT >= 30) {
                    i12 = 22;
                    i13 = Environment.isExternalStorageManager();
                }
            } else if (i10 == 211) {
                i12 = 23;
                i13 = Settings.canDrawOverlays(activity);
            } else if (i10 == 212) {
                i12 = 24;
                i13 = activity.getPackageManager().canRequestPackageInstalls();
            } else if (i10 == 213) {
                i12 = 27;
                i13 = ((NotificationManager) activity.getSystemService(RemoteMessageConst.NOTIFICATION)).isNotificationPolicyAccessGranted();
            } else if (i10 == 214) {
                i12 = 34;
                i13 = Build.VERSION.SDK_INT >= 31 ? ((AlarmManager) activity.getSystemService("alarm")).canScheduleExactAlarms() : true;
            }
            this.f651e.put(Integer.valueOf(i12), Integer.valueOf(i13));
            int i14 = this.f650d - 1;
            this.f650d = i14;
            a aVar = this.f648b;
            if (aVar != null && i14 == 0) {
                aVar.f641a.success(this.f651e);
            }
            return true;
        }
        return false;
    }
}
