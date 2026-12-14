package T0;

import Fi.AbstractC0388m;

/* renamed from: T0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0899e extends AbstractC0388m {

    /* renamed from: d, reason: collision with root package name */
    public static C0899e f15374d;

    @Override // Fi.AbstractC0388m
    public final int[] h(int i10) {
        int length = m().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (i10 < length && m().charAt(i10) == '\n' && (m().charAt(i10) == '\n' || (i10 != 0 && m().charAt(i10 - 1) != '\n'))) {
            i10++;
        }
        if (i10 >= length) {
            return null;
        }
        int i11 = i10 + 1;
        while (i11 < length && !u(i11)) {
            i11++;
        }
        return l(i10, i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        return null;
     */
    @Override // Fi.AbstractC0388m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] r(int r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.m()
            int r0 = r0.length()
            if (r0 > 0) goto Lb
            goto L2c
        Lb:
            if (r5 > 0) goto Le
            goto L2c
        Le:
            if (r5 <= r0) goto L11
            r5 = r0
        L11:
            r0 = 10
            if (r5 <= 0) goto L2a
            java.lang.String r1 = r4.m()
            int r2 = r5 + (-1)
            char r1 = r1.charAt(r2)
            if (r1 != r0) goto L2a
            boolean r1 = r4.u(r5)
            if (r1 != 0) goto L2a
            int r5 = r5 + (-1)
            goto L11
        L2a:
            if (r5 > 0) goto L2e
        L2c:
            r5 = 0
            return r5
        L2e:
            int r1 = r5 + (-1)
        L30:
            if (r1 <= 0) goto L4e
            java.lang.String r2 = r4.m()
            char r2 = r2.charAt(r1)
            if (r2 == r0) goto L4b
            if (r1 == 0) goto L4e
            java.lang.String r2 = r4.m()
            int r3 = r1 + (-1)
            char r2 = r2.charAt(r3)
            if (r2 != r0) goto L4b
            goto L4e
        L4b:
            int r1 = r1 + (-1)
            goto L30
        L4e:
            int[] r5 = r4.l(r1, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.C0899e.r(int):int[]");
    }

    public final boolean u(int i10) {
        if (i10 <= 0 || m().charAt(i10 - 1) == '\n') {
            return false;
        }
        return i10 == m().length() || m().charAt(i10) == '\n';
    }
}
