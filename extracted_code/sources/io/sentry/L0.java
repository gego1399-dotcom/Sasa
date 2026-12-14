package io.sentry;

import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Callable;
import x8.AbstractC5192a;

/* loaded from: classes.dex */
public final class L0 implements ISentryClient {

    /* renamed from: b, reason: collision with root package name */
    public final SentryOptions f47850b;

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.transport.f f47851c;

    /* renamed from: e, reason: collision with root package name */
    public final io.sentry.logger.a f47853e;

    /* renamed from: f, reason: collision with root package name */
    public final io.sentry.metrics.a f47854f;

    /* renamed from: d, reason: collision with root package name */
    public final K0 f47852d = new K0();

    /* renamed from: a, reason: collision with root package name */
    public boolean f47849a = true;

    public L0(SentryOptions sentryOptions) {
        this.f47850b = sentryOptions;
        ITransportFactory transportFactory = sentryOptions.getTransportFactory();
        if (transportFactory instanceof C3881q0) {
            transportFactory = new V();
            sentryOptions.setTransportFactory(transportFactory);
        }
        Dsn retrieveParsedDsn = sentryOptions.retrieveParsedDsn();
        String sentryClientName = sentryOptions.getSentryClientName();
        URI uri = retrieveParsedDsn.f47768c;
        String uri2 = uri.resolve(uri.getPath() + "/envelope/").toString();
        String str = retrieveParsedDsn.f47767b;
        String str2 = retrieveParsedDsn.f47766a;
        StringBuilder sb2 = new StringBuilder("Sentry sentry_version=7,sentry_client=");
        sb2.append(sentryClientName);
        sb2.append(",sentry_key=");
        sb2.append(str);
        sb2.append((str2 == null || str2.length() <= 0) ? "" : ",sentry_secret=".concat(str2));
        String sb3 = sb2.toString();
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", sentryClientName);
        hashMap.put("X-Sentry-Auth", sb3);
        this.f47851c = transportFactory.e(sentryOptions, new Rh.J(uri2, hashMap));
        if (sentryOptions.getLogs().isEnabled()) {
            this.f47853e = sentryOptions.getLogs().getLoggerBatchProcessorFactory().a(sentryOptions, this);
        } else {
            this.f47853e = io.sentry.logger.d.f49193a;
        }
        if (sentryOptions.getMetrics().isEnabled()) {
            this.f47854f = sentryOptions.getMetrics().getMetricsBatchProcessorFactory().mo57a(sentryOptions, this);
        } else {
            this.f47854f = io.sentry.metrics.c.f49197b;
        }
    }

