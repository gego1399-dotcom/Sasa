package com.huawei.hms.flutter.map.logger;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.utils.HMSBIInitializer;
import io.sentry.SentryBaseEvent;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import vf.AbstractC5060a;
import wf.C5111c;

/* loaded from: classes4.dex */
public final class HMSLogger {
    private static final String KIT = "Map";
    private static final String NETWORK_TYPE_WIFI = "WIFI";
    private static final String NOT_AVAILABLE = "NOT_AVAILABLE";
    private static final String PERIODIC_EVENT_ID = "60001";
    private static final String PLATFORM = "Flutter";
    private static final String SERVICE = "Cross-Platform";
    private static final String SINGLE_EVENT_ID = "60000";
    private static final String SUCCESS = "0";
    private static final String TAG = "HMSLogger";
    private static final String UNKNOWN = "UNKNOWN";
    private static final String VERSION = "6.11.2.303";
    private static volatile HMSLogger instance;
    private final Map<String, Long> allCountMap;
    private final ConnectivityManager connectivityManager;
    private final Map<String, Long> failCountMap;
    private final Map<String, Long> firstReceiveTimeMap;
    private final HiAnalyticsUtils hiAnalyticsUtils;
    private boolean isEnabled;
    private final Map<String, Long> lastReceiveTimeMap;
    private final Map<Integer, String> networkTypeMap;
    private final Map<String, Object> periodicEventMap;
    private final Map<String, Map<String, Long>> resultCodeCountMap;
    private final Map<String, Object> singleEventMap;
    private final Map<String, Long> startTimeMap;
    private final WeakReference<Context> weakContext;

    private HMSLogger(Context context) {
        HashMap hashMap = new HashMap();
        this.singleEventMap = hashMap;
        HashMap hashMap2 = new HashMap();
        this.periodicEventMap = hashMap2;
        this.allCountMap = new HashMap();
        this.failCountMap = new HashMap();
        this.startTimeMap = new HashMap();
        this.firstReceiveTimeMap = new HashMap();
        this.lastReceiveTimeMap = new HashMap();
        this.resultCodeCountMap = new HashMap();
        this.networkTypeMap = createNetworkTypeMap();
        this.isEnabled = false;
        this.weakContext = new WeakReference<>(context);
        HiAnalyticsUtils hiAnalyticsUtils = HiAnalyticsUtils.getInstance();
        this.hiAnalyticsUtils = hiAnalyticsUtils;
        this.connectivityManager = (ConnectivityManager) objectCast(context.getSystemService("connectivity"), ConnectivityManager.class);
        hiAnalyticsUtils.enableLog();
        HMSBIInitializer.getInstance(context).initBI();
        setupEventMap(hashMap);
        setupEventMap(hashMap2);
        enableLogger();
    }

    private synchronized Map<Integer, String> createNetworkTypeMap() {
        HashMap hashMap;
        hashMap = new HashMap();
        hashMap.put(0, "UNKNOWN");
        hashMap.put(1, "2G");
        hashMap.put(2, "2G");
        hashMap.put(3, "3G");
        hashMap.put(4, "3G");
        hashMap.put(5, "3G");
        hashMap.put(6, "3G");
        hashMap.put(7, "2G");
        hashMap.put(8, "3G");
        hashMap.put(9, "3G");
        hashMap.put(10, "3G");
        hashMap.put(11, "2G");
        hashMap.put(12, "3G");
        hashMap.put(13, "4G");
        hashMap.put(14, "3G");
        hashMap.put(15, "3G");
        hashMap.put(16, "2G");
        hashMap.put(17, "3G");
        hashMap.put(18, "4G");
        hashMap.put(19, "4G");
        hashMap.put(20, "5G");
        return Collections.unmodifiableMap(hashMap);
    }

    private synchronized String getAppId() {
        try {
        } catch (NullPointerException unused) {
            return NOT_AVAILABLE;
        }
        return ((C5111c) AbstractC5060a.c(getContext())).getString("client/app_id", null);
    }

