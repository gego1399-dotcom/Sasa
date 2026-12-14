package b2;

import gl.InterfaceC3447i;
import java.util.concurrent.atomic.AtomicInteger;
import nl.AbstractC4453d;
import nl.C4452c;

/* loaded from: classes.dex */
public final class j0 implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final C4452c f22755a = AbstractC4453d.a();

    /* renamed from: b, reason: collision with root package name */
    public final Zg.a f22756b = new Zg.a(1);

    /* renamed from: c, reason: collision with root package name */
    public final S4.j f22757c = new S4.j(new i0(2, null, 0));

    public j0(String str) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0056, code lost:
    
        if (r9.a(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // b2.Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.jvm.functions.Function1 r8, Cj.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof b2.g0
            if (r0 == 0) goto L13
            r0 = r9
            b2.g0 r0 = (b2.g0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            b2.g0 r0 = new b2.g0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f22741l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.f22739j
            nl.a r8 = (nl.InterfaceC4450a) r8
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Throwable -> L31
            goto L69
        L31:
            r9 = move-exception
            goto L71
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            nl.c r8 = r0.f22740k
            java.lang.Object r2 = r0.f22739j
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.ResultKt.a(r9)
            r9 = r8
            r8 = r2
            goto L59
        L47:
            kotlin.ResultKt.a(r9)
            r0.f22739j = r8
            nl.c r9 = r7.f22755a
            r0.f22740k = r9
            r0.n = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L59
            goto L65
        L59:
            r0.f22739j = r9     // Catch: java.lang.Throwable -> L6d
            r0.f22740k = r5     // Catch: java.lang.Throwable -> L6d
            r0.n = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L6d
            if (r8 != r1) goto L66
        L65:
            return r1
        L66:
            r6 = r9
            r9 = r8
            r8 = r6
        L69:
            r8.c(r5)
            return r9
        L6d:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L71:
            r8.c(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.j0.a(kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    @Override // b2.Q
    public final Object b(Cj.c cVar) {
        return new Integer(((AtomicInteger) this.f22756b.f19319b).get());
    }

    @Override // b2.Q
    public final Object c(C1431D c1431d) {
        return new Integer(((AtomicInteger) this.f22756b.f19319b).incrementAndGet());
    }

    @Override // b2.Q
    public final InterfaceC3447i d() {
        return this.f22757c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // b2.Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.jvm.functions.Function2 r7, Cj.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof b2.h0
            if (r0 == 0) goto L13
            r0 = r8
            b2.h0 r0 = (b2.h0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            b2.h0 r0 = new b2.h0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f22744l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            boolean r7 = r0.f22743k
            nl.c r0 = r0.f22742j
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L2e
            goto L55
        L2e:
            r8 = move-exception
            goto L5f
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.a(r8)
            nl.c r8 = r6.f22755a
            boolean r2 = r8.tryLock()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L5b
            r0.f22742j = r8     // Catch: java.lang.Throwable -> L5b
            r0.f22743k = r2     // Catch: java.lang.Throwable -> L5b
            r0.n = r3     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r7 = r7.invoke(r5, r0)     // Catch: java.lang.Throwable -> L5b
            if (r7 != r1) goto L52
            return r1
        L52:
            r0 = r8
            r8 = r7
            r7 = r2
        L55:
            if (r7 == 0) goto L5a
            r0.c(r4)
        L5a:
            return r8
        L5b:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r2
        L5f:
            if (r7 == 0) goto L64
            r0.c(r4)
        L64:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.j0.e(kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }
}
