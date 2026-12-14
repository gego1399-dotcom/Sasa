package io.sentry.android.replay.capture;

import Gl.C0409f;
import Rj.x;
import i3.RunnableC3658B;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import java.io.File;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class d implements CaptureStrategy {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ x[] f48766v = {new kotlin.jvm.internal.m(d.class, "recorderConfig", "getRecorderConfig$sentry_android_replay_release()Lio/sentry/android/replay/ScreenshotRecorderConfig;", 0), new kotlin.jvm.internal.m(d.class, "segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;", 0), new kotlin.jvm.internal.m(d.class, "screenAtStart", "getScreenAtStart()Ljava/lang/String;", 0), new kotlin.jvm.internal.m(d.class, "currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;", 0), new kotlin.jvm.internal.m(d.class, "currentSegment", "getCurrentSegment()I", 0), new kotlin.jvm.internal.m(d.class, "replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;", 0), new kotlin.jvm.internal.m(d.class, "isFlushed", "isFlushed()Z", 0)};

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48767a;

    /* renamed from: b, reason: collision with root package name */
    public final IScopes f48768b;

    /* renamed from: c, reason: collision with root package name */
    public final ICurrentDateProvider f48769c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f48770d;

    /* renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f48771e;

    /* renamed from: f, reason: collision with root package name */
    public final Function1 f48772f;

    /* renamed from: g, reason: collision with root package name */
    public final F3.c f48773g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f48774h;

    /* renamed from: i, reason: collision with root package name */
    public ReplayCache f48775i;

    /* renamed from: j, reason: collision with root package name */
    public final b f48776j;

    /* renamed from: k, reason: collision with root package name */
    public final c f48777k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicLong f48778l;
    public final b m;
    public final b n;

    /* renamed from: o, reason: collision with root package name */
    public final c f48779o;

    /* renamed from: p, reason: collision with root package name */
    public final b f48780p;

    /* renamed from: q, reason: collision with root package name */
    public final c f48781q;

    /* renamed from: r, reason: collision with root package name */
    public final ConcurrentLinkedDeque f48782r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f48783s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedHashSet f48784t;
    public final LinkedHashSet u;

    public d(SentryOptions options, IScopes iScopes, ICurrentDateProvider dateProvider, ScheduledExecutorService replayExecutor, ScheduledExecutorService persistingExecutor, Function1 function1) {
        Intrinsics.d(options, "options");
        Intrinsics.d(dateProvider, "dateProvider");
        Intrinsics.d(replayExecutor, "replayExecutor");
        Intrinsics.d(persistingExecutor, "persistingExecutor");
        this.f48767a = options;
        this.f48768b = iScopes;
        this.f48769c = dateProvider;
        this.f48770d = replayExecutor;
        this.f48771e = persistingExecutor;
        this.f48772f = function1;
        Intrinsics.d(dateProvider, "dateProvider");
        F3.c cVar = new F3.c();
        cVar.f4905c = dateProvider;
        cVar.f4906d = new LinkedHashMap(10);
        this.f48773g = cVar;
        this.f48774h = new AtomicBoolean(false);
        this.f48776j = new b(this, this, 2);
        this.f48777k = new c(this, this, 2);
        this.f48778l = new AtomicLong();
        this.m = new b(this, this, 3);
        this.n = new b(SentryId.EMPTY_ID, this, this);
        this.f48779o = new c(this, this, 0);
        this.f48780p = new b(this, this, 1);
        this.f48781q = new c(this, this, 1);
        this.f48782r = new ConcurrentLinkedDeque();
        this.f48783s = new Object();
        this.f48784t = new LinkedHashSet();
        this.u = new LinkedHashSet();
    }

    public static o l(d dVar, long j10, Date date, SentryId replayId, int i10, int i11, int i12, int i13, int i14) {
        List G02;
        List G03;
        b bVar = dVar.f48780p;
        x[] xVarArr = f48766v;
        SentryReplayEvent.ReplayType replayType = (SentryReplayEvent.ReplayType) bVar.getValue(dVar, xVarArr[5]);
        ReplayCache replayCache = dVar.f48775i;
        String str = (String) dVar.m.getValue(dVar, xVarArr[2]);
        ConcurrentLinkedDeque events = dVar.f48782r;
        Intrinsics.d(replayId, "replayId");
        Intrinsics.d(replayType, "replayType");
        Intrinsics.d(events, "events");
        synchronized (dVar.f48783s) {
            G02 = CollectionsKt.G0(dVar.f48784t);
            G03 = CollectionsKt.G0(dVar.u);
            dVar.f48784t.clear();
            dVar.u.clear();
        }
        return k.a(dVar.f48768b, dVar.f48767a, j10, date, replayId, i10, i11, i12, replayType, replayCache, i13, i14, str, null, events, G02, G03);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final SentryId b() {
        return (SentryId) this.n.getValue(this, f48766v[3]);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void c(int i10) {
        x property = f48766v[4];
        Integer valueOf = Integer.valueOf(i10);
        c cVar = this.f48779o;
        cVar.getClass();
        Intrinsics.d(property, "property");
        Object andSet = cVar.f48763b.getAndSet(valueOf);
        if (Intrinsics.areEqual(andSet, valueOf)) {
            return;
        }
        C0409f c0409f = new C0409f(andSet, valueOf, cVar.f48765d, 7);
        d dVar = cVar.f48764c;
        SentryOptions sentryOptions = dVar.f48767a;
        if (sentryOptions.getThreadChecker().a()) {
            dVar.f48771e.submit(new io.sentry.android.replay.util.d(new g3.n(6, c0409f), "CaptureStrategy.runInBackground"));
            return;
        }
        try {
            c0409f.invoke();
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final int e() {
        return ((Number) this.f48779o.getValue(this, f48766v[4])).intValue();
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void f() {
        x property = f48766v[6];
        Boolean bool = Boolean.TRUE;
        c cVar = this.f48781q;
        cVar.getClass();
        Intrinsics.d(property, "property");
        Object andSet = cVar.f48763b.getAndSet(bool);
        if (Intrinsics.areEqual(andSet, bool)) {
            return;
        }
        C0409f c0409f = new C0409f(andSet, bool, cVar.f48765d, 9);
        d dVar = cVar.f48764c;
        SentryOptions sentryOptions = dVar.f48767a;
        if (sentryOptions.getThreadChecker().a()) {
            dVar.f48771e.submit(new io.sentry.android.replay.util.d(new g3.n(8, c0409f), "CaptureStrategy.runInBackground"));
            return;
        }
        try {
            c0409f.invoke();
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void h(int i10, SentryId replayId, SentryReplayEvent.ReplayType replayType) {
        ReplayCache replayCache;
        Intrinsics.d(replayId, "replayId");
        Function1 function1 = this.f48772f;
        if (function1 == null || (replayCache = (ReplayCache) function1.invoke(replayId)) == null) {
            replayCache = new ReplayCache(this.f48767a, replayId);
        }
        this.f48775i = replayCache;
        x[] xVarArr = f48766v;
        x property = xVarArr[3];
        b bVar = this.n;
        bVar.getClass();
        Intrinsics.d(property, "property");
        Object andSet = bVar.f48759b.getAndSet(replayId);
        if (!Intrinsics.areEqual(andSet, replayId)) {
            a aVar = new a(andSet, replayId, bVar.f48761d, 0);
            d dVar = bVar.f48760c;
            SentryOptions sentryOptions = dVar.f48767a;
            if (sentryOptions.getThreadChecker().a()) {
                dVar.f48771e.submit(new io.sentry.android.replay.util.d(new g3.n(5, aVar), "CaptureStrategy.runInBackground"));
            } else {
                try {
                    aVar.invoke();
                } catch (Throwable th2) {
                    sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
                }
            }
        }
        c(i10);
        if (replayType == null) {
            replayType = this instanceof r ? SentryReplayEvent.ReplayType.SESSION : SentryReplayEvent.ReplayType.BUFFER;
        }
        Intrinsics.d(replayType, "<set-?>");
        x property2 = xVarArr[5];
        b bVar2 = this.f48780p;
        bVar2.getClass();
        Intrinsics.d(property2, "property");
        Object andSet2 = bVar2.f48759b.getAndSet(replayType);
        if (!Intrinsics.areEqual(andSet2, replayType)) {
            C0409f c0409f = new C0409f(andSet2, replayType, bVar2.f48761d, 8);
            d dVar2 = bVar2.f48760c;
            SentryOptions sentryOptions2 = dVar2.f48767a;
            if (sentryOptions2.getThreadChecker().a()) {
                dVar2.f48771e.submit(new io.sentry.android.replay.util.d(new g3.n(7, c0409f), "CaptureStrategy.runInBackground"));
            } else {
                try {
                    c0409f.invoke();
                } catch (Throwable th3) {
                    sentryOptions2.getLogger().j(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th3);
                }
            }
        }
        i(new Date());
        this.f48778l.set(this.f48769c.b());
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void i(Date date) {
        x property = f48766v[1];
        c cVar = this.f48777k;
        cVar.getClass();
        Intrinsics.d(property, "property");
        Object andSet = cVar.f48763b.getAndSet(date);
        if (Intrinsics.areEqual(andSet, date)) {
            return;
        }
        a aVar = new a(andSet, date, cVar.f48765d, 2);
        d dVar = cVar.f48764c;
        SentryOptions sentryOptions = dVar.f48767a;
        if (sentryOptions.getThreadChecker().a()) {
            dVar.f48771e.submit(new io.sentry.android.replay.util.d(new g3.n(10, aVar), "CaptureStrategy.runInBackground"));
            return;
        }
        try {
            aVar.invoke();
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final File j() {
        ReplayCache replayCache = this.f48775i;
        if (replayCache != null) {
            return replayCache.c();
        }
        return null;
    }

    public final ScreenshotRecorderConfig m() {
        return (ScreenshotRecorderConfig) this.f48776j.getValue(this, f48766v[0]);
    }

    public final void n(ScreenshotRecorderConfig screenshotRecorderConfig) {
        x property = f48766v[0];
        b bVar = this.f48776j;
        bVar.getClass();
        Intrinsics.d(property, "property");
        Object andSet = bVar.f48759b.getAndSet(screenshotRecorderConfig);
        if (Intrinsics.areEqual(andSet, screenshotRecorderConfig)) {
            return;
        }
        a aVar = new a(andSet, screenshotRecorderConfig, bVar.f48761d, 1);
        d dVar = bVar.f48760c;
        SentryOptions sentryOptions = dVar.f48767a;
        if (sentryOptions.getThreadChecker().a()) {
            dVar.f48771e.submit(new io.sentry.android.replay.util.d(new g3.n(9, aVar), "CaptureStrategy.runInBackground"));
            return;
        }
        try {
            aVar.invoke();
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (r6 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if ((r12 + 50) > r10) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.capture.d.onTouchEvent(android.view.MotionEvent):void");
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void registerSegmentName(String segmentName) {
        Intrinsics.d(segmentName, "segmentName");
        if (segmentName.length() > 0) {
            synchronized (this.f48783s) {
                try {
                    if (this.u.size() < 100) {
                        this.u.add(segmentName);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void registerTraceId(SentryId traceId) {
        Intrinsics.d(traceId, "traceId");
        if (Intrinsics.areEqual(traceId, SentryId.EMPTY_ID)) {
            return;
        }
        synchronized (this.f48783s) {
            try {
                if (this.f48784t.size() < 100) {
                    LinkedHashSet linkedHashSet = this.f48784t;
                    String sentryId = traceId.toString();
                    Intrinsics.c(sentryId, "toString(...)");
                    linkedHashSet.add(sentryId);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void resume() {
        this.f48770d.submit(new io.sentry.android.replay.util.d(new RunnableC3658B(11, this, new Date()), "CaptureStrategy.resume"));
    }
}
