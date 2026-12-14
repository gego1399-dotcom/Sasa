package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import i1.C3642E;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.ScopeType;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOpenTelemetryMode;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class SentryAndroid {
    private static final String FRAGMENT_CLASS_NAME = "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks";
    static final String SENTRY_DISTRIBUTION_INTEGRATION_CLASS_NAME = "io.sentry.android.distribution.DistributionIntegration";
    static final String SENTRY_FRAGMENT_INTEGRATION_CLASS_NAME = "io.sentry.android.fragment.FragmentLifecycleIntegration";
    static final String SENTRY_REPLAY_INTEGRATION_CLASS_NAME = "io.sentry.android.replay.ReplayIntegration";
    static final String SENTRY_TIMBER_INTEGRATION_CLASS_NAME = "io.sentry.android.timber.SentryTimberIntegration";
    private static final String TIMBER_CLASS_NAME = "timber.log.Timber";
    private static final long sdkInitMillis = SystemClock.uptimeMillis();
    protected static final AutoClosableReentrantLock staticLock = new AutoClosableReentrantLock();

    private SentryAndroid() {
    }

    private static void deduplicateIntegrations(SentryOptions sentryOptions, boolean z5, boolean z6) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Integration integration : sentryOptions.getIntegrations()) {
            if (z5 && (integration instanceof FragmentLifecycleIntegration)) {
                arrayList2.add(integration);
            }
            if (z6 && (integration instanceof SentryTimberIntegration)) {
                arrayList.add(integration);
            }
            if (integration instanceof SystemEventsBreadcrumbsIntegration) {
                arrayList3.add(integration);
            }
        }
        if (arrayList2.size() > 1) {
            for (int i10 = 0; i10 < arrayList2.size() - 1; i10++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList2.get(i10));
            }
        }
        if (arrayList.size() > 1) {
            for (int i11 = 0; i11 < arrayList.size() - 1; i11++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList.get(i11));
            }
        }
        if (arrayList3.size() > 1) {
            for (int i12 = 0; i12 < arrayList3.size() - 1; i12++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList3.get(i12));
            }
        }
    }

    public static void init(Context context) {
        init(context, new C3830u(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$init$0(SentryAndroidOptions sentryAndroidOptions) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$init$1(ILogger iLogger, Context context, Sentry.OptionsConfiguration optionsConfiguration, SentryAndroidOptions sentryAndroidOptions) {
        boolean k10 = io.sentry.util.g.k(TIMBER_CLASS_NAME, sentryAndroidOptions);
        boolean z5 = io.sentry.util.g.k(FRAGMENT_CLASS_NAME, sentryAndroidOptions) && io.sentry.util.g.k(SENTRY_FRAGMENT_INTEGRATION_CLASS_NAME, sentryAndroidOptions);
        boolean z6 = k10 && io.sentry.util.g.k(SENTRY_TIMBER_INTEGRATION_CLASS_NAME, sentryAndroidOptions);
        boolean k11 = io.sentry.util.g.k(SENTRY_REPLAY_INTEGRATION_CLASS_NAME, sentryAndroidOptions);
        boolean k12 = io.sentry.util.g.k(SENTRY_DISTRIBUTION_INTEGRATION_CLASS_NAME, sentryAndroidOptions);
        N n = new N(iLogger);
        io.sentry.util.g gVar = new io.sentry.util.g(0);
        Ud.c cVar = new Ud.c(gVar, sentryAndroidOptions);
        io.sentry.util.a.p(context, "The context is required.");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        sentryAndroidOptions.setLogger(iLogger);
        sentryAndroidOptions.setFatalLogger(new C3830u(2));
        sentryAndroidOptions.setDefaultScopeType(ScopeType.CURRENT);
        sentryAndroidOptions.setOpenTelemetryMode(SentryOpenTelemetryMode.OFF);
        sentryAndroidOptions.setDateProvider(new p0());
        sentryAndroidOptions.getLogs().setLoggerBatchProcessorFactory(new C3830u(4));
        sentryAndroidOptions.getMetrics().setMetricsBatchProcessorFactory(new C3830u(5));
        sentryAndroidOptions.setFlushTimeoutMillis(4000L);
        sentryAndroidOptions.setFrameMetricsCollector(new SentryFrameMetricsCollector(applicationContext, iLogger, n));
        Z.a(applicationContext, n, sentryAndroidOptions);
        sentryAndroidOptions.setCacheDirPath(new File(applicationContext.getCacheDir(), "sentry").getAbsolutePath());
        io.sentry.android.core.anr.e.f48320a.set(true);
        PackageInfo f6 = M.f(applicationContext, n);
        if (f6 != null) {
            if (sentryAndroidOptions.getRelease() == null) {
                sentryAndroidOptions.setRelease(f6.packageName + "@" + f6.versionName + "+" + M.g(f6, n));
            }
            String str = f6.packageName;
            if (str != null && !str.startsWith("android.")) {
                sentryAndroidOptions.addInAppInclude(str);
            }
        }
        if (sentryAndroidOptions.getDistinctId() == null) {
            try {
                sentryAndroidOptions.setDistinctId(X.a(applicationContext));
            } catch (RuntimeException e10) {
                sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Could not generate distinct Id.", e10);
            }
        }
        G g8 = G.f48163e;
        if (g8.f48165b == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = g8.f48164a;
            autoClosableReentrantLock.a();
            try {
                g8.c(sentryAndroidOptions.getLogger());
                autoClosableReentrantLock.close();
            } finally {
            }
        }
        sentryAndroidOptions.activate();
        AbstractC3827q.b(context, sentryAndroidOptions, n, gVar, cVar, z5, z6, k11, k12);
        boolean z10 = z6;
        boolean z11 = z5;
        try {
            optionsConfiguration.configure(sentryAndroidOptions);
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th2);
        }
        io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
        if (sentryAndroidOptions.isEnablePerformanceV2()) {
            TimeSpan timeSpan = c2.f48605d;
            if (timeSpan.f48586c == 0) {
                timeSpan.g(Process.getStartUptimeMillis());
            }
        }
        if (context.getApplicationContext() instanceof Application) {
            c2.f((Application) context.getApplicationContext());
        }
        TimeSpan timeSpan2 = c2.f48606e;
        if (timeSpan2.f48586c == 0) {
            timeSpan2.g(sdkInitMillis);
        }
        AbstractC3827q.a(sentryAndroidOptions, context, n, gVar, cVar, k11);
        deduplicateIntegrations(sentryAndroidOptions, z11, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$init$2(AtomicBoolean atomicBoolean, IScope iScope) {
        Session session = iScope.getSession();
        if (session == null || session.f47979a == null) {
            return;
        }
        atomicBoolean.set(true);
    }

    public static void init(Context context, ILogger iLogger) {
        init(context, iLogger, new C3642E(5));
    }

    public static void init(Context context, Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration) {
        init(context, new C3830u(3), optionsConfiguration);
    }

    public static void init(final Context context, final ILogger iLogger, final Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration) {
        Trace.beginSection("SentryAndroid.init");
        try {
            try {
                try {
                    AutoClosableReentrantLock autoClosableReentrantLock = staticLock;
                    autoClosableReentrantLock.a();
                    try {
                        Sentry.init(new q0(), new Sentry.OptionsConfiguration() { // from class: io.sentry.android.core.o0
                            @Override // io.sentry.Sentry.OptionsConfiguration
                            public final void configure(SentryOptions sentryOptions) {
                                SentryAndroid.lambda$init$1(iLogger, context, optionsConfiguration, (SentryAndroidOptions) sentryOptions);
                            }
                        }, true);
                        IScopes currentScopes = Sentry.getCurrentScopes();
                        if (M.h()) {
                            if (currentScopes.getOptions().isEnableAutoSessionTracking()) {
                                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                currentScopes.configureScope(new B5.K(21, atomicBoolean));
                                if (!atomicBoolean.get()) {
                                    currentScopes.startSession();
                                }
                            }
                            currentScopes.getOptions().getReplayController().onAppForegrounded(true);
                        }
                        autoClosableReentrantLock.close();
                    } catch (Throwable th2) {
                        try {
                            autoClosableReentrantLock.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IllegalAccessException e10) {
                    iLogger.j(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e10);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e10);
                } catch (InstantiationException e11) {
                    iLogger.j(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e11);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e11);
                }
            } catch (NoSuchMethodException e12) {
                iLogger.j(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e12);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e12);
            } catch (InvocationTargetException e13) {
                iLogger.j(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e13);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e13);
            }
        } finally {
            Trace.endSection();
        }
    }
}
