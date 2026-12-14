package io.sentry;

import com.google.android.recaptcha.internal.C2440h3;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3869l implements CompositePerformanceCollector {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f49187f;

    /* renamed from: g, reason: collision with root package name */
    public final SentryAndroidOptions f49188g;

    /* renamed from: a, reason: collision with root package name */
    public final AutoClosableReentrantLock f49182a = new AutoClosableReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    public volatile Timer f49183b = null;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f49184c = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f49189h = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f49185d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f49186e = new ArrayList();

    public C3869l(SentryAndroidOptions sentryAndroidOptions) {
        boolean z5 = false;
        this.f49188g = sentryAndroidOptions;
        for (IPerformanceCollector iPerformanceCollector : sentryAndroidOptions.getPerformanceCollectors()) {
            if (iPerformanceCollector instanceof C) {
                this.f49185d.add((C) iPerformanceCollector);
            }
            if (iPerformanceCollector instanceof B) {
                this.f49186e.add((B) iPerformanceCollector);
            }
        }
        if (this.f49185d.isEmpty() && this.f49186e.isEmpty()) {
            z5 = true;
        }
        this.f49187f = z5;
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final void a(x1 x1Var) {
        Iterator it = this.f49186e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.C0) ((B) it.next())).e(x1Var);
        }
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final List b(String str) {
        ArrayList arrayList;
        ConcurrentHashMap concurrentHashMap = this.f49184c;
        C3867k c3867k = (C3867k) concurrentHashMap.remove(str);
        this.f49188g.getLogger().n(SentryLevel.DEBUG, Rh.C.p("stop collecting performance info for ", str), new Object[0]);
        if (concurrentHashMap.isEmpty()) {
            close();
        }
        if (c3867k == null) {
            return null;
        }
        arrayList = c3867k.f49178a;
        return arrayList;
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final void c(x1 x1Var) {
        Iterator it = this.f49186e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.C0) ((B) it.next())).f(x1Var);
        }
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final void close() {
        this.f49188g.getLogger().n(SentryLevel.DEBUG, "stop collecting all performance info for transactions", new Object[0]);
        this.f49184c.clear();
        Iterator it = this.f49186e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.C0) ((B) it.next())).d();
        }
        if (this.f49189h.getAndSet(false)) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f49182a;
            autoClosableReentrantLock.a();
            try {
                if (this.f49183b != null) {
                    this.f49183b.cancel();
                    this.f49183b = null;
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

    @Override // io.sentry.CompositePerformanceCollector
    public final void d(v1 v1Var) {
        if (this.f49187f) {
            this.f49188g.getLogger().n(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        Iterator it = this.f49186e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.C0) ((B) it.next())).f(v1Var);
        }
        String sentryId = v1Var.g().toString();
        ConcurrentHashMap concurrentHashMap = this.f49184c;
        if (!concurrentHashMap.containsKey(sentryId)) {
            concurrentHashMap.put(sentryId, new C3867k(this, v1Var));
        }
        f(sentryId);
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final List e(ITransaction iTransaction) {
        this.f49188g.getLogger().n(SentryLevel.DEBUG, "stop collecting performance info for transactions %s (%s)", iTransaction.getName(), iTransaction.r().f49704a.toString());
        Iterator it = this.f49186e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.C0) ((B) it.next())).e(iTransaction);
        }
        return b(iTransaction.g().toString());
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final void f(String str) {
        if (this.f49187f) {
            this.f49188g.getLogger().n(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        if (!this.f49184c.containsKey(str)) {
            this.f49184c.put(str, new C3867k(this, null));
        }
        if (this.f49189h.getAndSet(true)) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49182a;
        autoClosableReentrantLock.a();
        try {
            if (this.f49183b == null) {
                this.f49183b = new Timer(true);
            }
            this.f49183b.schedule(new Ca.j(2, this), 0L);
            this.f49183b.schedule(new C2440h3(this, new ArrayList()), 100L, 100L);
            autoClosableReentrantLock.close();
        } finally {
        }
    }
}
