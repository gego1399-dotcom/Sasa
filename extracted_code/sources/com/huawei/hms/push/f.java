package com.huawei.hms.push;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.checkout.components.wallet.BuildConfig;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes4.dex */
public class f {
    private static int a(Context context) {
        int i10 = context.getApplicationInfo().icon;
        if (i10 != 0) {
            return i10;
        }
        int identifier = context.getResources().getIdentifier("btn_star_big_on", "drawable", BuildConfig.PLATFORM_TYPE);
        HMSLog.d("PushSelfShowLog", "icon is btn_star_big_on ");
        if (identifier != 0) {
            return identifier;
        }
        HMSLog.d("PushSelfShowLog", "icon is sym_def_app_icon ");
        return R.drawable.sym_def_app_icon;
    }

    private static int b(Context context, m mVar) {
        int i10 = 0;
        if (context == null || mVar == null) {
            HMSLog.i("PushSelfShowLog", "enter getSmallIconId, context or msg is null");
            return 0;
        }
        if (!TextUtils.isEmpty(mVar.m())) {
            String[] split = mVar.m().split("/");
            if (split.length == 3) {
                i10 = q.a(context, split[1], split[2]);
            }
        }
        if (i10 == 0) {
            i10 = q.a(context, "com.huawei.messaging.default_notification_icon");
        }
        return i10 != 0 ? i10 : a(context);
    }

    public static Bitmap a(Context context, m mVar) {
        if (context != null && mVar != null) {
            try {
                if (HwBuildEx.VERSION.EMUI_SDK_INT >= 11) {
                    HMSLog.i("PushSelfShowLog", "huawei phone, and emui5.0, need not show large icon.");
                    return null;
                }
                if (!"com.huawei.android.pushagent".equals(mVar.k())) {
                    HMSLog.i("PushSelfShowLog", "get left bitmap from " + mVar.k());
                    return ((BitmapDrawable) context.getPackageManager().getApplicationIcon(mVar.k())).getBitmap();
                }
            } catch (PackageManager.NameNotFoundException unused) {
                HMSLog.e("PushSelfShowLog", "build left icon occur NameNotFoundException.");
            } catch (Exception unused2) {
                HMSLog.e("PushSelfShowLog", "build left icon occur Exception.");
            }
        }
        return null;
    }

    public static void a(Context context, Notification.Builder builder, m mVar) {
        if (context != null && builder != null && mVar != null) {
            builder.setSmallIcon(b(context, mVar));
        } else {
            HMSLog.e("PushSelfShowLog", "msg is null");
        }
    }
}
