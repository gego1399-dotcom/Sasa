package io.sentry.android.replay.capture;

import Rd.A0;
import android.view.MotionEvent;
import i3.RunnableC3658B;
import io.sentry.DataCategory;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.D0;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.clientreport.DiscardReason;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h extends d {

    /* renamed from: w, reason: collision with root package name */
    public final SentryOptions f48797w;

    /* renamed from: x, reason: collision with root package name */
    public final IScopes f48798x;

    /* renamed from: y, reason: collision with root package name */
    public final ICurrentDateProvider f48799y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f48800z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(SentryOptions options, IScopes iScopes, ICurrentDateProvider dateProvider, ReplayExecutorService executor, ReplayExecutorService persistingExecutor, Function1 function1) {
        super(options, iScopes, dateProvider, executor, persistingExecutor, function1);
        Intrinsics.d(options, "options");
        Intrinsics.d(dateProvider, "dateProvider");
        Intrinsics.d(executor, "executor");
        Intrinsics.d(persistingExecutor, "persistingExecutor");
        this.f48797w = options;
        this.f48798x = iScopes;
        this.f48799y = dateProvider;
        this.f48800z = new ArrayList();
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void a(Function1 function1) {
        d(function1, false);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void d(Function1 onSegmentSent, boolean z5) {
        RateLimiter rateLimiter;
        Intrinsics.d(onSegmentSent, "onSegmentSent");
        SentryOptions sentryOptions = this.f48797w;
        if (z5) {
            this.f48774h.set(true);
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
            return;
        }
        IScopes iScopes = this.f48798x;
        if (iScopes == null || (rateLimiter = iScopes.getRateLimiter()) == null || !(rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.Replay))) {
            o("capture_replay", new f(0, this, onSegmentSent));
        } else {
            sentryOptions.getLogger().n(SentryLevel.INFO, "Replay is rate-limited, not capturing for event", new Object[0]);
            sentryOptions.getClientReportRecorder().a(DiscardReason.RATELIMIT_BACKOFF, DataCategory.Replay);
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final CaptureStrategy g() {
        RateLimiter rateLimiter;
        boolean z5 = this.f48774h.get();
        SentryOptions sentryOptions = this.f48797w;
        if (z5) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        IScopes iScopes = this.f48798x;
        if (iScopes != null && (rateLimiter = iScopes.getRateLimiter()) != null && (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.Replay))) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Not converting to session mode, because replay is rate-limited", new Object[0]);
            return this;
        }
        r rVar = new r(this.f48797w, this.f48798x, this.f48799y, this.f48770d, this.f48771e, null);
        rVar.n(m());
        rVar.h(e(), b(), SentryReplayEvent.ReplayType.BUFFER);
        return rVar;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void k(Function2 function2) {
        this.f48770d.submit(new io.sentry.android.replay.util.d(new Od.m(this, function2, this.f48799y.b()), "BufferCaptureStrategy.add_frame"));
    }

    public final void o(String str, Function1 function1) {
        Date date;
        ScreenshotRecorderConfig m = m();
        SentryOptions sentryOptions = this.f48797w;
        if (m == null) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        long errorReplayDuration = sentryOptions.getSessionReplay().getErrorReplayDuration();
        long b7 = this.f48799y.b();
        ReplayCache replayCache = this.f48775i;
        if (replayCache != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = replayCache.f48742e;
            autoClosableReentrantLock.a();
            try {
                io.sentry.android.replay.m mVar = (io.sentry.android.replay.m) CollectionsKt.L(replayCache.f48745h);
                Long valueOf = mVar != null ? Long.valueOf(mVar.f48852b) : null;
                A0.n(autoClosableReentrantLock, null);
                if (valueOf != null) {
                    date = new Date(valueOf.longValue());
                    Intrinsics.checkNotNull(date);
                    this.f48770d.submit(new io.sentry.android.replay.util.d(new e(this, b7 - date.getTime(), date, b(), m, function1), "BufferCaptureStrategy.".concat(str)));
                }
            } finally {
            }
        }
        date = new Date(b7 - errorReplayDuration);
        Intrinsics.checkNotNull(date);
        this.f48770d.submit(new io.sentry.android.replay.util.d(new e(this, b7 - date.getTime(), date, b(), m, function1), "BufferCaptureStrategy.".concat(str)));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        o("configuration_changed", new g(this, 0));
        n(screenshotRecorderConfig);
    }

    @Override // io.sentry.android.replay.capture.d, io.sentry.android.replay.capture.CaptureStrategy
    public final void onTouchEvent(MotionEvent event) {
        Intrinsics.d(event, "event");
        super.onTouchEvent(event);
        long b7 = this.f48799y.b() - this.f48797w.getSessionReplay().getErrorReplayDuration();
        ConcurrentLinkedDeque events = this.f48782r;
        Intrinsics.d(events, "events");
        Iterator it = events.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            if (((RRWebEvent) it.next()).getTimestamp() < b7) {
                it.remove();
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void pause() {
        o("pause", new g(this, 1));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void stop() {
        ReplayCache replayCache = this.f48775i;
        io.sentry.android.replay.util.d dVar = new io.sentry.android.replay.util.d(new RunnableC3658B(12, replayCache != null ? replayCache.c() : null, this), "BufferCaptureStrategy.stop");
        ScheduledExecutorService scheduledExecutorService = this.f48770d;
        scheduledExecutorService.submit(dVar);
        scheduledExecutorService.submit(new io.sentry.android.replay.util.d(new D0(2, this), "CaptureStrategy.stop"));
    }
}
