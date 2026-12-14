package io.sentry;

import com.google.android.recaptcha.internal.I7;
import i3.RunnableC3658B;
import io.sentry.Scope;
import io.sentry.android.core.C3811e;
import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.logger.ILoggerApi;
import io.sentry.metrics.IMetricsApi;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class D0 implements IScopes {

    /* renamed from: a, reason: collision with root package name */
    public final IScope f47756a;

    /* renamed from: b, reason: collision with root package name */
    public final IScope f47757b;

    /* renamed from: c, reason: collision with root package name */
    public final IScope f47758c;

    /* renamed from: d, reason: collision with root package name */
    public final D0 f47759d;

    /* renamed from: e, reason: collision with root package name */
    public final CompositePerformanceCollector f47760e;

    /* renamed from: f, reason: collision with root package name */
    public final C3863i f47761f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.logger.b f47762g;

    /* renamed from: h, reason: collision with root package name */
    public final io.sentry.metrics.b f47763h;

    /* renamed from: i, reason: collision with root package name */
    public final C3887u f47764i;

    public D0(IScope iScope, IScope iScope2, IScope iScope3, D0 d02) {
        this.f47761f = new C3863i(iScope3, iScope2, iScope);
        this.f47756a = iScope;
        this.f47757b = iScope2;
        this.f47758c = iScope3;
        this.f47759d = d02;
        SentryOptions options = getOptions();
        io.sentry.util.a.p(options, "SentryOptions is required.");
        if (options.getDsn() == null || options.getDsn().isEmpty()) {
            throw new IllegalArgumentException("Scopes requires a DSN to be instantiated. Considering using the NoOpScopes if no DSN is available.");
        }
        this.f47760e = options.getCompositePerformanceCollector();
        this.f47762g = new io.sentry.logger.b();
        this.f47763h = new io.sentry.metrics.b();
        this.f47764i = new C3887u(this);
    }

    public final IScope a(IScope iScope, ScopeCallback scopeCallback) {
        if (scopeCallback != null) {
            try {
                IScope m63clone = iScope.m63clone();
                scopeCallback.run(m63clone);
                return m63clone;
            } catch (Throwable th2) {
                getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'ScopeCallback' callback.", th2);
            }
        }
        return iScope;
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        } else if (breadcrumb == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "addBreadcrumb called with null parameter.", new Object[0]);
        } else {
            this.f47761f.addBreadcrumb(breadcrumb, hint);
        }
    }

    @Override // io.sentry.IScopes
    public final void addFeatureFlag(String str, Boolean bool) {
        this.f47761f.addFeatureFlag(str, bool);
    }

    public final SentryId b(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        C3863i c3863i = this.f47761f;
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            return sentryId;
        }
        if (sentryEvent == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "captureEvent called with null parameter.", new Object[0]);
            return sentryId;
        }
        try {
            c3863i.assignTraceContext(sentryEvent);
            sentryId = c3863i.getClient().h(sentryEvent, a(c3863i, scopeCallback), hint);
            c3863i.setLastEventId(sentryId);
            return sentryId;
        } catch (Throwable th2) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing event with id: " + sentryEvent.getEventId(), th2);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final void bindClient(ISentryClient iSentryClient) {
        C3863i c3863i = this.f47761f;
        if (iSentryClient != null) {
            getOptions().getLogger().n(SentryLevel.DEBUG, "New client bound to scope.", new Object[0]);
            c3863i.bindClient(iSentryClient);
        } else {
            getOptions().getLogger().n(SentryLevel.DEBUG, "NoOp client bound to scope.", new Object[0]);
            c3863i.bindClient(C3866j0.f49175a);
        }
    }

    public final SentryId c(Throwable th2, Hint hint, ScopeCallback scopeCallback) {
        SentryId sentryId = SentryId.EMPTY_ID;
        boolean isEnabled = isEnabled();
        C3863i c3863i = this.f47761f;
        if (!isEnabled) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureException' call is a no-op.", new Object[0]);
        } else if (th2 == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "captureException called with null parameter.", new Object[0]);
        } else {
            try {
                SentryEvent sentryEvent = new SentryEvent(th2);
                c3863i.assignTraceContext(sentryEvent);
                sentryId = c3863i.getClient().h(sentryEvent, a(c3863i, scopeCallback), hint);
            } catch (Throwable th3) {
                getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing exception: " + th2.getMessage(), th3);
            }
        }
        c3863i.setLastEventId(sentryId);
        return sentryId;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureCheckIn(CheckIn checkIn) {
        SentryId sentryId = SentryId.EMPTY_ID;
        boolean isEnabled = isEnabled();
        IScope iScope = this.f47761f;
        if (isEnabled) {
            try {
                sentryId = iScope.getClient().b(checkIn, iScope);
            } catch (Throwable th2) {
                getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing check-in for slug", th2);
            }
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureCheckIn' call is a no-op.", new Object[0]);
        }
        iScope.setLastEventId(sentryId);
        return sentryId;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        io.sentry.util.a.p(sentryEnvelope, "SentryEnvelope is required.");
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            SentryId captureEnvelope = this.f47761f.getClient().captureEnvelope(sentryEnvelope, hint);
            return captureEnvelope != null ? captureEnvelope : sentryId;
        } catch (Throwable th2) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing envelope.", th2);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint) {
        return b(sentryEvent, hint, null);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th2, Hint hint) {
        return c(th2, hint, null);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        C3863i c3863i = this.f47761f;
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureFeedback' call is a no-op.", new Object[0]);
            return sentryId;
        }
        if (feedback.f49244a.isEmpty()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "captureFeedback called with empty message.", new Object[0]);
            return sentryId;
        }
        try {
            return c3863i.getClient().f(feedback, hint, a(c3863i, scopeCallback));
        } catch (Throwable th2) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing feedback: " + feedback.f49244a, th2);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel) {
        return d(str, sentryLevel, null);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        io.sentry.util.a.p(profileChunk, "profilingContinuousData is required");
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            return this.f47761f.getClient().captureProfileChunk(profileChunk);
        } catch (Throwable th2) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing profile chunk with id: " + profileChunk.f47872c, th2);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureReplay(SentryReplayEvent sentryReplayEvent, Hint hint) {
        IScope iScope = this.f47761f;
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            return iScope.getClient().a(sentryReplayEvent, iScope, hint);
        } catch (Throwable th2) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing replay", th2);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        SentryTransaction sentryTransaction2;
        IScope iScope = this.f47761f;
        io.sentry.util.a.p(sentryTransaction, "transaction is required");
        ArrayList arrayList = sentryTransaction.f49281d;
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return sentryId;
        }
        if (sentryTransaction.f49280c == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", sentryTransaction.getEventId());
            return sentryId;
        }
        Boolean bool = Boolean.TRUE;
        z1 j10 = sentryTransaction.getContexts().j();
        TracesSamplingDecision tracesSamplingDecision = j10 == null ? null : j10.f49707d;
        if (!bool.equals(Boolean.valueOf(tracesSamplingDecision != null ? tracesSamplingDecision.f48012a.booleanValue() : false))) {
            getOptions().getLogger().n(SentryLevel.DEBUG, "Transaction %s was dropped due to sampling decision.", sentryTransaction.getEventId());
            if (getOptions().getBackpressureMonitor().a() > 0) {
                IClientReportRecorder clientReportRecorder = getOptions().getClientReportRecorder();
                DiscardReason discardReason = DiscardReason.BACKPRESSURE;
                clientReportRecorder.a(discardReason, DataCategory.Transaction);
                getOptions().getClientReportRecorder().d(discardReason, DataCategory.Span, arrayList.size() + 1);
                return sentryId;
            }
            IClientReportRecorder clientReportRecorder2 = getOptions().getClientReportRecorder();
            DiscardReason discardReason2 = DiscardReason.SAMPLE_RATE;
            clientReportRecorder2.a(discardReason2, DataCategory.Transaction);
            getOptions().getClientReportRecorder().d(discardReason2, DataCategory.Span, arrayList.size() + 1);
            return sentryId;
        }
        try {
            sentryTransaction2 = sentryTransaction;
            try {
                return iScope.getClient().c(sentryTransaction2, traceContext, iScope, hint, profilingTraceData);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing transaction with id: " + sentryTransaction2.getEventId(), th3);
                return sentryId;
            }
        } catch (Throwable th4) {
            th = th4;
            sentryTransaction2 = sentryTransaction;
        }
    }

    @Override // io.sentry.IScopes
    public final void captureUserFeedback(UserFeedback userFeedback) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureUserFeedback' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f47761f.getClient().captureUserFeedback(userFeedback);
        } catch (Throwable th2) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing captureUserFeedback: " + userFeedback.toString(), th2);
        }
    }

    @Override // io.sentry.IScopes
    public final void clearBreadcrumbs() {
        if (isEnabled()) {
            this.f47761f.clearBreadcrumbs();
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'clearBreadcrumbs' call is a no-op.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void close(boolean z5) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            for (Integration integration : getOptions().getIntegrations()) {
                if (integration instanceof Closeable) {
                    try {
                        ((Closeable) integration).close();
                    } catch (Throwable th2) {
                        getOptions().getLogger().n(SentryLevel.WARNING, "Failed to close the integration {}.", integration, th2);
                    }
                }
            }
            for (EventProcessor eventProcessor : getOptions().getEventProcessors()) {
                if (eventProcessor instanceof Closeable) {
                    try {
                        ((Closeable) eventProcessor).close();
                    } catch (Throwable th3) {
                        getOptions().getLogger().n(SentryLevel.WARNING, "Failed to close the event processor {}.", eventProcessor, th3);
                    }
                }
            }
            boolean isEnabled = isEnabled();
            C3863i c3863i = this.f47761f;
            if (isEnabled) {
                try {
                    c3863i.b(null).clear();
                } catch (Throwable th4) {
                    getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th4);
                }
            } else {
                getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            ScopeType scopeType = ScopeType.ISOLATION;
            if (isEnabled()) {
                try {
                    c3863i.b(scopeType).clear();
                } catch (Throwable th5) {
                    getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th5);
                }
            } else {
                getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            getOptions().getBackpressureMonitor().close();
            getOptions().getTransactionProfiler().close();
            getOptions().getContinuousProfiler().close(true);
            getOptions().getCompositePerformanceCollector().close();
            getOptions().getConnectionStatusProvider().close();
            if (!z5) {
                getOptions().getTimerExecutorService().a(getOptions().getShutdownTimeoutMillis());
            }
            ISentryExecutorService executorService = getOptions().getExecutorService();
            if (z5) {
                try {
                    executorService.submit(new RunnableC3658B(4, this, executorService));
                } catch (RejectedExecutionException e10) {
                    getOptions().getLogger().j(SentryLevel.WARNING, "Failed to submit executor service shutdown task during restart. Shutting down synchronously.", e10);
                    executorService.a(getOptions().getShutdownTimeoutMillis());
                }
            } else {
                executorService.a(getOptions().getShutdownTimeoutMillis());
            }
            ScopeType scopeType2 = ScopeType.CURRENT;
            if (isEnabled()) {
                try {
                    c3863i.b(scopeType2).getClient().close(z5);
                } catch (Throwable th6) {
                    getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th6);
                }
            } else {
                getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            ScopeType scopeType3 = ScopeType.ISOLATION;
            if (isEnabled()) {
                try {
                    c3863i.b(scopeType3).getClient().close(z5);
                } catch (Throwable th7) {
                    getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th7);
                }
            } else {
                getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            ScopeType scopeType4 = ScopeType.GLOBAL;
            if (!isEnabled()) {
                getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                return;
            }
            try {
                c3863i.b(scopeType4).getClient().close(z5);
            } catch (Throwable th8) {
                getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th8);
            }
        } catch (Throwable th9) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error while closing the Scopes.", th9);
        }
    }

    @Override // io.sentry.IScopes
    public final void configureScope(ScopeType scopeType, ScopeCallback scopeCallback) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            scopeCallback.run(this.f47761f.b(scopeType));
        } catch (Throwable th2) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th2);
        }
    }

    @Override // io.sentry.IScopes
    public final TransactionContext continueTrace(String str, List list) {
        PropagationContext a2 = PropagationContext.a(getOptions().getLogger(), str, list, getOptions());
        if (isEnabled()) {
            try {
                IScope b7 = this.f47761f.b(null);
                b7.withPropagationContext(new Ag.b(26, b7, a2));
            } catch (Throwable th2) {
                getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th2);
            }
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
        }
        if (getOptions().isTracingEnabled()) {
            return TransactionContext.b(a2);
        }
        return null;
    }

    public final SentryId d(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        SentryId sentryId = SentryId.EMPTY_ID;
        boolean isEnabled = isEnabled();
        C3863i c3863i = this.f47761f;
        if (!isEnabled) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'captureMessage' call is a no-op.", new Object[0]);
        } else if (str == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "captureMessage called with null parameter.", new Object[0]);
        } else {
            try {
                sentryId = c3863i.getClient().g(str, sentryLevel, a(c3863i, scopeCallback));
            } catch (Throwable th2) {
                getOptions().getLogger().j(SentryLevel.ERROR, "Error while capturing message: ".concat(str), th2);
            }
        }
        c3863i.setLastEventId(sentryId);
        return sentryId;
    }

    @Override // io.sentry.IScopes
    public final void endSession() {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        C3863i c3863i = this.f47761f;
        Session endSession = c3863i.endSession();
        if (endSession != null) {
            c3863i.getClient().e(endSession, io.sentry.util.a.e(new ie.i(3)));
        }
    }

    @Override // io.sentry.IScopes
    public final IFeedbackApi feedback() {
        return this.f47764i;
    }

    @Override // io.sentry.IScopes
    public final void flush(long j10) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f47761f.getClient().flush(j10);
        } catch (Throwable th2) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'client.flush'.", th2);
        }
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedCurrentScope(String str) {
        return new D0(this.f47756a.m63clone(), this.f47757b, this.f47758c, this);
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedScopes(String str) {
        return new D0(this.f47756a.m63clone(), this.f47757b.m63clone(), this.f47758c, this);
    }

    @Override // io.sentry.IScopes
    public final BaggageHeader getBaggage() {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'getBaggage' call is a no-op.", new Object[0]);
            return null;
        }
        I7 b7 = io.sentry.util.q.b(this, getSpan());
        if (b7 != null) {
            return b7.y();
        }
        return null;
    }

    @Override // io.sentry.IScopes
    public final IScope getGlobalScope() {
        return this.f47758c;
    }

    @Override // io.sentry.IScopes
    public final IScope getIsolationScope() {
        return this.f47757b;
    }

    @Override // io.sentry.IScopes
    public final SentryId getLastEventId() {
        return this.f47761f.f49139a.getLastEventId();
    }

    @Override // io.sentry.IScopes
    public final SentryOptions getOptions() {
        return this.f47761f.f49139a.getOptions();
    }

    @Override // io.sentry.IScopes
    public final IScopes getParentScopes() {
        return this.f47759d;
    }

    @Override // io.sentry.IScopes
    public final RateLimiter getRateLimiter() {
        return this.f47761f.getClient().getRateLimiter();
    }

    @Override // io.sentry.IScopes
    public final IScope getScope() {
        return this.f47756a;
    }

    @Override // io.sentry.IScopes
    public final ISpan getSpan() {
        if (isEnabled()) {
            return this.f47761f.getSpan();
        }
        getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'getSpan' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.IScopes
    public final SentryTraceHeader getTraceparent() {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'getTraceparent' call is a no-op.", new Object[0]);
            return null;
        }
        I7 b7 = io.sentry.util.q.b(this, getSpan());
        if (b7 != null) {
            return b7.B();
        }
        return null;
    }

    @Override // io.sentry.IScopes
    public final ITransaction getTransaction() {
        if (isEnabled()) {
            return this.f47761f.getTransaction();
        }
        getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.IScopes
    public final boolean isAncestorOf(IScopes iScopes) {
        if (iScopes == null) {
            return false;
        }
        if (this == iScopes) {
            return true;
        }
        if (iScopes.getParentScopes() != null) {
            return isAncestorOf(iScopes.getParentScopes());
        }
        return false;
    }

    @Override // io.sentry.IScopes
    public final Boolean isCrashedLastRun() {
        M0 m02 = M0.f47856d;
        String cacheDirPath = getOptions().getCacheDirPath();
        boolean isEnableAutoSessionTracking = getOptions().isEnableAutoSessionTracking();
        AutoClosableReentrantLock autoClosableReentrantLock = m02.f47859c;
        autoClosableReentrantLock.a();
        try {
            if (m02.f47857a) {
                Boolean bool = m02.f47858b;
                autoClosableReentrantLock.close();
                return bool;
            }
            if (cacheDirPath == null) {
                autoClosableReentrantLock.close();
                return null;
            }
            boolean z5 = true;
            m02.f47857a = true;
            File file = new File(cacheDirPath, "last_crash");
            File file2 = new File(cacheDirPath, ".sentry-native/last_crash");
            if (!file.exists()) {
                if (file2.exists()) {
                    if (!isEnableAutoSessionTracking) {
                        file2.delete();
                    }
                    m02.f47858b = Boolean.valueOf(z5);
                    autoClosableReentrantLock.close();
                    return m02.f47858b;
                }
                z5 = false;
                m02.f47858b = Boolean.valueOf(z5);
                autoClosableReentrantLock.close();
                return m02.f47858b;
            }
            file.delete();
            m02.f47858b = Boolean.valueOf(z5);
            autoClosableReentrantLock.close();
            return m02.f47858b;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IScopes
    public final boolean isEnabled() {
        return this.f47761f.getClient().isEnabled();
    }

    @Override // io.sentry.IScopes
    public final boolean isHealthy() {
        return this.f47761f.getClient().isHealthy();
    }

    @Override // io.sentry.IScopes
    public final ILoggerApi logger() {
        return this.f47762g;
    }

    @Override // io.sentry.IScopes
    public final IMetricsApi metrics() {
        return this.f47763h;
    }

    @Override // io.sentry.IScopes
    public final void popScope() {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'popScope' call is a no-op.", new Object[0]);
            return;
        }
        D0 d02 = this.f47759d;
        if (d02 != null) {
            Sentry.setCurrentScopes(d02);
        }
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushIsolationScope() {
        if (isEnabled()) {
            return Sentry.setCurrentScopes((D0) forkedScopes("pushIsolationScope"));
        }
        getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'pushIsolationScope' call is a no-op.", new Object[0]);
        return C3861h0.f49119a;
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushScope() {
        if (isEnabled()) {
            return Sentry.setCurrentScopes((D0) forkedCurrentScope("pushScope"));
        }
        getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'pushScope' call is a no-op.", new Object[0]);
        return C3861h0.f49119a;
    }

    @Override // io.sentry.IScopes
    public final void removeAttribute(String str) {
        if (isEnabled()) {
            this.f47761f.removeAttribute(str);
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'removeAttribute' call is a no-op.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void removeExtra(String str) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'removeExtra' call is a no-op.", new Object[0]);
        } else if (str == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "removeExtra called with null parameter.", new Object[0]);
        } else {
            this.f47761f.removeExtra(str);
        }
    }

    @Override // io.sentry.IScopes
    public final void removeTag(String str) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'removeTag' call is a no-op.", new Object[0]);
        } else if (str == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "removeTag called with null parameter.", new Object[0]);
        } else {
            this.f47761f.removeTag(str);
        }
    }

    @Override // io.sentry.IScopes
    public final void reportFullyDisplayed() {
        if (getOptions().isEnableTimeToFullDisplayTracing()) {
            CopyOnWriteArrayList copyOnWriteArrayList = getOptions().getFullyDisplayedReporter().f47824a;
            Iterator it = copyOnWriteArrayList.iterator();
            copyOnWriteArrayList.clear();
            while (it.hasNext()) {
                ((C3811e) it.next()).a();
            }
        }
    }

    @Override // io.sentry.IScopes
    public final void setActiveSpan(ISpan iSpan) {
        this.f47761f.setActiveSpan(iSpan);
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(String str, Object obj) {
        if (isEnabled()) {
            this.f47761f.setAttribute(str, obj);
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setAttribute' call is a no-op.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void setAttributes(SentryAttributes sentryAttributes) {
        if (isEnabled()) {
            this.f47761f.setAttributes(sentryAttributes);
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setAttributes' call is a no-op.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void setExtra(String str, String str2) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setExtra' call is a no-op.", new Object[0]);
        } else if (str == null || str2 == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "setExtra called with null parameter.", new Object[0]);
        } else {
            this.f47761f.setExtra(str, str2);
        }
    }

    @Override // io.sentry.IScopes
    public final void setFingerprint(List list) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setFingerprint' call is a no-op.", new Object[0]);
        } else if (list == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "setFingerprint called with null parameter.", new Object[0]);
        } else {
            this.f47761f.setFingerprint(list);
        }
    }

    @Override // io.sentry.IScopes
    public final void setLevel(SentryLevel sentryLevel) {
        if (isEnabled()) {
            this.f47761f.setLevel(sentryLevel);
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setLevel' call is a no-op.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void setSpanContext(Throwable th2, ISpan iSpan, String str) {
        this.f47761f.setSpanContext(th2, iSpan, str);
    }

    @Override // io.sentry.IScopes
    public final void setTag(String str, String str2) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setTag' call is a no-op.", new Object[0]);
        } else if (str == null || str2 == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "setTag called with null parameter.", new Object[0]);
        } else {
            this.f47761f.setTag(str, str2);
        }
    }

    @Override // io.sentry.IScopes
    public final void setTransaction(String str) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setTransaction' call is a no-op.", new Object[0]);
        } else if (str != null) {
            this.f47761f.setTransaction(str);
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Transaction cannot be null", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void setUser(User user) {
        if (isEnabled()) {
            this.f47761f.setUser(user);
        } else {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setUser' call is a no-op.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void startProfiler() {
        if (!getOptions().isContinuousProfilingEnabled()) {
            if (getOptions().isProfilingEnabled()) {
                getOptions().getLogger().n(SentryLevel.WARNING, "Continuous Profiling is not enabled. Set profilesSampleRate and profilesSampler to null to enable it.", new Object[0]);
            }
        } else {
            ProfileLifecycle profileLifecycle = getOptions().getProfileLifecycle();
            ProfileLifecycle profileLifecycle2 = ProfileLifecycle.MANUAL;
            if (profileLifecycle != profileLifecycle2) {
                getOptions().getLogger().n(SentryLevel.WARNING, "Profiling lifecycle is %s. Profiling cannot be started manually.", getOptions().getProfileLifecycle().name());
            } else {
                getOptions().getContinuousProfiler().a(profileLifecycle2, getOptions().getInternalTracesSampler());
            }
        }
    }

    @Override // io.sentry.IScopes
    public final void startSession() {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        C3863i c3863i = this.f47761f;
        Scope.SessionPair startSession = c3863i.startSession();
        if (startSession == null) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Session could not be started.", new Object[0]);
            return;
        }
        if (startSession.getPrevious() != null) {
            c3863i.getClient().e(startSession.getPrevious(), io.sentry.util.a.e(new ie.i(3)));
        }
        c3863i.getClient().e(startSession.getCurrent(), io.sentry.util.a.e(new io.sentry.hints.j(0)));
    }

    @Override // io.sentry.IScopes
    public final ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        Double valueOf;
        io.sentry.util.a.p(transactionContext, "transactionContext is required");
        transactionContext.f49712i = transactionOptions.u();
        boolean isEnabled = isEnabled();
        ITransaction iTransaction = C3878p0.f49215a;
        if (!isEnabled) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        } else if (io.sentry.util.o.b(transactionContext.f49712i, getOptions().getIgnoredSpanOrigins())) {
            getOptions().getLogger().n(SentryLevel.DEBUG, "Returning no-op for span origin %s as the SDK has been configured to ignore it", transactionContext.f49712i);
        } else if (!getOptions().getInstrumenter().equals(transactionContext.f49715l)) {
            getOptions().getLogger().n(SentryLevel.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", transactionContext.f49715l, getOptions().getInstrumenter());
        } else if (getOptions().isTracingEnabled()) {
            C3842b c3842b = transactionContext.m;
            if (c3842b == null || (valueOf = c3842b.f48992d) == null) {
                Double d7 = this.f47761f.getPropagationContext().f47913e.f48992d;
                valueOf = Double.valueOf(d7 == null ? 0.0d : d7.doubleValue());
            }
            TracesSamplingDecision a2 = getOptions().getInternalTracesSampler().a(new SamplingContext(transactionContext, valueOf));
            Boolean bool = a2.f48012a;
            transactionContext.a(a2);
            ISpanFactory spanFactory = getOptions().getSpanFactory();
            if (bool.booleanValue() && getOptions().isContinuousProfilingEnabled()) {
                ProfileLifecycle profileLifecycle = getOptions().getProfileLifecycle();
                ProfileLifecycle profileLifecycle2 = ProfileLifecycle.TRACE;
                if (profileLifecycle == profileLifecycle2 && transactionContext.f49716o.equals(SentryId.EMPTY_ID)) {
                    getOptions().getContinuousProfiler().a(profileLifecycle2, getOptions().getInternalTracesSampler());
                }
            }
            iTransaction = spanFactory.a(transactionContext, this, transactionOptions, this.f47760e);
            if (bool.booleanValue() && a2.f48015d.booleanValue()) {
                ITransactionProfiler transactionProfiler = getOptions().getTransactionProfiler();
                if (!transactionProfiler.isRunning()) {
                    transactionProfiler.start();
                    transactionProfiler.a(iTransaction);
                } else if (transactionOptions.X()) {
                    transactionProfiler.a(iTransaction);
                }
            }
        } else {
            getOptions().getLogger().n(SentryLevel.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        }
        if (transactionOptions.Y()) {
            iTransaction.n();
        }
        return iTransaction;
    }

    @Override // io.sentry.IScopes
    public final void stopProfiler() {
        if (!getOptions().isContinuousProfilingEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Continuous Profiling is not enabled. Set profilesSampleRate and profilesSampler to null to enable it.", new Object[0]);
            return;
        }
        ProfileLifecycle profileLifecycle = getOptions().getProfileLifecycle();
        ProfileLifecycle profileLifecycle2 = ProfileLifecycle.MANUAL;
        if (profileLifecycle != profileLifecycle2) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Profiling lifecycle is %s. Profiling cannot be stopped manually.", getOptions().getProfileLifecycle().name());
        } else {
            getOptions().getLogger().n(SentryLevel.DEBUG, "Stopped continuous Profiling.", new Object[0]);
            getOptions().getContinuousProfiler().c(profileLifecycle2);
        }
    }

    @Override // io.sentry.IScopes
    public final void withIsolationScope(ScopeCallback scopeCallback) {
        if (!isEnabled()) {
            try {
                scopeCallback.run(C3855f0.a());
                return;
            } catch (Throwable th2) {
                getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'withIsolationScope' callback.", th2);
                return;
            }
        }
        IScopes forkedScopes = forkedScopes("withIsolationScope");
        try {
            ISentryLifecycleToken currentScopes = Sentry.setCurrentScopes((D0) forkedScopes);
            try {
                scopeCallback.run(((D0) forkedScopes).f47757b);
                if (currentScopes != null) {
                    currentScopes.close();
                }
            } finally {
            }
        } catch (Throwable th3) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'withIsolationScope' callback.", th3);
        }
    }

    @Override // io.sentry.IScopes
    public final void withScope(ScopeCallback scopeCallback) {
        if (!isEnabled()) {
            try {
                scopeCallback.run(C3855f0.a());
                return;
            } catch (Throwable th2) {
                getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'withScope' callback.", th2);
                return;
            }
        }
        IScopes forkedCurrentScope = forkedCurrentScope("withScope");
        try {
            ISentryLifecycleToken currentScopes = Sentry.setCurrentScopes((D0) forkedCurrentScope);
            try {
                scopeCallback.run(((D0) forkedCurrentScope).f47756a);
                if (currentScopes != null) {
                    currentScopes.close();
                }
            } finally {
            }
        } catch (Throwable th3) {
            getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'withScope' callback.", th3);
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        return b(sentryEvent, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th2, Hint hint, ScopeCallback scopeCallback) {
        return c(th2, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        return d(str, sentryLevel, scopeCallback);
    }

    @Override // io.sentry.IScopes
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final IHub m54clone() {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Disabled Scopes cloned.", new Object[0]);
        }
        return new C3897z(forkedScopes("scopes clone"));
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(SentryAttribute sentryAttribute) {
        if (!isEnabled()) {
            getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'setAttribute' call is a no-op.", new Object[0]);
        } else {
            this.f47761f.setAttribute(sentryAttribute);
        }
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
        addBreadcrumb(breadcrumb, new Hint());
    }
}
