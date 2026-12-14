package zf;

import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import md.K;

/* loaded from: classes3.dex */
public abstract class f {
    public static Object a(c cVar) {
        boolean z5;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("await must not be called on the UI thread");
        }
        Af.d dVar = (Af.d) cVar;
        synchronized (dVar.f818a) {
            z5 = dVar.f819b;
        }
        if (z5) {
            if (cVar.c()) {
                return cVar.b();
            }
            throw new ExecutionException(cVar.a());
        }
        Af.e eVar = new Af.e();
        Af.d dVar2 = (Af.d) cVar;
        e eVar2 = e.f59182c;
        dVar2.d(new Af.c(eVar2.f59184b, eVar, 1));
        dVar2.d(new Af.c(eVar2.f59184b, eVar, 0));
        eVar.f823a.await();
        if (cVar.c()) {
            return cVar.b();
        }
        throw new ExecutionException(cVar.a());
    }

    public static Af.d b(Callable callable) {
        ThreadPoolExecutor threadPoolExecutor = e.f59182c.f59183a;
        d dVar = new d();
        try {
            threadPoolExecutor.execute(new K(4, dVar, callable));
        } catch (Exception e10) {
            dVar.b(e10);
        }
        return dVar.f59181a;
    }
}
