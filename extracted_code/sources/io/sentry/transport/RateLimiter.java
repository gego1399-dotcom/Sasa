package io.sentry.transport;

import io.sentry.DataCategory;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.D0;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class RateLimiter implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    public final SentryOptions f49541b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f49542c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f49543d = new CopyOnWriteArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f49544e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final AutoClosableReentrantLock f49545f = new AutoClosableReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final d f49540a = d.f49560a;

    public RateLimiter(SentryOptions sentryOptions) {
        this.f49541b = sentryOptions;
    }

    public final void a(DataCategory dataCategory, Date date, long j10) {
        SentryOptions sentryOptions = this.f49541b;
        ArrayList arrayList = this.f49544e;
        ConcurrentHashMap concurrentHashMap = this.f49542c;
        Date date2 = (Date) concurrentHashMap.get(dataCategory);
        if (date2 == null || date.after(date2)) {
            concurrentHashMap.put(dataCategory, date);
            Iterator it = this.f49543d.iterator();
            while (it.hasNext()) {
                ((m) it.next()).onRateLimitChanged(this);
            }
            AutoClosableReentrantLock autoClosableReentrantLock = this.f49545f;
            autoClosableReentrantLock.a();
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((Future) it2.next()).isDone()) {
                        it2.remove();
                    }
                }
                try {
                    arrayList.add(sentryOptions.getTimerExecutorService().schedule(new D0(5, this), j10));
                } catch (RejectedExecutionException e10) {
                    sentryOptions.getLogger().j(SentryLevel.WARNING, "Failed to schedule rate limit lifted notification.", e10);
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public final boolean b(DataCategory dataCategory) {
        Date date;
        this.f49540a.getClass();
        Date date2 = new Date(System.currentTimeMillis());
        DataCategory dataCategory2 = DataCategory.All;
        ConcurrentHashMap concurrentHashMap = this.f49542c;
        Date date3 = (Date) concurrentHashMap.get(dataCategory2);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (DataCategory.Unknown.equals(dataCategory) || (date = (Date) concurrentHashMap.get(dataCategory)) == null) {
            return false;
        }
        return !date2.after(date);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.f49544e;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49545f;
        autoClosableReentrantLock.a();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(false);
            }
            arrayList.clear();
            autoClosableReentrantLock.close();
            this.f49543d.clear();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
