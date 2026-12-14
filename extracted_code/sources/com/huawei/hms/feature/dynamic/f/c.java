package com.huawei.hms.feature.dynamic.f;

import Rh.C;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f34029a = "HMSPkgManager";

    /* renamed from: b, reason: collision with root package name */
    private static final List<String> f34030b = new a();

    /* renamed from: c, reason: collision with root package name */
    private static final int f34031c = 8;

    /* renamed from: d, reason: collision with root package name */
    private static final int f34032d = 4;

    /* renamed from: e, reason: collision with root package name */
    private static final int f34033e = 5;

    public class a extends ArrayList<String> {
        public a() {
            add("com.huawei.hwid");
            add("com.huawei.hwid.tv");
        }
    }

    public class b implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Field f34034a;

        public b(Field field) {
            this.f34034a = field;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            this.f34034a.setAccessible(true);
            return null;
        }
    }

    public static boolean a(Context context) {
        if (context == null) {
            Logger.e(f34029a, "The given context is null.");
            return false;
        }
        for (String str : f34030b) {
            try {
            } catch (PackageManager.NameNotFoundException unused) {
                Logger.w(f34029a, "Query for HMS Core package name:" + str + " failed.");
            }
            if (context.getPackageManager().getPackageInfo(str, 0) != null) {
                Logger.i(f34029a, "The HMS Core is installed, pkgName:" + str);
                return true;
            }
            continue;
        }
        return false;
    }

    public static boolean b(Context context, String str) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.e(f34029a, "context is null or pkgName is null.");
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (PackageManager.NameNotFoundException e10) {
            StringBuilder v10 = C.v("get PrivAppFlag err for ", str, ":");
            v10.append(e10.getMessage());
            Logger.e(f34029a, v10.toString());
            packageInfo = null;
        }
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
            Logger.i(f34029a, "Get pkg application null:" + str);
            return false;
        }
        try {
            Field field = applicationInfo.getClass().getField("privateFlags");
            AccessController.doPrivileged(new b(field));
            Object obj = field.get(applicationInfo);
            if (!(obj instanceof Integer)) {
                Logger.i(f34029a, "Get privFlag instance error.");
                return false;
            }
            int intValue = ((Integer) obj).intValue();
            Logger.d(f34029a, "privFlag of " + str + " is:" + intValue);
            boolean z5 = (intValue & 8) != 0;
            Logger.i(f34029a, "pkgName:" + str + ", isPrivApp:" + z5);
            return z5;
        } catch (IllegalAccessException e11) {
            e = e11;
            StringBuilder v11 = C.v("get Priv App Flag err for ", str, ":");
            v11.append(e.getMessage());
            Logger.e(f34029a, v11.toString());
            return false;
        } catch (NoSuchFieldException e12) {
            e = e12;
            StringBuilder v112 = C.v("get Priv App Flag err for ", str, ":");
            v112.append(e.getMessage());
            Logger.e(f34029a, v112.toString());
            return false;
        }
    }

    public static boolean c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.w(f34029a, "context is null or pkgName is null.");
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
            boolean z5 = (packageInfo == null || (packageInfo.applicationInfo.flags & 1) == 0) ? false : true;
            Logger.i(f34029a, "isHMSSystemApp:" + z5);
            if (z5) {
                Logger.i(f34029a, "The HMS package:" + str + " is SystemApp");
                return true;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            StringBuilder v10 = C.v("getSystemApp flag error for ", str, ":");
            v10.append(e10.getMessage());
            Logger.e(f34029a, v10.toString());
        }
        return false;
    }

    public static boolean a(Context context, String str) {
        String str2;
        if (context == null) {
            Logger.e(f34029a, "context is null.");
            return false;
        }
        if (ModuleCopy.isPathInvalid(str)) {
            return false;
        }
        try {
        } catch (IOException unused) {
            Logger.e(f34029a, "checkPathValidity IOException");
        }
        if (!new File(str).exists()) {
            Logger.w(f34029a, "the file does not exist.");
            return false;
        }
        String canonicalPath = new File(str).getCanonicalPath();
        if (canonicalPath.startsWith("/system/app/HFF")) {
            Logger.i(f34029a, "HFF file path, need not to verify.");
            return true;
        }
        if (canonicalPath.startsWith("/data/data/")) {
            String[] split = canonicalPath.split("/");
            if (split.length >= 4) {
                str2 = split[3];
            }
            return false;
        }
        if (!canonicalPath.startsWith("/data/user_de/") && !canonicalPath.startsWith("/data/user/")) {
            Logger.w(f34029a, "illegal path.");
            return false;
        }
        String[] split2 = canonicalPath.split("/");
        if (split2.length >= 5) {
            str2 = split2[4];
        }
        return false;
        return b(context, str2);
    }
}
