package com.huawei.hms.maps.common.util;

import android.app.Application;
import android.content.Context;
import android.os.RemoteException;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.MapClientIdentify;
import com.huawei.hms.maps.internal.HmsUtil;
import com.huawei.hms.maps.internal.ICreator;
import com.huawei.hms.maps.internal.IDistanceCalculatorDelegate;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.RuntimeRemoteException;
import com.huawei.hms.maps.utils.LogM;
import com.huawei.hms.maps.utils.MapClientUtil;
import com.huawei.hms.maps.utils.MapsAdvUtil;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public class mab {

    /* renamed from: a, reason: collision with root package name */
    private static IDistanceCalculatorDelegate f34523a;

    public static double a(LatLng latLng, LatLng latLng2) {
        IDistanceCalculatorDelegate iDistanceCalculatorDelegate;
        if (latLng != null && latLng2 != null) {
            try {
                if (MapsAdvUtil.containsMapsBasic()) {
                    LogM.d("MapUtil", "computeDistanceBetween from basic.");
                    if (f34523a == null) {
                        f34523a = new com.huawei.hms.maps.provider.inhuawei.IDistanceCalculatorDelegate();
                    }
                    iDistanceCalculatorDelegate = f34523a;
                } else {
                    if (f34523a == null) {
                        a();
                    }
                    iDistanceCalculatorDelegate = f34523a;
                    if (iDistanceCalculatorDelegate == null) {
                        return 0.0d;
                    }
                }
                return iDistanceCalculatorDelegate.computeDistanceBetween(latLng, latLng2);
            } catch (RemoteException e10) {
                AbstractC1704b.t(e10, new StringBuilder("RemoteException: "), "MapUtil");
            }
        }
        return 0.0d;
    }

    private static boolean b() {
        return "cn".equalsIgnoreCase(MapClientUtil.getSystemProperties("ro.product.locale.region", "")) || "cn".equalsIgnoreCase(MapClientUtil.getSystemProperties("ro.hw.country", "")) || "cn".equalsIgnoreCase(MapClientUtil.getSystemProperties("msc.sys.country", ""));
    }

    private static boolean c() {
        boolean z5 = true;
        if (!MapClientUtil.getSystemProperties("ro.build.version.magic", "").equals("") || !MapClientUtil.getSystemProperties("ro.build.version.emui", "").contains("EmotionUI_10")) {
            return true;
        }
        String systemProperties = MapClientUtil.getSystemProperties("ro.huawei.build.display.id", "");
        LogM.d("MapUtil", "huaweiSubVersion is " + systemProperties);
        if ("".equals(systemProperties)) {
            systemProperties = MapClientUtil.getSystemProperties("ro.build.display.id", "");
            LogM.d("MapUtil", "emuiSubVersion is " + systemProperties);
        }
        String[] split = systemProperties.split(" ");
        boolean z6 = false;
        if (1 >= split.length) {
            LogM.e("MapUtil", "versions.length <= 1: " + split.length);
            return false;
        }
        String[] split2 = split[1].split("\\.");
        if (3 >= split2.length) {
            LogM.e("MapUtil", "versionStrs.length <= 3: " + split2.length);
            return false;
        }
        String str = split2[3];
        int indexOf = str.indexOf("(");
        if (-1 != indexOf) {
            str = str.substring(0, indexOf);
        }
        try {
            int parseInt = Integer.parseInt(split2[0]);
            int parseInt2 = Integer.parseInt(split2[1]);
            int parseInt3 = Integer.parseInt(split2[2]);
            int parseInt4 = Integer.parseInt(str);
            if (parseInt < 10 || (parseInt == 10 && parseInt2 == 0 && parseInt3 < 1 && parseInt4 < 122)) {
                z6 = true;
            }
            z5 = true ^ z6;
        } catch (NumberFormatException e10) {
            LogM.e("MapUtil", "NumberFormatException" + e10.toString());
        }
        return z5;
    }

    public static int a(Context context) {
        if (b() && !c()) {
            LogM.d("MapUtil", "isHmsMapAvailable is 2");
            return 2;
        }
        if (new AvailableAdapter(HmsUtil.getMinHmsVersion(context)).isHuaweiMobileServicesAvailable(context) != 0) {
            LogM.d("MapUtil", "isHmsMapAvailable is 1");
            return 1;
        }
        LogM.d("MapUtil", "isHmsMapAvailable is 0");
        return 0;
    }

    private static void a() {
        StringBuilder sb2;
        try {
            Application application = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            MapClientIdentify mapClientIdentify = new MapClientIdentify();
            int isHmsAvailable = HmsUtil.isHmsAvailable(application);
            if (isHmsAvailable != 0) {
                LogM.e("MapUtil", "hmsState check failed: " + isHmsAvailable);
            }
            ICreator b7 = com.huawei.hms.maps.internal.mab.b(application);
            mapClientIdentify.regestIdentity(application, b7);
            if (b7 == null) {
                LogM.d("MapUtil", "creator is null");
            } else {
                f34523a = b7.newDistanceCalculatorDelegate(ObjectWrapper.wrap(com.huawei.hms.maps.internal.mab.d(application)));
            }
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        } catch (ClassNotFoundException e11) {
            e = e11;
            sb2 = new StringBuilder("ClassNotFoundException: ");
            sb2.append(e.toString());
            LogM.e("MapUtil", sb2.toString());
        } catch (IllegalAccessException e12) {
            e = e12;
            sb2 = new StringBuilder("IllegalAccessException: ");
            sb2.append(e.toString());
            LogM.e("MapUtil", sb2.toString());
        } catch (NoSuchMethodException e13) {
            e = e13;
            sb2 = new StringBuilder("NoSuchMethodException: ");
            sb2.append(e.toString());
            LogM.e("MapUtil", sb2.toString());
        } catch (InvocationTargetException e14) {
            e = e14;
            sb2 = new StringBuilder("InvocationTargetException: ");
            sb2.append(e.toString());
            LogM.e("MapUtil", sb2.toString());
        }
    }
}
