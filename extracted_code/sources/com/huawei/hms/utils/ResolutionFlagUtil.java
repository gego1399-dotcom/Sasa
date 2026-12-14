package com.huawei.hms.utils;

import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import java.sql.Timestamp;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class ResolutionFlagUtil {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ResolutionFlagUtil f35109a;

    /* renamed from: b, reason: collision with root package name */
    private static final Map<String, Long> f35110b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Object f35111c = new Object();

    private ResolutionFlagUtil() {
    }

    private void a() {
        long time = new Timestamp(System.currentTimeMillis()).getTime() - 10800000;
        for (String str : f35110b.keySet()) {
            Map<String, Long> map = f35110b;
            Long l10 = map.get(str);
            if (l10 == null || l10.longValue() == 0) {
                map.remove(str);
                HMSLog.i("ResolutionFlagUtil", "remove resolution flag because the data in this pair was abnormal: " + str);
            } else if (time >= l10.longValue()) {
                map.remove(str);
                HMSLog.i("ResolutionFlagUtil", "remove resolution flag because aging time: " + str);
            }
        }
    }

    public static ResolutionFlagUtil getInstance() {
        if (f35109a != null) {
            return f35109a;
        }
        synchronized (f35111c) {
            try {
                if (f35109a == null) {
                    f35109a = new ResolutionFlagUtil();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f35109a;
    }

    public long getResolutionFlag(String str) {
        if (str == null) {
            HMSLog.e("ResolutionFlagUtil", "transactionId is null");
            return 0L;
        }
        Map<String, Long> map = f35110b;
        if (map.get(str) != null) {
            return map.get(str).longValue();
        }
        return 0L;
    }

    public void removeResolutionFlag(String str) {
        if (str == null) {
            HMSLog.e("ResolutionFlagUtil", "transactionId is null");
        } else {
            f35110b.remove(str);
            HMSLog.i("ResolutionFlagUtil", "remove resolution flag");
        }
    }

    public void saveResolutionFlag(String str, long j10) {
        if (!TextUtils.isEmpty(str) && j10 != 0) {
            a(str, j10);
            return;
        }
        HMSLog.e("ResolutionFlagUtil", "saveResolutionFlag error, transactionId: " + str + ", timestamp: " + j10);
    }

    private void a(String str, long j10) {
        Map<String, Long> map = f35110b;
        synchronized (map) {
            a();
            map.put(str, Long.valueOf(j10));
            HMSLog.i("ResolutionFlagUtil", "save resolution flag");
        }
    }
}
