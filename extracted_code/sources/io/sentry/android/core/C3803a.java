package io.sentry.android.core;

import O4.C0650q;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.SystemClock;
import i1.C3642E;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.android.core.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3803a extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f48280a;

    /* renamed from: b, reason: collision with root package name */
    public final C0650q f48281b;

    /* renamed from: c, reason: collision with root package name */
    public final N f48282c;

    /* renamed from: d, reason: collision with root package name */
    public final C3642E f48283d;

    /* renamed from: e, reason: collision with root package name */
    public final long f48284e;

    /* renamed from: f, reason: collision with root package name */
    public final long f48285f;

    /* renamed from: g, reason: collision with root package name */
    public final ILogger f48286g;

    /* renamed from: h, reason: collision with root package name */
    public volatile long f48287h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f48288i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f48289j;

    /* renamed from: k, reason: collision with root package name */
    public final Ye.p f48290k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3803a(long j10, boolean z5, C0650q c0650q, ILogger iLogger, Context context) {
        super("|ANR-WatchDog|");
        C3642E c3642e = new C3642E(2);
        N n = new N();
        this.f48287h = 0L;
        this.f48288i = new AtomicBoolean(false);
        this.f48283d = c3642e;
        this.f48285f = j10;
        this.f48284e = 500L;
        this.f48280a = z5;
        this.f48281b = c0650q;
        this.f48286g = iLogger;
        this.f48282c = n;
        this.f48289j = context;
        this.f48290k = new Ye.p(this, c3642e);
        if (j10 < 1000) {
            throw new IllegalArgumentException(String.format("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", 1000L));
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        List<ActivityManager.ProcessErrorStateInfo> list;
        this.f48290k.run();
        while (!isInterrupted()) {
            ((Handler) this.f48282c.f48192a).post(this.f48290k);
            try {
                Thread.sleep(this.f48284e);
                this.f48283d.getClass();
                if (SystemClock.uptimeMillis() - this.f48287h > this.f48285f) {
                    if (this.f48280a || !(Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        ActivityManager activityManager = (ActivityManager) this.f48289j.getSystemService("activity");
                        if (activityManager != null) {
                            try {
                                list = activityManager.getProcessesInErrorState();
                            } catch (Throwable th2) {
                                this.f48286g.j(SentryLevel.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", th2);
                                list = null;
                            }
                            if (list != null) {
                                Iterator<ActivityManager.ProcessErrorStateInfo> it = list.iterator();
                                while (it.hasNext()) {
                                    if (it.next().condition == 2) {
                                    }
                                }
                            }
                        }
                        if (this.f48288i.compareAndSet(false, true)) {
                            ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(Rh.C.l(this.f48285f, " ms.", new StringBuilder("Application Not Responding for at least ")), ((Handler) this.f48282c.f48192a).getLooper().getThread());
                            C0650q c0650q = this.f48281b;
                            Object obj = c0650q.f11148b;
                            IScopes iScopes = (IScopes) c0650q.f11149c;
                            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) c0650q.f11150d;
                            C3803a c3803a = AnrIntegration.f48105e;
                            sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "ANR triggered with message: %s", applicationNotResponding.getMessage());
                            boolean equals = Boolean.TRUE.equals(G.f48163e.f48167d);
                            String str = "ANR for at least " + sentryAndroidOptions.getAnrTimeoutIntervalMillis() + " ms.";
                            if (equals) {
                                str = Rh.C.p("Background ", str);
                            }
                            Thread thread = applicationNotResponding.f48122a;
                            ApplicationNotResponding applicationNotResponding2 = thread == null ? new ApplicationNotResponding(str) : new ApplicationNotResponding(str, thread);
                            io.sentry.protocol.k kVar = new io.sentry.protocol.k();
                            kVar.f49361a = "ANR";
                            SentryEvent sentryEvent = new SentryEvent(new io.sentry.exception.a(kVar, applicationNotResponding2, thread, true));
                            sentryEvent.setLevel(SentryLevel.ERROR);
                            iScopes.captureEvent(sentryEvent, io.sentry.util.a.e(new C3835z(equals)));
                        }
                    } else {
                        this.f48286g.n(SentryLevel.DEBUG, "An ANR was detected but ignored because the debugger is connected.", new Object[0]);
                        this.f48288i.set(true);
                    }
                }
            } catch (InterruptedException e10) {
                try {
                    Thread.currentThread().interrupt();
                    this.f48286g.n(SentryLevel.WARNING, "Interrupted: %s", e10.getMessage());
                    return;
                } catch (SecurityException unused) {
                    this.f48286g.n(SentryLevel.WARNING, "Failed to interrupt due to SecurityException: %s", e10.getMessage());
                    return;
                }
            }
        }
    }
}
