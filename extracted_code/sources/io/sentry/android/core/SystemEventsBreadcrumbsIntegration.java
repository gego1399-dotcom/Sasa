package io.sentry.android.core;

import android.content.Context;
import android.content.IntentFilter;
import android.os.HandlerThread;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class SystemEventsBreadcrumbsIntegration implements Integration, Closeable, D {

    /* renamed from: a, reason: collision with root package name */
    public final Context f48234a;

    /* renamed from: b, reason: collision with root package name */
    public volatile F0 f48235b;

    /* renamed from: c, reason: collision with root package name */
    public SentryAndroidOptions f48236c;

    /* renamed from: d, reason: collision with root package name */
    public IScopes f48237d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f48238e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f48239f = false;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f48240g = false;

    /* renamed from: h, reason: collision with root package name */
    public volatile IntentFilter f48241h = null;

    /* renamed from: i, reason: collision with root package name */
    public volatile HandlerThread f48242i = null;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f48243j = new AtomicBoolean(false);

    /* renamed from: k, reason: collision with root package name */
    public final AutoClosableReentrantLock f48244k = new AutoClosableReentrantLock();

    /* renamed from: l, reason: collision with root package name */
    public E0 f48245l;

    public SystemEventsBreadcrumbsIntegration(Context context) {
        String[] strArr = {"android.intent.action.ACTION_SHUTDOWN", "android.intent.action.AIRPLANE_MODE", "android.intent.action.BATTERY_CHANGED", "android.intent.action.CAMERA_BUTTON", "android.intent.action.CONFIGURATION_CHANGED", "android.intent.action.DATE_CHANGED", "android.intent.action.DEVICE_STORAGE_LOW", "android.intent.action.DEVICE_STORAGE_OK", "android.intent.action.DOCK_EVENT", "android.intent.action.DREAMING_STARTED", "android.intent.action.DREAMING_STOPPED", "android.intent.action.INPUT_METHOD_CHANGED", "android.intent.action.LOCALE_CHANGED", "android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON", "android.intent.action.TIMEZONE_CHANGED", "android.intent.action.TIME_SET", "android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.POWER_SAVE_MODE_CHANGED"};
        Context applicationContext = context.getApplicationContext();
        this.f48234a = applicationContext == null ? context : applicationContext;
        this.f48238e = strArr;
    }

    public final void a(IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.isEnableSystemEventBreadcrumbs() && !this.f48239f && !this.f48240g && this.f48235b == null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(new n0(this, iScopes, sentryAndroidOptions));
            } catch (Throwable unused) {
                sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", new Object[0]);
            }
        }
    }

    public final void b(SentryAndroidOptions sentryAndroidOptions) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48244k;
        autoClosableReentrantLock.a();
        try {
            this.f48240g = true;
            F0 f02 = this.f48235b;
            this.f48235b = null;
            autoClosableReentrantLock.close();
            if (f02 != null) {
                try {
                    this.f48234a.unregisterReceiver(f02);
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().h(SentryLevel.ERROR, th2, "Failed to unregister SystemEventsBroadcastReceiver", new Object[0]);
                }
            }
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48244k;
        autoClosableReentrantLock.a();
        try {
            this.f48239f = true;
            this.f48241h = null;
            if (this.f48242i != null) {
                this.f48242i.quit();
            }
            this.f48242i = null;
            autoClosableReentrantLock.close();
            G.f48163e.d(this);
            SentryAndroidOptions sentryAndroidOptions = this.f48236c;
            if (sentryAndroidOptions != null) {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new D0(0, this));
                } catch (RejectedExecutionException unused) {
                    b(this.f48236c);
                }
            }
            SentryAndroidOptions sentryAndroidOptions2 = this.f48236c;
            if (sentryAndroidOptions2 != null) {
                sentryAndroidOptions2.getLogger().n(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration removed.", new Object[0]);
            }
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.android.core.D
    public final void e() {
        if (this.f48237d == null || this.f48236c == null) {
            return;
        }
        this.f48240g = false;
        a(this.f48237d, this.f48236c);
    }

    @Override // io.sentry.android.core.D
    public final void f() {
        SentryAndroidOptions sentryAndroidOptions = this.f48236c;
        if (sentryAndroidOptions == null) {
            return;
        }
        try {
            sentryAndroidOptions.getExecutorService().submit(new D0(0, this));
        } catch (RejectedExecutionException unused) {
            b(this.f48236c);
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        io.sentry.util.a.p(iScopes, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48236c = sentryAndroidOptions;
        this.f48237d = iScopes;
        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f48236c.isEnableSystemEventBreadcrumbs()));
        if (this.f48236c.isEnableSystemEventBreadcrumbs()) {
            G.f48163e.a(this);
            if (M.h()) {
                a(this.f48237d, this.f48236c);
            }
        }
    }
}
