package dc;

/* loaded from: classes3.dex */
public final class P0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41981a;

    public /* synthetic */ P0(int i10) {
        this.f41981a = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (r0 < r5) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0039, code lost:
    
        if (r0 <= r5) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r0 > r5) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r0 >= r5) goto L17;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x002c. Please report as an issue. */
    @Override // dc.AbstractC2947z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final dc.j1 b(com.google.android.recaptcha.internal.I7 r5, dc.j1... r6) {
        /*
            r4 = this;
            r5 = 1
            com.google.android.gms.common.internal.Preconditions.checkArgument(r5)
            int r0 = r6.length
            r1 = 2
            r2 = 0
            if (r0 != r1) goto Lb
            r0 = r5
            goto Lc
        Lb:
            r0 = r2
        Lc:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r0)
            r0 = r6[r2]     // Catch: java.lang.IllegalArgumentException -> L56
            double r0 = dc.AbstractC2931r0.u(r0)     // Catch: java.lang.IllegalArgumentException -> L56
            r5 = r6[r5]     // Catch: java.lang.IllegalArgumentException -> L56
            double r5 = dc.AbstractC2931r0.u(r5)     // Catch: java.lang.IllegalArgumentException -> L56
            boolean r2 = java.lang.Double.isNaN(r0)
            if (r2 != 0) goto L4e
            boolean r2 = java.lang.Double.isNaN(r5)
            if (r2 == 0) goto L28
            goto L4e
        L28:
            dc.l1 r2 = new dc.l1
            int r3 = r4.f41981a
            switch(r3) {
                case 0: goto L41;
                case 1: goto L3c;
                case 2: goto L37;
                default: goto L2f;
            }
        L2f:
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 >= 0) goto L35
        L33:
            r5 = 1
            goto L46
        L35:
            r5 = 0
            goto L46
        L37:
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto L35
            goto L33
        L3c:
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 <= 0) goto L35
            goto L33
        L41:
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 < 0) goto L35
            goto L33
        L46:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r2.<init>(r5)
            return r2
        L4e:
            dc.l1 r5 = new dc.l1
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.<init>(r6)
            return r5
        L56:
            dc.l1 r5 = new dc.l1
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.P0.b(com.google.android.recaptcha.internal.I7, dc.j1[]):dc.j1");
    }
}
