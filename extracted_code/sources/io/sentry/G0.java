package io.sentry;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class G0 implements P {

    /* renamed from: a, reason: collision with root package name */
    public boolean f47826a;

    /* renamed from: b, reason: collision with root package name */
    public Double f47827b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f47828c;

    /* renamed from: d, reason: collision with root package name */
    public Double f47829d;

    /* renamed from: e, reason: collision with root package name */
    public String f47830e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f47831f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f47832g;

    /* renamed from: h, reason: collision with root package name */
    public int f47833h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f47834i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f47835j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f47836k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f47837l;
    public ProfileLifecycle m;
    public ConcurrentHashMap n;

    public G0(SentryOptions sentryOptions, TracesSamplingDecision tracesSamplingDecision) {
        this.f47828c = tracesSamplingDecision.f48012a.booleanValue();
        this.f47829d = tracesSamplingDecision.f48013b;
        this.f47826a = tracesSamplingDecision.f48015d.booleanValue();
        this.f47827b = tracesSamplingDecision.f48016e;
        this.f47834i = sentryOptions.getInternalTracesSampler().b(io.sentry.util.n.a().c());
        this.f47830e = sentryOptions.getProfilingTracesDirPath();
        this.f47831f = sentryOptions.isProfilingEnabled();
        this.f47832g = sentryOptions.isContinuousProfilingEnabled();
        this.m = sentryOptions.getProfileLifecycle();
        this.f47833h = sentryOptions.getProfilingTracesHz();
        this.f47835j = sentryOptions.isEnableAppStartProfiling();
        this.f47836k = sentryOptions.isStartProfilerOnAppStart();
        this.f47837l = sentryOptions.isEnableLegacyProfiling();
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("profile_sampled").I(iLogger, Boolean.valueOf(this.f47826a));
        objectWriter.q("profile_sample_rate").I(iLogger, this.f47827b);
        objectWriter.q("continuous_profile_sampled").I(iLogger, Boolean.valueOf(this.f47834i));
        objectWriter.q("trace_sampled").I(iLogger, Boolean.valueOf(this.f47828c));
        objectWriter.q("trace_sample_rate").I(iLogger, this.f47829d);
        objectWriter.q("profiling_traces_dir_path").I(iLogger, this.f47830e);
        objectWriter.q("is_profiling_enabled").I(iLogger, Boolean.valueOf(this.f47831f));
        objectWriter.q("is_continuous_profiling_enabled").I(iLogger, Boolean.valueOf(this.f47832g));
        objectWriter.q("profile_lifecycle").I(iLogger, this.m.name());
        objectWriter.q("profiling_traces_hz").I(iLogger, Integer.valueOf(this.f47833h));
        objectWriter.q("is_enable_app_start_profiling").I(iLogger, Boolean.valueOf(this.f47835j));
        objectWriter.q("is_start_profiler_on_app_start").I(iLogger, Boolean.valueOf(this.f47836k));
        objectWriter.q("enable_legacy_profiling").I(iLogger, Boolean.valueOf(this.f47837l));
        ConcurrentHashMap concurrentHashMap = this.n;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                Rh.C.z(this.n, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
