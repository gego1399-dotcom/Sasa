package y3;

import C2.P;
import C2.x;
import C2.y;
import hd.J;
import hd.l0;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import mi.C4315u0;
import r2.AbstractC4687a;
import t3.C4849a;
import z2.D;
import z2.E;

/* renamed from: y3.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5299i extends AbstractC4687a {

    /* renamed from: c, reason: collision with root package name */
    public static final C4315u0 f58222c = new C4315u0(18);

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC5297g f58223b;

    public C5299i(InterfaceC5297g interfaceC5297g) {
        super(1);
        this.f58223b = interfaceC5297g;
    }

    public static int A(int i10, byte[] bArr) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    public static int B(int i10, y yVar) {
        byte[] bArr = yVar.f2399a;
        int i11 = yVar.f2400b;
        int i12 = i11;
        while (true) {
            int i13 = i12 + 1;
            if (i13 >= i11 + i10) {
                return i10;
            }
            if ((bArr[i12] & 255) == 255 && bArr[i13] == 0) {
                System.arraycopy(bArr, i12 + 2, bArr, i13, (i10 - (i12 - i11)) - 2);
                i10--;
            }
            i12 = i13;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        if ((r10 & 1) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0087, code lost:
    
        if ((r10 & 128) != 0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean C(C2.y r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.f2400b
        L6:
            int r3 = r1.a()     // Catch: java.lang.Throwable -> L20
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lac
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L23
            int r7 = r1.m()     // Catch: java.lang.Throwable -> L20
            long r8 = r1.B()     // Catch: java.lang.Throwable -> L20
            int r10 = r1.G()     // Catch: java.lang.Throwable -> L20
            goto L2d
        L20:
            r0 = move-exception
            goto Lb0
        L23:
            int r7 = r1.C()     // Catch: java.lang.Throwable -> L20
            int r8 = r1.C()     // Catch: java.lang.Throwable -> L20
            long r8 = (long) r8
            r10 = r6
        L2d:
            r11 = 0
            if (r7 != 0) goto L3b
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3b
            if (r10 != 0) goto L3b
            r1.M(r2)
            return r4
        L3b:
            r7 = 4
            if (r0 != r7) goto L6c
            if (r21 != 0) goto L6c
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4c
            r1.M(r2)
            return r6
        L4c:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6c:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L74
            r3 = r4
            goto L75
        L74:
            r3 = r6
        L75:
            r7 = r10 & 1
            if (r7 == 0) goto L7a
            goto L8c
        L7a:
            r4 = r6
            goto L8c
        L7c:
            if (r0 != r3) goto L8a
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = r4
            goto L85
        L84:
            r3 = r6
        L85:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L7a
            goto L8c
        L8a:
            r3 = r6
            r4 = r3
        L8c:
            if (r4 == 0) goto L90
            int r3 = r3 + 4
        L90:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L99
            r1.M(r2)
            return r6
        L99:
            int r3 = r1.a()     // Catch: java.lang.Throwable -> L20
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La6
            r1.M(r2)
            return r6
        La6:
            int r3 = (int) r8
            r1.N(r3)     // Catch: java.lang.Throwable -> L20
            goto L6
        Lac:
            r1.M(r2)
            return r4
        Lb0:
            r1.M(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.C5299i.C(C2.y, int, int, boolean):boolean");
    }

    public static C5291a i(y yVar, int i10, int i11) {
        int A9;
        String concat;
        int z5 = yVar.z();
        Charset x10 = x(z5);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        yVar.k(0, i12, bArr);
        if (i11 == 2) {
            concat = "image/" + za.f.C0(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(concat)) {
                concat = "image/jpeg";
            }
            A9 = 2;
        } else {
            A9 = A(0, bArr);
            String C02 = za.f.C0(new String(bArr, 0, A9, StandardCharsets.ISO_8859_1));
            concat = C02.indexOf(47) == -1 ? "image/".concat(C02) : C02;
        }
        int i13 = bArr[A9 + 1] & 255;
        int i14 = A9 + 2;
        int z6 = z(i14, z5, bArr);
        String str = new String(bArr, i14, z6 - i14, x10);
        int w6 = w(z5) + z6;
        return new C5291a(concat, str, i13, i12 <= w6 ? P.f2294b : Arrays.copyOfRange(bArr, w6, i12));
    }

    public static C5293c j(y yVar, int i10, int i11, boolean z5, int i12, InterfaceC5297g interfaceC5297g) {
        int i13 = yVar.f2400b;
        int A9 = A(i13, yVar.f2399a);
        String str = new String(yVar.f2399a, i13, A9 - i13, StandardCharsets.ISO_8859_1);
        yVar.M(A9 + 1);
        int m = yVar.m();
        int m6 = yVar.m();
        long B10 = yVar.B();
        if (B10 == 4294967295L) {
            B10 = -1;
        }
        long B11 = yVar.B();
        long j10 = B11 == 4294967295L ? -1L : B11;
        ArrayList arrayList = new ArrayList();
        int i14 = i13 + i10;
        while (yVar.f2400b < i14) {
            AbstractC5300j m8 = m(i11, yVar, z5, i12, interfaceC5297g);
            if (m8 != null) {
                arrayList.add(m8);
            }
        }
        return new C5293c(str, m, m6, B10, j10, (AbstractC5300j[]) arrayList.toArray(new AbstractC5300j[0]));
    }

    public static C5294d k(y yVar, int i10, int i11, boolean z5, int i12, InterfaceC5297g interfaceC5297g) {
        int i13 = yVar.f2400b;
        int A9 = A(i13, yVar.f2399a);
        String str = new String(yVar.f2399a, i13, A9 - i13, StandardCharsets.ISO_8859_1);
        yVar.M(A9 + 1);
        int z6 = yVar.z();
        boolean z10 = (z6 & 2) != 0;
        boolean z11 = (z6 & 1) != 0;
        int z12 = yVar.z();
        String[] strArr = new String[z12];
        for (int i14 = 0; i14 < z12; i14++) {
            int i15 = yVar.f2400b;
            int A10 = A(i15, yVar.f2399a);
            strArr[i14] = new String(yVar.f2399a, i15, A10 - i15, StandardCharsets.ISO_8859_1);
            yVar.M(A10 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i16 = i13 + i10;
        while (yVar.f2400b < i16) {
            AbstractC5300j m = m(i11, yVar, z5, i12, interfaceC5297g);
            if (m != null) {
                arrayList.add(m);
            }
        }
        return new C5294d(str, z10, z11, strArr, (AbstractC5300j[]) arrayList.toArray(new AbstractC5300j[0]));
    }

    public static C5295e l(int i10, y yVar) {
        if (i10 < 4) {
            return null;
        }
        int z5 = yVar.z();
        Charset x10 = x(z5);
        byte[] bArr = new byte[3];
        yVar.k(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        yVar.k(0, i11, bArr2);
        int z6 = z(0, z5, bArr2);
        String str2 = new String(bArr2, 0, z6, x10);
        int w6 = w(z5) + z6;
        return new C5295e(str, str2, q(bArr2, w6, z(w6, z5, bArr2), x10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x01b2, code lost:
    
        if (r5 == 67) goto L142;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0251  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [y3.j] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [C2.y] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static y3.AbstractC5300j m(int r19, C2.y r20, boolean r21, int r22, y3.InterfaceC5297g r23) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.C5299i.m(int, C2.y, boolean, int, y3.g):y3.j");
    }

    public static C5296f n(int i10, y yVar) {
        int z5 = yVar.z();
        Charset x10 = x(z5);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        yVar.k(0, i11, bArr);
        int A9 = A(0, bArr);
        String p10 = E.p(new String(bArr, 0, A9, StandardCharsets.ISO_8859_1));
        int i12 = A9 + 1;
        int z6 = z(i12, z5, bArr);
        String q5 = q(bArr, i12, z6, x10);
        int w6 = w(z5) + z6;
        int z10 = z(w6, z5, bArr);
        String q10 = q(bArr, w6, z10, x10);
        int w10 = w(z5) + z10;
        return new C5296f(p10, q5, q10, i11 <= w10 ? P.f2294b : Arrays.copyOfRange(bArr, w10, i11));
    }

    public static C5303m o(int i10, y yVar) {
        int G5 = yVar.G();
        int C9 = yVar.C();
        int C10 = yVar.C();
        int z5 = yVar.z();
        int z6 = yVar.z();
        x xVar = new x();
        xVar.p(yVar);
        int i11 = ((i10 - 10) * 8) / (z5 + z6);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = xVar.i(z5);
            int i14 = xVar.i(z6);
            iArr[i12] = i13;
            iArr2[i12] = i14;
        }
        return new C5303m(G5, C9, iArr, iArr2, C10);
    }

    public static C5304n p(int i10, y yVar) {
        byte[] bArr = new byte[i10];
        yVar.k(0, i10, bArr);
        int A9 = A(0, bArr);
        String str = new String(bArr, 0, A9, StandardCharsets.ISO_8859_1);
        int i11 = A9 + 1;
        return new C5304n(str, i10 <= i11 ? P.f2294b : Arrays.copyOfRange(bArr, i11, i10));
    }

    public static String q(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    public static C5305o r(int i10, y yVar, String str) {
        if (i10 < 1) {
            return null;
        }
        int z5 = yVar.z();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        yVar.k(0, i11, bArr);
        return new C5305o(str, null, s(z5, 0, bArr));
    }

    public static l0 s(int i10, int i11, byte[] bArr) {
        if (i11 >= bArr.length) {
            return J.H("");
        }
        hd.E z5 = J.z();
        int z6 = z(i11, i10, bArr);
        while (i11 < z6) {
            z5.b(new String(bArr, i11, z6 - i11, x(i10)));
            i11 = w(i10) + z6;
            z6 = z(i11, i10, bArr);
        }
        l0 g8 = z5.g();
        return g8.isEmpty() ? J.H("") : g8;
    }

    public static C5305o t(int i10, y yVar) {
        if (i10 < 1) {
            return null;
        }
        int z5 = yVar.z();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        yVar.k(0, i11, bArr);
        int z6 = z(0, z5, bArr);
        return new C5305o("TXXX", new String(bArr, 0, z6, x(z5)), s(z5, w(z5) + z6, bArr));
    }

    public static p u(int i10, y yVar, String str) {
        byte[] bArr = new byte[i10];
        yVar.k(0, i10, bArr);
        return new p(str, null, new String(bArr, 0, A(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static p v(int i10, y yVar) {
        if (i10 < 1) {
            return null;
        }
        int z5 = yVar.z();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        yVar.k(0, i11, bArr);
        int z6 = z(0, z5, bArr);
        String str = new String(bArr, 0, z6, x(z5));
        int w6 = w(z5) + z6;
        return new p("WXXX", str, q(bArr, w6, A(w6, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int w(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    public static Charset x(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    public static String y(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    public static int z(int i10, int i11, byte[] bArr) {
        int A9 = A(i10, bArr);
        if (i11 == 0 || i11 == 3) {
            return A9;
        }
        while (A9 < bArr.length - 1) {
            if ((A9 - i10) % 2 == 0 && bArr[A9 + 1] == 0) {
                return A9;
            }
            A9 = A(A9 + 1, bArr);
        }
        return bArr.length;
    }

    @Override // r2.AbstractC4687a
    public final D d(C4849a c4849a, ByteBuffer byteBuffer) {
        return h(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z2.D h(int r13, byte[] r14) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.C5299i.h(int, byte[]):z2.D");
    }

    public C5299i() {
        this(null);
    }
}
