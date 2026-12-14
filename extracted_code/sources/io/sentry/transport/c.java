package io.sentry.transport;

import Rh.J;
import io.sentry.C3875o;
import io.sentry.DataCategory;
import io.sentry.G1;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.N0;
import io.sentry.SentryDateProvider;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.V0;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.clientreport.DiscardReason;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final l f49553a;

    /* renamed from: b, reason: collision with root package name */
    public final IEnvelopeCache f49554b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryOptions f49555c;

    /* renamed from: d, reason: collision with root package name */
    public final RateLimiter f49556d;

    /* renamed from: e, reason: collision with root package name */
    public final ITransportGate f49557e;

    /* renamed from: f, reason: collision with root package name */
    public final e f49558f;

    /* renamed from: g, reason: collision with root package name */
    public volatile b f49559g;

    /* JADX WARN: Type inference failed for: r3v0, types: [io.sentry.transport.a] */
    public c(SentryOptions sentryOptions, RateLimiter rateLimiter, ITransportGate iTransportGate, J j10) {
        int maxQueueSize = sentryOptions.getMaxQueueSize();
        final IEnvelopeCache envelopeDiskCache = sentryOptions.getEnvelopeDiskCache();
        final ILogger logger = sentryOptions.getLogger();
        SentryDateProvider dateProvider = sentryOptions.getDateProvider();
        l lVar = new l(maxQueueSize, new Gh.a(2), new RejectedExecutionHandler() { // from class: io.sentry.transport.a
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                if (runnable instanceof b) {
                    b bVar = (b) runnable;
                    Hint hint = bVar.f49549b;
                    if (!io.sentry.util.a.i(hint, io.sentry.hints.d.class)) {
                        IEnvelopeCache.this.t0(bVar.f49548a, hint);
                    }
                    Object obj = hint.get("sentry:typeCheckHint");
                    if (io.sentry.hints.k.class.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                        ((io.sentry.hints.k) obj).b(false);
                    }
                    Object obj2 = hint.get("sentry:typeCheckHint");
                    if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj2 != null) {
                        ((io.sentry.hints.h) obj2).c(true);
                    }
                    logger.n(SentryLevel.WARNING, "Envelope rejected", new Object[0]);
                }
            }
        }, logger, dateProvider);
        e eVar = new e(sentryOptions, j10, rateLimiter);
        this.f49559g = null;
        this.f49553a = lVar;
        IEnvelopeCache envelopeDiskCache2 = sentryOptions.getEnvelopeDiskCache();
        io.sentry.util.a.p(envelopeDiskCache2, "envelopeCache is required");
        this.f49554b = envelopeDiskCache2;
        this.f49555c = sentryOptions;
        this.f49556d = rateLimiter;
        io.sentry.util.a.p(iTransportGate, "transportGate is required");
        this.f49557e = iTransportGate;
        this.f49558f = eVar;
    }

    @Override // io.sentry.transport.f
    public final void W(SentryEnvelope sentryEnvelope, Hint hint) {
        IEnvelopeCache iEnvelopeCache;
        boolean z5;
        List singletonList;
        boolean i10 = io.sentry.util.a.i(hint, io.sentry.hints.d.class);
        SentryOptions sentryOptions = this.f49555c;
        IEnvelopeCache iEnvelopeCache2 = this.f49554b;
        if (i10) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Captured Envelope is already cached", new Object[0]);
            iEnvelopeCache = g.f49566a;
            z5 = true;
        } else {
            iEnvelopeCache = iEnvelopeCache2;
            z5 = false;
        }
        RateLimiter rateLimiter = this.f49556d;
        SentryOptions sentryOptions2 = rateLimiter.f49541b;
        SentryEnvelope sentryEnvelope2 = null;
        ArrayList arrayList = null;
        for (V0 v02 : sentryEnvelope.f47938b) {
            String itemType = v02.f48047a.f48055e.getItemType();
            itemType.getClass();
            switch (itemType) {
                case "attachment":
                    singletonList = Collections.singletonList(DataCategory.Attachment);
                    break;
                case "replay_video":
                    singletonList = Collections.singletonList(DataCategory.Replay);
                    break;
                case "profile_chunk":
                    singletonList = Arrays.asList(DataCategory.ProfileChunkUi, DataCategory.ProfileChunk);
                    break;
                case "profile":
                    singletonList = Collections.singletonList(DataCategory.Profile);
                    break;
                case "feedback":
                    singletonList = Collections.singletonList(DataCategory.Feedback);
                    break;
                case "log":
                    singletonList = Arrays.asList(DataCategory.LogItem, DataCategory.LogByte);
                    break;
                case "span":
                    singletonList = Collections.singletonList(DataCategory.Span);
                    break;
                case "event":
                    singletonList = Collections.singletonList(DataCategory.Error);
                    break;
                case "trace_metric":
                    singletonList = Arrays.asList(DataCategory.TraceMetric, DataCategory.TraceMetricByte);
                    break;
                case "check_in":
                    singletonList = Collections.singletonList(DataCategory.Monitor);
                    break;
                case "session":
                    singletonList = Collections.singletonList(DataCategory.Session);
                    break;
                case "transaction":
                    singletonList = Collections.singletonList(DataCategory.Transaction);
                    break;
                default:
                    singletonList = Collections.singletonList(DataCategory.Unknown);
                    break;
            }
            Iterator it = singletonList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (rateLimiter.b((DataCategory) it.next())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(v02);
                    sentryOptions2.getClientReportRecorder().f(DiscardReason.RATELIMIT_BACKOFF, v02);
                }
            }
        }
        if (arrayList != null) {
            sentryOptions2.getLogger().n(SentryLevel.WARNING, "%d envelope items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
            ArrayList arrayList2 = new ArrayList();
            for (V0 v03 : sentryEnvelope.f47938b) {
                if (!arrayList.contains(v03)) {
                    arrayList2.add(v03);
                }
            }
            if (arrayList2.isEmpty()) {
                sentryOptions2.getLogger().n(SentryLevel.WARNING, "Envelope discarded due all items rate limited.", new Object[0]);
                Object obj = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.k.class.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                    ((io.sentry.hints.k) obj).b(false);
                }
                Object obj2 = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj2 != null) {
                    ((io.sentry.hints.h) obj2).c(false);
                }
                Object obj3 = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.c.class.isInstance(hint.get("sentry:typeCheckHint")) && obj3 != null) {
                    ((io.sentry.hints.c) obj3).f49121a.countDown();
                    sentryOptions2.getLogger().n(SentryLevel.DEBUG, "Disk flush envelope fired due to rate limit", new Object[0]);
                }
            } else {
                sentryEnvelope2 = new SentryEnvelope(sentryEnvelope.f47937a, arrayList2);
            }
        } else {
            sentryEnvelope2 = sentryEnvelope;
        }
        if (sentryEnvelope2 == null) {
            if (z5) {
                iEnvelopeCache2.k(sentryEnvelope);
                return;
            }
            return;
        }
        if (G1.class.isInstance(hint.get("sentry:typeCheckHint"))) {
            sentryEnvelope2 = sentryOptions.getClientReportRecorder().j(sentryEnvelope2);
        }
        Future submit = this.f49553a.submit(new b(this, sentryEnvelope2, hint, iEnvelopeCache));
        if (submit != null && submit.isCancelled()) {
            sentryOptions.getClientReportRecorder().c(DiscardReason.QUEUE_OVERFLOW, sentryEnvelope2);
            return;
        }
        Object obj4 = hint.get("sentry:typeCheckHint");
        if (!C3875o.class.isInstance(hint.get("sentry:typeCheckHint")) || obj4 == null) {
            return;
        }
        C3875o c3875o = (C3875o) obj4;
        c3875o.f49206g.add(c3875o.f49205f);
        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Envelope enqueued", new Object[0]);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        close(false);
    }

    @Override // io.sentry.transport.f
    public final void flush(long j10) {
        l lVar = this.f49553a;
        lVar.getClass();
        try {
            Zg.a aVar = lVar.f49576e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVar.getClass();
            ((n) aVar.f19319b).tryAcquireSharedNanos(1, timeUnit.toNanos(j10));
        } catch (InterruptedException e10) {
            lVar.f49574c.j(SentryLevel.ERROR, "Failed to wait till idle", e10);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.transport.f
    public final RateLimiter getRateLimiter() {
        return this.f49556d;
    }

    @Override // io.sentry.transport.f
    public final boolean isHealthy() {
        boolean z5;
        RateLimiter rateLimiter = this.f49556d;
        rateLimiter.getClass();
        rateLimiter.f49540a.getClass();
        Date date = new Date(System.currentTimeMillis());
        ConcurrentHashMap concurrentHashMap = rateLimiter.f49542c;
        Iterator it = concurrentHashMap.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z5 = false;
                break;
            }
            Date date2 = (Date) concurrentHashMap.get((DataCategory) it.next());
            if (date2 != null && !date.after(date2)) {
                z5 = true;
                break;
            }
        }
        l lVar = this.f49553a;
        N0 n02 = lVar.f49573b;
        return (z5 || (n02 != null && (lVar.f49575d.a().b(n02) > 2000000000L ? 1 : (lVar.f49575d.a().b(n02) == 2000000000L ? 0 : -1)) < 0)) ? false : true;
    }

    @Override // io.sentry.transport.f
    public final void close(boolean z5) {
        this.f49556d.close();
        this.f49553a.shutdown();
        this.f49555c.getLogger().n(SentryLevel.DEBUG, "Shutting down", new Object[0]);
        if (z5) {
            return;
        }
        try {
            long flushTimeoutMillis = this.f49555c.getFlushTimeoutMillis();
            if (this.f49553a.awaitTermination(flushTimeoutMillis, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.f49555c.getLogger().n(SentryLevel.WARNING, "Failed to shutdown the async connection async sender  within " + flushTimeoutMillis + " ms. Trying to force it now.", new Object[0]);
            this.f49553a.shutdownNow();
            if (this.f49559g != null) {
                this.f49553a.getRejectedExecutionHandler().rejectedExecution(this.f49559g, this.f49553a);
            }
        } catch (InterruptedException unused) {
            this.f49555c.getLogger().n(SentryLevel.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
            Thread.currentThread().interrupt();
        }
    }
}
