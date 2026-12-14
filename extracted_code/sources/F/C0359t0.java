package F;

/* renamed from: F.t0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0359t0 implements L0.a {

    /* renamed from: a, reason: collision with root package name */
    public final F0 f4727a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4728b;

    public C0359t0(F0 f02, boolean z5) {
        this.f4727a = f02;
        this.f4728b = z5;
    }

    @Override // L0.a
    public final long E(int i10, long j10, long j11) {
        if (!this.f4728b) {
            return 0L;
        }
        F0 f02 = this.f4727a;
        if (f02.f4515a.b()) {
            return 0L;
        }
        return f02.h(f02.d(f02.f4515a.e(f02.d(f02.g(j11)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // L0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(long r5, long r7, kotlin.coroutines.Continuation r9) {
        /*
            r4 = this;
            boolean r5 = r9 instanceof F.C0357s0
            if (r5 == 0) goto L13
            r5 = r9
            F.s0 r5 = (F.C0357s0) r5
            int r6 = r5.m
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r6 & r0
            if (r1 == 0) goto L13
            int r6 = r6 - r0
            r5.m = r6
            goto L1a
        L13:
            F.s0 r5 = new F.s0
            Cj.c r9 = (Cj.c) r9
            r5.<init>(r4, r9)
        L1a:
            java.lang.Object r6 = r5.f4723k
            java.lang.Object r9 = Bj.h.getCOROUTINE_SUSPENDED()
            int r0 = r5.m
            r1 = 1
            if (r0 == 0) goto L35
            if (r0 != r1) goto L2d
            long r7 = r5.f4722j
            kotlin.ResultKt.a(r6)
            goto L50
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            boolean r6 = r4.f4728b
            r2 = 0
            if (r6 == 0) goto L58
            F.F0 r6 = r4.f4727a
            boolean r0 = r6.f4523i
            if (r0 == 0) goto L45
            goto L54
        L45:
            r5.f4722j = r7
            r5.m = r1
            java.lang.Object r6 = r6.a(r7, r5)
            if (r6 != r9) goto L50
            return r9
        L50:
            q1.y r6 = (q1.y) r6
            long r2 = r6.f54267a
        L54:
            long r2 = q1.y.d(r7, r2)
        L58:
            q1.y r5 = new q1.y
            r5.<init>(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0359t0.j(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