    public static List p(Hint hint) {
        List<Attachment> attachments = hint.getAttachments();
        Attachment screenshot = hint.getScreenshot();
        if (screenshot != null) {
            attachments.add(screenshot);
        }
        Attachment viewHierarchy = hint.getViewHierarchy();
        if (viewHierarchy != null) {
            attachments.add(viewHierarchy);
        }
        Attachment threadDump = hint.getThreadDump();
        if (threadDump != null) {
            attachments.add(threadDump);
        }
        Attachment tombstone = hint.getTombstone();
        if (tombstone != null) {
            attachments.add(tombstone);
        }
        return attachments;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId a(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint) {
        io.sentry.util.a.p(sentryReplayEvent, "SessionReplay is required.");
        if (io.sentry.util.m.b()) {
            return SentryId.EMPTY_ID;
        }
        if (hint == null) {
            hint = new Hint();
        }
        if (v(sentryReplayEvent, hint)) {
            if (sentryReplayEvent.getRequest() == null) {
                sentryReplayEvent.setRequest(iScope.getRequest());
            }
            if (sentryReplayEvent.getUser() == null) {
                sentryReplayEvent.setUser(iScope.getUser());
            }
            if (sentryReplayEvent.getTags() == null) {
                sentryReplayEvent.setTags(iScope.getTags());
            } else {
                for (Map.Entry entry : iScope.getTags().entrySet()) {
                    if (!sentryReplayEvent.getTags().containsKey(entry.getKey())) {
                        sentryReplayEvent.getTags().put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            Contexts contexts = sentryReplayEvent.getContexts();
            for (Map.Entry entry2 : new Contexts(iScope.getContexts()).f49237a.entrySet()) {
                if (!contexts.b(entry2.getKey())) {
                    contexts.l(entry2.getValue(), (String) entry2.getKey());
                }
            }
            ISpan span = iScope.getSpan();
            if (sentryReplayEvent.getContexts().j() == null) {
                if (span == null) {
                    sentryReplayEvent.getContexts().x(TransactionContext.b(iScope.getPropagationContext()));
                } else {
                    sentryReplayEvent.getContexts().x(span.r());
                }
            }
        }
        SentryOptions sentryOptions = this.f47850b;
        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Capturing session replay: %s", sentryReplayEvent.getEventId());
        SentryId sentryId = SentryId.EMPTY_ID;
        if (sentryReplayEvent.getEventId() != null) {
            sentryId = sentryReplayEvent.getEventId();
        }
        Iterator<EventProcessor> it = sentryOptions.getEventProcessors().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventProcessor next = it.next();
            try {
                sentryReplayEvent = next.a(sentryReplayEvent, hint);
            } catch (Throwable th2) {
                sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "An exception occurred while processing replay event by processor: %s", next.getClass().getName());
            }
            if (sentryReplayEvent == null) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Replay event was dropped by a processor: %s", next.getClass().getName());
                sentryOptions.getClientReportRecorder().a(DiscardReason.EVENT_PROCESSOR, DataCategory.Replay);
                break;
            }
        }
        if (sentryReplayEvent != null) {
            SentryOptions.BeforeSendReplayCallback beforeSendReplay = sentryOptions.getBeforeSendReplay();
            if (beforeSendReplay != null) {
                try {
                    io.sentry.util.l a2 = io.sentry.util.m.a();
                    try {
                        sentryReplayEvent = beforeSendReplay.execute(sentryReplayEvent, hint);
                        if (a2 != null) {
                            a2.close();
                        }
                    } finally {
                    }
                } catch (Throwable th3) {
                    sentryOptions.getLogger().j(SentryLevel.ERROR, "The BeforeSendReplay callback threw an exception. It will be added as breadcrumb and continue.", th3);
                    sentryReplayEvent = null;
                }
            }
            if (sentryReplayEvent == null) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Event was dropped by beforeSendReplay", new Object[0]);
                sentryOptions.getClientReportRecorder().a(DiscardReason.BEFORE_SEND, DataCategory.Replay);
            }
        }
        if (sentryReplayEvent == null) {
            return SentryId.EMPTY_ID;
        }
        try {
            SentryEnvelope n = n(sentryReplayEvent, hint.getReplayRecording(), q(iScope, hint, sentryReplayEvent, null), io.sentry.hints.b.class.isInstance(hint.get("sentry:typeCheckHint")));
            hint.clear();
            this.f47851c.W(n, hint);
            return sentryId;
        } catch (IOException e10) {
            sentryOptions.getLogger().h(SentryLevel.WARNING, e10, "Capturing event %s failed.", sentryId);
            return SentryId.EMPTY_ID;
        }
    }

