package io.sentry.android.core;

import com.google.android.recaptcha.internal.I7;
import io.sentry.ITransaction;
import io.sentry.Instrumenter;
import io.sentry.TracesSamplingDecision;
import io.sentry.l1;

/* renamed from: io.sentry.android.core.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3809d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityLifecycleIntegration f48340a;

    public /* synthetic */ C3809d(ActivityLifecycleIntegration activityLifecycleIntegration) {
        this.f48340a = activityLifecycleIntegration;
    }

    public I7 a() {
        SentryAndroidOptions sentryAndroidOptions;
        ActivityLifecycleIntegration activityLifecycleIntegration = this.f48340a;
        if (activityLifecycleIntegration.f48089c != null && (sentryAndroidOptions = activityLifecycleIntegration.f48090d) != null && activityLifecycleIntegration.f48091e && sentryAndroidOptions.isEnableStandaloneAppStartTracing()) {
            io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
            l1 c4 = (c2.f48605d.e() ? c2.f48605d : c2.f48606e).c();
            if (c4 != null) {
                TracesSamplingDecision tracesSamplingDecision = c2.f48612k;
                c2.f48612k = null;
                ITransaction a2 = activityLifecycleIntegration.a(c4, tracesSamplingDecision, true);
                A6.c cVar = new A6.c(6);
                cVar.E("auto.ui.activity");
                return new I7(a2, a2.h("app.start.extended", "Extended App Start", AbstractC3820j.a(), Instrumenter.SENTRY, cVar));
            }
        }
        return null;
    }
}
