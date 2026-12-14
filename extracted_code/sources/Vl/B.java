package Vl;

/* loaded from: classes4.dex */
public final class B implements K {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1021l f17103a;

    /* renamed from: b, reason: collision with root package name */
    public final C1019j f17104b;

    /* renamed from: c, reason: collision with root package name */
    public F f17105c;

    /* renamed from: d, reason: collision with root package name */
    public int f17106d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17107e;

    /* renamed from: f, reason: collision with root package name */
    public long f17108f;

    public B(InterfaceC1021l interfaceC1021l) {
        this.f17103a = interfaceC1021l;
        C1019j y6 = interfaceC1021l.y();
        this.f17104b = y6;
        F f6 = y6.f17161a;
        this.f17105c = f6;
        this.f17106d = f6 != null ? f6.f17117b : -1;
    }

    @Override // Vl.K
    public final M B() {
        return this.f17103a.B();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r3 == r5.f17117b) goto L15;
     */
    @Override // Vl.K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long J1(Vl.C1019j r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L6e
            boolean r3 = r8.f17107e
            if (r3 != 0) goto L66
            Vl.F r3 = r8.f17105c
            Vl.j r4 = r8.f17104b
            if (r3 == 0) goto L2b
            Vl.F r5 = r4.f17161a
            if (r3 != r5) goto L23
            int r3 = r8.f17106d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.f17117b
            if (r3 != r5) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            long r0 = r8.f17108f
            r2 = 1
            long r0 = r0 + r2
            Vl.l r2 = r8.f17103a
            boolean r0 = r2.request(r0)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            Vl.F r0 = r8.f17105c
            if (r0 != 0) goto L4f
            Vl.F r0 = r4.f17161a
            if (r0 == 0) goto L4f
            r8.f17105c = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.f17117b
            r8.f17106d = r0
        L4f:
            long r0 = r4.f17162b
            long r2 = r8.f17108f
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            Vl.j r2 = r8.f17104b
            long r4 = r8.f17108f
            r3 = r9
            r2.d(r3, r4, r6)
            long r9 = r8.f17108f
            long r9 = r9 + r6
            r8.f17108f = r9
            return r6
        L66:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L6e:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = A.B.k(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Vl.B.J1(Vl.j, long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f17107e = true;
    }
}
