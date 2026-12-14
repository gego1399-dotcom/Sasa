package io.sentry.android.core.internal.util;

import io.sentry.android.core.G;
import io.sentry.util.AutoClosableReentrantLock;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48500a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f48501b;

    public /* synthetic */ a(d dVar, int i10) {
        this.f48500a = i10;
        this.f48501b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48500a) {
            case 0:
                d dVar = this.f48501b;
                dVar.j(true);
                AutoClosableReentrantLock autoClosableReentrantLock = d.n;
                autoClosableReentrantLock.a();
                try {
                    d.f48506o.clear();
                    autoClosableReentrantLock.close();
                    AutoClosableReentrantLock autoClosableReentrantLock2 = d.f48505l;
                    autoClosableReentrantLock2.a();
                    try {
                        d.m = null;
                        autoClosableReentrantLock2.close();
                        G.f48163e.d(dVar);
                        return;
                    } catch (Throwable th2) {
                        try {
                            autoClosableReentrantLock2.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        autoClosableReentrantLock.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            default:
                this.f48501b.j(false);
                return;
        }
    }
}
