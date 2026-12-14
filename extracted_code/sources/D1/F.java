package d1;

import A0.C0076u;
import o1.C4466c;

/* loaded from: classes3.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public static final long f41618a = q1.w.g(14);

    /* renamed from: b, reason: collision with root package name */
    public static final long f41619b = q1.w.g(0);

    /* renamed from: c, reason: collision with root package name */
    public static final long f41620c = C0076u.f325g;

    /* renamed from: d, reason: collision with root package name */
    public static final o1.o f41621d;

    static {
        long j10 = C0076u.f320b;
        f41621d = j10 != 16 ? new C4466c(j10) : o1.n.f53344a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x00b6, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r15, r24.f41612i) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00c5, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r39, r24.f41613j) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x00d4, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r40, r24.f41614k) == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final d1.E a(d1.E r24, long r25, A0.AbstractC0073q r27, float r28, long r29, h1.s r31, h1.o r32, h1.p r33, h1.AbstractC3530i r34, java.lang.String r35, long r36, o1.C4464a r38, o1.p r39, k1.b r40, long r41, o1.C4475l r43, A0.P r44, d1.v r45, C0.e r46) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.F.a(d1.E, long, A0.q, float, long, h1.s, h1.o, h1.p, h1.i, java.lang.String, long, o1.a, o1.p, k1.b, long, o1.l, A0.P, d1.v, C0.e):d1.E");
    }

    public static final Object b(Object obj, Object obj2, float f6) {
        return ((double) f6) < 0.5d ? obj : obj2;
    }

    public static final long c(long j10, long j11, float f6) {
        q1.x[] xVarArr = q1.v.f54263b;
        long j12 = j10 & 1095216660480L;
        if (j12 != 0) {
            long j13 = 1095216660480L & j11;
            if (j13 != 0) {
                if (j12 == 0 || j13 == 0) {
                    q1.m.a("Cannot perform operation for Unspecified type.");
                }
                if (!q1.x.a(q1.v.b(j10), q1.v.b(j11))) {
                    q1.m.a("Cannot perform operation for " + ((Object) q1.x.b(q1.v.b(j10))) + " and " + ((Object) q1.x.b(q1.v.b(j11))));
                }
                return q1.w.l(q1.s.g(q1.v.c(j10), q1.v.c(j11), f6), j12);
            }
        }
        return ((q1.v) b(new q1.v(j10), new q1.v(j11), f6)).f54265a;
    }
}
