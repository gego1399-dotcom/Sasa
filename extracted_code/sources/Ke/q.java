package Ke;

import He.j0;
import b2.InterfaceC1445h;
import dl.J;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f9176a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1445h f9177b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference f9178c;

    public q(Aj.k backgroundDispatcher, j0 timeProvider, InterfaceC1445h sessionConfigsDataStore) {
        Intrinsics.d(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.d(timeProvider, "timeProvider");
        Intrinsics.d(sessionConfigsDataStore, "sessionConfigsDataStore");
        this.f9176a = timeProvider;
        this.f9177b = sessionConfigsDataStore;
        this.f9178c = new AtomicReference();
        J.x(J.b(backgroundDispatcher), null, null, new n(this, null, 0), 3);
    }

    public final i a() {
        AtomicReference atomicReference = this.f9178c;
        if (atomicReference.get() == null) {
            Object y6 = J.y(Aj.l.f841a, new n(this, null, 1));
            while (!atomicReference.compareAndSet(null, y6) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        Intrinsics.c(obj, "get(...)");
        return (i) obj;
    }

    public final boolean b() {
        Long l10 = a().f9159e;
        Integer num = a().f9158d;
        return l10 == null || num == null || this.f9176a.a().f6469c - l10.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0029, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        android.util.Log.w("FirebaseSessions", "Failed to update config values: " + r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(Ke.i r7, Cj.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Ke.o
            if (r0 == 0) goto L13
            r0 = r8
            Ke.o r0 = (Ke.o) r0
            int r1 = r0.f9173l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9173l = r1
            goto L18
        L13:
            Ke.o r0 = new Ke.o
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f9171j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f9173l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.a(r8)     // Catch: java.io.IOException -> L29
            goto L5b
        L29:
            r7 = move-exception
            goto L48
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.a(r8)
            b2.h r8 = r6.f9177b     // Catch: java.io.IOException -> L29
            Ke.p r2 = new Ke.p     // Catch: java.io.IOException -> L29
            r4 = 0
            r5 = 0
            r2.<init>(r7, r4, r5)     // Catch: java.io.IOException -> L29
            r0.f9173l = r3     // Catch: java.io.IOException -> L29
            java.lang.Object r7 = r8.a(r2, r0)     // Catch: java.io.IOException -> L29
            if (r7 != r1) goto L5b
            return r1
        L48:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed to update config values: "
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "FirebaseSessions"
            android.util.Log.w(r8, r7)
        L5b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Ke.q.c(Ke.i, Cj.c):java.lang.Object");
    }
}