    private synchronized String getAppVersionName(String str) {
        try {
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, "getAppVersionName ->  Could not get appVersionName!");
            return NOT_AVAILABLE;
        }
        return getContext().getPackageManager().getPackageInfo(str, 0).versionName;
    }

    private synchronized Context getContext() {
        return this.weakContext.get();
    }

    public static synchronized HMSLogger getInstance(Context context) {
        HMSLogger hMSLogger;
        synchronized (HMSLogger.class) {
            try {
                if (instance == null) {
                    synchronized (HMSLogger.class) {
                        try {
                            if (instance == null) {
                                instance = new HMSLogger(context.getApplicationContext());
                            }
                        } finally {
                        }
                    }
                }
                hMSLogger = instance;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hMSLogger;
    }

    private synchronized String getNetworkType() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager == null) {
            return NOT_AVAILABLE;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return NOT_AVAILABLE;
        }
        int type = activeNetworkInfo.getType();
        if (1 == type) {
            return NETWORK_TYPE_WIFI;
        }
        if (type != 0) {
            return "UNKNOWN";
        }
        return (String) getOrDefault(this.networkTypeMap, Integer.valueOf(activeNetworkInfo.getSubtype()), "UNKNOWN");
    }

    private synchronized <K, V> V getOrDefault(Map<K, V> map, K k10, V v10) {
        if (map.containsKey(k10)) {
            v10 = map.get(k10);
        }
        return v10;
    }

    private synchronized void increaseMapValue(String str, Map<String, Long> map) {
        map.put(str, Long.valueOf(((Long) getOrDefault(map, str, 0L)).longValue() + 1));
    }

    private synchronized void increaseResultCodeCount(String str, String str2) {
        Map<String, Long> map = (Map) getOrDefault(this.resultCodeCountMap, str, new HashMap());
        increaseMapValue(str2, map);
        this.resultCodeCountMap.put(str, map);
    }

    private synchronized <S, D> D objectCast(S s6, Class<D> cls) {
        return cls.cast(s6);
    }

    private synchronized <K, V> void putIfAbsent(Map<K, V> map, K k10, V v10) {
        if (!map.containsKey(k10)) {
            map.put(k10, v10);
        }
    }

    private synchronized void putToPeriodicEventMap(String str, String str2, long j10) {
        try {
            increaseResultCodeCount(str, str2);
            increaseMapValue(str, this.allCountMap);
            if (!str2.equals(SUCCESS)) {
                increaseMapValue(str, this.failCountMap);
            }
            Long l10 = (Long) getOrDefault(this.firstReceiveTimeMap, str, Long.valueOf(j10));
            l10.longValue();
            this.periodicEventMap.put("callTime", l10);
            this.periodicEventMap.put(WiseOpenHianalyticsData.UNION_COSTTIME, Integer.valueOf((int) (j10 - ((Long) getOrDefault(this.lastReceiveTimeMap, str, Long.valueOf(j10))).longValue())));
            this.periodicEventMap.put("apiName", str);
            this.periodicEventMap.put("result", this.resultCodeCountMap.get(str));
            Long l11 = (Long) getOrDefault(this.allCountMap, str, 0L);
            l11.longValue();
            this.periodicEventMap.put("allCnt", l11);
            Long l12 = (Long) getOrDefault(this.failCountMap, str, 0L);
            l12.longValue();
            this.periodicEventMap.put("failCnt", l12);
            this.periodicEventMap.put("lastCallTime", Long.valueOf(j10));
            this.periodicEventMap.put("networkType", getNetworkType());
            putIfAbsent(this.firstReceiveTimeMap, str, Long.valueOf(j10));
            this.lastReceiveTimeMap.put(str, Long.valueOf(j10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private synchronized void putToSingleEventMap(String str, String str2, long j10) {
        int longValue = (int) (j10 - ((Long) getOrDefault(this.startTimeMap, str, Long.valueOf(j10))).longValue());
        this.singleEventMap.put("apiName", str);
        this.singleEventMap.put("result", str2);
        this.singleEventMap.put("callTime", Long.valueOf(j10));
        this.singleEventMap.put(WiseOpenHianalyticsData.UNION_COSTTIME, Integer.valueOf(longValue));
        this.singleEventMap.put("networkType", getNetworkType());
    }

    private synchronized void sendEvent(String str, String str2, String str3) {
        try {
            if (this.isEnabled) {
                long currentTimeMillis = System.currentTimeMillis();
                if (str.equals("60000")) {
                    putToSingleEventMap(str2, str3, currentTimeMillis);
                    this.hiAnalyticsUtils.onNewEvent(getContext(), "60000", this.singleEventMap);
                    Objects.toString(this.singleEventMap);
                } else {
                    putToPeriodicEventMap(str2, str3, currentTimeMillis);
                    this.hiAnalyticsUtils.onNewEvent(getContext(), PERIODIC_EVENT_ID, this.periodicEventMap);
                    Objects.toString(this.periodicEventMap);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private synchronized void setupEventMap(Map<String, Object> map) {
        map.put("kit", KIT);
        map.put(SentryBaseEvent.JsonKeys.PLATFORM, PLATFORM);
        map.put("version", VERSION);
        map.put("service", SERVICE);
        map.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, getAppId());
        map.put("package", getContext().getPackageName());
        map.put(WiseOpenHianalyticsData.UNION_APP_VERSION, getAppVersionName(getContext().getPackageName()));
        map.put("model", Build.DEVICE);
    }

    public synchronized void disableLogger() {
        this.isEnabled = false;
    }

    public synchronized void enableLogger() {
        this.isEnabled = true;
    }

    public synchronized void sendPeriodicEvent(String str) {
        sendEvent(PERIODIC_EVENT_ID, str, SUCCESS);
    }

    public synchronized void sendSingleEvent(String str) {
        sendEvent("60000", str, SUCCESS);
    }

    public synchronized void startMethodExecutionTimer(String str) {
        this.startTimeMap.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public synchronized void sendPeriodicEvent(String str, String str2) {
        sendEvent(PERIODIC_EVENT_ID, str, str2);
    }

    public synchronized void sendSingleEvent(String str, String str2) {
        sendEvent("60000", str, str2);
    }
}
