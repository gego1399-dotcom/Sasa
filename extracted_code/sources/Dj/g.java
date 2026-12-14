package dj;

import cj.C1660b;
import com.google.android.gms.internal.auth.AbstractC2083t;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public final class g extends Wi.b implements Zi.c {

    /* renamed from: a, reason: collision with root package name */
    public final Callable f42712a;

    public g(Callable callable) {
        this.f42712a = callable;
    }

    @Override // Wi.b
    public final void b(Wi.d dVar) {
        C1660b c1660b = new C1660b(dVar);
        dVar.c(c1660b);
        if (c1660b.a()) {
            return;
        }
        try {
            Object call = this.f42712a.call();
            if (call == null) {
                throw fj.c.a("Callable returned a null value.");
            }
            Throwable th2 = fj.c.f44773a;
            int i10 = c1660b.get();
            if ((i10 & 54) != 0) {
                return;
            }
            Wi.d dVar2 = c1660b.f24100a;
            if (i10 == 8) {
                c1660b.f24101b = call;
                c1660b.lazySet(16);
                dVar2.onNext(null);
            } else {
                c1660b.lazySet(2);
                dVar2.onNext(call);
            }
            if (c1660b.get() != 4) {
                dVar2.onComplete();
            }
        } catch (Throwable th3) {
            AbstractC2083t.O(th3);
            if (c1660b.a()) {
                K0.c.J(th3);
            } else {
                dVar.onError(th3);
            }
        }
    }

    @Override // Zi.c
    public final Object get() {
        Object call = this.f42712a.call();
        if (call == null) {
            throw fj.c.a("The Callable returned a null value.");
        }
        Throwable th2 = fj.c.f44773a;
        return call;
    }
}
