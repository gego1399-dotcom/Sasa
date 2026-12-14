package Z0;

import e1.C3168q;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public int f19070a;

    /* renamed from: b, reason: collision with root package name */
    public float f19071b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f19072c;

    public g(int i10, c cVar) {
        this.f19070a = i10;
        this.f19072c = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float a(int r6, boolean r7, boolean r8, boolean r9) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f19072c
            e1.q r0 = (e1.C3168q) r0
            r1 = 1
            r2 = 0
            if (r7 == 0) goto L1d
            android.text.Layout r3 = r0.f43892f
            int r3 = e1.AbstractC3165n.d(r3, r6, r7)
            android.text.Layout r4 = r0.f43892f
            int r4 = r4.getLineStart(r3)
            int r3 = r0.f(r3)
            if (r6 == r4) goto L1f
            if (r6 != r3) goto L1d
            goto L1f
        L1d:
            r3 = r2
            goto L20
        L1f:
            r3 = r1
        L20:
            int r4 = r6 * 4
            if (r9 == 0) goto L28
            if (r3 == 0) goto L2d
            r1 = r2
            goto L2d
        L28:
            if (r3 == 0) goto L2c
            r1 = 2
            goto L2d
        L2c:
            r1 = 3
        L2d:
            int r4 = r4 + r1
            int r1 = r5.f19070a
            if (r1 != r4) goto L35
            float r6 = r5.f19071b
            return r6
        L35:
            if (r9 == 0) goto L3c
            float r6 = r0.h(r6, r7)
            goto L40
        L3c:
            float r6 = r0.i(r6, r7)
        L40:
            if (r8 == 0) goto L46
            r5.f19070a = r4
            r5.f19071b = r6
        L46:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Z0.g.a(int, boolean, boolean, boolean):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(float r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Z0.f
            if (r0 == 0) goto L13
            r0 = r6
            Z0.f r0 = (Z0.f) r0
            int r1 = r0.f19069l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19069l = r1
            goto L18
        L13:
            Z0.f r0 = new Z0.f
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f19067j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f19069l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L46
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r6)
            java.lang.Object r6 = r4.f19072c
            Z0.c r6 = (Z0.c) r6
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r5)
            r0.f19069l = r3
            java.lang.Object r6 = r6.invoke(r2, r0)
            if (r6 != r1) goto L46
            return r1
        L46:
            java.lang.Number r6 = (java.lang.Number) r6
            float r5 = r6.floatValue()
            float r6 = r4.f19071b
            float r6 = r6 + r5
            r4.f19071b = r6
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Z0.g.b(float, Cj.c):java.lang.Object");
    }

    public g(C3168q c3168q) {
        this.f19072c = c3168q;
        this.f19070a = -1;
    }
}
