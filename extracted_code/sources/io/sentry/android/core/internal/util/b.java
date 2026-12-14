package io.sentry.android.core.internal.util;

import android.net.ConnectivityManager;
import io.sentry.A;
import io.sentry.IConnectionStatusProvider;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f48503b;

    public /* synthetic */ b(d dVar, int i10) {
        this.f48502a = i10;
        this.f48503b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48502a) {
            case 0:
                this.f48503b.b();
                return;
            default:
                d dVar = this.f48503b;
                dVar.k(null);
                IConnectionStatusProvider.ConnectionStatus c2 = dVar.c();
                if (c2 == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                    dVar.f48519k.set(false);
                    AutoClosableReentrantLock autoClosableReentrantLock = d.n;
                    autoClosableReentrantLock.a();
                    try {
                        Iterator it = d.f48506o.iterator();
                        while (it.hasNext()) {
                            ((ConnectivityManager.NetworkCallback) it.next()).onLost(null);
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
                AutoClosableReentrantLock autoClosableReentrantLock2 = dVar.f48514f;
                autoClosableReentrantLock2.a();
                try {
                    Iterator it2 = dVar.f48513e.iterator();
                    while (it2.hasNext()) {
                        ((A) it2.next()).onConnectionStatusChanged(c2);
                    }
                    autoClosableReentrantLock2.close();
                    dVar.b();
                    return;
                } catch (Throwable th4) {
                    try {
                        autoClosableReentrantLock2.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
        }
    }
}
