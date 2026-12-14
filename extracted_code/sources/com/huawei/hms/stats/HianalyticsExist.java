package com.huawei.hms.stats;

import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes4.dex */
public class HianalyticsExist {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f34943a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f34944b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f34945c = false;

    public static boolean isHianalyticsExist() {
        synchronized (f34943a) {
            if (!f34944b) {
                try {
                    Class.forName("com.huawei.hianalytics.process.HiAnalyticsInstance");
                } catch (ClassNotFoundException unused) {
                    HMSLog.i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HiAnalyticsConfig.");
                }
                f34944b = true;
                HMSLog.i("HianalyticsExist", "hianalytics exist: " + f34945c);
            }
        }
        return f34945c;
    }
}
