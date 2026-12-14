package com.huawei.hms.stats;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: f, reason: collision with root package name */
    private static final a f34946f = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Object f34947a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private boolean f34948b = false;

    /* renamed from: c, reason: collision with root package name */
    private final List<Runnable> f34949c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final Handler f34950d = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    private final Runnable f34951e = new RunnableC0009a();

    /* renamed from: com.huawei.hms.stats.a$a, reason: collision with other inner class name */
    public class RunnableC0009a implements Runnable {
        public RunnableC0009a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HMSLog.i("AnalyticsCacheManager", "Timeout execCacheBi.");
            if (HiAnalyticsUtils.getInstance().getInitFlag()) {
                a.this.b();
            } else {
                a.this.a();
            }
        }
    }

    private a() {
    }

    public static a c() {
        return f34946f;
    }

    public void a(Runnable runnable) {
        synchronized (this.f34947a) {
            try {
                if (runnable == null) {
                    return;
                }
                if (this.f34948b) {
                    return;
                }
                if (this.f34949c.size() >= 60) {
                    return;
                }
                this.f34949c.add(runnable);
                this.f34950d.removeCallbacks(this.f34951e);
                this.f34950d.postDelayed(this.f34951e, 10000L);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b() {
        synchronized (this.f34947a) {
            HMSLog.i("AnalyticsCacheManager", "execCacheBi: cache size: " + this.f34949c.size());
            this.f34948b = true;
            try {
                Iterator<Runnable> it = this.f34949c.iterator();
                while (it.hasNext()) {
                    it.next().run();
                    it.remove();
                }
            } catch (Throwable th2) {
                HMSLog.e("AnalyticsCacheManager", "<execCacheBi> failed. " + th2.getMessage());
                a();
            }
            this.f34948b = false;
        }
    }

    public void a() {
        synchronized (this.f34947a) {
            HMSLog.i("AnalyticsCacheManager", "clear AnalyticsCache.");
            this.f34949c.clear();
        }
    }
}
