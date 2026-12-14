package io.sentry;

import com.adjust.sdk.Constants;
import com.huawei.hms.android.SystemUtils;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryOptions;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.internal.modules.IModulesLoader;
import io.sentry.logger.ILoggerApi;
import io.sentry.metrics.IMetricsApi;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Sentry {
    public static final String APP_START_PROFILING_CONFIG_FILE_NAME = "app_start_profiling_config";
    private static final boolean GLOBAL_HUB_DEFAULT_MODE = false;
    private static volatile IScopesStorage scopesStorage = C3864i0.f49142a;
    private static volatile IScopes rootScopes = C3858g0.f49116b;
    private static final IScope globalScope = new Scope(SentryOptions.empty());
    private static volatile boolean globalHubMode = false;
    private static final Charset UTF_8 = Charset.forName(Constants.ENCODING);
    private static final long classCreationTimestamp = System.currentTimeMillis();
    private static final AutoClosableReentrantLock lock = new AutoClosableReentrantLock();

    public interface OptionsConfiguration<T extends SentryOptions> {
        void configure(T t9);
    }

    private Sentry() {
    }

    public static void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        getCurrentScopes().addBreadcrumb(breadcrumb, hint);
    }

    public static void addFeatureFlag(String str, Boolean bool) {
        getCurrentScopes().addFeatureFlag(str, bool);
    }

    private static <T extends SentryOptions> void applyOptionsConfiguration(OptionsConfiguration<T> optionsConfiguration, T t9) {
        try {
            optionsConfiguration.configure(t9);
        } catch (Throwable th2) {
            t9.getLogger().j(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th2);
        }
    }

    public static void bindClient(ISentryClient iSentryClient) {
        getCurrentScopes().bindClient(iSentryClient);
    }

    public static SentryId captureCheckIn(CheckIn checkIn) {
        return getCurrentScopes().captureCheckIn(checkIn);
    }

    public static SentryId captureEvent(SentryEvent sentryEvent) {
        return getCurrentScopes().captureEvent(sentryEvent);
    }

    public static SentryId captureException(Throwable th2) {
        return getCurrentScopes().captureException(th2);
    }

    @Deprecated
    public static SentryId captureFeedback(Feedback feedback) {
        return feedback().e(feedback);
    }

    public static SentryId captureMessage(String str) {
        return getCurrentScopes().captureMessage(str);
    }

    @Deprecated
    public static void captureUserFeedback(UserFeedback userFeedback) {
        getCurrentScopes().captureUserFeedback(userFeedback);
    }

    public static void clearBreadcrumbs() {
        getCurrentScopes().clearBreadcrumbs();
    }

    public static void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = lock;
        autoClosableReentrantLock.a();
        try {
            IScopes currentScopes = getCurrentScopes();
            rootScopes = C3858g0.f49116b;
            getScopesStorage().close();
            currentScopes.close(false);
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static void configureScope(ScopeCallback scopeCallback) {
        configureScope(null, scopeCallback);
    }

    public static TransactionContext continueTrace(String str, List<String> list) {
        return getCurrentScopes().continueTrace(str, list);
    }

    public static IDistributionApi distribution() {
        return getCurrentScopes().getScope().getOptions().getDistributionController();
    }

    public static void endSession() {
        getCurrentScopes().endSession();
    }

    public static void extendAppStart() {
        getCurrentScopes().getOptions().getAppStartExtender().b();
    }

    public static IFeedbackApi feedback() {
        return getCurrentScopes().feedback();
    }

    private static void finalizePreviousSession(SentryOptions sentryOptions, IScopes iScopes) {
        try {
            sentryOptions.getExecutorService().submit(new RunnableC3888u0(iScopes, sentryOptions));
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to finalize previous session.", th2);
        }
    }

    public static void finishExtendedAppStart() {
        getCurrentScopes().getOptions().getAppStartExtender().c();
    }

    public static void flush(long j10) {
        getCurrentScopes().flush(j10);
    }

    public static IScopes forkedCurrentScope(String str) {
        return getCurrentScopes().forkedCurrentScope(str);
    }

    public static IScopes forkedRootScopes(String str) {
        return globalHubMode ? rootScopes : rootScopes.forkedScopes(str);
    }

    public static IScopes forkedScopes(String str) {
        return getCurrentScopes().forkedScopes(str);
    }

    public static BaggageHeader getBaggage() {
        return getCurrentScopes().getBaggage();
    }

    @Deprecated
    public static IHub getCurrentHub() {
        return new C3897z(getCurrentScopes());
    }

    public static IScopes getCurrentScopes() {
        return getCurrentScopes(true);
    }

    public static ISpan getExtendedAppStartSpan() {
        return getCurrentScopes().getOptions().getAppStartExtender().g();
    }

    public static IScope getGlobalScope() {
        return globalScope;
    }

    public static SentryId getLastEventId() {
        return getCurrentScopes().getLastEventId();
    }

    private static IScopesStorage getScopesStorage() {
        return scopesStorage;
    }

    public static ISpan getSpan() {
        return (globalHubMode && io.sentry.util.j.f49614a) ? getCurrentScopes().getTransaction() : getCurrentScopes().getSpan();
    }

    public static SentryTraceHeader getTraceparent() {
        return getCurrentScopes().getTraceparent();
    }

    private static void handleAppStartProfilingConfig(SentryOptions sentryOptions, ISentryExecutorService iSentryExecutorService) {
        try {
            iSentryExecutorService.submit(new F0(sentryOptions, 0));
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th2);
        }
    }

    public static void init() {
        init((OptionsConfiguration<SentryOptions>) new I0(), false);
    }

    private static void initConfigurations(SentryOptions sentryOptions) {
        IEnvelopeCache cVar;
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.INFO;
        logger.n(sentryLevel, "Initializing SDK with DSN: '%s'", sentryOptions.getDsn());
        if (sentryOptions.getOutboxPath() == null) {
            logger.n(sentryLevel, "No outbox dir path is defined in options.", new Object[0]);
        }
        if (sentryOptions.getCacheDirPath() != null && (sentryOptions.getEnvelopeDiskCache() instanceof io.sentry.transport.g)) {
            int i10 = io.sentry.cache.c.f49021j;
            String cacheDirPath = sentryOptions.getCacheDirPath();
            int maxCacheItems = sentryOptions.getMaxCacheItems();
            if (cacheDirPath == null) {
                sentryOptions.getLogger().n(SentryLevel.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
                cVar = io.sentry.transport.g.f49566a;
            } else {
                cVar = new io.sentry.cache.c(sentryOptions, cacheDirPath, maxCacheItems);
            }
            sentryOptions.setEnvelopeDiskCache(cVar);
        }
        String profilingTracesDirPath = sentryOptions.getProfilingTracesDirPath();
        if ((sentryOptions.isProfilingEnabled() || sentryOptions.isContinuousProfilingEnabled()) && profilingTracesDirPath != null) {
            File file = new File(profilingTracesDirPath);
            file.mkdirs();
            try {
                sentryOptions.getExecutorService().submit(new A2.a(16, file));
            } catch (RejectedExecutionException e10) {
                sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e10);
            }
        }
        IModulesLoader modulesLoader = sentryOptions.getModulesLoader();
        if (!sentryOptions.isSendModules()) {
            sentryOptions.setModulesLoader(io.sentry.internal.modules.d.f49169a);
        } else if (modulesLoader instanceof io.sentry.internal.modules.d) {
            sentryOptions.setModulesLoader(new io.sentry.internal.modules.e(Arrays.asList(new io.sentry.internal.modules.b(sentryOptions.getLogger()), new io.sentry.internal.modules.e(sentryOptions.getLogger())), sentryOptions.getLogger()));
        }
        if (sentryOptions.getDebugMetaLoader() instanceof io.sentry.internal.debugmeta.a) {
            sentryOptions.setDebugMetaLoader(new io.sentry.internal.debugmeta.b(sentryOptions.getLogger()));
        }
        List<Properties> m = sentryOptions.getDebugMetaLoader().m();
        if (m != null) {
            if (sentryOptions.getBundleIds().isEmpty()) {
                Iterator it = m.iterator();
                while (it.hasNext()) {
                    String property = ((Properties) it.next()).getProperty("io.sentry.bundle-ids");
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "Bundle IDs found: %s", property);
                    if (property != null) {
                        for (String str : property.split(",", -1)) {
                            sentryOptions.addBundleId(str);
                        }
                    }
                }
            }
            if (sentryOptions.getProguardUuid() == null) {
                Iterator it2 = m.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    String property2 = ((Properties) it2.next()).getProperty("io.sentry.ProguardUuids");
                    if (property2 != null) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Proguard UUID found: %s", property2);
                        sentryOptions.setProguardUuid(property2);
                        break;
                    }
                }
            }
            Iterator it3 = m.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Properties properties = (Properties) it3.next();
                String property3 = properties.getProperty("io.sentry.build-tool");
                if (property3 != null) {
                    String property4 = properties.getProperty("io.sentry.build-tool-version");
                    if (property4 == null) {
                        property4 = SystemUtils.UNKNOWN;
                    }
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "Build tool found: %s, version %s", property3, property4);
                    C3850d1.d().b(property3, property4);
                }
            }
            for (Properties properties2 : m) {
                String property5 = properties2.getProperty("io.sentry.distribution.org-slug");
                String property6 = properties2.getProperty("io.sentry.distribution.project-slug");
                String property7 = properties2.getProperty("io.sentry.distribution.auth-token");
                String property8 = properties2.getProperty("io.sentry.distribution.build-configuration");
                String property9 = properties2.getProperty("io.sentry.distribution.install-groups-override");
                if (property5 != null || property6 != null || property7 != null || property8 != null || property9 != null) {
                    SentryOptions.DistributionOptions distribution = sentryOptions.getDistribution();
                    if (property5 != null && !property5.isEmpty() && distribution.orgSlug.isEmpty()) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Distribution org slug found: %s", property5);
                        distribution.orgSlug = property5;
                    }
                    if (property6 != null && !property6.isEmpty() && distribution.projectSlug.isEmpty()) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Distribution project slug found: %s", property6);
                        distribution.projectSlug = property6;
                    }
                    if (property7 != null && !property7.isEmpty() && distribution.orgAuthToken.isEmpty()) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Distribution org auth token found", new Object[0]);
                        distribution.orgAuthToken = property7;
                    }
                    if (property8 != null && !property8.isEmpty() && distribution.buildConfiguration == null) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Distribution build configuration found: %s", property8);
                        distribution.buildConfiguration = property8;
                    }
                    if (property9 != null && !property9.isEmpty() && distribution.installGroupsOverride == null) {
                        String[] split = property9.split(",", -1);
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : split) {
                            String trim = str2.trim();
                            if (!trim.isEmpty()) {
                                arrayList.add(trim);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Distribution install groups override found: %s", arrayList);
                            distribution.installGroupsOverride = arrayList;
                        }
                    }
                }
            }
        }
        if (sentryOptions.getThreadChecker() instanceof io.sentry.util.thread.a) {
            sentryOptions.setThreadChecker(io.sentry.util.thread.b.d());
        }
        if (sentryOptions.getPerformanceCollectors().isEmpty()) {
            sentryOptions.addPerformanceCollector(new D());
        }
        if (sentryOptions.isEnableBackpressureHandling() && !io.sentry.util.j.f49614a) {
            if (sentryOptions.getBackpressureMonitor() instanceof io.sentry.backpressure.b) {
                sentryOptions.setBackpressureMonitor(new io.sentry.backpressure.a(sentryOptions, ScopesAdapter.getInstance()));
            }
            sentryOptions.getBackpressureMonitor().start();
        }
        initJvmContinuousProfiling(sentryOptions);
        sentryOptions.getLogger().n(SentryLevel.INFO, "Continuous profiler is enabled %s mode: %s", Boolean.valueOf(sentryOptions.isContinuousProfilingEnabled()), sentryOptions.getProfileLifecycle());
    }

    private static void initFatalLogger(SentryOptions sentryOptions) {
        if (sentryOptions.getFatalLogger() instanceof C3846c0) {
            sentryOptions.setFatalLogger(new D1());
        }
    }

    private static void initForOpenTelemetryMaybe(SentryOptions sentryOptions) {
        boolean z5 = io.sentry.util.j.f49614a;
        if (!z5) {
            if (SentryOpenTelemetryMode.AUTO.equals(sentryOptions.getOpenTelemetryMode())) {
                C3846c0 c3846c0 = C3846c0.f49006a;
                if (io.sentry.util.g.i("io.sentry.opentelemetry.agent.AgentMarker", c3846c0)) {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENT", new Object[0]);
                    sentryOptions.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENT);
                } else if (io.sentry.util.g.i("io.sentry.opentelemetry.agent.AgentlessMarker", c3846c0)) {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS", new Object[0]);
                    sentryOptions.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENTLESS);
                } else if (io.sentry.util.g.i("io.sentry.opentelemetry.agent.AgentlessSpringMarker", c3846c0)) {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING", new Object[0]);
                    sentryOptions.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENTLESS_SPRING);
                }
            }
        }
        SentryOpenTelemetryMode sentryOpenTelemetryMode = SentryOpenTelemetryMode.OFF;
        if (sentryOpenTelemetryMode == sentryOptions.getOpenTelemetryMode()) {
            sentryOptions.setSpanFactory(new C3876o0(1));
        }
        initScopesStorage(sentryOptions);
        if (z5) {
            return;
        }
        SentryOpenTelemetryMode openTelemetryMode = sentryOptions.getOpenTelemetryMode();
        Iterator it = (sentryOpenTelemetryMode.equals(openTelemetryMode) ? Collections.EMPTY_LIST : io.sentry.util.o.a(openTelemetryMode)).iterator();
        while (it.hasNext()) {
            sentryOptions.addIgnoredSpanOrigin((String) it.next());
        }
    }

    private static void initJvmContinuousProfiling(SentryOptions sentryOptions) {
        if (!io.sentry.util.j.f49614a && sentryOptions.isContinuousProfilingEnabled() && (sentryOptions.getContinuousProfiler() instanceof Y)) {
            try {
                io.sentry.util.a.h(sentryOptions);
                ILogger logger = sentryOptions.getLogger();
                sentryOptions.getProfilingTracesHz();
                sentryOptions.getExecutorService();
                kc.d.E(logger);
                sentryOptions.getLogger().n(SentryLevel.WARNING, "Could not load profiler, profiling will be disabled. If you are using Spring or Spring Boot with the OTEL Agent profiler init will be retried.", new Object[0]);
            } catch (Exception e10) {
                sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to create default profiling traces directory", e10);
            }
            sentryOptions.getContinuousProfiler();
        } else {
            sentryOptions.getContinuousProfiler();
        }
        if (io.sentry.util.j.f49614a || !sentryOptions.isContinuousProfilingEnabled() || !(sentryOptions.getProfilerConverter() instanceof C3849d0)) {
            sentryOptions.getProfilerConverter();
            return;
        }
        kc.d.F();
        sentryOptions.getLogger().n(SentryLevel.WARNING, "Could not load profile converter. If you are using Spring or Spring Boot with the OTEL Agent, profile converter init will be retried.", new Object[0]);
        sentryOptions.getProfilerConverter();
    }

    private static void initLogger(SentryOptions sentryOptions) {
        if (sentryOptions.isDebug() && (sentryOptions.getLogger() instanceof C3846c0)) {
            sentryOptions.setLogger(new D1());
        }
    }

    private static void initScopesStorage(SentryOptions sentryOptions) {
        getScopesStorage().close();
        if (sentryOptions.getScopesStorageFactory() != null) {
            scopesStorage = sentryOptions.getScopesStorageFactory().create();
            scopesStorage.getClass();
        } else if (SentryOpenTelemetryMode.OFF == sentryOptions.getOpenTelemetryMode()) {
            scopesStorage = new C3873n();
        } else {
            scopesStorage = K0.c.w(new io.sentry.util.g(0));
        }
    }

    public static Boolean isCrashedLastRun() {
        return getCurrentScopes().isCrashedLastRun();
    }

    public static boolean isEnabled() {
        return getCurrentScopes().isEnabled();
    }

    public static boolean isHealthy() {
        return getCurrentScopes().isHealthy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$handleAppStartProfilingConfig$3(SentryOptions sentryOptions) {
        String cacheDirPathWithoutDsn = sentryOptions.getCacheDirPathWithoutDsn();
        if (cacheDirPathWithoutDsn != null) {
            File file = new File(cacheDirPathWithoutDsn);
            File file2 = new File(file, APP_START_PROFILING_CONFIG_FILE_NAME);
            try {
                io.sentry.util.a.f(file2);
                if (sentryOptions.isEnableAppStartProfiling() || sentryOptions.isStartProfilerOnAppStart()) {
                    if (!sentryOptions.isStartProfilerOnAppStart() && !sentryOptions.isTracingEnabled()) {
                        sentryOptions.getLogger().n(SentryLevel.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                        return;
                    }
                    if (!io.sentry.util.a.d(file)) {
                        sentryOptions.getLogger().n(SentryLevel.ERROR, "Failed to create cache dir %s", cacheDirPathWithoutDsn);
                        return;
                    }
                    if (file2.createNewFile()) {
                        G0 g02 = new G0(sentryOptions, sentryOptions.isEnableAppStartProfiling() ? sampleAppStartProfiling(sentryOptions) : new TracesSamplingDecision(Boolean.FALSE, null));
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, UTF_8));
                            try {
                                sentryOptions.getSerializer().b(g02, bufferedWriter);
                                bufferedWriter.close();
                                fileOutputStream.close();
                            } finally {
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th2) {
                sentryOptions.getLogger().j(SentryLevel.ERROR, "Unable to create app start profiling config file. ", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initConfigurations$5(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (file2.lastModified() < classCreationTimestamp - TimeUnit.MINUTES.toMillis(5L)) {
                io.sentry.util.a.f(file2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$notifyOptionsObservers$4(SentryOptions sentryOptions) {
        for (IOptionsObserver iOptionsObserver : sentryOptions.getOptionsObservers()) {
            iOptionsObserver.g(sentryOptions.getRelease());
            iOptionsObserver.e(sentryOptions.getProguardUuid());
            iOptionsObserver.f(sentryOptions.getSdkVersion());
            iOptionsObserver.b(sentryOptions.getDist());
            iOptionsObserver.d(sentryOptions.getEnvironment());
            iOptionsObserver.a(sentryOptions.getTags());
            iOptionsObserver.c(sentryOptions.getSessionReplay().getOnErrorSampleRate());
        }
        PersistingScopeObserver findPersistingScopeObserver = sentryOptions.findPersistingScopeObserver();
        if (findPersistingScopeObserver != null) {
            try {
                io.sentry.cache.tape.e eVar = (io.sentry.cache.tape.e) findPersistingScopeObserver.f49011b.a();
                eVar.clear();
                eVar.x0();
            } catch (IOException e10) {
                findPersistingScopeObserver.f49010a.getLogger().j(SentryLevel.ERROR, "Failed to clear breadcrumbs from file queue", e10);
            }
            findPersistingScopeObserver.i("user.json");
            findPersistingScopeObserver.i("level.json");
            findPersistingScopeObserver.i("request.json");
            findPersistingScopeObserver.i("fingerprint.json");
            findPersistingScopeObserver.i("contexts.json");
            findPersistingScopeObserver.i("extras.json");
            findPersistingScopeObserver.i("tags.json");
            findPersistingScopeObserver.i("trace.json");
            findPersistingScopeObserver.i("transaction.json");
        }
    }

    public static ILoggerApi logger() {
        return getCurrentScopes().logger();
    }

    public static IMetricsApi metrics() {
        return getCurrentScopes().metrics();
    }

    private static void movePreviousSession(SentryOptions sentryOptions) {
        try {
            sentryOptions.getExecutorService().submit(new Jl.d(1, sentryOptions));
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to move previous session.", th2);
        }
    }

    private static void notifyOptionsObservers(SentryOptions sentryOptions) {
        try {
            sentryOptions.getExecutorService().submit(new F0(sentryOptions, 1));
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to notify options observers.", th2);
        }
    }

    @Deprecated
    public static void popScope() {
        if (globalHubMode) {
            return;
        }
        getCurrentScopes().popScope();
    }

    private static boolean preInitConfigurations(SentryOptions sentryOptions) {
        if (sentryOptions.isEnableExternalConfiguration()) {
            sentryOptions.merge(ExternalOptions.a(jc.g.r(), sentryOptions.getLogger()));
        }
        String dsn = sentryOptions.getDsn();
        if (!sentryOptions.isEnabled() || (dsn != null && dsn.isEmpty())) {
            close();
            return false;
        }
        if (dsn == null) {
            throw new IllegalArgumentException("DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK.");
        }
        sentryOptions.retrieveParsedDsn();
        return true;
    }

    public static ISentryLifecycleToken pushIsolationScope() {
        return !globalHubMode ? getCurrentScopes().pushIsolationScope() : C3861h0.f49119a;
    }

    public static ISentryLifecycleToken pushScope() {
        return !globalHubMode ? getCurrentScopes().pushScope() : C3861h0.f49119a;
    }

    public static void removeAttribute(String str) {
        getCurrentScopes().removeAttribute(str);
    }

    public static void removeExtra(String str) {
        getCurrentScopes().removeExtra(str);
    }

    public static void removeTag(String str) {
        getCurrentScopes().removeTag(str);
    }

    public static IReplayApi replay() {
        return getCurrentScopes().getScope().getOptions().getReplayController();
    }

    public static void reportFullyDisplayed() {
        getCurrentScopes().reportFullyDisplayed();
    }

    private static TracesSamplingDecision sampleAppStartProfiling(SentryOptions sentryOptions) {
        return sentryOptions.getInternalTracesSampler().a(new SamplingContext(new TransactionContext("app.launch", "profile"), Double.valueOf(io.sentry.util.n.a().c())));
    }

    public static void setAttribute(String str, Object obj) {
        getCurrentScopes().setAttribute(str, obj);
    }

    public static void setAttributes(SentryAttributes sentryAttributes) {
        getCurrentScopes().setAttributes(sentryAttributes);
    }

    @Deprecated
    public static ISentryLifecycleToken setCurrentHub(IHub iHub) {
        return setCurrentScopes(iHub);
    }

    public static ISentryLifecycleToken setCurrentScopes(IScopes iScopes) {
        return getScopesStorage().a(iScopes);
    }

    public static void setExtra(String str, String str2) {
        getCurrentScopes().setExtra(str, str2);
    }

    public static void setFingerprint(List<String> list) {
        getCurrentScopes().setFingerprint(list);
    }

    public static void setLevel(SentryLevel sentryLevel) {
        getCurrentScopes().setLevel(sentryLevel);
    }

    public static void setTag(String str, String str2) {
        getCurrentScopes().setTag(str, str2);
    }

    public static void setTransaction(String str) {
        getCurrentScopes().setTransaction(str);
    }

    public static void setUser(User user) {
        getCurrentScopes().setUser(user);
    }

    @Deprecated
    public static void showUserFeedbackDialog() {
        feedback().b();
    }

    public static void startProfiler() {
        getCurrentScopes().startProfiler();
    }

    public static void startSession() {
        getCurrentScopes().startSession();
    }

    public static ITransaction startTransaction(String str, String str2) {
        return getCurrentScopes().startTransaction(str, str2);
    }

    public static void stopProfiler() {
        getCurrentScopes().stopProfiler();
    }

    public static void withIsolationScope(ScopeCallback scopeCallback) {
        getCurrentScopes().withIsolationScope(scopeCallback);
    }

    public static void withScope(ScopeCallback scopeCallback) {
        getCurrentScopes().withScope(scopeCallback);
    }

    public static void addBreadcrumb(Breadcrumb breadcrumb) {
        getCurrentScopes().addBreadcrumb(breadcrumb);
    }

    public static SentryId captureEvent(SentryEvent sentryEvent, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureEvent(sentryEvent, scopeCallback);
    }

    public static SentryId captureException(Throwable th2, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureException(th2, scopeCallback);
    }

    @Deprecated
    public static SentryId captureFeedback(Feedback feedback, Hint hint) {
        return feedback().g(feedback, hint);
    }

    public static SentryId captureMessage(String str, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureMessage(str, scopeCallback);
    }

    public static void configureScope(ScopeType scopeType, ScopeCallback scopeCallback) {
        getCurrentScopes().configureScope(scopeType, scopeCallback);
    }

    public static IScopes getCurrentScopes(boolean z5) {
        if (globalHubMode) {
            return rootScopes;
        }
        IScopes iScopes = getScopesStorage().get();
        if (iScopes != null && !iScopes.isNoOp()) {
            return iScopes;
        }
        if (!z5) {
            return C3858g0.f49116b;
        }
        IScopes forkedScopes = rootScopes.forkedScopes("getCurrentScopes");
        getScopesStorage().a(forkedScopes);
        return forkedScopes;
    }

    public static void init(String str) {
        init(new bh.l(str, 17));
    }

    public static void setAttribute(SentryAttribute sentryAttribute) {
        getCurrentScopes().setAttribute(sentryAttribute);
    }

    @Deprecated
    public static void showUserFeedbackDialog(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        feedback().f(optionsConfigurator);
    }

    public static ITransaction startTransaction(String str, String str2, TransactionOptions transactionOptions) {
        return getCurrentScopes().startTransaction(str, str2, transactionOptions);
    }

    public static void addBreadcrumb(String str) {
        getCurrentScopes().addBreadcrumb(str);
    }

    public static SentryId captureEvent(SentryEvent sentryEvent, Hint hint) {
        return getCurrentScopes().captureEvent(sentryEvent, hint);
    }

    public static SentryId captureException(Throwable th2, Hint hint) {
        return getCurrentScopes().captureException(th2, hint);
    }

    @Deprecated
    public static SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return feedback().d(feedback, hint, scopeCallback);
    }

    public static SentryId captureMessage(String str, SentryLevel sentryLevel) {
        return getCurrentScopes().captureMessage(str, sentryLevel);
    }

    public static <T extends SentryOptions> void init(OptionsContainer optionsContainer, OptionsConfiguration<T> optionsConfiguration) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        init(optionsContainer, optionsConfiguration, false);
    }

    @Deprecated
    public static void showUserFeedbackDialog(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        feedback().c(sentryId, optionsConfigurator);
    }

    public static ITransaction startTransaction(String str, String str2, String str3, TransactionOptions transactionOptions) {
        ITransaction startTransaction = getCurrentScopes().startTransaction(str, str2, transactionOptions);
        startTransaction.f(str3);
        return startTransaction;
    }

    public static void addBreadcrumb(String str, String str2) {
        getCurrentScopes().addBreadcrumb(str, str2);
    }

    public static SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureEvent(sentryEvent, hint, scopeCallback);
    }

    public static SentryId captureException(Throwable th2, Hint hint, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureException(th2, hint, scopeCallback);
    }

    public static SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureMessage(str, sentryLevel, scopeCallback);
    }

    public static <T extends SentryOptions> void init(OptionsContainer optionsContainer, OptionsConfiguration<T> optionsConfiguration, boolean z5) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        SentryOptions sentryOptions = (SentryOptions) optionsContainer.a();
        applyOptionsConfiguration(optionsConfiguration, sentryOptions);
        init(sentryOptions, z5);
    }

    public static ITransaction startTransaction(TransactionContext transactionContext) {
        return getCurrentScopes().startTransaction(transactionContext);
    }

    public static ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return getCurrentScopes().startTransaction(transactionContext, transactionOptions);
    }

    public static void init(OptionsConfiguration<SentryOptions> optionsConfiguration) {
        init(optionsConfiguration, false);
    }

    public static void init(OptionsConfiguration<SentryOptions> optionsConfiguration, boolean z5) {
        SentryOptions sentryOptions = new SentryOptions();
        applyOptionsConfiguration(optionsConfiguration, sentryOptions);
        init(sentryOptions, z5);
    }

    public static void init(SentryOptions sentryOptions) {
        init(sentryOptions, false);
    }

    private static void init(SentryOptions sentryOptions, boolean z5) {
        AutoClosableReentrantLock autoClosableReentrantLock = lock;
        autoClosableReentrantLock.a();
        try {
            if (!sentryOptions.getClass().getName().equals("io.sentry.android.core.SentryAndroidOptions") && io.sentry.util.j.f49614a) {
                throw new IllegalArgumentException("You are running Android. Please, use SentryAndroid.init. ".concat(sentryOptions.getClass().getName()));
            }
            if (!preInitConfigurations(sentryOptions)) {
                autoClosableReentrantLock.close();
                return;
            }
            Boolean isGlobalHubMode = sentryOptions.isGlobalHubMode();
            if (isGlobalHubMode != null) {
                z5 = isGlobalHubMode.booleanValue();
            }
            sentryOptions.getLogger().n(SentryLevel.INFO, "GlobalHubMode: '%s'", String.valueOf(z5));
            globalHubMode = z5;
            initFatalLogger(sentryOptions);
            IScope iScope = globalScope;
            if (io.sentry.util.a.r(iScope.getOptions(), sentryOptions, isEnabled())) {
                if (isEnabled()) {
                    sentryOptions.getLogger().n(SentryLevel.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
                }
                sentryOptions.activate();
                getCurrentScopes().close(true);
                iScope.replaceOptions(sentryOptions);
                rootScopes = new D0(new Scope(sentryOptions), new Scope(sentryOptions), iScope, null);
                initLogger(sentryOptions);
                initForOpenTelemetryMaybe(sentryOptions);
                getScopesStorage().a(rootScopes);
                initConfigurations(sentryOptions);
                iScope.bindClient(new L0(sentryOptions));
                if (sentryOptions.getExecutorService().isClosed()) {
                    sentryOptions.setExecutorService(new Y0(sentryOptions));
                }
                if (sentryOptions.getTimerExecutorService().isClosed()) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    sentryOptions.setTimerExecutorService(new Y0(sentryOptions, 0));
                }
                try {
                    sentryOptions.getExecutorService().submit(new F0(sentryOptions, 2));
                } catch (RejectedExecutionException e10) {
                    sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e10);
                }
                movePreviousSession(sentryOptions);
                for (Integration integration : sentryOptions.getIntegrations()) {
                    try {
                        integration.register(ScopesAdapter.getInstance(), sentryOptions);
                    } catch (Throwable th2) {
                        sentryOptions.getLogger().j(SentryLevel.WARNING, "Failed to register the integration " + integration.getClass().getName(), th2);
                    }
                }
                notifyOptionsObservers(sentryOptions);
                finalizePreviousSession(sentryOptions, ScopesAdapter.getInstance());
                handleAppStartProfilingConfig(sentryOptions, sentryOptions.getExecutorService());
                ILogger logger = sentryOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                logger.n(sentryLevel, "Using openTelemetryMode %s", sentryOptions.getOpenTelemetryMode());
                sentryOptions.getLogger().n(sentryLevel, "Using span factory %s", sentryOptions.getSpanFactory().getClass().getName());
                sentryOptions.getLogger().n(sentryLevel, "Using scopes storage %s", scopesStorage.getClass().getName());
            } else {
                sentryOptions.getLogger().n(SentryLevel.WARNING, "This init call has been ignored due to priority being too low.", new Object[0]);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
