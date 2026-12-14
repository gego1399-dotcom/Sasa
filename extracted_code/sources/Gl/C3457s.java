package gl;

/* renamed from: gl.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3457s implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i f45656a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Cj.i f45657b;

    /* JADX WARN: Multi-variable type inference failed */
    public C3457s(InterfaceC3447i interfaceC3447i, Kj.n nVar) {
        this.f45656a = interfaceC3447i;
        this.f45657b = (Cj.i) nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r2v4, types: [Cj.i, Kj.n] */
    /* JADX WARN: Type inference failed for: r9v6, types: [Cj.i, Kj.n] */
    @Override // gl.InterfaceC3447i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(gl.InterfaceC3448j r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof gl.C3456r
            if (r0 == 0) goto L13
            r0 = r10
            gl.r r0 = (gl.C3456r) r0
            int r1 = r0.f45654k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45654k = r1
            goto L18
        L13:
            gl.r r0 = new gl.r
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f45653j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f45654k
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L52
            if (r2 == r5) goto L46
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r9 = r0.m
            hl.w r9 = (hl.w) r9
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L34
            goto L7e
        L34:
            r10 = move-exception
            goto L88
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            java.lang.Object r9 = r0.m
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            kotlin.ResultKt.a(r10)
            goto La2
        L46:
            gl.j r9 = r0.n
            java.lang.Object r2 = r0.m
            gl.s r2 = (gl.C3457s) r2
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L50
            goto L65
        L50:
            r9 = move-exception
            goto L8e
        L52:
            kotlin.ResultKt.a(r10)
            gl.i r10 = r8.f45656a     // Catch: java.lang.Throwable -> L8c
            r0.m = r8     // Catch: java.lang.Throwable -> L8c
            r0.n = r9     // Catch: java.lang.Throwable -> L8c
            r0.f45654k = r5     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L8c
            if (r10 != r1) goto L64
            goto La1
        L64:
            r2 = r8
        L65:
            hl.w r10 = new hl.w
            Aj.k r4 = r0.getContext()
            r10.<init>(r9, r4)
            Cj.i r9 = r2.f45657b     // Catch: java.lang.Throwable -> L84
            r0.m = r10     // Catch: java.lang.Throwable -> L84
            r0.n = r6     // Catch: java.lang.Throwable -> L84
            r0.f45654k = r3     // Catch: java.lang.Throwable -> L84
            java.lang.Object r9 = r9.invoke(r10, r6, r0)     // Catch: java.lang.Throwable -> L84
            if (r9 != r1) goto L7d
            goto La1
        L7d:
            r9 = r10
        L7e:
            r9.releaseIntercepted()
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L84:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L88:
            r9.releaseIntercepted()
            throw r10
        L8c:
            r9 = move-exception
            r2 = r8
        L8e:
            gl.n0 r10 = new gl.n0
            r10.<init>(r9)
            Cj.i r2 = r2.f45657b
            r0.m = r9
            r0.n = r6
            r0.f45654k = r4
            java.lang.Object r10 = gl.a0.e(r10, r2, r9, r0)
            if (r10 != r1) goto La2
        La1:
            return r1
        La2:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.C3457s.collect(gl.j, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
