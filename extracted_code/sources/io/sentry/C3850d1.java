package io.sentry;

import io.sentry.android.core.BuildConfig;
import io.sentry.protocol.SentryPackage;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: io.sentry.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3850d1 {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C3850d1 f49072c;

    /* renamed from: d, reason: collision with root package name */
    public static final AutoClosableReentrantLock f49073d = new AutoClosableReentrantLock();

    /* renamed from: e, reason: collision with root package name */
    public static volatile Boolean f49074e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final AutoClosableReentrantLock f49075f = new AutoClosableReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet f49076a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f49077b = new CopyOnWriteArraySet();

    public static C3850d1 d() {
        if (f49072c == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = f49073d;
            autoClosableReentrantLock.a();
            try {
                if (f49072c == null) {
                    f49072c = new C3850d1();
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
        return f49072c;
    }

    public final void a(String str) {
        io.sentry.util.a.p(str, "integration is required.");
        this.f49076a.add(str);
    }

    public final void b(String str, String str2) {
        io.sentry.util.a.p(str, "name is required.");
        io.sentry.util.a.p(str2, "version is required.");
        this.f49077b.add(new SentryPackage(str, str2));
        AutoClosableReentrantLock autoClosableReentrantLock = f49075f;
        autoClosableReentrantLock.a();
        try {
            f49074e = null;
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

    public final boolean c(ILogger iLogger) {
        Boolean bool = f49074e;
        if (bool != null) {
            return bool.booleanValue();
        }
        AutoClosableReentrantLock autoClosableReentrantLock = f49075f;
        autoClosableReentrantLock.a();
        try {
            Iterator it = this.f49077b.iterator();
            boolean z5 = false;
            while (it.hasNext()) {
                SentryPackage sentryPackage = (SentryPackage) it.next();
                if (sentryPackage.getName().startsWith("maven:io.sentry:") && !BuildConfig.VERSION_NAME.equalsIgnoreCase(sentryPackage.getVersion())) {
                    iLogger.n(SentryLevel.ERROR, "The Sentry SDK has been configured with mixed versions. Expected %s to match core SDK version %s but was %s", sentryPackage.getName(), BuildConfig.VERSION_NAME, sentryPackage.getVersion());
                    z5 = true;
                }
            }
            if (z5) {
                SentryLevel sentryLevel = SentryLevel.ERROR;
                iLogger.n(sentryLevel, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.n(sentryLevel, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.n(sentryLevel, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.n(sentryLevel, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
            }
            f49074e = Boolean.valueOf(z5);
            autoClosableReentrantLock.close();
            return z5;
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
