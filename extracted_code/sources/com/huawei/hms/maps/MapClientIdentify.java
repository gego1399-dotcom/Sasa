package com.huawei.hms.maps;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.internal.ICreator;
import com.huawei.hms.maps.internal.IMapClientIdentity;
import com.huawei.hms.maps.utils.AgcCoreUtil;
import com.huawei.hms.maps.utils.LogM;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* loaded from: classes4.dex */
public class MapClientIdentify {

    /* renamed from: a, reason: collision with root package name */
    private static Context f34451a;

    /* renamed from: b, reason: collision with root package name */
    private static String f34452b;

    /* renamed from: c, reason: collision with root package name */
    private static String f34453c;

    /* renamed from: d, reason: collision with root package name */
    private static long f34454d;

    /* renamed from: e, reason: collision with root package name */
    private static String f34455e;

    /* renamed from: f, reason: collision with root package name */
    private IMapClientIdentity f34456f;

    private static String a(byte[] bArr) {
        try {
            return b(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException unused) {
            LogM.e("MapClientIdentify", "NoSuchAlgorithmException");
            return "";
        }
    }

    private static String b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < length; i10++) {
            byte b7 = bArr[i10];
            stringBuffer.append((b7 & 255) < 16 ? "0" + Integer.toHexString(bArr[i10] & 255) : Integer.toHexString(b7 & 255));
        }
        return stringBuffer.toString().toUpperCase(Locale.ENGLISH);
    }

    public static String getApiKey() {
        return f34452b;
    }

    public static Context getAppContext() {
        return f34451a;
    }

    public static String getAppId() {
        return f34453c;
    }

    public static String getAppName(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
        } catch (PackageManager.NameNotFoundException | Resources.NotFoundException unused) {
            LogM.e("MapClientIdentify", "In getAppName, Failed to get app name.");
            return "";
        }
    }

    public static String getCountryCode() {
        return f34455e;
    }

    public static byte[] getInstalledAPPSignature(Context context, String str) {
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str)) {
            LogM.e("HiPkgSignManager", "packageName is null or context is null");
            return new byte[0];
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                return packageInfo.signatures[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            LogM.e("HiPkgSignManager", "PackageManager.NameNotFoundException : ");
        }
        return new byte[0];
    }

    public static String getInstalledAppHash(Context context, String str) {
        byte[] installedAPPSignature = getInstalledAPPSignature(context, str);
        return (installedAPPSignature == null || installedAPPSignature.length <= 0) ? "" : a(installedAPPSignature);
    }

    public static long getMapAuthStartTime() {
        return f34454d;
    }

    public static String getPackageCode(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionName;
        } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            LogM.e("MapClientIdentify", "getPackageCode failed NameNotFoundException ");
            str = "";
        }
        LogM.d("MapClientIdentify", "app version = " + str);
        return String.valueOf(str);
    }

    public static void initApiKey(Context context) {
        if (TextUtils.isEmpty(f34452b)) {
            f34452b = AgcCoreUtil.getString(context, "client/api_key");
        }
    }

    public static void setApiKey(String str) {
        f34452b = str;
    }

    public static void setAppContext(Context context) {
        f34451a = context;
    }

    public static void setAppId(String str) {
        f34453c = str;
    }

    public static void setCountryCode(String str) {
        f34455e = str;
    }

    public static void setMapAuthStartTime(long j10) {
        f34454d = j10;
    }

    public boolean regestIdentity(Context context, ICreator iCreator) {
        LogM.d("MapClientIdentify", "sdk start regestIdentity to provider ");
        if (this.f34456f != null) {
            LogM.d("MapClientIdentify", "already invoked.");
            return true;
        }
        if (iCreator == null) {
            LogM.d("MapClientIdentify", "creator is null.");
            return false;
        }
        String packageName = context.getApplicationContext().getPackageName();
        String appName = getAppName(context, packageName);
        if ("".equals(f34453c)) {
            LogM.e("MapClientIdentify", "AppId is null. Please check if agconnect-services.json file is is added in app project.");
        }
        com.huawei.hms.maps.model.maa g8 = new com.huawei.hms.maps.model.maa().b(f34453c).c(packageName).d(appName).e(getInstalledAppHash(context, packageName)).f(f34452b).a(f34454d).a(getPackageCode(context)).g(f34455e);
        try {
            IMapClientIdentity newMapClientIdentity = iCreator.newMapClientIdentity(ObjectWrapper.wrap(com.huawei.hms.maps.internal.mab.d(context)));
            this.f34456f = newMapClientIdentity;
            newMapClientIdentity.regestToProvierIdentity(g8);
            LogM.d("MapClientIdentify", "Identity param regestToProvier success");
            return true;
        } catch (RemoteException unused) {
            LogM.e("MapClientIdentify", "regestIdentity RemoteException");
            return false;
        }
    }
}
