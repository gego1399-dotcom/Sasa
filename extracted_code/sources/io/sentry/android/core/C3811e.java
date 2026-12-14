package io.sentry.android.core;

import io.sentry.ISpan;
import io.sentry.N0;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.android.core.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C3811e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityLifecycleIntegration f48347a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ISpan f48348b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ISpan f48349c;

    public /* synthetic */ C3811e(ActivityLifecycleIntegration activityLifecycleIntegration, ISpan iSpan, ISpan iSpan2) {
        this.f48347a = activityLifecycleIntegration;
        this.f48348b = iSpan;
        this.f48349c = iSpan2;
    }

    public final void a() {
        ISpan iSpan = this.f48348b;
        int i10 = ActivityLifecycleIntegration.f48086w;
        ActivityLifecycleIntegration activityLifecycleIntegration = this.f48347a;
        Future future = activityLifecycleIntegration.f48100p;
        if (future != null) {
            future.cancel(false);
            activityLifecycleIntegration.f48100p = null;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = activityLifecycleIntegration.u;
        autoClosableReentrantLock.a();
        try {
            if (!iSpan.c()) {
                activityLifecycleIntegration.f48104t = true;
                autoClosableReentrantLock.close();
                return;
            }
            SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f48090d;
            ISpan iSpan2 = this.f48349c;
            if (sentryAndroidOptions != null) {
                N0 a2 = sentryAndroidOptions.getDateProvider().a();
                iSpan2.q("time_to_full_display", Long.valueOf(TimeUnit.NANOSECONDS.toMillis(a2.b(iSpan2.u()))), io.sentry.T.MILLISECOND);
                ActivityLifecycleIntegration.d(iSpan2, a2, null);
            } else if (!iSpan2.c()) {
                iSpan2.finish();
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
