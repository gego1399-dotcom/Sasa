package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.transport.RateLimiter;
import java.util.List;

/* loaded from: classes.dex */
public final class V implements IAppStartExtender, IDistributionApi, ReplayController, ITransactionProfiler, ITransportFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final V f48042a = new V();

    /* renamed from: b, reason: collision with root package name */
    public static final V f48043b = new V();

    /* renamed from: c, reason: collision with root package name */
    public static final V f48044c = new V();

    /* renamed from: d, reason: collision with root package name */
    public static final V f48045d = new V();

    @Override // io.sentry.ITransactionProfiler
    public void a(ITransaction iTransaction) {
    }

    @Override // io.sentry.IAppStartExtender
    public void b() {
    }

    @Override // io.sentry.IAppStartExtender
    public void c() {
    }

    @Override // io.sentry.ReplayController
    public SentryId captureReplay(Boolean bool) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ITransactionProfiler
    public void close() {
    }

    @Override // io.sentry.ITransactionProfiler
    public ProfilingTraceData d(v1 v1Var, List list, SentryOptions sentryOptions) {
        return null;
    }

    @Override // io.sentry.ITransportFactory
    public io.sentry.transport.f e(SentryOptions sentryOptions, Rh.J j10) {
        return new io.sentry.transport.c(sentryOptions, new RateLimiter(sentryOptions), sentryOptions.getTransportGate(), j10);
    }

    @Override // io.sentry.IAppStartExtender
    public ISpan g() {
        return null;
    }

    @Override // io.sentry.ReplayController
    /* renamed from: getBreadcrumbConverter */
    public ReplayBreadcrumbConverter getReplayBreadcrumbConverter() {
        return C3852e0.f49083a;
    }

    @Override // io.sentry.ReplayController
    public SentryId getReplayId() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ReplayController
    /* renamed from: isDebugMaskingOverlayEnabled */
    public boolean getDebugMaskingEnabled() {
        return false;
    }

    @Override // io.sentry.ITransactionProfiler
    public boolean isRunning() {
        return false;
    }

    @Override // io.sentry.ReplayController
    public void onAppBackgrounded() {
    }

    @Override // io.sentry.ReplayController
    public void onAppForegrounded(boolean z5) {
    }

    @Override // io.sentry.ReplayController
    public void onAppSessionEnded() {
    }

    @Override // io.sentry.ReplayController
    public void registerSegmentName(String str) {
    }

    @Override // io.sentry.ReplayController
    public void registerTraceId(SentryId sentryId) {
    }

    @Override // io.sentry.ReplayController
    public void setBreadcrumbConverter(ReplayBreadcrumbConverter replayBreadcrumbConverter) {
    }

    @Override // io.sentry.ITransactionProfiler
    public void start() {
    }

    @Override // io.sentry.IReplayApi
    public void stop() {
    }
}
