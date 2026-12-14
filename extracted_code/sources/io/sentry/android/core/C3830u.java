package io.sentry.android.core;

import android.net.TrafficStats;
import android.util.Log;
import io.sentry.ILogger;
import io.sentry.ISocketTagger;
import io.sentry.L0;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.logger.ILoggerBatchProcessorFactory;
import io.sentry.metrics.IMetricsBatchProcessorFactory;
import java.util.List;
import java.util.Set;

/* renamed from: io.sentry.android.core.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3830u implements ISocketTagger, IDebugImagesLoader, ILogger, ILoggerBatchProcessorFactory, IMetricsBatchProcessorFactory {

    /* renamed from: b, reason: collision with root package name */
    public static final C3830u f48653b = new C3830u(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C3830u f48654c = new C3830u(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48655a;

    public /* synthetic */ C3830u(int i10) {
        this.f48655a = i10;
    }

    @Override // io.sentry.logger.ILoggerBatchProcessorFactory
    public io.sentry.logger.a a(SentryOptions sentryOptions, L0 l02) {
        return new C3822l(sentryOptions, l02);
    }

    @Override // io.sentry.android.core.IDebugImagesLoader
    public Set b(Set set) {
        return null;
    }

    @Override // io.sentry.android.core.IDebugImagesLoader
    public List c() {
        return null;
    }

    @Override // io.sentry.ISocketTagger
    public void d() {
        TrafficStats.clearThreadStatsTag();
    }

    @Override // io.sentry.ISocketTagger
    public void e() {
        TrafficStats.setThreadStatsTag(61441);
    }

    @Override // io.sentry.ILogger
    public void h(SentryLevel sentryLevel, Throwable th2, String str, Object... objArr) {
        switch (this.f48655a) {
            case 2:
                if (objArr.length != 0) {
                    j(sentryLevel, String.format(str, objArr), th2);
                    break;
                } else {
                    j(sentryLevel, str, th2);
                    break;
                }
            default:
                if (objArr.length != 0) {
                    j(sentryLevel, String.format(str, objArr), th2);
                    break;
                } else {
                    j(sentryLevel, str, th2);
                    break;
                }
        }
    }

    @Override // io.sentry.ILogger
    public void j(SentryLevel sentryLevel, String str, Throwable th2) {
        switch (this.f48655a) {
            case 2:
                Log.wtf("Sentry", str, th2);
                break;
            default:
                int i10 = AbstractC3821k.f48559a[sentryLevel.ordinal()];
                if (i10 == 2) {
                    Log.w("Sentry", str, th2);
                    break;
                } else if (i10 == 3) {
                    Log.e("Sentry", str, th2);
                    break;
                } else if (i10 == 4) {
                    Log.wtf("Sentry", str, th2);
                    break;
                }
                break;
        }
    }

    @Override // io.sentry.ILogger
    public void n(SentryLevel sentryLevel, String str, Object... objArr) {
        switch (this.f48655a) {
            case 2:
                if (objArr.length != 0) {
                    Log.println(7, "Sentry", String.format(str, objArr));
                    break;
                } else {
                    Log.println(7, "Sentry", str);
                    break;
                }
            default:
                int i10 = 5;
                if (objArr.length != 0) {
                    int i11 = AbstractC3821k.f48559a[sentryLevel.ordinal()];
                    if (i11 == 1) {
                        i10 = 4;
                    } else if (i11 != 2) {
                        i10 = i11 != 4 ? 3 : 7;
                    }
                    Log.println(i10, "Sentry", String.format(str, objArr));
                    break;
                } else {
                    int i12 = AbstractC3821k.f48559a[sentryLevel.ordinal()];
                    if (i12 == 1) {
                        i10 = 4;
                    } else if (i12 != 2) {
                        i10 = i12 != 4 ? 3 : 7;
                    }
                    Log.println(i10, "Sentry", str);
                    break;
                }
        }
    }

    @Override // io.sentry.ILogger
    public boolean o(SentryLevel sentryLevel) {
        switch (this.f48655a) {
        }
        return true;
    }

    @Override // io.sentry.metrics.IMetricsBatchProcessorFactory
    /* renamed from: a, reason: collision with other method in class */
    public io.sentry.metrics.a mo57a(SentryOptions sentryOptions, L0 l02) {
        C3824n c3824n = new C3824n(sentryOptions, l02);
        G.f48163e.a(c3824n);
        return c3824n;
    }
}
