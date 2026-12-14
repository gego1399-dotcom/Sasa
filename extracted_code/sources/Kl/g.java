package Kl;

import Gl.A;
import Gl.InterfaceC0408e;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0408e f9305a;

    /* renamed from: b, reason: collision with root package name */
    public volatile AtomicInteger f9306b = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f9307c;

    public g(j jVar, InterfaceC0408e interfaceC0408e) {
        this.f9307c = jVar;
        this.f9305a = interfaceC0408e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A a2;
        String concat = "OkHttp ".concat(this.f9307c.f9310b.f5829a.h());
        j jVar = this.f9307c;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(concat);
        try {
            jVar.f9313e.i();
            boolean z5 = false;
            try {
                try {
                } catch (Throwable th2) {
                    jVar.f9309a.f5792a.c(this);
                    throw th2;
                }
            } catch (IOException e10) {
                e = e10;
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                this.f9305a.l(jVar, jVar.g());
                a2 = jVar.f9309a;
            } catch (IOException e11) {
                e = e11;
                z5 = true;
                if (z5) {
                    Ol.n nVar = Ol.n.f11589a;
                    Ol.n nVar2 = Ol.n.f11589a;
                    String str = "Callback failure for " + j.a(jVar);
                    nVar2.getClass();
                    Ol.n.i(str, e, 4);
                } else {
                    this.f9305a.i(jVar, e);
                }
                a2 = jVar.f9309a;
                a2.f5792a.c(this);
            } catch (Throwable th4) {
                th = th4;
                z5 = true;
                jVar.cancel();
                if (!z5) {
                    IOException iOException = new IOException("canceled due to " + th);
                    kotlin.jvm.internal.k.i(iOException, th);
                    this.f9305a.i(jVar, iOException);
                }
                throw th;
            }
            a2.f5792a.c(this);
        } finally {
            currentThread.setName(name);
        }
    }
}
