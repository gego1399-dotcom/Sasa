package io.sentry.android.replay.capture;

import Hh.A;
import i1.C3642E;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.D0;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class r extends d {

    /* renamed from: w, reason: collision with root package name */
    public final SentryOptions f48815w;

    /* renamed from: x, reason: collision with root package name */
    public final IScopes f48816x;

    /* renamed from: y, reason: collision with root package name */
    public final ICurrentDateProvider f48817y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(SentryOptions options, IScopes iScopes, ICurrentDateProvider dateProvider, ScheduledExecutorService executor, ScheduledExecutorService persistingExecutor, Function1 function1) {
        super(options, iScopes, dateProvider, executor, persistingExecutor, function1);
        Intrinsics.d(options, "options");
        Intrinsics.d(dateProvider, "dateProvider");
        Intrinsics.d(executor, "executor");
        Intrinsics.d(persistingExecutor, "persistingExecutor");
        this.f48815w = options;
        this.f48816x = iScopes;
        this.f48817y = dateProvider;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void a(Function1 function1) {
        o("flush", new q(this, 0));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void d(Function1 onSegmentSent, boolean z5) {
        Intrinsics.d(onSegmentSent, "onSegmentSent");
        SentryOptions sentryOptions = this.f48815w;
        if (sentryOptions.getSessionReplay().isDebug()) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        }
        this.f48774h.set(z5);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final CaptureStrategy g() {
        return this;
    }

    @Override // io.sentry.android.replay.capture.d, io.sentry.android.replay.capture.CaptureStrategy
    public final void h(int i10, SentryId replayId, SentryReplayEvent.ReplayType replayType) {
        Intrinsics.d(replayId, "replayId");
        super.h(i10, replayId, replayType);
        IScopes iScopes = this.f48816x;
        if (iScopes != null) {
            iScopes.configureScope(new i(1, this));
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void k(Function2 function2) {
        this.f48770d.submit(new io.sentry.android.replay.util.d(new A(this, function2, this.f48817y.b(), m()), "SessionCaptureStrategy.add_frame"));
    }

    public final void o(String str, final Function1 function1) {
        final ScreenshotRecorderConfig m = m();
        if (m == null) {
            this.f48815w.getLogger().n(SentryLevel.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        final long b7 = this.f48817y.b();
        final SentryId b8 = b();
        this.f48770d.submit(new io.sentry.android.replay.util.d(new Runnable(b7, b8, m, function1) { // from class: io.sentry.android.replay.capture.p

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f48809b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ SentryId f48810c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ ScreenshotRecorderConfig f48811d;

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Lambda f48812e;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.f48812e = (Lambda) function1;
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
            @Override // java.lang.Runnable
            public final void run() {
                r rVar = r.this;
                Date date = (Date) rVar.f48777k.getValue(rVar, d.f48766v[1]);
                if (date == null) {
                    return;
                }
                long time = this.f48809b - date.getTime();
                int e10 = rVar.e();
                ScreenshotRecorderConfig screenshotRecorderConfig = this.f48811d;
                this.f48812e.invoke(d.l(rVar, time, date, this.f48810c, e10, screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getFrameRate(), screenshotRecorderConfig.getBitRate()));
            }
        }, "SessionCaptureStrategy.".concat(str)));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        o("onConfigurationChanged", new q(this, 1));
        n(screenshotRecorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void pause() {
        o("pause", new q(this, 2));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void stop() {
        ReplayCache replayCache = this.f48775i;
        o("stop", new f(1, this, replayCache != null ? replayCache.c() : null));
        IScopes iScopes = this.f48816x;
        if (iScopes != null) {
            iScopes.configureScope(new C3642E(6));
        }
        this.f48770d.submit(new io.sentry.android.replay.util.d(new D0(2, this), "CaptureStrategy.stop"));
    }
}
