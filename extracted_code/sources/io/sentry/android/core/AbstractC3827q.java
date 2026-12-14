package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import io.sentry.C3852e0;
import io.sentry.C3865j;
import io.sentry.C3869l;
import io.sentry.C3872m0;
import io.sentry.C3882r0;
import io.sentry.CompositePerformanceCollector;
import io.sentry.ILogger;
import io.sentry.ITransactionProfiler;
import io.sentry.ReplayController;
import io.sentry.SentryLevel;
import io.sentry.android.core.EnvelopeFileObserverIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.android.distribution.DistributionIntegration;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.replay.C3837b;
import io.sentry.android.replay.C3840e;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.compose.gestures.ComposeGestureTargetLocator;
import io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.util.ArrayList;

/* renamed from: io.sentry.android.core.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3827q {
    public static void a(SentryAndroidOptions sentryAndroidOptions, Context context, N n, io.sentry.util.g gVar, Ud.c cVar, boolean z5) {
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof io.sentry.transport.g)) {
            sentryAndroidOptions.setEnvelopeDiskCache(new io.sentry.android.core.cache.b(sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getConnectionStatusProvider() instanceof io.sentry.X) {
            sentryAndroidOptions.setConnectionStatusProvider(new io.sentry.android.core.internal.util.d(context, n, sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getCacheDirPath() != null) {
            sentryAndroidOptions.addScopeObserver(new PersistingScopeObserver(sentryAndroidOptions));
            sentryAndroidOptions.addOptionsObserver(new io.sentry.cache.d(sentryAndroidOptions));
            PackageInfo f6 = M.f(context, n);
            if (f6 != null) {
                long j10 = f6.lastUpdateTime;
                if (j10 > 0) {
                    sentryAndroidOptions.addOptionsObserver(new m0(sentryAndroidOptions, j10));
                }
            }
        }
        sentryAndroidOptions.addEventProcessor(new C3865j(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new P(context, n, sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new l0(sentryAndroidOptions, cVar));
        sentryAndroidOptions.addEventProcessor(new ScreenshotEventProcessor(sentryAndroidOptions, n, z5));
        sentryAndroidOptions.addEventProcessor(new ViewHierarchyEventProcessor(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new J(context, n, sentryAndroidOptions));
        if (sentryAndroidOptions.getTransportGate() instanceof io.sentry.transport.i) {
            sentryAndroidOptions.setTransportGate(new C3834y(sentryAndroidOptions));
        }
        io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
        sentryAndroidOptions.setAppStartExtender(c2.f48622x);
        if (sentryAndroidOptions.getModulesLoader() instanceof io.sentry.internal.modules.d) {
            sentryAndroidOptions.setModulesLoader(new io.sentry.android.core.internal.modules.a(context, sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getDebugMetaLoader() instanceof io.sentry.internal.debugmeta.a) {
            sentryAndroidOptions.setDebugMetaLoader(new Rh.J(context, sentryAndroidOptions.getLogger()));
        }
        if (sentryAndroidOptions.getVersionDetector() instanceof C3882r0) {
            sentryAndroidOptions.setVersionDetector(new Zg.a(19, sentryAndroidOptions));
        }
        LazyEvaluator lazyEvaluator = new LazyEvaluator(new C3825o(gVar, sentryAndroidOptions));
        boolean k10 = io.sentry.util.g.k("androidx.compose.ui.node.Owner", sentryAndroidOptions);
        if (sentryAndroidOptions.getGestureTargetLocators().isEmpty()) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new io.sentry.android.core.internal.gestures.a(lazyEvaluator));
            if (k10 && io.sentry.util.g.k("io.sentry.compose.gestures.ComposeGestureTargetLocator", sentryAndroidOptions)) {
                arrayList.add(new ComposeGestureTargetLocator(sentryAndroidOptions.getLogger()));
            }
            sentryAndroidOptions.setGestureTargetLocators(arrayList);
        }
        if (sentryAndroidOptions.getViewHierarchyExporters().isEmpty() && k10 && io.sentry.util.g.k("io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter", sentryAndroidOptions)) {
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(new ComposeViewHierarchyExporter(sentryAndroidOptions.getLogger()));
            sentryAndroidOptions.setViewHierarchyExporters(arrayList2);
        }
        if (sentryAndroidOptions.getThreadChecker() instanceof io.sentry.util.thread.a) {
            sentryAndroidOptions.setThreadChecker(io.sentry.android.core.internal.util.f.f48521a);
        }
        if (sentryAndroidOptions.getSocketTagger() instanceof C3872m0) {
            sentryAndroidOptions.setSocketTagger(C3830u.f48653b);
        }
        if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
            sentryAndroidOptions.addPerformanceCollector(new C3823m());
            ILogger logger = sentryAndroidOptions.getLogger();
            C3819i c3819i = new C3819i();
            c3819i.f48397a = 0L;
            c3819i.f48398b = 0L;
            c3819i.f48399c = 1L;
            c3819i.f48400d = false;
            io.sentry.util.a.p(logger, "Logger is required.");
            sentryAndroidOptions.addPerformanceCollector(c3819i);
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                SentryFrameMetricsCollector frameMetricsCollector = sentryAndroidOptions.getFrameMetricsCollector();
                io.sentry.util.a.p(frameMetricsCollector, "options.getFrameMetricsCollector is required");
                sentryAndroidOptions.addPerformanceCollector(new C0(sentryAndroidOptions, frameMetricsCollector));
            }
        }
        if (sentryAndroidOptions.getCompositePerformanceCollector() instanceof io.sentry.W) {
            sentryAndroidOptions.setCompositePerformanceCollector(new C3869l(sentryAndroidOptions));
        }
        if (z5 && (sentryAndroidOptions.getReplayController().getReplayBreadcrumbConverter() instanceof C3852e0)) {
            ReplayController replayController = sentryAndroidOptions.getReplayController();
            C3840e c3840e = new C3840e();
            sentryAndroidOptions.setBeforeBreadcrumb(new C3837b(c3840e, sentryAndroidOptions.getBeforeBreadcrumb()));
            replayController.setBreadcrumbConverter(c3840e);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = io.sentry.android.core.performance.h.f48599A;
        autoClosableReentrantLock.a();
        try {
            ITransactionProfiler iTransactionProfiler = c2.f48610i;
            C3817h c3817h = c2.f48611j;
            c2.f48610i = null;
            c2.f48611j = null;
            autoClosableReentrantLock.close();
            CompositePerformanceCollector compositePerformanceCollector = sentryAndroidOptions.getCompositePerformanceCollector();
            ITransactionProfiler iTransactionProfiler2 = io.sentry.V.f48045d;
            if (sentryAndroidOptions.isProfilingEnabled() || sentryAndroidOptions.getProfilesSampleRate() != null) {
                sentryAndroidOptions.setContinuousProfiler(io.sentry.Y.f48062a);
                if (!sentryAndroidOptions.isEnableLegacyProfiling()) {
                    sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "Transaction-based profiling (profilesSampleRate/profilesSampler) is disabled because enableLegacyProfiling is false. Transaction-based profiling always uses the legacy profiler and is not supported by Perfetto. No profiling data will be collected. Use profileSessionSampleRate for continuous profiling instead.", new Object[0]);
                    sentryAndroidOptions.setTransactionProfiler(iTransactionProfiler2);
                    if (iTransactionProfiler != null) {
                        iTransactionProfiler.close();
                    }
                    if (c3817h != null) {
                        c3817h.close(true);
                        return;
                    }
                    return;
                }
                if (c3817h != null) {
                    c3817h.close(true);
                }
                if (iTransactionProfiler != null) {
                    sentryAndroidOptions.setTransactionProfiler(iTransactionProfiler);
                    return;
                }
                SentryFrameMetricsCollector frameMetricsCollector2 = sentryAndroidOptions.getFrameMetricsCollector();
                io.sentry.util.a.p(frameMetricsCollector2, "options.getFrameMetricsCollector is required");
                sentryAndroidOptions.setTransactionProfiler(new C3832w(context, sentryAndroidOptions, n, frameMetricsCollector2));
                return;
            }
            sentryAndroidOptions.setTransactionProfiler(iTransactionProfiler2);
            if (iTransactionProfiler != null) {
                iTransactionProfiler.close();
            }
            if (c3817h != null) {
                sentryAndroidOptions.setContinuousProfiler(c3817h);
                SentryId e10 = c3817h.e();
                if (!c3817h.g() || e10.equals(SentryId.EMPTY_ID)) {
                    return;
                }
                compositePerformanceCollector.f(e10.toString());
                return;
            }
            SentryFrameMetricsCollector frameMetricsCollector3 = sentryAndroidOptions.getFrameMetricsCollector();
            io.sentry.util.a.p(frameMetricsCollector3, "options.getFrameMetricsCollector is required");
            if (Build.VERSION.SDK_INT >= 35) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                sentryAndroidOptions.setContinuousProfiler(new i0(sentryAndroidOptions.getLogger(), frameMetricsCollector3, new C3825o(sentryAndroidOptions, 0), new C3826p(context, sentryAndroidOptions)));
                return;
            }
            if (sentryAndroidOptions.isEnableLegacyProfiling()) {
                sentryAndroidOptions.setContinuousProfiler(new C3817h(n, frameMetricsCollector3, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.getProfilingTracesHz(), new C3825o(sentryAndroidOptions, 1)));
            } else {
                sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "enableLegacyProfiling is disabled and device is below API 35. No profiling data will be collected.", new Object[0]);
            }
        } finally {
        }
    }

    public static void b(Context context, SentryAndroidOptions sentryAndroidOptions, N n, io.sentry.util.g gVar, Ud.c cVar, boolean z5, boolean z6, boolean z10, boolean z11) {
        LazyEvaluator lazyEvaluator = new LazyEvaluator(new C3825o(sentryAndroidOptions, 2));
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new io.sentry.E0(new C3825o(sentryAndroidOptions, 3), 0), lazyEvaluator));
        sentryAndroidOptions.addIntegration(new NdkIntegration(io.sentry.util.g.l(sentryAndroidOptions.getLogger(), "io.sentry.android.ndk.SentryNdk", true)));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            sentryAndroidOptions.addIntegration(new TombstoneIntegration(context));
        }
        sentryAndroidOptions.addIntegration(new EnvelopeFileObserverIntegration.OutboxEnvelopeFileObserverIntegration(0));
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new io.sentry.E0(new C3825o(sentryAndroidOptions, 3), 1), lazyEvaluator));
        sentryAndroidOptions.addIntegration(new AppLifecycleIntegration());
        sentryAndroidOptions.addIntegration(i10 >= 30 ? new AnrV2Integration(context) : new AnrIntegration(context));
        sentryAndroidOptions.addIntegration(new AnrProfilingIntegration());
        if (context instanceof Application) {
            Application application = (Application) context;
            sentryAndroidOptions.addIntegration(new ActivityLifecycleIntegration(application, n, cVar));
            sentryAndroidOptions.addIntegration(new ActivityBreadcrumbsIntegration(application));
            sentryAndroidOptions.addIntegration(new UserInteractionIntegration(application));
            sentryAndroidOptions.addIntegration(new FeedbackShakeIntegration(application));
            if (z5) {
                sentryAndroidOptions.addIntegration(new FragmentLifecycleIntegration(application, true, true));
            }
        } else {
            sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.", new Object[0]);
        }
        if (z6) {
            sentryAndroidOptions.addIntegration(new SentryTimberIntegration());
        }
        sentryAndroidOptions.addIntegration(new AppComponentsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new SystemEventsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new NetworkBreadcrumbsIntegration(context, n));
        if (z10) {
            ReplayIntegration replayIntegration = new ReplayIntegration(context, io.sentry.transport.d.f49560a);
            sentryAndroidOptions.addIntegration(replayIntegration);
            sentryAndroidOptions.setReplayController(replayIntegration);
        }
        if (z11) {
            DistributionIntegration distributionIntegration = new DistributionIntegration(context);
            sentryAndroidOptions.setDistributionController(distributionIntegration);
            sentryAndroidOptions.addIntegration(distributionIntegration);
        }
        sentryAndroidOptions.getFeedbackOptions().f47958w = new SentryAndroidOptions.AndroidUserFeedbackFormHandler();
    }
}
