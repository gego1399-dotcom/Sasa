package io.sentry.android.core.internal.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.SystemClock;
import io.sentry.A;
import io.sentry.IConnectionStatusProvider;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.D;
import io.sentry.android.core.G;
import io.sentry.android.core.M;
import io.sentry.android.core.N;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class d implements IConnectionStatusProvider, D {
    public static volatile ConnectivityManager m;

    /* renamed from: a, reason: collision with root package name */
    public final Context f48509a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryAndroidOptions f48510b;

    /* renamed from: c, reason: collision with root package name */
    public final N f48511c;

    /* renamed from: d, reason: collision with root package name */
    public final e f48512d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f48513e;

    /* renamed from: f, reason: collision with root package name */
    public final AutoClosableReentrantLock f48514f;

    /* renamed from: g, reason: collision with root package name */
    public volatile c f48515g;

    /* renamed from: h, reason: collision with root package name */
    public volatile NetworkCapabilities f48516h;

    /* renamed from: i, reason: collision with root package name */
    public volatile Network f48517i;

    /* renamed from: j, reason: collision with root package name */
    public volatile long f48518j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f48519k;

    /* renamed from: l, reason: collision with root package name */
    public static final AutoClosableReentrantLock f48505l = new AutoClosableReentrantLock();
    public static final AutoClosableReentrantLock n = new AutoClosableReentrantLock();

    /* renamed from: o, reason: collision with root package name */
    public static final ArrayList f48506o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f48507p = {1, 0, 3, 2};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f48508q = new int[2];

    public d(Context context, N n3, SentryAndroidOptions sentryAndroidOptions) {
        e eVar = e.f48520a;
        this.f48514f = new AutoClosableReentrantLock();
        this.f48518j = 0L;
        this.f48519k = new AtomicBoolean(false);
        Context applicationContext = context.getApplicationContext();
        this.f48509a = applicationContext != null ? applicationContext : context;
        this.f48510b = sentryAndroidOptions;
        this.f48511c = n3;
        this.f48512d = eVar;
        this.f48513e = new ArrayList();
        int[] iArr = f48508q;
        iArr[0] = 12;
        iArr[1] = 16;
        i(new b(this, 0));
        G.f48163e.a(this);
    }

    public static boolean a(Context context, ILogger iLogger, N n3, ConnectivityManager.NetworkCallback networkCallback) {
        n3.getClass();
        if (!za.f.f0(context)) {
            iLogger.n(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = n;
        autoClosableReentrantLock.a();
        try {
            f48506o.add(networkCallback);
            autoClosableReentrantLock.close();
            return true;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static String d(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        if (networkCapabilities.hasTransport(1)) {
            return "wifi";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "cellular";
        }
        return null;
    }

    public static ConnectivityManager h(Context context, ILogger iLogger) {
        if (m != null) {
            return m;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = f48505l;
        autoClosableReentrantLock.a();
        try {
            if (m != null) {
                ConnectivityManager connectivityManager = m;
                autoClosableReentrantLock.close();
                return connectivityManager;
            }
            m = (ConnectivityManager) context.getSystemService("connectivity");
            if (m == null) {
                iLogger.n(SentryLevel.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
            }
            ConnectivityManager connectivityManager2 = m;
            autoClosableReentrantLock.close();
            return connectivityManager2;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final boolean N1(A a2) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48514f;
        autoClosableReentrantLock.a();
        try {
            this.f48513e.add(a2);
            autoClosableReentrantLock.close();
            b();
            return this.f48515g != null;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final String O() {
        this.f48512d.getClass();
        if (SystemClock.uptimeMillis() - this.f48518j >= 120000) {
            k(null);
        }
        return g();
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final void Y1(A a2) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48514f;
        autoClosableReentrantLock.a();
        try {
            this.f48513e.remove(a2);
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

    public final void b() {
        if (M.h() && this.f48515g == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48514f;
            autoClosableReentrantLock.a();
            try {
                if (this.f48515g != null) {
                    autoClosableReentrantLock.close();
                    return;
                }
                c cVar = new c(this);
                Context context = this.f48509a;
                ILogger logger = this.f48510b.getLogger();
                this.f48511c.getClass();
                ConnectivityManager h6 = h(context, logger);
                if (h6 != null) {
                    if (za.f.f0(context)) {
                        try {
                            h6.registerDefaultNetworkCallback(cVar);
                            this.f48515g = cVar;
                            this.f48510b.getLogger().n(SentryLevel.DEBUG, "Network callback registered successfully", new Object[0]);
                        } catch (Throwable th2) {
                            logger.j(SentryLevel.WARNING, "registerDefaultNetworkCallback failed", th2);
                        }
                        autoClosableReentrantLock.close();
                    }
                    logger.n(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                }
                this.f48510b.getLogger().n(SentryLevel.WARNING, "Failed to register network callback", new Object[0]);
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    public final IConnectionStatusProvider.ConnectionStatus c() {
        if (this.f48516h != null) {
            NetworkCapabilities networkCapabilities = this.f48516h;
            if (networkCapabilities != null) {
                boolean hasCapability = networkCapabilities.hasCapability(12);
                this.f48511c.getClass();
                if (hasCapability && networkCapabilities.hasCapability(16)) {
                    for (int i10 : f48507p) {
                        if (networkCapabilities.hasTransport(i10)) {
                            return IConnectionStatusProvider.ConnectionStatus.CONNECTED;
                        }
                    }
                }
            }
            return IConnectionStatusProvider.ConnectionStatus.DISCONNECTED;
        }
        ConnectivityManager h6 = h(this.f48509a, this.f48510b.getLogger());
        if (h6 == null) {
            return IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
        }
        Context context = this.f48509a;
        ILogger logger = this.f48510b.getLogger();
        if (!za.f.f0(context)) {
            logger.n(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return IConnectionStatusProvider.ConnectionStatus.NO_PERMISSION;
        }
        try {
            NetworkInfo activeNetworkInfo = h6.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected() ? IConnectionStatusProvider.ConnectionStatus.CONNECTED : IConnectionStatusProvider.ConnectionStatus.DISCONNECTED;
            }
            logger.n(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
            return IConnectionStatusProvider.ConnectionStatus.DISCONNECTED;
        } catch (Throwable th2) {
            logger.j(SentryLevel.WARNING, "Could not retrieve Connection Status", th2);
            return IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        i(new a(this, 0));
    }

    @Override // io.sentry.android.core.D
    public final void e() {
        if (this.f48515g != null) {
            return;
        }
        i(new b(this, 1));
    }

    @Override // io.sentry.android.core.D
    public final void f() {
        if (this.f48515g == null) {
            return;
        }
        i(new a(this, 1));
    }

    public final String g() {
        NetworkCapabilities networkCapabilities = this.f48516h;
        if (networkCapabilities != null) {
            return d(networkCapabilities);
        }
        Context context = this.f48509a;
        ILogger logger = this.f48510b.getLogger();
        N n3 = this.f48511c;
        ConnectivityManager h6 = h(context, logger);
        if (h6 != null) {
            if (!za.f.f0(context)) {
                logger.n(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                return null;
            }
            try {
                n3.getClass();
                Network activeNetwork = h6.getActiveNetwork();
                if (activeNetwork == null) {
                    logger.n(SentryLevel.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities2 = h6.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities2 == null) {
                    logger.n(SentryLevel.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean hasTransport = networkCapabilities2.hasTransport(3);
                boolean hasTransport2 = networkCapabilities2.hasTransport(1);
                boolean hasTransport3 = networkCapabilities2.hasTransport(0);
                if (hasTransport) {
                    return "ethernet";
                }
                if (hasTransport2) {
                    return "wifi";
                }
                if (hasTransport3) {
                    return "cellular";
                }
            } catch (Throwable th2) {
                logger.j(SentryLevel.ERROR, "Failed to retrieve network info", th2);
                return null;
            }
        }
        return null;
    }

    public final void i(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f48510b;
        try {
            sentryAndroidOptions.getExecutorService().submit(runnable);
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "AndroidConnectionStatusProvider submit failed", th2);
        }
    }

    public final void j(boolean z5) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48514f;
        autoClosableReentrantLock.a();
        if (z5) {
            try {
                this.f48513e.clear();
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        c cVar = this.f48515g;
        this.f48515g = null;
        if (cVar != null) {
            Context context = this.f48509a;
            ILogger logger = this.f48510b.getLogger();
            ConnectivityManager h6 = h(context, logger);
            if (h6 != null) {
                try {
                    h6.unregisterNetworkCallback(cVar);
                } catch (Throwable th4) {
                    logger.j(SentryLevel.WARNING, "unregisterNetworkCallback failed", th4);
                }
            }
        }
        this.f48516h = null;
        this.f48517i = null;
        this.f48518j = 0L;
        autoClosableReentrantLock.close();
        this.f48510b.getLogger().n(SentryLevel.DEBUG, "Network callback unregistered", new Object[0]);
    }

    public final void k(NetworkCapabilities networkCapabilities) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48514f;
        autoClosableReentrantLock.a();
        try {
            if (networkCapabilities != null) {
                this.f48516h = networkCapabilities;
            } else {
                if (!za.f.f0(this.f48509a)) {
                    this.f48510b.getLogger().n(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                    this.f48516h = null;
                    this.f48512d.getClass();
                    this.f48518j = SystemClock.uptimeMillis();
                    autoClosableReentrantLock.close();
                    return;
                }
                this.f48511c.getClass();
                ConnectivityManager h6 = h(this.f48509a, this.f48510b.getLogger());
                if (h6 != null) {
                    Network activeNetwork = h6.getActiveNetwork();
                    this.f48516h = activeNetwork != null ? h6.getNetworkCapabilities(activeNetwork) : null;
                } else {
                    this.f48516h = null;
                }
            }
            this.f48512d.getClass();
            this.f48518j = SystemClock.uptimeMillis();
            this.f48510b.getLogger().n(SentryLevel.DEBUG, "Cache updated - Status: " + c() + ", Type: " + g(), new Object[0]);
        } catch (Throwable th2) {
            try {
                this.f48510b.getLogger().j(SentryLevel.WARNING, "Failed to update connection status cache", th2);
                this.f48516h = null;
                this.f48512d.getClass();
                this.f48518j = SystemClock.uptimeMillis();
            } catch (Throwable th3) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
        autoClosableReentrantLock.close();
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final IConnectionStatusProvider.ConnectionStatus v0() {
        this.f48512d.getClass();
        if (SystemClock.uptimeMillis() - this.f48518j >= 120000) {
            k(null);
        }
        return c();
    }
}