    @Override // io.sentry.ISentryClient
    public final SentryId b(CheckIn checkIn, IScope iScope) {
        Hint hint = new Hint();
        String a2 = checkIn.a();
        SentryOptions sentryOptions = this.f47850b;
        if (a2 == null) {
            checkIn.c(sentryOptions.getEnvironment());
        }
        if (checkIn.b() == null) {
            checkIn.d(sentryOptions.getRelease());
        }
        if (io.sentry.util.a.q(hint)) {
            iScope.getSpan();
            throw null;
        }
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.n(sentryLevel, "Check-in was cached so not applying scope: %s", null);
        if (AbstractC5192a.E(sentryOptions.getIgnoredCheckIns())) {
            sentryOptions.getLogger().n(sentryLevel, "Check-in was dropped as slug %s is ignored", null);
            sentryOptions.getClientReportRecorder().a(DiscardReason.EVENT_PROCESSOR, DataCategory.Monitor);
            return SentryId.EMPTY_ID;
        }
        sentryOptions.getLogger().n(sentryLevel, "Capturing check-in: %s", null);
        try {
            SentryEnvelope j10 = j(checkIn, q(iScope, hint, null, null));
            hint.clear();
            return u(j10, hint);
        } catch (IOException e10) {
            sentryOptions.getLogger().h(SentryLevel.WARNING, e10, "Capturing check-in %s failed.", null);
            return SentryId.EMPTY_ID;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        r8.getLogger().n(io.sentry.SentryLevel.DEBUG, "Transaction was dropped as transaction name %s is ignored", r13.f49278a);
        r2 = r8.getClientReportRecorder();
        r3 = io.sentry.clientreport.DiscardReason.EVENT_PROCESSOR;
        r2.a(r3, io.sentry.DataCategory.Transaction);
        r8.getClientReportRecorder().d(r3, io.sentry.DataCategory.Span, r13.f49281d.size() + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ae, code lost:
    
        return io.sentry.protocol.SentryId.EMPTY_ID;
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ea  */
    @Override // io.sentry.ISentryClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.protocol.SentryId c(io.sentry.protocol.SentryTransaction r13, io.sentry.TraceContext r14, io.sentry.IScope r15, io.sentry.Hint r16, io.sentry.ProfilingTraceData r17) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.L0.c(io.sentry.protocol.SentryTransaction, io.sentry.TraceContext, io.sentry.IScope, io.sentry.Hint, io.sentry.ProfilingTraceData):io.sentry.protocol.SentryId");
    }

    @Override // io.sentry.ISentryClient
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        io.sentry.util.a.p(sentryEnvelope, "SentryEnvelope is required.");
        if (hint == null) {
            hint = new Hint();
        }
        try {
            hint.clear();
            return u(sentryEnvelope, hint);
        } catch (IOException e10) {
            this.f47850b.getLogger().j(SentryLevel.ERROR, "Failed to capture envelope.", e10);
            return SentryId.EMPTY_ID;
        }
    }

    @Override // io.sentry.ISentryClient
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        io.sentry.util.a.p(profileChunk, "profileChunk is required.");
        SentryOptions sentryOptions = this.f47850b;
        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Capturing profile chunk: %s", profileChunk.f47872c);
        SentryId sentryId = profileChunk.f47872c;
        DebugMeta a2 = DebugMeta.a(profileChunk.f47870a, sentryOptions);
        if (a2 != null) {
            profileChunk.f47870a = a2;
        }
        try {
            return u(new SentryEnvelope(new P0(sentryId, sentryOptions.getSdkVersion(), null), Collections.singletonList("application/x-perfetto-trace".equals(profileChunk.f47880k) ? V0.c(profileChunk, sentryOptions.getSerializer()) : V0.d(profileChunk, sentryOptions.getSerializer(), sentryOptions.getProfilerConverter()))), null);
        } catch (io.sentry.exception.c e10) {
            e = e10;
            sentryOptions.getLogger().h(SentryLevel.WARNING, e, "Capturing profile chunk %s failed.", sentryId);
            return SentryId.EMPTY_ID;
        } catch (IOException e11) {
            e = e11;
            sentryOptions.getLogger().h(SentryLevel.WARNING, e, "Capturing profile chunk %s failed.", sentryId);
            return SentryId.EMPTY_ID;
        }
    }

    @Override // io.sentry.ISentryClient
    public final void captureUserFeedback(UserFeedback userFeedback) {
        io.sentry.util.a.p(userFeedback, "SentryEvent is required.");
        SentryId sentryId = SentryId.EMPTY_ID;
        SentryId sentryId2 = userFeedback.f48037a;
        boolean equals = sentryId.equals(sentryId2);
        SentryOptions sentryOptions = this.f47850b;
        if (equals) {
            sentryOptions.getLogger().n(SentryLevel.WARNING, "Capturing userFeedback without a Sentry Id.", new Object[0]);
            return;
        }
        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Capturing userFeedback: %s", sentryId2);
        try {
            u(o(userFeedback), null);
        } catch (IOException e10) {
            sentryOptions.getLogger().h(SentryLevel.WARNING, e10, "Capturing user feedback %s failed.", sentryId2);
        }
    }

    @Override // io.sentry.ISentryClient
    public final void close(boolean z5) {
        long shutdownTimeoutMillis;
        SentryOptions sentryOptions = this.f47850b;
        sentryOptions.getLogger().n(SentryLevel.INFO, "Closing SentryClient.", new Object[0]);
        if (z5) {
            shutdownTimeoutMillis = 0;
        } else {
            try {
                shutdownTimeoutMillis = sentryOptions.getShutdownTimeoutMillis();
            } catch (IOException e10) {
                sentryOptions.getLogger().j(SentryLevel.WARNING, "Failed to close the connection to the Sentry Server.", e10);
            }
        }
        flush(shutdownTimeoutMillis);
        this.f47853e.close(z5);
        this.f47854f.close(z5);
        this.f47851c.close(z5);
        for (EventProcessor eventProcessor : sentryOptions.getEventProcessors()) {
            if (eventProcessor instanceof Closeable) {
                try {
                    ((Closeable) eventProcessor).close();
                } catch (IOException e11) {
                    sentryOptions.getLogger().n(SentryLevel.WARNING, "Failed to close the event processor {}.", eventProcessor, e11);
                }
            }
        }
        this.f47849a = false;
    }

