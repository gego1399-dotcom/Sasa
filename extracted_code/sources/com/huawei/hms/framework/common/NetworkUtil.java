package com.huawei.hms.framework.common;

import If.a;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.UserManager;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.HwTelephonyManager;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.huawei.hms.android.SystemUtils;
import io.sentry.SentryBaseEvent;
import j0.f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class NetworkUtil {
    private static final int INVALID_RSSI = -127;
    private static final String STR_NSA = "5G_NSA";
    private static final String STR_SA = "5G_SA";
    private static final String TAG = "NetworkUtil";
    private static final int TYPE_WIFI_P2P = 13;
    public static final int UNAVAILABLE = Integer.MAX_VALUE;
    public static volatile int networkTypeByReceiver;

    public static final class NetType {
        public static final int TYPE_2G = 2;
        public static final int TYPE_3G = 3;
        public static final int TYPE_4G = 4;
        public static final int TYPE_4G_NSA = 7;
        public static final int TYPE_5G = 5;
        public static final int TYPE_5G_SA = 8;
        public static final int TYPE_MOBILE = 6;
        public static final int TYPE_NO_NETWORK = -1;
        public static final int TYPE_UNKNOWN = 0;
        public static final int TYPE_WIFI = 1;
    }

    public static final class SignalType {
        public static final String LTE_CQI = "lteCqi";
        public static final String LTE_DBM = "lteDbm";
        public static final String LTE_RSRP = "lteRsrp";
        public static final String LTE_RSRQ = "lteRsrq";
        public static final String LTE_RSSI = "lteRssi";
        public static final String LTE_RSSNR = "lteRssnr";
        public static final String NR_CSIRSRP = "nrCSIRsrp";
        public static final String NR_CSIRSRQ = "nrCSIRsrq";
        public static final String NR_CSISINR = "nrCSISinr";
        public static final String NR_DBM = "nrDbm";
        public static final String NR_SSRSRP = "nrSSRsrp";
        public static final String NR_SSRSRQ = "nrSSRsrq";
        public static final String NR_SSSINR = "nrSSSinr";
    }

    public static int getCurrentNetworkType() {
        return networkTypeByReceiver;
    }

    public static String getDnsServerIps(Context context) {
        return Arrays.toString(getDnsServerIpsFromConnectionManager(context));
    }

    private static String[] getDnsServerIpsFromConnectionManager(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfo;
        LinkProperties linkProperties;
        LinkedList linkedList = new LinkedList();
        if (context != null && (connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, "connectivity")) != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    for (Network network : connectivityManager.getAllNetworks()) {
                        if (network != null && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.getType() == activeNetworkInfo.getType() && (linkProperties = connectivityManager.getLinkProperties(network)) != null) {
                            Iterator<InetAddress> it = linkProperties.getDnsServers().iterator();
                            while (it.hasNext()) {
                                linkedList.add(it.next().getHostAddress());
                            }
                        }
                    }
                }
            } catch (SecurityException e10) {
                Logger.i(TAG, "getActiveNetworkInfo failed, exception:".concat(e10.getClass().getSimpleName()));
            } catch (RuntimeException e11) {
                Logger.i(TAG, "getActiveNetworkInfo failed, exception:".concat(e11.getClass().getSimpleName()));
            }
        }
        return linkedList.isEmpty() ? new String[0] : (String[]) linkedList.toArray(new String[linkedList.size()]);
    }

    public static String getHost(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str)) {
                int i10 = a.f7940a;
                if (TextUtils.isEmpty("url is null")) {
                    return str;
                }
                a.a("url is null");
                return str;
            }
            try {
                if (URLUtil.isNetworkUrl(str)) {
                    return new URL(str.replaceAll("[\\\\#]", "/")).getHost();
                }
                int i11 = a.f7940a;
                if (!TextUtils.isEmpty("url don't starts with http or https")) {
                    Log.e("UriUtil", a.a("url don't starts with http or https"));
                    return "";
                }
            } catch (MalformedURLException e10) {
                String str2 = "getHostByURI error  MalformedURLException : " + e10.getMessage();
                int i12 = a.f7940a;
                if (!TextUtils.isEmpty(str2)) {
                    Log.e("UriUtil", a.a(str2));
                }
            }
        }
        return "";
    }

    public static int getInfoWithReflect(SignalStrength signalStrength, String str) {
        try {
            if (Build.VERSION.SDK_INT > 28) {
                return Integer.MAX_VALUE;
            }
            final Method declaredMethod = SignalStrength.class.getDeclaredMethod(str, null);
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.NetworkUtil.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    declaredMethod.setAccessible(true);
                    return null;
                }
            });
            return ((Integer) declaredMethod.invoke(signalStrength, null)).intValue();
        } catch (IllegalAccessException unused) {
            Logger.i(TAG, str + " : cannot access");
            return Integer.MAX_VALUE;
        } catch (NoSuchMethodException unused2) {
            Logger.i(TAG, str + " : function not found");
            return Integer.MAX_VALUE;
        } catch (InvocationTargetException unused3) {
            Logger.i(TAG, str + " : InvocationTargetException");
            return Integer.MAX_VALUE;
        } catch (Throwable th2) {
            String str2 = TAG;
            StringBuilder o3 = f.o(str, " : throwable:");
            o3.append(th2.getClass());
            Logger.i(str2, o3.toString());
            return Integer.MAX_VALUE;
        }
    }

    public static int getLteCqi(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength != null) {
            try {
                if (Build.VERSION.SDK_INT <= 28) {
                    return getInfoWithReflect(signalStrength, "getLteCqi");
                }
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths.size() > 0) {
                    return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getCqi();
                }
            } catch (Throwable th2) {
                Logger.i(TAG, "getLteCqi: throwable:" + th2.getClass());
                return Integer.MAX_VALUE;
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int getLteRsrp(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength != null) {
            try {
                if (Build.VERSION.SDK_INT <= 28) {
                    return getInfoWithReflect(signalStrength, "getLteRsrp");
                }
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths.size() > 0) {
                    return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrp();
                }
            } catch (Throwable th2) {
                Logger.i(TAG, "getLteRsrp: throwable:" + th2.getClass());
                return Integer.MAX_VALUE;
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int getLteRsrq(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength != null) {
            try {
                if (Build.VERSION.SDK_INT <= 28) {
                    return getInfoWithReflect(signalStrength, "getLteRsrq");
                }
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths.size() > 0) {
                    return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrq();
                }
            } catch (Throwable th2) {
                Logger.i(TAG, "getLteRsrq: throwable:" + th2.getClass());
                return Integer.MAX_VALUE;
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int getLteRssi(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength != null) {
            try {
                if (Build.VERSION.SDK_INT > 28) {
                    List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                    if (cellSignalStrengths.size() > 0) {
                        return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssi();
                    }
                }
            } catch (Throwable th2) {
                Logger.i(TAG, "getLteRssi: throwable:" + th2.getClass());
                return Integer.MAX_VALUE;
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int getLteRssnr(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength != null) {
            try {
                if (Build.VERSION.SDK_INT <= 28) {
                    return getInfoWithReflect(signalStrength, "getLteRssnr");
                }
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths.size() > 0) {
                    return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssnr();
                }
            } catch (Throwable th2) {
                Logger.i(TAG, "getLteRssnr: throwable:" + th2.getClass());
                return Integer.MAX_VALUE;
            }
        }
        return Integer.MAX_VALUE;
    }

    public static Map<String, Integer> getLteSignalInfo(Context context) {
        HashMap hashMap = new HashMap();
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength != null) {
            try {
                if (Build.VERSION.SDK_INT <= 28) {
                    hashMap.put(SignalType.LTE_DBM, Integer.valueOf(getInfoWithReflect(signalStrength, "getDbm")));
                    hashMap.put(SignalType.LTE_RSRP, Integer.valueOf(getInfoWithReflect(signalStrength, "getLteRsrp")));
                    hashMap.put(SignalType.LTE_RSRQ, Integer.valueOf(getInfoWithReflect(signalStrength, "getLteRsrq")));
                    hashMap.put(SignalType.LTE_RSSNR, Integer.valueOf(getInfoWithReflect(signalStrength, "getLteRssnr")));
                    hashMap.put(SignalType.LTE_CQI, Integer.valueOf(getInfoWithReflect(signalStrength, "getLteCqi")));
                    return hashMap;
                }
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths.size() > 0) {
                    hashMap.put(SignalType.LTE_DBM, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getDbm()));
                    hashMap.put(SignalType.LTE_RSRP, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrp()));
                    hashMap.put(SignalType.LTE_RSRQ, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrq()));
                    hashMap.put(SignalType.LTE_RSSNR, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssnr()));
                    hashMap.put(SignalType.LTE_CQI, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getCqi()));
                    hashMap.put(SignalType.LTE_RSSI, Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssi()));
                    return hashMap;
                }
            } catch (Throwable th2) {
                Logger.i(TAG, "getLteRssi: throwable:" + th2.getClass());
                return hashMap;
            }
        }
        return hashMap;
    }

    public static String getMNC(Context context) {
        if (context == null || !isSimReady(context)) {
            return SystemUtils.UNKNOWN;
        }
        Object systemService = ContextCompat.getSystemService(context, "phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            Logger.e(TAG, "getSubscriptionOperatorType: other error!");
            return SystemUtils.UNKNOWN;
        }
        String networkOperator = telephonyManager.getNetworkOperator();
        return ("46001".equals(networkOperator) || "46006".equals(networkOperator) || "46009".equals(networkOperator)) ? "China_Unicom" : ("46000".equals(networkOperator) || "46002".equals(networkOperator) || "46004".equals(networkOperator) || "46007".equals(networkOperator)) ? "China_Mobile" : ("46003".equals(networkOperator) || "46005".equals(networkOperator) || "46011".equals(networkOperator)) ? "China_Telecom" : "other";
    }

    public static int getMobileRsrp(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return Integer.MAX_VALUE;
        }
        try {
            return Build.VERSION.SDK_INT > 28 ? getMobileSingalStrengthUpPPlatfrom(context) : getInfoWithReflect(signalStrength, "getDbm");
        } catch (Throwable th2) {
            Logger.i(TAG, "getDbm: throwable:" + th2.getClass());
            return Integer.MAX_VALUE;
        }
    }

    private static int getMobileSingalStrengthUpPPlatfrom(Context context) {
        SignalStrength signalStrength;
        if (Build.VERSION.SDK_INT <= 28 || (signalStrength = getSignalStrength(context)) == null) {
            return Integer.MAX_VALUE;
        }
        int networkType = getNetworkType(context);
        try {
            if (networkType == 3) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthCdma.class);
                if (cellSignalStrengths.size() > 0) {
                    return ((CellSignalStrengthCdma) cellSignalStrengths.get(0)).getDbm();
                }
                List cellSignalStrengths2 = signalStrength.getCellSignalStrengths(CellSignalStrengthTdscdma.class);
                if (cellSignalStrengths2.size() > 0) {
                    return ((CellSignalStrengthTdscdma) cellSignalStrengths2.get(0)).getDbm();
                }
                List cellSignalStrengths3 = signalStrength.getCellSignalStrengths(CellSignalStrengthWcdma.class);
                if (cellSignalStrengths3.size() > 0) {
                    return ((CellSignalStrengthWcdma) cellSignalStrengths3.get(0)).getDbm();
                }
            } else if (networkType == 4) {
                List cellSignalStrengths4 = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths4.size() > 0) {
                    return ((CellSignalStrengthLte) cellSignalStrengths4.get(0)).getDbm();
                }
            } else if (networkType == 5) {
                List cellSignalStrengths5 = signalStrength.getCellSignalStrengths(Sd.a.h());
                if (cellSignalStrengths5.size() > 0) {
                    return Sd.a.f(cellSignalStrengths5.get(0)).getDbm();
                }
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th2) {
            Logger.i(TAG, "getMobileSingalStrength: throwable:" + th2.getClass());
            return Integer.MAX_VALUE;
        }
    }

    public static String getNetWorkNSAorSA() {
        try {
            HwTelephonyManager hwTelephonyManager = HwTelephonyManager.getDefault();
            int default4GSlotId = hwTelephonyManager.getDefault4GSlotId();
            String str = TAG;
            Logger.v(str, "phoneId " + default4GSlotId);
            boolean isNsaState = hwTelephonyManager.isNsaState(default4GSlotId);
            Logger.v(str, "isNsa " + isNsaState);
            return isNsaState ? STR_NSA : STR_SA;
        } catch (Throwable unused) {
            Logger.v(TAG, "isNsaState error");
            return null;
        }
    }

    public static NetworkInfo getNetworkInfo(Context context) {
        ConnectivityManager connectivityManager;
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, "connectivity")) != null) {
            try {
                return connectivityManager.getActiveNetworkInfo();
            } catch (RuntimeException e10) {
                Logger.i(TAG, "getActiveNetworkInfo failed, exception:" + e10.getClass().getSimpleName() + e10.getMessage());
            }
        }
        return null;
    }

    public static NetworkInfo.DetailedState getNetworkStatus(Context context) {
        NetworkInfo.DetailedState detailedState = NetworkInfo.DetailedState.IDLE;
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context, "connectivity");
            if (systemService instanceof ConnectivityManager) {
                try {
                    if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                        if (activeNetworkInfo != null) {
                            return activeNetworkInfo.getDetailedState();
                        }
                        Logger.i(TAG, "getNetworkStatus networkIsConnected netInfo is null!");
                        return detailedState;
                    }
                } catch (RuntimeException e10) {
                    Logger.i(TAG, "getNetworkStatus exception" + e10.getClass().getSimpleName() + e10.getMessage());
                }
            } else {
                Logger.i(TAG, "getNetworkStatus ConnectivityManager is null!");
            }
        }
        return detailedState;
    }

    public static int getNetworkType(Context context) {
        if (context != null) {
            return getNetworkType(getNetworkInfo(context), context);
        }
        return 0;
    }

    public static int getNrCsiRsrp(Context context) {
        SignalStrength signalStrength;
        try {
            if (Build.VERSION.SDK_INT > 28 && (signalStrength = getSignalStrength(context)) != null) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(Sd.a.h());
                if (cellSignalStrengths.size() > 0) {
                    return Sd.a.f(cellSignalStrengths.get(0)).getCsiRsrp();
                }
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th2) {
            Logger.i(TAG, "getNrCsiRsrp: throwable:" + th2.getClass());
            return Integer.MAX_VALUE;
        }
    }

    public static int getNrCsiRsrq(Context context) {
        SignalStrength signalStrength;
        try {
            if (Build.VERSION.SDK_INT > 28 && (signalStrength = getSignalStrength(context)) != null) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(Sd.a.h());
                if (cellSignalStrengths.size() > 0) {
                    return Sd.a.f(cellSignalStrengths.get(0)).getCsiRsrq();
                }
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th2) {
            Logger.i(TAG, "getNrCsiRsrq: throwable:" + th2.getClass());
            return Integer.MAX_VALUE;
        }
    }

    public static int getNrCsiSinr(Context context) {
        SignalStrength signalStrength;
        try {
            if (Build.VERSION.SDK_INT > 28 && (signalStrength = getSignalStrength(context)) != null) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(Sd.a.h());
                if (cellSignalStrengths.size() > 0) {
                    return Sd.a.f(cellSignalStrengths.get(0)).getCsiSinr();
                }
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th2) {
            Logger.i(TAG, "getNrCsiSinr: throwable:" + th2.getClass());
            return Integer.MAX_VALUE;
        }
    }

    public static Map<String, Integer> getNrSignalInfo(Context context) {
        HashMap hashMap = new HashMap();
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength != null) {
            try {
                if (Build.VERSION.SDK_INT > 28) {
                    List cellSignalStrengths = signalStrength.getCellSignalStrengths(Sd.a.h());
                    if (cellSignalStrengths.size() > 0) {
                        hashMap.put(SignalType.NR_DBM, Integer.valueOf(Sd.a.f(cellSignalStrengths.get(0)).getDbm()));
                        hashMap.put(SignalType.NR_CSIRSRP, Integer.valueOf(Sd.a.f(cellSignalStrengths.get(0)).getCsiRsrp()));
                        hashMap.put(SignalType.NR_CSIRSRQ, Integer.valueOf(Sd.a.f(cellSignalStrengths.get(0)).getCsiRsrq()));
                        hashMap.put(SignalType.NR_CSISINR, Integer.valueOf(Sd.a.f(cellSignalStrengths.get(0)).getCsiSinr()));
                        hashMap.put(SignalType.NR_SSRSRP, Integer.valueOf(Sd.a.f(cellSignalStrengths.get(0)).getSsRsrp()));
                        hashMap.put(SignalType.NR_SSRSRQ, Integer.valueOf(Sd.a.f(cellSignalStrengths.get(0)).getSsRsrq()));
                        hashMap.put(SignalType.NR_SSSINR, Integer.valueOf(Sd.a.f(cellSignalStrengths.get(0)).getSsSinr()));
                        return hashMap;
                    }
                }
            } catch (Throwable th2) {
                Logger.i(TAG, "getLteRssi: throwable:" + th2.getClass());
                return hashMap;
            }
        }
        return hashMap;
    }

    public static int getNrSsRsrp(Context context) {
        SignalStrength signalStrength;
        try {
            if (Build.VERSION.SDK_INT > 28 && (signalStrength = getSignalStrength(context)) != null) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(Sd.a.h());
                if (cellSignalStrengths.size() > 0) {
                    return Sd.a.f(cellSignalStrengths.get(0)).getSsRsrp();
                }
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th2) {
            Logger.i(TAG, "getNrSsRsrp: throwable:" + th2.getClass());
            return Integer.MAX_VALUE;
        }
    }

    public static int getNrSsRsrq(Context context) {
        SignalStrength signalStrength;
        try {
            if (Build.VERSION.SDK_INT > 28 && (signalStrength = getSignalStrength(context)) != null) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(Sd.a.h());
                if (cellSignalStrengths.size() > 0) {
                    return Sd.a.f(cellSignalStrengths.get(0)).getSsRsrq();
                }
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th2) {
            Logger.i(TAG, "getNrSsRsrq: throwable:" + th2.getClass());
            return Integer.MAX_VALUE;
        }
    }

    public static int getNrSsSinr(Context context) {
        SignalStrength signalStrength;
        try {
            if (Build.VERSION.SDK_INT > 28 && (signalStrength = getSignalStrength(context)) != null) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(Sd.a.h());
                if (cellSignalStrengths.size() > 0) {
                    return Sd.a.f(cellSignalStrengths.get(0)).getSsSinr();
                }
            }
            return Integer.MAX_VALUE;
        } catch (Throwable th2) {
            Logger.i(TAG, "getNrSsSinr: throwable:" + th2.getClass());
            return Integer.MAX_VALUE;
        }
    }

    public static int getPrimaryNetworkType(Context context) {
        return groupNetworkType(getNetworkType(getNetworkInfo(context), context));
    }

    private static SignalStrength getSignalStrength(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 28) {
            return null;
        }
        return getTrafficCardTelephonyManager(context).getSignalStrength();
    }

    public static TelephonyManager getTrafficCardTelephonyManager(Context context) {
        if (context == null) {
            return null;
        }
        Object systemService = ContextCompat.getSystemService(context, "phone");
        if (systemService instanceof TelephonyManager) {
            return ((TelephonyManager) systemService).createForSubscriptionId(SubscriptionManager.getDefaultDataSubscriptionId());
        }
        return null;
    }

    public static String getWifiGatewayIp(Context context) {
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context.getApplicationContext(), "wifi");
            if (systemService instanceof WifiManager) {
                try {
                    int i10 = ((WifiManager) systemService).getDhcpInfo().gateway;
                    return InetAddress.getByAddress(new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)}).getHostAddress();
                } catch (RuntimeException | UnknownHostException e10) {
                    Logger.i(TAG, "getWifiGatewayIp error!" + e10.getClass().getSimpleName() + e10.getMessage());
                }
            }
        }
        return " ";
    }

    public static int getWifiRssi(Context context) {
        TransportInfo transportInfo;
        int i10 = INVALID_RSSI;
        if (context != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
                    for (Network network : connectivityManager.getAllNetworks()) {
                        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                        if (networkCapabilities != null && networkCapabilities.hasTransport(1) && (transportInfo = networkCapabilities.getTransportInfo()) != null && (transportInfo instanceof WifiInfo)) {
                            i10 = ((WifiInfo) transportInfo).getRssi();
                        }
                    }
                    return i10;
                } catch (RuntimeException e10) {
                    Logger.i(TAG, "getWifiRssiLevel did not has permission!" + e10.getClass().getSimpleName() + e10.getMessage());
                }
            } else {
                Object systemService = ContextCompat.getSystemService(context.getApplicationContext(), "wifi");
                if (systemService instanceof WifiManager) {
                    try {
                        WifiInfo connectionInfo = ((WifiManager) systemService).getConnectionInfo();
                        return connectionInfo != null ? connectionInfo.getRssi() : INVALID_RSSI;
                    } catch (RuntimeException e11) {
                        Logger.i(TAG, "getWifiRssiLevel did not has permission!" + e11.getClass().getSimpleName() + e11.getMessage());
                    }
                }
            }
        }
        return i10;
    }

    public static int getWifiRssiLevel(Context context) {
        return WifiManager.calculateSignalLevel(getWifiRssi(context), 5);
    }

    private static int groupNetworkType(int i10) {
        int i11 = -1;
        if (i10 != -1) {
            i11 = 1;
            if (i10 != 1) {
                return (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) ? 6 : 0;
            }
        }
        return i11;
    }

    public static boolean isChangeToConnected(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
        if ((networkInfo != null && networkInfo.isConnected()) || !networkInfo2.isConnected()) {
            return false;
        }
        Logger.v(TAG, "Find network state changed to connected");
        return true;
    }

    public static boolean isConnectTypeChange(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
        if (networkInfo == null || !networkInfo.isConnected() || !networkInfo2.isConnected() || getPrimaryNetworkType(networkInfo) == getPrimaryNetworkType(networkInfo2)) {
            return false;
        }
        Logger.v(TAG, "Find activity network changed");
        return true;
    }

    @Deprecated
    public static boolean isForeground(Context context) {
        return ActivityUtil.isForeground(context);
    }

    public static boolean isNetworkAvailable(Context context) {
        if (!ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo networkInfo = getNetworkInfo(context);
        return networkInfo != null && networkInfo.isConnected();
    }

    public static boolean isSimReady(Context context) {
        Object systemService = ContextCompat.getSystemService(context, "phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        return telephonyManager != null && telephonyManager.getSimState() == 5;
    }

    public static boolean isUserUnlocked(Context context) {
        UserManager userManager = (UserManager) ContextCompat.getSystemService(context, SentryBaseEvent.JsonKeys.USER);
        if (userManager == null) {
            return true;
        }
        try {
            return userManager.isUserUnlocked();
        } catch (RuntimeException e10) {
            Logger.e(TAG, "dealType rethrowFromSystemServer:", e10);
            return true;
        }
    }

    public static int netWork(Context context) {
        int networkType = getNetworkType(context);
        Logger.v(TAG, "networkType " + networkType);
        if (networkType == 4) {
            if (TextUtils.equals(STR_NSA, getNetWorkNSAorSA())) {
                return 7;
            }
            return networkType;
        }
        if (networkType == 5 && TextUtils.equals(STR_SA, getNetWorkNSAorSA())) {
            return 8;
        }
        return networkType;
    }

    @Deprecated
    public static NetworkInfo.DetailedState networkStatus(Context context) {
        return getNetworkStatus(context);
    }

    public static int readDataSaverMode(Context context) {
        if (context != null && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            Object systemService = ContextCompat.getSystemService(context, "connectivity");
            if (systemService instanceof ConnectivityManager) {
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                try {
                    if (connectivityManager.isActiveNetworkMetered()) {
                        return connectivityManager.getRestrictBackgroundStatus();
                    }
                    Logger.v(TAG, "ConnectType is not Mobile Network!");
                    return 0;
                } catch (RuntimeException e10) {
                    Logger.e(TAG, "SystemServer error:", e10);
                }
            }
        }
        return 0;
    }

    public static void updateCurrentNetworkType() {
        networkTypeByReceiver = netWork(ContextHolder.getResourceContext());
    }

    public static boolean isForeground() {
        return ActivityUtil.getInstance().isForeground();
    }

    public static int getNetworkType(NetworkInfo networkInfo, Context context) {
        int i10;
        if (networkInfo == null || !networkInfo.isConnected()) {
            return -1;
        }
        int type = networkInfo.getType();
        int i11 = 1;
        if (1 != type && 13 != type) {
            i11 = 0;
            if (type == 0) {
                int subtype = networkInfo.getSubtype();
                Logger.v(TAG, "getHwNetworkType return is: " + subtype);
                if (subtype == 0) {
                    subtype = networkInfo.getSubtype();
                }
                if (subtype != 20) {
                    switch (subtype) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            i10 = 2;
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            i10 = 3;
                            break;
                        case 13:
                            i10 = 4;
                            break;
                        default:
                            i10 = 0;
                            break;
                    }
                } else {
                    i10 = 5;
                }
                if (i10 != 0) {
                    return i10;
                }
                if (subtype != 16) {
                    return subtype != 17 ? 0 : 3;
                }
                return 2;
            }
        }
        return i11;
    }

    public static int getPrimaryNetworkType(NetworkInfo networkInfo) {
        return groupNetworkType(getNetworkType(networkInfo));
    }

    public static int getNetworkType(NetworkInfo networkInfo) {
        return getNetworkType(networkInfo, null);
    }
}
