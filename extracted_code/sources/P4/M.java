package P4;

import O4.EnumC0644k;
import com.google.common.util.concurrent.ListenableFuture;
import dl.C3056n;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final String f12260a;

    static {
        String d7 = O4.y.d("WorkerWrapper");
        Intrinsics.c(d7, "tagWithPrefix(...)");
        f12260a = d7;
    }

    public static final Object a(ListenableFuture listenableFuture, O4.x xVar, Cj.i iVar) {
        Object obj;
        try {
            if (!listenableFuture.isDone()) {
                C3056n c3056n = new C3056n(1, Bj.g.intercepted(iVar));
                c3056n.s();
                listenableFuture.z(new RunnableC0693l(listenableFuture, c3056n), EnumC0644k.f11132a);
                c3056n.u(new L(xVar, listenableFuture));
                Object r5 = c3056n.r();
                Bj.h.getCOROUTINE_SUSPENDED();
                return r5;
            }
            boolean z5 = false;
            while (true) {
                try {
                    obj = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                } catch (Throwable th2) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
            return obj;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            Intrinsics.checkNotNull(cause);
            throw cause;
        }
    }
}
