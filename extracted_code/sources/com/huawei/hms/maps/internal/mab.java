package com.huawei.hms.maps.internal;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.feature.dynamic.b;
import com.huawei.hms.maps.MapClientIdentify;
import com.huawei.hms.maps.internal.ICreator;
import com.huawei.hms.maps.utils.DynamicUtil;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes4.dex */
public class mab {

    /* renamed from: a, reason: collision with root package name */
    private static Context f34544a = null;

    /* renamed from: b, reason: collision with root package name */
    private static ICreator f34545b = null;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f34546c = true;

    /* renamed from: d, reason: collision with root package name */
    private static volatile boolean f34547d = false;

    /* renamed from: e, reason: collision with root package name */
    private static int f34548e;

    /* renamed from: f, reason: collision with root package name */
    private static SharedPreferences f34549f;

    public static ICreator a(Context context) {
        if (!DynamicUtil.isAndroidN()) {
            return f34545b;
        }
        LogM.i("MapCreator", "get creator async.");
        return c(context);
    }

    public static ICreator b(Context context) {
        f34547d = true;
        ICreator c2 = c(context);
        f34547d = false;
        return c2;
    }

    public static synchronized ICreator c(Context context) {
        synchronized (mab.class) {
            Preconditions.checkNotNull(context);
            ICreator iCreator = f34545b;
            if (iCreator != null) {
                return iCreator;
            }
            LogM.i("MapCreator", "Making Creator dynamically");
            ICreator iCreator2 = null;
            try {
                Context d7 = d(context);
                if (d7 == null) {
                    LogM.e("MapCreator", "getRemoteMapContext failed");
                    return null;
                }
                Object newInstance = d7.getClassLoader().loadClass("com.huawei.hms.maps.CreatorImpl").newInstance();
                if (newInstance instanceof IBinder) {
                    ICreator asInterface = ICreator.Stub.asInterface((IBinder) newInstance);
                    asInterface.init(ObjectWrapper.wrap(d7.getResources()), 1000);
                    iCreator2 = asInterface;
                }
                f34545b = iCreator2;
                return iCreator2;
            } catch (Throwable unused) {
                LogM.e("MapCreator", "loadClass failed");
                f34544a = null;
                DynamicUtil.setDynamicModule(null);
                return null;
            }
        }
    }

    public static Context d(Context context) {
        MapClientIdentify.setAppContext(context);
        Context context2 = f34544a;
        if (context2 != null) {
            return context2;
        }
        Context f6 = f(context);
        f34544a = f6;
        return f6;
    }

    public static SharedPreferences e(Context context) {
        if (f34549f == null) {
            f34549f = context.getSharedPreferences("com.huawei.hmsmap.updateFlag", 0);
        }
        return f34549f;
    }

    private static Context f(Context context) {
        String str;
        String str2;
        try {
            DynamicUtil.handlerDynamicLoadAfterLogic("huawei_module_huaweimaps", context);
            if (DynamicUtil.getDynamicModule() == null) {
                DynamicUtil.setDynamicModule(DynamicModule.loadV3(context, DynamicModule.PREFER_HIGHEST_OR_REMOTE_VERSION, "huawei_module_huaweimaps"));
            }
            if (DynamicUtil.getDynamicModule() != null) {
                return DynamicUtil.getDynamicModule().getModuleContext();
            }
        } catch (DynamicModule.LoadingException e10) {
            LogM.e("MapCreator", "Loading mapRoute dynamically failed, exception is " + e10.getMessage());
            Bundle bundle = e10.getBundle();
            if (bundle == null || bundle.getInt(b.f33997h) != 2) {
                StringBuilder sb2 = new StringBuilder("getRemoteContext: LoadingException: ");
                if (bundle == null) {
                    str = "bundle = null";
                } else {
                    str = "errcode = " + bundle.getInt(b.f33997h);
                }
                sb2.append(str);
                sb2.append(", and retryCount is ");
                sb2.append(f34548e);
                LogM.e("MapCreator", sb2.toString());
                if (!DynamicUtil.isAndroidN() && !f34547d && Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                        LogM.e("MapCreator", "InterruptedException: getRemoteContext failed.");
                    }
                    int i10 = f34548e;
                    if (i10 < 200) {
                        f34548e = i10 + 1;
                        return f(context);
                    }
                    str2 = "Failed to obtain remote context. The maximum number of times has been reached.";
                }
            } else {
                LogM.e("MapCreator", "getRemoteContext: LoadingException: errcode = " + bundle.getInt(b.f33997h));
                Intent intent = (Intent) bundle.getParcelable("resolution");
                if (intent == null) {
                    str2 = "null intent, please check it.";
                } else {
                    LogM.e("MapCreator", "get intent successfully.");
                    intent.setFlags(268435456);
                    if (f34546c) {
                        try {
                            context.startActivity(intent);
                            f34546c = false;
                            LogM.e("MapCreator", "startUpdateActivity Success.");
                        } catch (ActivityNotFoundException unused2) {
                            LogM.e("MapCreator", "startActivity error ActivityNotFound.");
                        }
                    }
                }
            }
            LogM.e("MapCreator", str2);
            return null;
        }
        return null;
    }

    public static void a() {
        f34544a = null;
        f34545b = null;
    }

    public static void b(boolean z5) {
        SharedPreferences sharedPreferences = f34549f;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putBoolean("providerUpdateFlag", z5).apply();
    }

    public static void a(boolean z5) {
        f34546c = z5;
    }
}