    @Override // io.sentry.ISentryClient
    public final void e(Session session, Hint hint) {
        io.sentry.util.a.p(session, "Session is required.");
        String str = session.m;
        SentryOptions sentryOptions = this.f47850b;
        if (str == null || str.isEmpty()) {
            sentryOptions.getLogger().n(SentryLevel.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
            return;
        }
        try {
            ISerializer serializer = sentryOptions.getSerializer();
            SdkVersion sdkVersion = sentryOptions.getSdkVersion();
            io.sentry.util.a.p(serializer, "Serializer is required.");
            captureEnvelope(new SentryEnvelope(null, sdkVersion, V0.e(serializer, session)), hint);
        } catch (IOException e10) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to capture session.", e10);
        }
    }

    @Override // io.sentry.ISentryClient
    public final SentryId f(Feedback feedback, Hint hint, IScope iScope) {
        if (io.sentry.util.m.b()) {
            return SentryId.EMPTY_ID;
        }
        SentryEvent sentryEvent = new SentryEvent();
        sentryEvent.getContexts().l(feedback, "feedback");
        if (hint == null) {
            hint = new Hint();
        }
        if (feedback.f49249f == null) {
            feedback.f49249f = iScope.getScreen();
        }
        SentryOptions sentryOptions = this.f47850b;
        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Capturing feedback: %s", sentryEvent.getEventId());
        if (v(sentryEvent, hint)) {
            if (sentryEvent.getUser() == null) {
                sentryEvent.setUser(iScope.getUser());
            }
            if (sentryEvent.getTags() == null) {
                sentryEvent.setTags(iScope.getTags());
            } else {
                for (Map.Entry entry : iScope.getTags().entrySet()) {
                    if (!sentryEvent.getTags().containsKey(entry.getKey())) {
                        sentryEvent.getTags().put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            Contexts contexts = sentryEvent.getContexts();
            for (Map.Entry entry2 : new Contexts(iScope.getContexts()).f49237a.entrySet()) {
                if (!contexts.b(entry2.getKey())) {
                    contexts.l(entry2.getValue(), (String) entry2.getKey());
                }
            }
            ISpan span = iScope.getSpan();
            if (sentryEvent.getContexts().j() == null) {
                if (span == null) {
                    sentryEvent.getContexts().x(TransactionContext.b(iScope.getPropagationContext()));
                } else {
                    sentryEvent.getContexts().x(span.r());
                }
            }
            sentryEvent = s(sentryEvent, hint, iScope.getEventProcessors());
            if (sentryEvent == null) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Feedback was dropped by applyScope", new Object[0]);
                return SentryId.EMPTY_ID;
            }
        }
        SentryEvent s6 = s(sentryEvent, hint, sentryOptions.getEventProcessors());
        if (s6 != null) {
            SentryOptions.BeforeSendCallback beforeSendFeedback = sentryOptions.getBeforeSendFeedback();
            if (beforeSendFeedback != null) {
                try {
                    io.sentry.util.l a2 = io.sentry.util.m.a();
                    try {
                        s6 = beforeSendFeedback.execute(s6, hint);
                        if (a2 != null) {
                            a2.close();
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    sentryOptions.getLogger().j(SentryLevel.ERROR, "The BeforeSendFeedback callback threw an exception.", th2);
                    s6 = null;
                }
            }
            if (s6 == null) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Event was dropped by beforeSend", new Object[0]);
                sentryOptions.getClientReportRecorder().a(DiscardReason.BEFORE_SEND, DataCategory.Feedback);
            }
        }
        SentryEvent sentryEvent2 = s6;
        if (sentryEvent2 == null) {
            return SentryId.EMPTY_ID;
        }
        SentryId sentryId = SentryId.EMPTY_ID;
        SentryId eventId = sentryEvent2.getEventId() != null ? sentryEvent2.getEventId() : sentryId;
        if (feedback.f49248e == null) {
            SentryId replayId = iScope.getReplayId();
            SentryId captureReplay = sentryOptions.getReplayController().captureReplay(Boolean.FALSE);
            if (!captureReplay.equals(sentryId)) {
                replayId = captureReplay;
            }
            if (!replayId.equals(sentryId)) {
                feedback.f49248e = replayId;
            }
        }
        try {
            try {
                SentryEnvelope k10 = k(sentryEvent2, p(hint), null, q(iScope, hint, sentryEvent2, sentryEvent2.getTransaction()), null);
                hint.clear();
                return k10 != null ? u(k10, hint) : eventId;
            } catch (io.sentry.exception.c e10) {
                e = e10;
                sentryOptions.getLogger().h(SentryLevel.WARNING, e, "Capturing feedback %s failed.", eventId);
                return SentryId.EMPTY_ID;
            } catch (IOException e11) {
                e = e11;
                sentryOptions.getLogger().h(SentryLevel.WARNING, e, "Capturing feedback %s failed.", eventId);
                return SentryId.EMPTY_ID;
            }
        } catch (io.sentry.exception.c | IOException e12) {
            e = e12;
        }
    }

    @Override // io.sentry.ISentryClient
    public final void flush(long j10) {
        this.f47853e.flush(j10);
        this.f47854f.flush(j10);
        this.f47851c.flush(j10);
    }

    @Override // io.sentry.ISentryClient
    public final RateLimiter getRateLimiter() {
        return this.f47851c.getRateLimiter();
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x0229, code lost:
    
        if (r2.f47985g != r13) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x023a, code lost:
    
        if (r2.f47981c.get() <= 0) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x023f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0285 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x029f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0325 A[Catch: c -> 0x032b, IOException -> 0x032d, TryCatch #8 {c -> 0x032b, IOException -> 0x032d, blocks: (B:189:0x0315, B:162:0x031b, B:166:0x0325, B:167:0x0330, B:169:0x033d), top: B:188:0x0315 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x033d A[Catch: c -> 0x032b, IOException -> 0x032d, TRY_LEAVE, TryCatch #8 {c -> 0x032b, IOException -> 0x032d, blocks: (B:189:0x0315, B:162:0x031b, B:166:0x0325, B:167:0x0330, B:169:0x033d), top: B:188:0x0315 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d8  */
    @Override // io.sentry.ISentryClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.protocol.SentryId h(io.sentry.SentryEvent r16, io.sentry.IScope r17, io.sentry.Hint r18) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.L0.h(io.sentry.SentryEvent, io.sentry.IScope, io.sentry.Hint):io.sentry.protocol.SentryId");
    }

    public final void i(SentryBaseEvent sentryBaseEvent, IScope iScope, boolean z5) {
        if (iScope != null) {
            if (sentryBaseEvent.getRequest() == null) {
                sentryBaseEvent.setRequest(iScope.getRequest());
            }
            if (sentryBaseEvent.getUser() == null) {
                sentryBaseEvent.setUser(iScope.getUser());
            }
            if (sentryBaseEvent.getTags() == null) {
                sentryBaseEvent.setTags(iScope.getTags());
            } else {
                for (Map.Entry entry : iScope.getTags().entrySet()) {
                    if (!sentryBaseEvent.getTags().containsKey(entry.getKey())) {
                        sentryBaseEvent.getTags().put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            List<Breadcrumb> breadcrumbs = sentryBaseEvent.getBreadcrumbs();
            if (breadcrumbs == null || breadcrumbs.isEmpty()) {
                if (!z5) {
                    sentryBaseEvent.setBreadcrumbs(new ArrayList(iScope.getBreadcrumbs()));
                }
            } else if (!z5) {
                Queue breadcrumbs2 = iScope.getBreadcrumbs();
                List<Breadcrumb> breadcrumbs3 = sentryBaseEvent.getBreadcrumbs();
                if (breadcrumbs3 != null && !breadcrumbs2.isEmpty()) {
                    breadcrumbs3.addAll(breadcrumbs2);
                    Collections.sort(breadcrumbs3, this.f47852d);
                }
            }
            if (sentryBaseEvent.getExtras() == null) {
                sentryBaseEvent.setExtras(iScope.getExtras());
            } else {
                for (Map.Entry entry2 : iScope.getExtras().entrySet()) {
                    if (!sentryBaseEvent.getExtras().containsKey(entry2.getKey())) {
                        sentryBaseEvent.getExtras().put((String) entry2.getKey(), entry2.getValue());
                    }
                }
            }
            Contexts contexts = sentryBaseEvent.getContexts();
            for (Map.Entry entry3 : new Contexts(iScope.getContexts()).f49237a.entrySet()) {
                if (!contexts.b(entry3.getKey())) {
                    contexts.l(entry3.getValue(), (String) entry3.getKey());
                }
            }
        }
    }

    @Override // io.sentry.ISentryClient
    public final boolean isEnabled() {
        return this.f47849a;
    }

    @Override // io.sentry.ISentryClient
    public final boolean isHealthy() {
        return this.f47851c.isHealthy();
    }

    public final SentryEnvelope j(CheckIn checkIn, TraceContext traceContext) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f47850b;
        ISerializer serializer = sentryOptions.getSerializer();
        Charset charset = V0.f48046d;
        io.sentry.util.a.p(serializer, "ISerializer is required.");
        io.sentry.util.a.p(checkIn, "CheckIn is required.");
        Rh.J j10 = new Rh.J(18, new de.w(3, serializer, checkIn));
        arrayList.add(new V0(new W0(EnumC3853e1.CheckIn, new Q0(j10, 12), "application/json", null, null), new Q0(j10, 13)));
        return new SentryEnvelope(new P0(null, sentryOptions.getSdkVersion(), traceContext), arrayList);
    }

    public final SentryEnvelope k(SentryBaseEvent sentryBaseEvent, List list, Session session, TraceContext traceContext, ProfilingTraceData profilingTraceData) {
        SentryId sentryId;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 18;
        SentryOptions sentryOptions = this.f47850b;
        if (sentryBaseEvent != null) {
            ISerializer serializer = sentryOptions.getSerializer();
            Charset charset = V0.f48046d;
            io.sentry.util.a.p(serializer, "ISerializer is required.");
            Rh.J j10 = new Rh.J(i11, new de.w(i10, serializer, sentryBaseEvent));
            arrayList.add(new V0(new W0(EnumC3853e1.resolve(sentryBaseEvent), new Q0(j10, 8), "application/json", null, null), new Q0(j10, 9)));
            sentryId = sentryBaseEvent.getEventId();
        } else {
            sentryId = null;
        }
        if (session != null) {
            arrayList.add(V0.e(sentryOptions.getSerializer(), session));
        }
        if (profilingTraceData != null) {
            long maxTraceFileSize = sentryOptions.getMaxTraceFileSize();
            ISerializer serializer2 = sentryOptions.getSerializer();
            Charset charset2 = V0.f48046d;
            File file = profilingTraceData.f47886a;
            Rh.J j11 = new Rh.J(i11, new S0(file, maxTraceFileSize, profilingTraceData, serializer2));
            arrayList.add(new V0(new W0(EnumC3853e1.Profile, new Q0(j11, 6), "application-json", file.getName(), null), new Q0(j11, 7)));
            if (sentryId == null) {
                sentryId = new SentryId(profilingTraceData.f47905w);
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Attachment attachment = (Attachment) it.next();
                ISerializer serializer3 = sentryOptions.getSerializer();
                ILogger logger = sentryOptions.getLogger();
                long maxAttachmentSize = sentryOptions.getMaxAttachmentSize();
                Charset charset3 = V0.f48046d;
                Rh.J j12 = new Rh.J(i11, new S0(attachment, maxAttachmentSize, serializer3, logger));
                arrayList.add(new V0(new W0(EnumC3853e1.Attachment, new Q0(j12, 0), attachment.f47748e, attachment.f47747d, attachment.f47749f), new Q0(j12, i10)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new SentryEnvelope(new P0(sentryId, sentryOptions.getSdkVersion(), traceContext), arrayList);
    }

    public final SentryEnvelope l(j1 j1Var) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f47850b;
        ISerializer serializer = sentryOptions.getSerializer();
        Charset charset = V0.f48046d;
        io.sentry.util.a.p(serializer, "ISerializer is required.");
        Rh.J j10 = new Rh.J(18, new de.w(4, serializer, j1Var));
        arrayList.add(new V0(new W0(EnumC3853e1.Log, new Q0(j10, 14), "application/vnd.sentry.items.log+json", null, null, null, Integer.valueOf(j1Var.f49176a.size())), new Q0(j10, 15)));
        return new SentryEnvelope(new P0(null, sentryOptions.getSdkVersion(), null), arrayList);
    }

    public final SentryEnvelope m(o1 o1Var) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f47850b;
        ISerializer serializer = sentryOptions.getSerializer();
        Charset charset = V0.f48046d;
        io.sentry.util.a.p(serializer, "ISerializer is required.");
        Rh.J j10 = new Rh.J(18, new de.w(6, serializer, o1Var));
        arrayList.add(new V0(new W0(EnumC3853e1.TraceMetric, new Q0(j10, 20), "application/vnd.sentry.items.trace-metric+json", null, null, null, Integer.valueOf(o1Var.f49209a.size())), new Q0(j10, 21)));
        return new SentryEnvelope(new P0(null, sentryOptions.getSdkVersion(), null), arrayList);
    }

    public final SentryEnvelope n(final SentryReplayEvent sentryReplayEvent, final ReplayRecording replayRecording, TraceContext traceContext, final boolean z5) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f47850b;
        final ISerializer serializer = sentryOptions.getSerializer();
        final ILogger logger = sentryOptions.getLogger();
        Charset charset = V0.f48046d;
        final File videoFile = sentryReplayEvent.getVideoFile();
        Callable callable = new Callable() { // from class: io.sentry.U0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ISerializer iSerializer = ISerializer.this;
                SentryReplayEvent sentryReplayEvent2 = sentryReplayEvent;
                File file = videoFile;
                ILogger iLogger = logger;
                boolean z6 = z5;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, V0.f48046d), 512);
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            iSerializer.b(sentryReplayEvent2, bufferedWriter);
                            linkedHashMap.put(EnumC3853e1.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                            byteArrayOutputStream.reset();
                            ReplayRecording replayRecording2 = replayRecording;
                            if (replayRecording2 != null) {
                                iSerializer.b(replayRecording2, bufferedWriter);
                                linkedHashMap.put(EnumC3853e1.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                                byteArrayOutputStream.reset();
                            }
                            if (file != null && file.exists()) {
                                byte[] n = io.sentry.util.a.n(SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE, file.getPath());
                                if (n.length > 0) {
                                    linkedHashMap.put(EnumC3853e1.ReplayVideo.getItemType(), n);
                                }
                            }
                            byte[] j10 = V0.j(linkedHashMap);
                            bufferedWriter.close();
                            byteArrayOutputStream.close();
                            if (file != null) {
                                if (z6) {
                                    return j10;
                                }
                            }
                            return j10;
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        iLogger.j(SentryLevel.ERROR, "Could not serialize replay recording", th2);
                        if (file == null) {
                            return null;
                        }
                        if (z6) {
                            io.sentry.util.a.f(file.getParentFile());
                            return null;
                        }
                        file.delete();
                        return null;
                    } finally {
                        if (file != null) {
                            if (z6) {
                                io.sentry.util.a.f(file.getParentFile());
                            } else {
                                file.delete();
                            }
                        }
                    }
                }
            }
        };
        int i10 = 18;
        Rh.J j10 = new Rh.J(i10, callable);
        arrayList.add(new V0(new W0(EnumC3853e1.ReplayVideo, new Q0(j10, i10), null, null, null), new Q0(j10, 19)));
        return new SentryEnvelope(new P0(sentryReplayEvent.getEventId(), sentryOptions.getSessionReplay().getSdkVersion(), traceContext), arrayList);
    }

    public final SentryEnvelope o(UserFeedback userFeedback) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f47850b;
        ISerializer serializer = sentryOptions.getSerializer();
        Charset charset = V0.f48046d;
        io.sentry.util.a.p(serializer, "ISerializer is required.");
        io.sentry.util.a.p(userFeedback, "UserFeedback is required.");
        Rh.J j10 = new Rh.J(18, new de.w(2, serializer, userFeedback));
        arrayList.add(new V0(new W0(EnumC3853e1.UserFeedback, new Q0(j10, 10), "application/json", null, null), new Q0(j10, 11)));
        return new SentryEnvelope(new P0(userFeedback.f48037a, sentryOptions.getSdkVersion(), null), arrayList);
    }

    public final TraceContext q(IScope iScope, Hint hint, SentryBaseEvent sentryBaseEvent, String str) {
        boolean isInstance = io.sentry.hints.b.class.isInstance(hint.get("sentry:typeCheckHint"));
        SentryOptions sentryOptions = this.f47850b;
        if (isInstance) {
            if (sentryBaseEvent != null) {
                C3842b c3842b = new C3842b(sentryOptions.getLogger());
                z1 j10 = sentryBaseEvent.getContexts().j();
                c3842b.d("sentry-trace_id", j10 != null ? j10.f49704a.toString() : null);
                c3842b.d("sentry-public_key", sentryOptions.retrieveParsedDsn().f47767b);
                c3842b.d("sentry-release", sentryBaseEvent.getRelease());
                c3842b.d("sentry-environment", sentryBaseEvent.getEnvironment());
                c3842b.d("sentry-org_id", sentryOptions.getEffectiveOrgId());
                c3842b.d("sentry-transaction", str);
                if (c3842b.f48994f) {
                    c3842b.f48991c = null;
                }
                c3842b.d("sentry-sampled", null);
                if (c3842b.f48994f) {
                    c3842b.f48992d = null;
                }
                Object d7 = sentryBaseEvent.getContexts().d(SentryReplayEvent.JsonKeys.REPLAY_ID);
                if (d7 != null && !d7.toString().equals(SentryId.EMPTY_ID.toString())) {
                    c3842b.d("sentry-replay_id", d7.toString());
                    sentryBaseEvent.getContexts().n(SentryReplayEvent.JsonKeys.REPLAY_ID);
                }
                c3842b.f48994f = false;
                return c3842b.f();
            }
        } else if (iScope != null) {
            ITransaction transaction = iScope.getTransaction();
            return transaction != null ? transaction.j() : iScope.withPropagationContext(new io.sentry.android.core.w0(2, iScope, sentryOptions)).f47913e.f();
        }
        return null;
    }

    public final SentryEvent r(SentryEvent sentryEvent, Hint hint, List list) {
        SentryOptions sentryOptions = this.f47850b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventProcessor eventProcessor = (EventProcessor) it.next();
            try {
                boolean z5 = eventProcessor instanceof io.sentry.android.core.J;
                boolean isInstance = io.sentry.hints.b.class.isInstance(hint.get("sentry:typeCheckHint"));
                if (isInstance && z5) {
                    sentryEvent = ((io.sentry.android.core.J) eventProcessor).b(sentryEvent, hint);
                } else if (!isInstance && !z5) {
                    sentryEvent = eventProcessor.b(sentryEvent, hint);
                }
            } catch (Throwable th2) {
                sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "An exception occurred while processing event by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryEvent == null) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Event was dropped by a processor: %s", eventProcessor.getClass().getName());
                sentryOptions.getClientReportRecorder().a(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
                break;
            }
        }
        return sentryEvent;
    }

    public final SentryEvent s(SentryEvent sentryEvent, Hint hint, List list) {
        SentryOptions sentryOptions = this.f47850b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventProcessor eventProcessor = (EventProcessor) it.next();
            try {
                sentryEvent = eventProcessor.b(sentryEvent, hint);
            } catch (Throwable th2) {
                sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "An exception occurred while processing feedback event by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryEvent == null) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Feedback event was dropped by a processor: %s", eventProcessor.getClass().getName());
                sentryOptions.getClientReportRecorder().a(DiscardReason.EVENT_PROCESSOR, DataCategory.Feedback);
                break;
            }
        }
        return sentryEvent;
    }

