package J2;

import c3.C1550C;
import z2.Q;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f8153a;

    /* renamed from: b, reason: collision with root package name */
    public int f8154b;

    /* renamed from: c, reason: collision with root package name */
    public long f8155c;

    /* renamed from: d, reason: collision with root package name */
    public final C1550C f8156d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8157e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8158f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f8159g;

    public e(f fVar, String str, int i10, C1550C c1550c) {
        this.f8159g = fVar;
        this.f8153a = str;
        this.f8154b = i10;
        this.f8155c = c1550c == null ? -1L : c1550c.f23258d;
        if (c1550c == null || !c1550c.b()) {
            return;
        }
        this.f8156d = c1550c;
    }

    public final boolean a(a aVar) {
        C1550C c1550c = aVar.f8136d;
        Q q5 = aVar.f8134b;
        if (c1550c == null) {
            return this.f8154b != aVar.f8135c;
        }
        long j10 = this.f8155c;
        if (j10 == -1) {
            return false;
        }
        if (c1550c.f23258d > j10) {
            return true;
        }
        C1550C c1550c2 = this.f8156d;
        if (c1550c2 == null) {
            return false;
        }
        int i10 = c1550c2.f23256b;
        int b7 = q5.b(c1550c.f23255a);
        int b8 = q5.b(c1550c2.f23255a);
        if (c1550c.f23258d < c1550c2.f23258d || b7 < b8) {
            return false;
        }
        if (b7 > b8) {
            return true;
        }
        if (!c1550c.b()) {
            int i11 = c1550c.f23259e;
            return i11 == -1 || i11 > i10;
        }
        int i12 = c1550c.f23256b;
        int i13 = c1550c.f23257c;
        if (i12 <= i10) {
            return i12 == i10 && i13 > c1550c2.f23257c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(z2.Q r7, z2.Q r8) {
        /*
            r6 = this;
            int r0 = r6.f8154b
            int r1 = r7.o()
            r2 = 0
            r3 = -1
            if (r0 < r1) goto L13
            int r7 = r8.o()
            if (r0 >= r7) goto L11
            goto L36
        L11:
            r0 = r3
            goto L36
        L13:
            J2.f r1 = r6.f8159g
            z2.P r4 = r1.f8162a
            r7.n(r0, r4)
            int r0 = r4.n
        L1c:
            int r5 = r4.f58804o
            if (r0 > r5) goto L11
            java.lang.Object r5 = r7.l(r0)
            int r5 = r8.b(r5)
            if (r5 == r3) goto L33
            z2.O r7 = r1.f8163b
            z2.O r7 = r8.f(r5, r7, r2)
            int r0 = r7.f58785c
            goto L36
        L33:
            int r0 = r0 + 1
            goto L1c
        L36:
            r6.f8154b = r0
            if (r0 != r3) goto L3b
            goto L4a
        L3b:
            c3.C r7 = r6.f8156d
            if (r7 != 0) goto L40
            goto L48
        L40:
            java.lang.Object r7 = r7.f23255a
            int r7 = r8.b(r7)
            if (r7 == r3) goto L4a
        L48:
            r7 = 1
            return r7
        L4a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: J2.e.b(z2.Q, z2.Q):boolean");
    }
}
