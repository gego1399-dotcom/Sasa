package Jl;

import com.adjust.sdk.ILogger;
import com.adjust.sdk.scheduler.TimerCycle;
import com.adjust.sdk.scheduler.TimerOnce;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.IEnvelopeCache;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import nc.Y0;

/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8615a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8616b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f8615a = i10;
        this.f8616b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a c2;
        long j10;
        ILogger iLogger;
        String str;
        Runnable runnable;
        ILogger iLogger2;
        String str2;
        Runnable runnable2;
        switch (this.f8615a) {
            case 0:
                break;
            case 1:
                SentryOptions sentryOptions = (SentryOptions) this.f8616b;
                String cacheDirPath = sentryOptions.getCacheDirPath();
                if (cacheDirPath == null) {
                    sentryOptions.getLogger().n(SentryLevel.INFO, "Cache dir is not set, not moving the previous session.", new Object[0]);
                    return;
                }
                IEnvelopeCache envelopeDiskCache = sentryOptions.getEnvelopeDiskCache();
                if (envelopeDiskCache instanceof io.sentry.cache.c) {
                    int i10 = io.sentry.cache.c.f49021j;
                    io.sentry.cache.c cVar = (io.sentry.cache.c) envelopeDiskCache;
                    cVar.t(new File(cacheDirPath, "session.json"), new File(cacheDirPath, "previous_session.json"));
                    cVar.f49022f.countDown();
                    return;
                }
                return;
            case 2:
                ((Y0) this.f8616b).f52533k = null;
                return;
            case 3:
                TimerCycle timerCycle = (TimerCycle) this.f8616b;
                iLogger = timerCycle.logger;
                str = timerCycle.name;
                iLogger.verbose("%s fired", str);
                runnable = timerCycle.command;
                runnable.run();
                return;
            default:
                TimerOnce timerOnce = (TimerOnce) this.f8616b;
                iLogger2 = timerOnce.logger;
                str2 = timerOnce.name;
                iLogger2.verbose("%s fired", str2);
                runnable2 = timerOnce.command;
                runnable2.run();
                timerOnce.waitingTask = null;
                return;
        }
        while (true) {
            e eVar = (e) this.f8616b;
            synchronized (eVar) {
                c2 = eVar.c();
            }
            if (c2 == null) {
                return;
            }
            c cVar2 = c2.f8605c;
            Intrinsics.checkNotNull(cVar2);
            e eVar2 = (e) this.f8616b;
            boolean isLoggable = e.f8618i.isLoggable(Level.FINE);
            if (isLoggable) {
                e eVar3 = cVar2.f8609a;
                j10 = System.nanoTime();
                Ol.d.g(c2, cVar2, "starting");
            } else {
                j10 = -1;
            }
            try {
                try {
                    e.a(eVar2, c2);
                    Unit unit = Unit.INSTANCE;
                    if (isLoggable) {
                        e eVar4 = cVar2.f8609a;
                        Ol.d.g(c2, cVar2, "finished run in ".concat(Ol.d.u(System.nanoTime() - j10)));
                    }
                } catch (Throwable th2) {
                    ((ThreadPoolExecutor) eVar2.f8619a.f2418a).execute(this);
                    throw th2;
                }
            } catch (Throwable th3) {
                if (isLoggable) {
                    e eVar5 = cVar2.f8609a;
                    Ol.d.g(c2, cVar2, "failed a run in ".concat(Ol.d.u(System.nanoTime() - j10)));
                }
                throw th3;
            }
        }
    }

    public d(Y0 y02) {
        this.f8615a = 2;
        Objects.requireNonNull(y02);
        this.f8616b = y02;
    }
}
