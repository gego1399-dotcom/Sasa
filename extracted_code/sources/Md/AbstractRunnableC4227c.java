package md;

import Rd.A0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* renamed from: md.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC4227c extends G implements Runnable {

    /* renamed from: i, reason: collision with root package name */
    public ListenableFuture f51826i;

    /* renamed from: j, reason: collision with root package name */
    public Class f51827j;

    /* renamed from: k, reason: collision with root package name */
    public Object f51828k;

    public AbstractRunnableC4227c(ListenableFuture listenableFuture, Class cls, Object obj) {
        this.f51826i = listenableFuture;
        this.f51827j = cls;
        this.f51828k = obj;
    }

    public static C4226b p(H h6, Class cls, gd.e eVar, U u) {
        C4226b c4226b = new C4226b(h6, cls, eVar);
        h6.z(c4226b, A0.O(u, c4226b));
        return c4226b;
    }

    public static C4225a q(ListenableFuture listenableFuture, Class cls, InterfaceC4223A interfaceC4223A, Executor executor) {
        C4225a c4225a = new C4225a(listenableFuture, cls, interfaceC4223A);
        listenableFuture.z(c4225a, A0.O(executor, c4225a));
        return c4225a;
    }

    @Override // md.AbstractC4242s
    public final void c() {
        ListenableFuture listenableFuture = this.f51826i;
        if ((listenableFuture != null) & (this.f51856a instanceof C4228d)) {
            listenableFuture.cancel(o());
        }
        this.f51826i = null;
        this.f51827j = null;
        this.f51828k = null;
    }

    @Override // md.AbstractC4242s
    public final String j() {
        String str;
        ListenableFuture listenableFuture = this.f51826i;
        Class cls = this.f51827j;
        Object obj = this.f51828k;
        String j10 = super.j();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (j10 != null) {
                return j0.f.h(str, j10);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    public abstract Object r(Object obj, Throwable th2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            com.google.common.util.concurrent.ListenableFuture r0 = r8.f51826i
            java.lang.Class r1 = r8.f51827j
            java.lang.Object r2 = r8.f51828k
            r3 = 0
            r4 = 1
            if (r0 != 0) goto Lc
            r5 = r4
            goto Ld
        Lc:
            r5 = r3
        Ld:
            if (r1 != 0) goto L11
            r6 = r4
            goto L12
        L11:
            r6 = r3
        L12:
            r5 = r5 | r6
            if (r2 != 0) goto L16
            r3 = r4
        L16:
            r3 = r3 | r5
            if (r3 != 0) goto L9c
            java.lang.Object r3 = r8.f51856a
            boolean r3 = r3 instanceof md.C4228d
            if (r3 == 0) goto L21
            goto L9c
        L21:
            r3 = 0
            r8.f51826i = r3
            boolean r4 = r0 instanceof nd.AbstractC4429a     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            if (r4 == 0) goto L34
            r4 = r0
            nd.a r4 = (nd.AbstractC4429a) r4     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            java.lang.Throwable r4 = r4.a()     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L35
        L30:
            r4 = move-exception
            goto L3c
        L32:
            r4 = move-exception
            goto L3e
        L34:
            r4 = r3
        L35:
            if (r4 != 0) goto L3c
            java.lang.Object r5 = md.M.a(r0)     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L6e
        L3c:
            r5 = r3
            goto L6e
        L3e:
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L6c
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Future type "
            r6.<init>(r7)
            java.lang.Class r7 = r0.getClass()
            r6.append(r7)
            java.lang.String r7 = " threw "
            r6.append(r7)
            java.lang.Class r4 = r4.getClass()
            r6.append(r4)
            java.lang.String r4 = " without a cause"
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
        L6c:
            r4 = r5
            goto L3c
        L6e:
            if (r4 != 0) goto L74
            r8.l(r5)
            return
        L74:
            boolean r1 = r1.isInstance(r4)
            if (r1 != 0) goto L7e
            r8.n(r0)
            return
        L7e:
            java.lang.Object r0 = r8.r(r2, r4)     // Catch: java.lang.Throwable -> L8a
            r8.f51827j = r3
            r8.f51828k = r3
            r8.s(r0)
            return
        L8a:
            r0 = move-exception
            Qb.a.z(r0)     // Catch: java.lang.Throwable -> L96
            r8.m(r0)     // Catch: java.lang.Throwable -> L96
            r8.f51827j = r3
            r8.f51828k = r3
            return
        L96:
            r0 = move-exception
            r8.f51827j = r3
            r8.f51828k = r3
            throw r0
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: md.AbstractRunnableC4227c.run():void");
    }

    public abstract void s(Object obj);
}
