package io.sentry;

import io.sentry.logger.ILoggerApi;
import io.sentry.metrics.IMetricsApi;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.transport.RateLimiter;
import java.util.List;

/* renamed from: io.sentry.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3897z implements IHub {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f49702a;

    public C3897z(IScopes iScopes) {
        this.f49702a = iScopes;
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        this.f49702a.addBreadcrumb(breadcrumb, hint);
    }

    @Override // io.sentry.IScopes
    public final void addFeatureFlag(String str, Boolean bool) {
        this.f49702a.addFeatureFlag(str, bool);
    }

    @Override // io.sentry.IScopes
    public final void bindClient(ISentryClient iSentryClient) {
        this.f49702a.bindClient(iSentryClient);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureCheckIn(CheckIn checkIn) {
        return this.f49702a.captureCheckIn(checkIn);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        return this.f49702a.captureEnvelope(sentryEnvelope, hint);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint) {
        return this.f49702a.captureEvent(sentryEvent, hint);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th2, Hint hint) {
        return this.f49702a.captureException(th2, hint);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return this.f49702a.captureFeedback(feedback, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel) {
        return this.f49702a.captureMessage(str, sentryLevel);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        return this.f49702a.captureProfileChunk(profileChunk);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureReplay(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return this.f49702a.captureReplay(sentryReplayEvent, hint);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        return this.f49702a.captureTransaction(sentryTransaction, traceContext, hint, profilingTraceData);
    }

    @Override // io.sentry.IScopes
    public final void captureUserFeedback(UserFeedback userFeedback) {
        this.f49702a.captureUserFeedback(userFeedback);
    }

    @Override // io.sentry.IScopes
    public final void clearBreadcrumbs() {
        this.f49702a.clearBreadcrumbs();
    }

    @Override // io.sentry.IScopes
    /* renamed from: clone */
    public final IHub m56clone() {
        return this.f49702a.m56clone();
    }

    @Override // io.sentry.IScopes
    public final void close(boolean z5) {
        this.f49702a.close(z5);
    }

    @Override // io.sentry.IScopes
    public final void configureScope(ScopeType scopeType, ScopeCallback scopeCallback) {
        this.f49702a.configureScope(scopeType, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final TransactionContext continueTrace(String str, List list) {
        return this.f49702a.continueTrace(str, list);
    }

    @Override // io.sentry.IScopes
    public final void endSession() {
        this.f49702a.endSession();
    }

    @Override // io.sentry.IScopes
    public final IFeedbackApi feedback() {
        return this.f49702a.feedback();
    }

    @Override // io.sentry.IScopes
    public final void flush(long j10) {
        this.f49702a.flush(j10);
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedCurrentScope(String str) {
        return this.f49702a.forkedCurrentScope(str);
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedScopes(String str) {
        return this.f49702a.forkedScopes(str);
    }

    @Override // io.sentry.IScopes
    public final BaggageHeader getBaggage() {
        return this.f49702a.getBaggage();
    }

    @Override // io.sentry.IScopes
    public final IScope getGlobalScope() {
        return Sentry.getGlobalScope();
    }

    @Override // io.sentry.IScopes
    public final IScope getIsolationScope() {
        return this.f49702a.getIsolationScope();
    }

    @Override // io.sentry.IScopes
    public final SentryId getLastEventId() {
        return this.f49702a.getLastEventId();
    }

    @Override // io.sentry.IScopes
    public final SentryOptions getOptions() {
        return this.f49702a.getOptions();
    }

    @Override // io.sentry.IScopes
    public final IScopes getParentScopes() {
        return this.f49702a.getParentScopes();
    }

    @Override // io.sentry.IScopes
    public final RateLimiter getRateLimiter() {
        return this.f49702a.getRateLimiter();
    }

    @Override // io.sentry.IScopes
    public final IScope getScope() {
        return this.f49702a.getScope();
    }

    @Override // io.sentry.IScopes
    public final ISpan getSpan() {
        return this.f49702a.getSpan();
    }

    @Override // io.sentry.IScopes
    public final SentryTraceHeader getTraceparent() {
        return this.f49702a.getTraceparent();
    }

    @Override // io.sentry.IScopes
    public final ITransaction getTransaction() {
        return this.f49702a.getTransaction();
    }

    @Override // io.sentry.IScopes
    public final boolean isAncestorOf(IScopes iScopes) {
        return this.f49702a.isAncestorOf(iScopes);
    }

    @Override // io.sentry.IScopes
    public final Boolean isCrashedLastRun() {
        return this.f49702a.isCrashedLastRun();
    }

    @Override // io.sentry.IScopes
    public final boolean isEnabled() {
        return this.f49702a.isEnabled();
    }

    @Override // io.sentry.IScopes
    public final boolean isHealthy() {
        return this.f49702a.isHealthy();
    }

    @Override // io.sentry.IScopes
    public final ILoggerApi logger() {
        return this.f49702a.logger();
    }

    @Override // io.sentry.IScopes
    public final IMetricsApi metrics() {
        return this.f49702a.metrics();
    }

    @Override // io.sentry.IScopes
    public final void popScope() {
        this.f49702a.popScope();
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushIsolationScope() {
        return this.f49702a.pushIsolationScope();
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushScope() {
        return this.f49702a.pushScope();
    }

    @Override // io.sentry.IScopes
    public final void removeAttribute(String str) {
        this.f49702a.removeAttribute(str);
    }

    @Override // io.sentry.IScopes
    public final void removeExtra(String str) {
        this.f49702a.removeExtra(str);
    }

    @Override // io.sentry.IScopes
    public final void removeTag(String str) {
        this.f49702a.removeTag(str);
    }

    @Override // io.sentry.IScopes
    public final void reportFullyDisplayed() {
        this.f49702a.reportFullyDisplayed();
    }

    @Override // io.sentry.IScopes
    public final void setActiveSpan(ISpan iSpan) {
        this.f49702a.setActiveSpan(iSpan);
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(String str, Object obj) {
        this.f49702a.setAttribute(str, obj);
    }

    @Override // io.sentry.IScopes
    public final void setAttributes(SentryAttributes sentryAttributes) {
        this.f49702a.setAttributes(sentryAttributes);
    }

    @Override // io.sentry.IScopes
    public final void setExtra(String str, String str2) {
        this.f49702a.setExtra(str, str2);
    }

    @Override // io.sentry.IScopes
    public final void setFingerprint(List list) {
        this.f49702a.setFingerprint(list);
    }

    @Override // io.sentry.IScopes
    public final void setLevel(SentryLevel sentryLevel) {
        this.f49702a.setLevel(sentryLevel);
    }

    @Override // io.sentry.IScopes
    public final void setSpanContext(Throwable th2, ISpan iSpan, String str) {
        this.f49702a.setSpanContext(th2, iSpan, str);
    }

    @Override // io.sentry.IScopes
    public final void setTag(String str, String str2) {
        this.f49702a.setTag(str, str2);
    }

    @Override // io.sentry.IScopes
    public final void setTransaction(String str) {
        this.f49702a.setTransaction(str);
    }

    @Override // io.sentry.IScopes
    public final void setUser(User user) {
        this.f49702a.setUser(user);
    }

    @Override // io.sentry.IScopes
    public final void startProfiler() {
        this.f49702a.startProfiler();
    }

    @Override // io.sentry.IScopes
    public final void startSession() {
        this.f49702a.startSession();
    }

    @Override // io.sentry.IScopes
    public final ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return this.f49702a.startTransaction(transactionContext, transactionOptions);
    }

    @Override // io.sentry.IScopes
    public final void stopProfiler() {
        this.f49702a.stopProfiler();
    }

    @Override // io.sentry.IScopes
    public final void withIsolationScope(ScopeCallback scopeCallback) {
        this.f49702a.withIsolationScope(scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final void withScope(ScopeCallback scopeCallback) {
        this.f49702a.withScope(scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
        this.f49702a.addBreadcrumb(breadcrumb);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        return this.f49702a.captureEvent(sentryEvent, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th2, Hint hint, ScopeCallback scopeCallback) {
        return this.f49702a.captureException(th2, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        return this.f49702a.captureMessage(str, sentryLevel, scopeCallback);
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m64clone() {
        return this.f49702a.m56clone();
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(SentryAttribute sentryAttribute) {
        this.f49702a.setAttribute(sentryAttribute);
    }
}
