package com.huawei.hms.maps;

import android.content.Context;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.maps.utils.MapsAdvUtil;

/* loaded from: classes4.dex */
public final class MapsInitializer {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f34489a = false;

    /* renamed from: b, reason: collision with root package name */
    private static String f34490b;

    public static boolean a() {
        return f34489a;
    }

    public static synchronized void initialize(Context context) {
        synchronized (MapsInitializer.class) {
            try {
                BitmapDescriptorFactory.setContext(context);
                if (context != null) {
                    if (!f34489a) {
                        com.huawei.hms.maps.common.util.maa.a(context, f34490b);
                    }
                    f34489a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setAccessToken(String str) {
        MapsAdvUtil.setAccessToken(str);
    }

    public static void setApiKey(String str) {
        MapClientIdentify.setApiKey(str);
    }

    public static void setAppId(String str) {
        MapClientIdentify.setAppId(str);
    }

    public static synchronized void initialize(Context context, String str) {
        synchronized (MapsInitializer.class) {
            f34490b = str;
            initialize(context);
        }
    }
}
