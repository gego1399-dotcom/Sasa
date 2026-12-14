package com.huawei.hms.maps.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.maps.utils.LogM;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.HMSPackageManager;

/* loaded from: classes4.dex */
public class HmsUtil {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f34524a = false;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f34525b = true;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f34526c = false;

    /* renamed from: d, reason: collision with root package name */
    private static int f34527d = 12;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f34528e = false;

    public static Activity findActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return findActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static int getMinHmsVersion(Context context) {
        String str;
        int i10;
        try {
            str = context.getPackageManager().getApplicationInfo(context.getApplicationContext().getPackageName(), 128).metaData.getString("com.huawei.hms.map.version");
        } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            LogM.e("HmsUtil", "NameNotFoundException ");
            str = null;
        }
        if (str != null && !"".equals(str)) {
            String[] split = str.split("\\.");
            if (split.length == 4) {
                LogM.i("HmsUtil", "hmsVersionStr ".concat(str));
                i10 = Integer.parseInt(split[0] + "0" + split[1] + "0" + split[2] + split[3]);
                LogM.i("HmsUtil", "baseVersion " + i10);
                return i10;
            }
        }
        i10 = 60200300;
        LogM.i("HmsUtil", "baseVersion " + i10);
        return i10;
    }

    public static int isHmsAvailable(Context context) {
        if (f34527d == 0) {
            return 0;
        }
        LogM.d("HmsUtil", "isInitialized is: " + f34524a + ", repeatFlag is: " + f34525b);
        if (f34524a || !f34525b) {
            return 1;
        }
        AvailableAdapter availableAdapter = new AvailableAdapter(getMinHmsVersion(context));
        int isHuaweiMobileServicesAvailable = availableAdapter.isHuaweiMobileServicesAvailable(context);
        LogM.d("HmsUtil", "Hms is :" + isHuaweiMobileServicesAvailable);
        f34524a = true;
        if (isHuaweiMobileServicesAvailable == 0) {
            LogM.i("HmsUtil", "Hms is avaiable");
        } else if (!availableAdapter.isUserResolvableError(isHuaweiMobileServicesAvailable)) {
            LogM.e("HmsUtil", "Hms is not avaiable 26");
        } else if (!f34526c) {
            if (2 == isHuaweiMobileServicesAvailable && f34528e) {
                LogM.i("HmsUtil", "Hms is resolution, isHmApk: " + f34528e);
                a(context);
            } else {
                a(availableAdapter, context);
                f34526c = true;
            }
        }
        f34527d = isHuaweiMobileServicesAvailable;
        return isHuaweiMobileServicesAvailable;
    }

    public static void setHmApk(boolean z5) {
        LogM.i("HmsUtil", "setHmApk: " + z5);
        f34528e = z5;
    }

    public static void setRepeatFlag(boolean z5) {
        f34525b = z5;
        mab.a(z5);
    }

    private static void a(Context context) {
        String str;
        Activity findActivity = findActivity(context);
        if (findActivity == null) {
            str = "Hms is not available26";
        } else {
            try {
                LogM.i("HmsUtil", "4.0 framework HMSCore upgrade process");
                String hMSPackageName = HMSPackageManager.getInstance(findActivity.getApplicationContext()).getHMSPackageName();
                ComponentName componentName = new ComponentName(hMSPackageName, "com.huawei.hms.fwksdk.stub.UpdateStubActivity");
                Intent intent = new Intent();
                intent.putExtra(KpmsConstant.CALLER_PACKAGE_NAME, findActivity.getApplicationContext().getPackageName());
                intent.putExtra(KpmsConstant.UPDATE_PACKAGE_NAME, hMSPackageName);
                intent.setComponent(componentName);
                findActivity.startActivityForResult(intent, 25);
                return;
            } catch (ActivityNotFoundException unused) {
                str = "not found activity :com.huawei.hms.fwksdk.stub.UpdateStubActivity";
            }
        }
        LogM.e("HmsUtil", str);
    }

    private static void a(AvailableAdapter availableAdapter, Context context) {
        LogM.d("HmsUtil", "Hms is resolution :");
        Activity findActivity = findActivity(context);
        if (findActivity == null) {
            LogM.e("HmsUtil", "Hms is not available26");
        } else {
            availableAdapter.startResolution(findActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.maps.internal.HmsUtil.1
                @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                public void onComplete(int i10) {
                    if (i10 == 0) {
                        int unused = HmsUtil.f34527d = i10;
                        LogM.i("HmsUtil", "Hms is available");
                        return;
                    }
                    LogM.e("HmsUtil", "Hms update version failed: " + i10);
                    boolean unused2 = HmsUtil.f34524a = false;
                    boolean unused3 = HmsUtil.f34525b = false;
                }
            });
        }
    }
}
