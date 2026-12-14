package com.shakebugs.shake.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.shakebugs.shake.internal.domain.models.Permission;
import com.shakebugs.shake.ui.permissions.RequestPermissionActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class w5 {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f41374a = new HashMap();

    public static ArrayList a(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getApplicationInfo().packageName, 4096);
            int i10 = 0;
            while (true) {
                String[] strArr = packageInfo.requestedPermissions;
                if (i10 >= strArr.length) {
                    return arrayList;
                }
                String str = strArr[i10];
                if (b(str)) {
                    Permission permission = new Permission(str);
                    permission.setGranted((packageInfo.requestedPermissionsFlags[i10] & 2) != 0);
                    arrayList.add(permission);
                }
                i10++;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return arrayList;
        }
    }

    private static boolean b(String str) {
        str.getClass();
        switch (str) {
            case "android.permission.READ_SMS":
            case "android.permission.READ_CALENDAR":
            case "android.permission.READ_CALL_LOG":
            case "android.permission.ACCESS_FINE_LOCATION":
            case "android.permission.ANSWER_PHONE_CALLS":
            case "android.permission.RECEIVE_WAP_PUSH":
            case "android.permission.BODY_SENSORS":
            case "android.permission.READ_PHONE_NUMBERS":
            case "android.permission.RECEIVE_MMS":
            case "android.permission.RECEIVE_SMS":
            case "android.permission.READ_EXTERNAL_STORAGE":
            case "android.permission.ACCESS_COARSE_LOCATION":
            case "android.permission.READ_PHONE_STATE":
            case "android.permission.SEND_SMS":
            case "android.permission.CALL_PHONE":
            case "android.permission.WRITE_CONTACTS":
            case "android.permission.CAMERA":
            case "android.permission.WRITE_CALENDAR":
            case "android.permission.WRITE_CALL_LOG":
            case "android.permission.USE_SIP":
            case "android.permission.PROCESS_OUTGOING_CALLS":
            case "android.permission.GET_ACCOUNTS":
            case "android.permission.WRITE_EXTERNAL_STORAGE":
            case "android.permission.RECORD_AUDIO":
            case "android.permission.READ_CONTACTS":
            case "com.android.voicemail.permission.ADD_VOICEMAIL":
                return true;
            default:
                return false;
        }
    }

    public static boolean c(String str) {
        Map map = f41374a;
        if (map.containsKey(str)) {
            return "PERMISSION_REQUESTED_ANSWERED".equals(map.get(str));
        }
        return false;
    }

    public static boolean d(String str) {
        return f41374a.containsKey(str);
    }

    public static String e(String str) {
        return str.split("\\.")[r2.length - 1].replace("_", " ").toLowerCase(Locale.ENGLISH);
    }

    public static boolean a(String str) {
        return AbstractC2792t0.b().checkCallingOrSelfPermission(str) == 0;
    }

    public static void a(String str, String str2) {
        f41374a.put(str, str2);
    }

    public static void a(Context context, String str) {
        a(str, "PERMISSION_REQUESTED");
        if (a(str)) {
            return;
        }
        context.startActivity(RequestPermissionActivity.a(context, str));
    }
}
