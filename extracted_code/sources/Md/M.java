package md;

import Rd.A0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public abstract class M {
    public static Object a(Future future) {
        if (future.isDone()) {
            return Rj.J.y(future);
        }
        throw new IllegalStateException(A0.C("Future was expected to be done: %s", future));
    }

    public static P b(Object obj) {
        return obj == null ? P.f51802b : new P(obj);
    }

    public static ListenableFuture c(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        L l10 = new L();
        l10.f51800h = listenableFuture;
        listenableFuture.z(l10, D.f51784a);
        return l10;
    }

    public static C4244u d(ListenableFuture listenableFuture, gd.e eVar, Executor executor) {
        int i10 = AbstractRunnableC4245v.f51859k;
        C4244u c4244u = new C4244u(listenableFuture, eVar);
        listenableFuture.z(c4244u, A0.O(executor, c4244u));
        return c4244u;
    }

    public static C4243t e(ListenableFuture listenableFuture, InterfaceC4223A interfaceC4223A, Executor executor) {
        int i10 = AbstractRunnableC4245v.f51859k;
        executor.getClass();
        C4243t c4243t = new C4243t(listenableFuture, interfaceC4223A);
        listenableFuture.z(c4243t, A0.O(executor, c4243t));
        return c4243t;
    }
}
