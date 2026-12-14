package io.sentry.android.core;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;

/* loaded from: classes.dex */
public final /* synthetic */ class n0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48573a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IScopes f48574b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SentryAndroidOptions f48575c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48576d;

    public /* synthetic */ n0(SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration, SentryAndroidOptions sentryAndroidOptions, IScopes iScopes) {
        this.f48576d = sendCachedEnvelopeIntegration;
        this.f48575c = sentryAndroidOptions;
        this.f48574b = iScopes;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48573a) {
            case 0:
                SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration = (SendCachedEnvelopeIntegration) this.f48576d;
                SentryAndroidOptions sentryAndroidOptions = this.f48575c;
                IScopes iScopes = this.f48574b;
                try {
                    if (sendCachedEnvelopeIntegration.f48227i.get()) {
                        sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                        return;
                    }
                    if (!sendCachedEnvelopeIntegration.f48226h.getAndSet(true)) {
                        IConnectionStatusProvider connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                        sendCachedEnvelopeIntegration.f48222d = connectionStatusProvider;
                        connectionStatusProvider.N1(sendCachedEnvelopeIntegration);
                        sendCachedEnvelopeIntegration.f48225g = sendCachedEnvelopeIntegration.f48219a.a(iScopes, sentryAndroidOptions);
                    }
                    IConnectionStatusProvider iConnectionStatusProvider = sendCachedEnvelopeIntegration.f48222d;
                    if (iConnectionStatusProvider != null && iConnectionStatusProvider.v0() == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                        sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                        return;
                    }
                    RateLimiter rateLimiter = iScopes.getRateLimiter();
                    if (rateLimiter != null && rateLimiter.b(DataCategory.All)) {
                        sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                        return;
                    }
                    dg.M m = sendCachedEnvelopeIntegration.f48225g;
                    if (m == null) {
                        sentryAndroidOptions.getLogger().n(SentryLevel.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
                        return;
                    } else {
                        m.a();
                        return;
                    }
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed trying to send cached events.", th2);
                    return;
                }
            default:
                SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = (SystemEventsBreadcrumbsIntegration) this.f48576d;
                IScopes iScopes2 = this.f48574b;
                SentryAndroidOptions sentryAndroidOptions2 = this.f48575c;
                AutoClosableReentrantLock autoClosableReentrantLock = systemEventsBreadcrumbsIntegration.f48244k;
                autoClosableReentrantLock.a();
                try {
                    if (!systemEventsBreadcrumbsIntegration.f48239f && !systemEventsBreadcrumbsIntegration.f48240g && systemEventsBreadcrumbsIntegration.f48235b == null) {
                        systemEventsBreadcrumbsIntegration.f48235b = new F0(systemEventsBreadcrumbsIntegration, iScopes2, sentryAndroidOptions2);
                        if (systemEventsBreadcrumbsIntegration.f48241h == null) {
                            systemEventsBreadcrumbsIntegration.f48241h = new IntentFilter();
                            for (String str : systemEventsBreadcrumbsIntegration.f48238e) {
                                systemEventsBreadcrumbsIntegration.f48241h.addAction(str);
                            }
                        }
                        if (systemEventsBreadcrumbsIntegration.f48242i == null) {
                            systemEventsBreadcrumbsIntegration.f48242i = new HandlerThread("SystemEventsReceiver", 10);
                            systemEventsBreadcrumbsIntegration.f48242i.start();
                        }
                        try {
                            Handler handler = new Handler(systemEventsBreadcrumbsIntegration.f48242i.getLooper());
                            Context context = systemEventsBreadcrumbsIntegration.f48234a;
                            F0 f02 = systemEventsBreadcrumbsIntegration.f48235b;
                            IntentFilter intentFilter = systemEventsBreadcrumbsIntegration.f48241h;
                            io.sentry.util.a.p(sentryAndroidOptions2.getLogger(), "The ILogger object is required.");
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(f02, intentFilter, null, handler, 4);
                            } else {
                                context.registerReceiver(f02, intentFilter, null, handler);
                            }
                            if (!systemEventsBreadcrumbsIntegration.f48243j.getAndSet(true)) {
                                sentryAndroidOptions2.getLogger().n(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
                                io.sentry.util.a.a("SystemEventsBreadcrumbs");
                            }
                        } catch (Throwable th3) {
                            sentryAndroidOptions2.setEnableSystemEventBreadcrumbs(false);
                            sentryAndroidOptions2.getLogger().j(SentryLevel.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th3);
                        }
                    }
                    autoClosableReentrantLock.close();
                    return;
                } finally {
                }
        }
    }

    public /* synthetic */ n0(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        this.f48576d = systemEventsBreadcrumbsIntegration;
        this.f48574b = iScopes;
        this.f48575c = sentryAndroidOptions;
    }
}
