package Qk;

/* loaded from: classes4.dex */
public final class b0 extends AbstractC0736q {

    /* renamed from: b, reason: collision with root package name */
    public final String f13019b;

    public b0(String str) {
        this.f13019b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void K(int r9) {
        /*
            r0 = 4
            r1 = 1
            if (r9 == r1) goto L9
            if (r9 == r0) goto L9
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lb
        L9:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lb:
            r3 = 3
            r4 = 2
            if (r9 == r1) goto L13
            if (r9 == r0) goto L13
            r5 = r3
            goto L14
        L13:
            r5 = r4
        L14:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType"
            r7 = 0
            if (r9 == r1) goto L30
            if (r9 == r4) goto L2b
            if (r9 == r3) goto L26
            if (r9 == r0) goto L30
            java.lang.String r8 = "newAttributes"
            r5[r7] = r8
            goto L32
        L26:
            java.lang.String r8 = "kotlinTypeRefiner"
            r5[r7] = r8
            goto L32
        L2b:
            java.lang.String r8 = "delegate"
            r5[r7] = r8
            goto L32
        L30:
            r5[r7] = r6
        L32:
            java.lang.String r7 = "refine"
            if (r9 == r1) goto L3e
            if (r9 == r0) goto L3b
            r5[r1] = r6
            goto L42
        L3b:
            r5[r1] = r7
            goto L42
        L3e:
            java.lang.String r6 = "toString"
            r5[r1] = r6
        L42:
            if (r9 == r1) goto L56
            if (r9 == r4) goto L52
            if (r9 == r3) goto L4f
            if (r9 == r0) goto L56
            java.lang.String r3 = "replaceAttributes"
            r5[r4] = r3
            goto L56
        L4f:
            r5[r4] = r7
            goto L56
        L52:
            java.lang.String r3 = "replaceDelegate"
            r5[r4] = r3
        L56:
            java.lang.String r2 = java.lang.String.format(r2, r5)
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L69:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Qk.b0.K(int):void");
    }

    @Override // Qk.F, Qk.e0
    public final /* bridge */ /* synthetic */ e0 B(boolean z5) {
        B(z5);
        throw null;
    }

    @Override // Qk.AbstractC0736q, Qk.e0
    /* renamed from: D */
    public final e0 z(Rk.f fVar) {
        if (fVar != null) {
            return this;
        }
        K(3);
        throw null;
    }

    @Override // Qk.F, Qk.e0
    public final /* bridge */ /* synthetic */ e0 E(M m) {
        E(m);
        throw null;
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        throw new IllegalStateException(this.f13019b);
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M m) {
        if (m != null) {
            throw new IllegalStateException(this.f13019b);
        }
        K(0);
        throw null;
    }

    @Override // Qk.AbstractC0736q
    public final F H() {
        throw new IllegalStateException(this.f13019b);
    }

    @Override // Qk.AbstractC0736q
    /* renamed from: I */
    public final F D(Rk.f fVar) {
        if (fVar != null) {
            return this;
        }
        K(3);
        throw null;
    }

    @Override // Qk.AbstractC0736q
    public final AbstractC0736q J(F f6) {
        throw new IllegalStateException(this.f13019b);
    }

    @Override // Qk.F
    public final String toString() {
        String str = this.f13019b;
        if (str != null) {
            return str;
        }
        K(1);
        throw null;
    }

    @Override // Qk.AbstractC0736q, Qk.AbstractC0744z
    public final AbstractC0744z z(Rk.f fVar) {
        if (fVar != null) {
            return this;
        }
        K(3);
        throw null;
    }
}
