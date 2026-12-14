package C2;

/* loaded from: classes3.dex */
public final class H extends IllegalStateException {

    /* renamed from: a, reason: collision with root package name */
    public final int f2276a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2277b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public H(int r3, int r4) {
        /*
            r2 = this;
            java.lang.String r0 = " ms"
            if (r3 == 0) goto L32
            r1 = 1
            if (r3 == r1) goto L2b
            r1 = 2
            if (r3 == r1) goto L24
            r1 = 3
            if (r3 == r1) goto L1d
            r1 = 4
            if (r3 != r1) goto L17
            java.lang.String r1 = "Player stuck suppressed for "
            java.lang.String r0 = Rh.C.j(r4, r1, r0)
            goto L38
        L17:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L1d:
            java.lang.String r1 = "Player stuck playing without ending for "
            java.lang.String r0 = Rh.C.j(r4, r1, r0)
            goto L38
        L24:
            java.lang.String r1 = "Player stuck playing with no progress for "
            java.lang.String r0 = Rh.C.j(r4, r1, r0)
            goto L38
        L2b:
            java.lang.String r1 = "Player stuck buffering with no progress for "
            java.lang.String r0 = Rh.C.j(r4, r1, r0)
            goto L38
        L32:
            java.lang.String r1 = "Player stuck buffering and not loading for "
            java.lang.String r0 = Rh.C.j(r4, r1, r0)
        L38:
            r2.<init>(r0)
            r2.f2276a = r3
            r2.f2277b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.H.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || H.class != obj.getClass()) {
            return false;
        }
        H h6 = (H) obj;
        return this.f2276a == h6.f2276a && this.f2277b == h6.f2277b;
    }

    public final int hashCode() {
        return ((527 + this.f2276a) * 31) + this.f2277b;
    }
}
