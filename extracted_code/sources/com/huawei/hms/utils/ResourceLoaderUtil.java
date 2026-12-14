package com.huawei.hms.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.huawei.hms.support.log.HMSLog;
import io.sentry.protocol.User;

/* loaded from: classes4.dex */
public abstract class ResourceLoaderUtil {

    /* renamed from: a, reason: collision with root package name */
    private static Context f35112a;

    /* renamed from: b, reason: collision with root package name */
    private static String f35113b;

    public static int getAnimId(String str) {
        Context context = f35112a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "anim", f35113b);
    }

    public static int getColorId(String str) {
        Context context = f35112a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "color", f35113b);
    }

    public static int getDimenId(String str) {
        Context context = f35112a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "dimen", f35113b);
    }

    public static Drawable getDrawable(String str) {
        Context context = f35112a;
        if (context == null) {
            return null;
        }
        return context.getResources().getDrawable(getDrawableId(str));
    }

    public static int getDrawableId(String str) {
        Context context = f35112a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "drawable", f35113b);
    }

    public static int getIdId(String str) {
        Context context = f35112a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, User.JsonKeys.ID, f35113b);
    }

    public static int getLayoutId(String str) {
        Context context = f35112a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "layout", f35113b);
    }

    public static String getString(String str) {
        Context context = f35112a;
        return context == null ? "" : context.getResources().getString(getStringId(str));
    }

    public static int getStringId(String str) {
        Context context = f35112a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "string", f35113b);
    }

    public static int getStyleId(String str) {
        Context context = f35112a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "style", f35113b);
    }

    public static Context getmContext() {
        return f35112a;
    }

    public static void setmContext(Context context) {
        f35112a = context;
        if (context != null) {
            f35113b = context.getPackageName();
        } else {
            f35113b = null;
            HMSLog.e("ResourceLoaderUtil", "context is null");
        }
    }

    public static String getString(String str, Object... objArr) {
        Context context = f35112a;
        if (context == null) {
            return "";
        }
        return context.getResources().getString(getStringId(str), objArr);
    }
}
