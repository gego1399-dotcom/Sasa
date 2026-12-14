package fj;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: fj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3316a extends AtomicReference {
    public final boolean a(Throwable th2) {
        Throwable th3 = c.f44773a;
        while (true) {
            Throwable th4 = (Throwable) get();
            if (th4 == c.f44773a) {
                K0.c.J(th2);
                return false;
            }
            Throwable aVar = th4 == null ? th2 : new Yi.a(th4, th2);
            while (!compareAndSet(th4, aVar)) {
                if (get() != th4) {
                    break;
                }
            }
            return true;
        }
    }

    public final void b(Wi.d dVar) {
        Throwable th2 = c.f44773a;
        Throwable th3 = (Throwable) get();
        Throwable th4 = c.f44773a;
        if (th3 != th4) {
            th3 = (Throwable) getAndSet(th4);
        }
        if (th3 == null) {
            dVar.onComplete();
        } else if (th3 != th4) {
            dVar.onError(th3);
        }
    }
}
