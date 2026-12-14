package io.sentry.android.core;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import com.google.firebase.messaging.ExecutorC2638h;
import i1.C3642E;
import io.sentry.ILogger;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import java.io.File;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final ILogger f48560a;

    /* renamed from: b, reason: collision with root package name */
    public final ISentryExecutorService f48561b;

    /* renamed from: c, reason: collision with root package name */
    public final ProfilingManager f48562c;

    /* renamed from: d, reason: collision with root package name */
    public final CancellationSignal f48563d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f48564e;

    /* renamed from: f, reason: collision with root package name */
    public volatile ProfilingResult f48565f;

    /* renamed from: g, reason: collision with root package name */
    public Consumer f48566g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f48567h;

    public k0(Context context, ILogger iLogger, ISentryExecutorService iSentryExecutorService) {
        ProfilingManager c2 = C3642E.c(context.getSystemService("profiling"));
        this.f48563d = new CancellationSignal();
        this.f48564e = new Object();
        this.f48565f = null;
        this.f48566g = null;
        this.f48567h = false;
        this.f48560a = iLogger;
        this.f48561b = iSentryExecutorService;
        this.f48562c = c2;
    }

    public static String a(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 5 ? i10 != 7 ? i10 != 8 ? "UNKNOWN_ERROR_CODE" : "ERROR_UNKNOWN" : "ERROR_FAILED_INVALID_REQUEST" : "ERROR_FAILED_POST_PROCESSING" : "ERROR_FAILED_PROFILING_IN_PROGRESS" : "ERROR_FAILED_RATE_LIMIT_PROCESS" : "ERROR_FAILED_RATE_LIMIT_SYSTEM";
    }

    public final File b(ProfilingResult profilingResult) {
        int errorCode = profilingResult.getErrorCode();
        ILogger iLogger = this.f48560a;
        if (errorCode != 0) {
            if (errorCode == 1 || errorCode == 2) {
                iLogger.n(SentryLevel.INFO, "Perfetto profiling failed: %s. To disable during development run: adb shell device_config put profiling_testing rate_limiter.disabled true", a(errorCode));
            } else {
                iLogger.n(SentryLevel.WARNING, "Perfetto profiling failed with %s (error code %d): %s. See https://developer.android.com/reference/android/os/ProfilingResult", a(errorCode), Integer.valueOf(errorCode), profilingResult.getErrorMessage());
            }
            return null;
        }
        String resultFilePath = profilingResult.getResultFilePath();
        if (resultFilePath == null) {
            iLogger.n(SentryLevel.WARNING, "Perfetto profiling result file path is null.", new Object[0]);
            return null;
        }
        File file = new File(resultFilePath);
        if (file.exists() && file.length() != 0) {
            return file;
        }
        iLogger.n(SentryLevel.WARNING, "Perfetto trace file does not exist or is empty.", new Object[0]);
        return null;
    }

    public final boolean c() {
        if (this.f48567h) {
            this.f48560a.n(SentryLevel.WARNING, "PerfettoProfiler was already started.", new Object[0]);
            return false;
        }
        this.f48567h = true;
        if (this.f48562c == null) {
            this.f48560a.n(SentryLevel.WARNING, "ProfilingManager is not available.", new Object[0]);
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_DURATION_MS", (int) 60000);
        bundle.putInt("KEY_FREQUENCY_HZ", 101);
        try {
            this.f48562c.requestProfiling(3, bundle, "sentry-profiling", this.f48563d, new ExecutorC2638h(0), new Consumer() { // from class: io.sentry.android.core.j0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    k0 k0Var = k0.this;
                    ProfilingResult profilingResult = (ProfilingResult) obj;
                    k0Var.f48560a.n(SentryLevel.DEBUG, "Perfetto ProfilingResult received: errorCode=%d, filePath=%s", Integer.valueOf(profilingResult.getErrorCode()), profilingResult.getResultFilePath());
                    synchronized (k0Var.f48564e) {
                        try {
                            k0Var.f48565f = profilingResult;
                            Consumer consumer = k0Var.f48566g;
                            if (consumer != null) {
                                consumer.accept(k0Var.b(profilingResult));
                                k0Var.f48566g = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            });
            return true;
        } catch (Throwable th2) {
            this.f48560a.j(SentryLevel.ERROR, "Failed to request Profiling.", th2);
            return false;
        }
    }
}
