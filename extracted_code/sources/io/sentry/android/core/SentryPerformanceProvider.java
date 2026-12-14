package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.C3898z0;
import io.sentry.JsonObjectReader;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSampler;
import io.sentry.TracesSamplingDecision;
import io.sentry.Y0;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;

/* loaded from: classes.dex */
public final class SentryPerformanceProvider extends T {

    /* renamed from: e, reason: collision with root package name */
    public static final long f48229e = SystemClock.uptimeMillis();

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f48230f = 0;

    /* renamed from: b, reason: collision with root package name */
    public Application f48231b;

    /* renamed from: c, reason: collision with root package name */
    public final C3830u f48232c;

    /* renamed from: d, reason: collision with root package name */
    public final N f48233d;

    public SentryPerformanceProvider() {
        C3830u c3830u = new C3830u(3);
        this.f48232c = c3830u;
        this.f48233d = new N(c3830u);
    }

    public final void a(Context context, io.sentry.G0 g02, io.sentry.android.core.performance.h hVar) {
        boolean z5 = g02.f47834i;
        C3830u c3830u = this.f48232c;
        if (!z5) {
            c3830u.n(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        C3817h c3817h = new C3817h(this.f48233d, new SentryFrameMetricsCollector(context.getApplicationContext(), c3830u, this.f48233d), c3830u, g02.f47830e, g02.f47833h, new Va.j(28, new Y0()));
        hVar.f48610i = null;
        hVar.f48611j = c3817h;
        c3830u.n(SentryLevel.DEBUG, "App start continuous profiling started.", new Object[0]);
        SentryOptions empty = SentryOptions.empty();
        empty.setProfileSessionSampleRate(Double.valueOf(g02.f47834i ? 1.0d : 0.0d));
        c3817h.a(g02.m, new TracesSampler(empty));
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryPerformanceProvider.class.getName().equals(providerInfo.authority)) {
            throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
        }
        super.attachInfo(context, providerInfo);
    }

    public final void b(Context context, io.sentry.G0 g02, io.sentry.android.core.performance.h hVar) {
        boolean z5 = g02.f47828c;
        TracesSamplingDecision tracesSamplingDecision = new TracesSamplingDecision(Boolean.valueOf(z5), g02.f47829d, null, Boolean.valueOf(g02.f47826a), g02.f47827b);
        hVar.f48612k = tracesSamplingDecision;
        boolean booleanValue = tracesSamplingDecision.f48015d.booleanValue();
        C3830u c3830u = this.f48232c;
        if (!booleanValue || !z5) {
            c3830u.n(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        Y0 y02 = new Y0();
        C3832w c3832w = new C3832w(context, this.f48233d, new SentryFrameMetricsCollector(context, c3830u, this.f48233d), c3830u, g02.f47830e, g02.f47831f, g02.f47833h, new Va.j(28, y02));
        hVar.f48611j = null;
        hVar.f48610i = c3832w;
        c3830u.n(SentryLevel.DEBUG, "App start profiling started.", new Object[0]);
        c3832w.start();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedReader, java.io.Reader] */
    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        io.sentry.G0 g02;
        JsonObjectReader jsonObjectReader;
        io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
        Context context = getContext();
        c2.f48606e.g(f48229e);
        this.f48233d.getClass();
        c2.f48605d.g(Process.getStartUptimeMillis());
        if (context instanceof Application) {
            this.f48231b = (Application) context;
        }
        Application application = this.f48231b;
        if (application != null) {
            c2.f(application);
        }
        Context context2 = getContext();
        C3830u c3830u = this.f48232c;
        if (context2 == null) {
            c3830u.n(SentryLevel.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return true;
        }
        File file = new File(new File(context2.getCacheDir(), "sentry"), Sentry.APP_START_PROFILING_CONFIG_FILE_NAME);
        if (!file.exists() || (r4 = file.canRead()) == 0) {
            return true;
        }
        try {
            try {
                ?? canRead = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    jsonObjectReader = new JsonObjectReader(canRead);
                } catch (Exception e10) {
                    c3830u.j(SentryLevel.ERROR, "Error when deserializing", e10);
                    g02 = null;
                }
                try {
                    g02 = C3898z0.a(jsonObjectReader, c3830u);
                    jsonObjectReader.close();
                    if (g02 == null) {
                        c3830u.n(SentryLevel.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
                    } else if (Build.VERSION.SDK_INT >= 35) {
                        c3830u.n(SentryLevel.DEBUG, "Device is API 35+. Skipping legacy app-start profiling — Perfetto ProfilingManager will be initialized after Sentry.init().", new Object[0]);
                    } else if (!g02.f47837l) {
                        c3830u.n(SentryLevel.WARNING, "enableLegacyProfiling is disabled and device is below API 35. App start profiling will not start.", new Object[0]);
                    } else if (g02.f47832g && g02.f47836k) {
                        a(context2, g02, c2);
                    } else if (!g02.f47831f) {
                        c3830u.n(SentryLevel.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
                    } else if (g02.f47835j) {
                        b(context2, g02, c2);
                    }
                    canRead.close();
                    return true;
                } catch (Throwable th2) {
                    try {
                        jsonObjectReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } finally {
            }
        } catch (FileNotFoundException e11) {
            c3830u.j(SentryLevel.ERROR, "App start profiling config file not found. ", e11);
            return true;
        } catch (Throwable th4) {
            c3830u.j(SentryLevel.ERROR, "Error reading app start profiling config file. ", th4);
            return true;
        }
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        AutoClosableReentrantLock autoClosableReentrantLock = io.sentry.android.core.performance.h.f48599A;
        autoClosableReentrantLock.a();
        try {
            C3832w c3832w = io.sentry.android.core.performance.h.c().f48610i;
            if (c3832w != null) {
                c3832w.close();
            }
            C3817h c3817h = io.sentry.android.core.performance.h.c().f48611j;
            if (c3817h != null) {
                c3817h.close(true);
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
    }
}
