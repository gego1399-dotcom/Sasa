package io.sentry.android.core.internal.util;

import android.os.Handler;
import android.view.Window;
import io.sentry.SentryLevel;

/* loaded from: classes4.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48546a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SentryFrameMetricsCollector f48547b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Window f48548c;

    public /* synthetic */ m(SentryFrameMetricsCollector sentryFrameMetricsCollector, Window window, int i10) {
        this.f48546a = i10;
        this.f48547b = sentryFrameMetricsCollector;
        this.f48548c = window;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48546a) {
            case 0:
                SentryFrameMetricsCollector sentryFrameMetricsCollector = this.f48547b;
                Window window = this.f48548c;
                if (sentryFrameMetricsCollector.f48488b.add(window)) {
                    try {
                        e eVar = sentryFrameMetricsCollector.f48495i;
                        o oVar = sentryFrameMetricsCollector.f48496j;
                        Handler handler = sentryFrameMetricsCollector.f48490d;
                        eVar.getClass();
                        if (oVar != null) {
                            window.addOnFrameMetricsAvailableListener(oVar, handler);
                            break;
                        } else {
                            break;
                        }
                    } catch (Throwable th2) {
                        sentryFrameMetricsCollector.f48489c.j(SentryLevel.ERROR, "Failed to add frameMetricsAvailableListener", th2);
                        return;
                    }
                }
                break;
            default:
                SentryFrameMetricsCollector sentryFrameMetricsCollector2 = this.f48547b;
                Window window2 = this.f48548c;
                int i10 = SentryFrameMetricsCollector.f48486r;
                try {
                    if (sentryFrameMetricsCollector2.f48488b.remove(window2)) {
                        e eVar2 = sentryFrameMetricsCollector2.f48495i;
                        o oVar2 = sentryFrameMetricsCollector2.f48496j;
                        eVar2.getClass();
                        if (oVar2 != null) {
                            window2.removeOnFrameMetricsAvailableListener(oVar2);
                            break;
                        } else {
                            break;
                        }
                    }
                } catch (Throwable th3) {
                    sentryFrameMetricsCollector2.f48489c.j(SentryLevel.ERROR, "Failed to remove frameMetricsAvailableListener", th3);
                }
                break;
        }
    }
}