    public final SentryTransaction t(SentryTransaction sentryTransaction, Hint hint, List list) {
        SentryOptions sentryOptions = this.f47850b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventProcessor eventProcessor = (EventProcessor) it.next();
            int size = sentryTransaction.f49281d.size();
            try {
                sentryTransaction = eventProcessor.c(sentryTransaction, hint);
            } catch (Throwable th2) {
                sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "An exception occurred while processing transaction by processor: %s", eventProcessor.getClass().getName());
            }
            int size2 = sentryTransaction == null ? 0 : sentryTransaction.f49281d.size();
            if (sentryTransaction == null) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Transaction was dropped by a processor: %s", eventProcessor.getClass().getName());
                IClientReportRecorder clientReportRecorder = sentryOptions.getClientReportRecorder();
                DiscardReason discardReason = DiscardReason.EVENT_PROCESSOR;
                clientReportRecorder.a(discardReason, DataCategory.Transaction);
                sentryOptions.getClientReportRecorder().d(discardReason, DataCategory.Span, size + 1);
                break;
            }
            if (size2 < size) {
                int i10 = size - size2;
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "%d spans were dropped by a processor: %s", Integer.valueOf(i10), eventProcessor.getClass().getName());
                sentryOptions.getClientReportRecorder().d(DiscardReason.EVENT_PROCESSOR, DataCategory.Span, i10);
            }
        }
        return sentryTransaction;
    }

    public final SentryId u(SentryEnvelope sentryEnvelope, Hint hint) {
        if (io.sentry.util.m.b()) {
            return SentryId.EMPTY_ID;
        }
        SentryOptions sentryOptions = this.f47850b;
        SentryOptions.BeforeEnvelopeCallback beforeEnvelopeCallback = sentryOptions.getBeforeEnvelopeCallback();
        if (beforeEnvelopeCallback != null) {
            try {
                io.sentry.util.l a2 = io.sentry.util.m.a();
                try {
                    beforeEnvelopeCallback.execute(sentryEnvelope, hint);
                    if (a2 != null) {
                        a2.close();
                    }
                } finally {
                }
            } catch (Throwable th2) {
                sentryOptions.getLogger().j(SentryLevel.ERROR, "The BeforeEnvelope callback threw an exception.", th2);
            }
        }
        C3850d1.d().c(sentryOptions.getLogger());
        io.sentry.transport.f fVar = this.f47851c;
        if (hint == null) {
            fVar.getClass();
            fVar.W(sentryEnvelope, new Hint());
        } else {
            fVar.W(sentryEnvelope, hint);
        }
        SentryId sentryId = sentryEnvelope.f47937a.f47865a;
        return sentryId != null ? sentryId : SentryId.EMPTY_ID;
    }

    public final boolean v(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (io.sentry.util.a.q(hint)) {
            return true;
        }
        this.f47850b.getLogger().n(SentryLevel.DEBUG, "Event was cached so not applying scope: %s", sentryBaseEvent.getEventId());
        return false;
    }
}
