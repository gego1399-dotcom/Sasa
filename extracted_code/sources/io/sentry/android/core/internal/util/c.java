package io.sentry.android.core.internal.util;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.SystemClock;
import io.sentry.A;
import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class c extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f48504a;

    public c(d dVar) {
        this.f48504a = dVar;
    }

    public final void a() {
        this.f48504a.f48519k.set(false);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48504a.f48514f;
        autoClosableReentrantLock.a();
        try {
            this.f48504a.f48516h = null;
            this.f48504a.f48517i = null;
            d dVar = this.f48504a;
            dVar.f48512d.getClass();
            dVar.f48518j = SystemClock.uptimeMillis();
            this.f48504a.f48510b.getLogger().n(SentryLevel.DEBUG, "Cache cleared - network lost/unavailable", new Object[0]);
            Iterator it = this.f48504a.f48513e.iterator();
            while (it.hasNext()) {
                ((A) it.next()).onConnectionStatusChanged(IConnectionStatusProvider.ConnectionStatus.DISCONNECTED);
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

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.f48504a.f48517i = network;
        if (this.f48504a.f48519k.getAndSet(true)) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = d.n;
        autoClosableReentrantLock.a();
        try {
            Iterator it = d.f48506o.iterator();
            while (it.hasNext()) {
                ((ConnectivityManager.NetworkCallback) it.next()).onAvailable(network);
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0098 A[Catch: all -> 0x00a2, LOOP:0: B:16:0x0092->B:18:0x0098, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:15:0x008c, B:16:0x0092, B:18:0x0098), top: B:14:0x008c }] */
    @Override // android.net.ConnectivityManager.NetworkCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCapabilitiesChanged(android.net.Network r8, android.net.NetworkCapabilities r9) {
        /*
            r7 = this;
            io.sentry.android.core.internal.util.d r0 = r7.f48504a
            android.net.Network r0 = r0.f48517i
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto Lb
            return
        Lb:
            io.sentry.android.core.internal.util.d r0 = r7.f48504a
            android.net.NetworkCapabilities r0 = r0.f48516h
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L15
            r3 = r2
            goto L16
        L15:
            r3 = r1
        L16:
            if (r9 != 0) goto L19
            goto L1a
        L19:
            r2 = r1
        L1a:
            if (r3 == r2) goto L1d
            goto L4b
        L1d:
            if (r0 != 0) goto L22
            if (r9 != 0) goto L22
            goto L87
        L22:
            int[] r2 = io.sentry.android.core.internal.util.d.f48508q
            int r3 = r2.length
            r4 = r1
        L26:
            if (r4 >= r3) goto L3a
            r5 = r2[r4]
            if (r5 == 0) goto L37
            boolean r6 = r0.hasCapability(r5)
            boolean r5 = r9.hasCapability(r5)
            if (r6 == r5) goto L37
            goto L4b
        L37:
            int r4 = r4 + 1
            goto L26
        L3a:
            int[] r2 = io.sentry.android.core.internal.util.d.f48507p
            int r3 = r2.length
        L3d:
            if (r1 >= r3) goto L87
            r4 = r2[r1]
            boolean r5 = r0.hasTransport(r4)
            boolean r4 = r9.hasTransport(r4)
            if (r5 == r4) goto L84
        L4b:
            io.sentry.android.core.internal.util.d r0 = r7.f48504a
            r0.k(r9)
            io.sentry.android.core.internal.util.d r0 = r7.f48504a
            io.sentry.IConnectionStatusProvider$ConnectionStatus r0 = r0.c()
            io.sentry.android.core.internal.util.d r1 = r7.f48504a
            io.sentry.util.AutoClosableReentrantLock r1 = r1.f48514f
            r1.a()
            io.sentry.android.core.internal.util.d r2 = r7.f48504a     // Catch: java.lang.Throwable -> L75
            java.util.ArrayList r2 = r2.f48513e     // Catch: java.lang.Throwable -> L75
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L75
        L65:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L75
            if (r3 == 0) goto L77
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L75
            io.sentry.A r3 = (io.sentry.A) r3     // Catch: java.lang.Throwable -> L75
            r3.onConnectionStatusChanged(r0)     // Catch: java.lang.Throwable -> L75
            goto L65
        L75:
            r8 = move-exception
            goto L7b
        L77:
            r1.close()
            goto L87
        L7b:
            r1.close()     // Catch: java.lang.Throwable -> L7f
            goto L83
        L7f:
            r9 = move-exception
            r8.addSuppressed(r9)
        L83:
            throw r8
        L84:
            int r1 = r1 + 1
            goto L3d
        L87:
            io.sentry.util.AutoClosableReentrantLock r0 = io.sentry.android.core.internal.util.d.n
            r0.a()
            java.util.ArrayList r1 = io.sentry.android.core.internal.util.d.f48506o     // Catch: java.lang.Throwable -> La2
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> La2
        L92:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto La4
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> La2
            android.net.ConnectivityManager$NetworkCallback r2 = (android.net.ConnectivityManager.NetworkCallback) r2     // Catch: java.lang.Throwable -> La2
            r2.onCapabilitiesChanged(r8, r9)     // Catch: java.lang.Throwable -> La2
            goto L92
        La2:
            r8 = move-exception
            goto La8
        La4:
            r0.close()
            return
        La8:
            r0.close()     // Catch: java.lang.Throwable -> Lac
            goto Lb0
        Lac:
            r9 = move-exception
            r8.addSuppressed(r9)
        Lb0:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.util.c.onCapabilitiesChanged(android.net.Network, android.net.NetworkCapabilities):void");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        if (network.equals(this.f48504a.f48517i)) {
            a();
            AutoClosableReentrantLock autoClosableReentrantLock = d.n;
            autoClosableReentrantLock.a();
            try {
                Iterator it = d.f48506o.iterator();
                while (it.hasNext()) {
                    ((ConnectivityManager.NetworkCallback) it.next()).onLost(network);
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

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        a();
        AutoClosableReentrantLock autoClosableReentrantLock = d.n;
        autoClosableReentrantLock.a();
        try {
            Iterator it = d.f48506o.iterator();
            while (it.hasNext()) {
                ((ConnectivityManager.NetworkCallback) it.next()).onUnavailable();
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
