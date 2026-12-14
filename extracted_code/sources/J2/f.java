package J2;

import I2.C0495m;
import c3.C1550C;
import java.util.HashMap;
import java.util.Random;
import z2.O;
import z2.P;
import z2.Q;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: h, reason: collision with root package name */
    public static final C0495m f8160h = new C0495m(1);

    /* renamed from: i, reason: collision with root package name */
    public static final Random f8161i = new Random();

    /* renamed from: d, reason: collision with root package name */
    public g f8165d;

    /* renamed from: f, reason: collision with root package name */
    public String f8167f;

    /* renamed from: a, reason: collision with root package name */
    public final P f8162a = new P();

    /* renamed from: b, reason: collision with root package name */
    public final O f8163b = new O();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f8164c = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public Q f8166e = Q.f58806a;

    /* renamed from: g, reason: collision with root package name */
    public long f8168g = -1;

    public final void a(e eVar) {
        long j10 = eVar.f8155c;
        if (j10 != -1 && eVar.f8157e) {
            this.f8168g = j10;
        }
        this.f8167f = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r12 != (-1)) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final J2.e b(int r19, c3.C1550C r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            java.util.HashMap r3 = r0.f8164c
            java.util.Collection r4 = r3.values()
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L16:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto La4
            java.lang.Object r8 = r4.next()
            J2.e r8 = (J2.e) r8
            long r9 = r8.f8155c
            c3.C r11 = r8.f8156d
            r12 = -1
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 != 0) goto L57
            int r9 = r8.f8154b
            if (r1 != r9) goto L57
            if (r2 == 0) goto L57
            long r9 = r2.f23258d
            J2.f r14 = r8.f8159g
            java.util.HashMap r15 = r14.f8164c
            r16 = r12
            java.lang.String r12 = r14.f8167f
            java.lang.Object r12 = r15.get(r12)
            J2.e r12 = (J2.e) r12
            if (r12 == 0) goto L4b
            long r12 = r12.f8155c
            int r15 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r15 == 0) goto L4b
            goto L50
        L4b:
            long r12 = r14.f8168g
            r14 = 1
            long r12 = r12 + r14
        L50:
            int r12 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r12 < 0) goto L59
            r8.f8155c = r9
            goto L59
        L57:
            r16 = r12
        L59:
            if (r2 == 0) goto L84
            long r9 = r2.f23258d
            int r12 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r12 != 0) goto L62
            goto L84
        L62:
            if (r11 != 0) goto L71
            boolean r12 = r2.b()
            if (r12 != 0) goto L16
            long r12 = r8.f8155c
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 != 0) goto L16
            goto L88
        L71:
            long r12 = r11.f23258d
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 != 0) goto L16
            int r9 = r2.f23256b
            int r10 = r11.f23256b
            if (r9 != r10) goto L16
            int r9 = r2.f23257c
            int r10 = r11.f23257c
            if (r9 != r10) goto L16
            goto L88
        L84:
            int r9 = r8.f8154b
            if (r1 != r9) goto L16
        L88:
            long r9 = r8.f8155c
            int r12 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r12 == 0) goto La0
            int r12 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r12 >= 0) goto L93
            goto La0
        L93:
            if (r12 != 0) goto L16
            java.lang.String r9 = C2.P.f2293a
            c3.C r9 = r5.f8156d
            if (r9 == 0) goto L16
            if (r11 == 0) goto L16
            r5 = r8
            goto L16
        La0:
            r5 = r8
            r6 = r9
            goto L16
        La4:
            if (r5 != 0) goto Lb6
            I2.m r4 = J2.f.f8160h
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            J2.e r5 = new J2.e
            r5.<init>(r0, r4, r1, r2)
            r3.put(r4, r5)
        Lb6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: J2.f.b(int, c3.C):J2.e");
    }

    public final synchronized String c(Q q5, C1550C c1550c) {
        return b(q5.g(c1550c.f23255a, this.f8163b).f58785c, c1550c).f8153a;
    }

    public final void d(a aVar) {
        C1550C c1550c;
        Q q5 = aVar.f8134b;
        int i10 = aVar.f8135c;
        C1550C c1550c2 = aVar.f8136d;
        boolean p10 = q5.p();
        HashMap hashMap = this.f8164c;
        if (p10) {
            String str = this.f8167f;
            if (str != null) {
                e eVar = (e) hashMap.get(str);
                eVar.getClass();
                a(eVar);
                return;
            }
            return;
        }
        e eVar2 = (e) hashMap.get(this.f8167f);
        this.f8167f = b(i10, c1550c2).f8153a;
        e(aVar);
        if (c1550c2 != null) {
            long j10 = c1550c2.f23258d;
            if (c1550c2.b()) {
                if (eVar2 != null && eVar2.f8155c == j10 && (c1550c = eVar2.f8156d) != null && c1550c.f23256b == c1550c2.f23256b && c1550c.f23257c == c1550c2.f23257c) {
                    return;
                }
                b(i10, new C1550C(c1550c2.f23255a, j10));
                this.f8165d.getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void e(J2.a r10) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: J2.f.e(J2.a):void");
    }
}
