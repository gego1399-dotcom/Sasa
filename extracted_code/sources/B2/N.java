package b2;

/* loaded from: classes.dex */
public final class N extends C1434G {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r6, Cj.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof b2.M
            if (r0 == 0) goto L13
            r0 = r7
            b2.M r0 = (b2.M) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            b2.M r0 = new b2.M
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f22684l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.io.FileOutputStream r6 = r0.f22683k
            java.io.FileOutputStream r0 = r0.f22682j
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L2d
            goto L5f
        L2d:
            r6 = move-exception
            goto L71
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.a(r7)
            java.util.concurrent.atomic.AtomicBoolean r7 = r5.f22660c
            boolean r7 = r7.get()
            if (r7 != 0) goto L77
            java.io.FileOutputStream r7 = new java.io.FileOutputStream
            java.io.File r2 = r5.f22658a
            r7.<init>(r2)
            b2.d0 r2 = r5.f22659b     // Catch: java.lang.Throwable -> L6f
            Vl.i r4 = new Vl.i     // Catch: java.lang.Throwable -> L6f
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L6f
            r0.f22682j = r7     // Catch: java.lang.Throwable -> L6f
            r0.f22683k = r7     // Catch: java.lang.Throwable -> L6f
            r0.n = r3     // Catch: java.lang.Throwable -> L6f
            kotlin.Unit r6 = r2.c(r6, r4)     // Catch: java.lang.Throwable -> L6f
            if (r6 != r1) goto L5d
            return r1
        L5d:
            r6 = r7
            r0 = r6
        L5f:
            java.io.FileDescriptor r6 = r6.getFD()     // Catch: java.lang.Throwable -> L2d
            r6.sync()     // Catch: java.lang.Throwable -> L2d
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2d
            r6 = 0
            P4.y.A(r0, r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6f:
            r6 = move-exception
            r0 = r7
        L71:
            throw r6     // Catch: java.lang.Throwable -> L72
        L72:
            r7 = move-exception
            P4.y.A(r0, r6)
            throw r7
        L77:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "This scope has already been closed."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.N.b(java.lang.Object, Cj.c):java.lang.Object");
    }
}
