package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.Task;
import dl.C3067t;
import java.math.RoundingMode;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.recaptcha.internal.t6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2550t6 {

    /* renamed from: a, reason: collision with root package name */
    public static final P f32665a = new P(19);

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f32666b = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f32667c = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f32668d = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f32669e = {67108863, 33554431};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f32670f = {26, 25};

    public static long A(int i10, byte[] bArr) {
        return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48) | ((bArr[i10 + 7] & 255) << 56);
    }

    public static void B(long[] jArr, long[] jArr2, long[] jArr3) {
        long j10 = jArr2[0];
        long j11 = jArr3[0];
        long j12 = j10 * j11;
        long j13 = jArr3[1];
        long j14 = jArr2[1];
        long j15 = (j14 * j11) + (j10 * j13);
        long j16 = jArr3[2];
        long j17 = jArr2[2];
        long j18 = ((j14 + j14) * j13) + (j10 * j16) + (j17 * j11);
        long j19 = jArr3[3];
        long j20 = jArr2[3];
        long j21 = (j14 * j16) + (j17 * j13) + (j10 * j19) + (j20 * j11);
        long j22 = jArr3[4];
        long j23 = jArr2[4];
        long j24 = (j14 * j19) + (j20 * j13);
        long j25 = j24 + j24 + (j17 * j16) + (j10 * j22) + (j23 * j11);
        long j26 = jArr3[5];
        long j27 = jArr2[5];
        long j28 = (j17 * j19) + (j20 * j16) + (j14 * j22) + (j23 * j13) + (j10 * j26) + (j27 * j11);
        long j29 = jArr3[6];
        long j30 = jArr2[6];
        long j31 = (j20 * j19) + (j14 * j26) + (j27 * j13);
        long j32 = j31 + j31 + (j17 * j22) + (j23 * j16) + (j10 * j29) + (j30 * j11);
        long j33 = jArr3[7];
        long j34 = jArr2[7];
        long j35 = (j20 * j22) + (j23 * j19) + (j17 * j26) + (j27 * j16) + (j14 * j29) + (j30 * j13) + (j10 * j33) + (j34 * j11);
        long j36 = jArr3[8];
        long j37 = jArr2[8];
        long j38 = (j20 * j26) + (j27 * j19) + (j14 * j33) + (j34 * j13);
        long j39 = j38 + j38 + (j23 * j22) + (j17 * j29) + (j30 * j16) + (j10 * j36) + (j37 * j11);
        long j40 = jArr3[9];
        long j41 = jArr2[9];
        long j42 = (j23 * j26) + (j27 * j22) + (j20 * j29) + (j30 * j19) + (j17 * j33) + (j34 * j16) + (j14 * j36) + (j37 * j13) + (j10 * j40) + (j11 * j41);
        long j43 = (j27 * j26) + (j20 * j33) + (j34 * j19) + (j14 * j40) + (j13 * j41);
        long j44 = (j27 * j33) + (j34 * j26) + (j20 * j40) + (j19 * j41);
        long j45 = (j34 * j33) + (j27 * j40) + (j26 * j41);
        long j46 = (j34 * j36) + (j37 * j33) + (j30 * j40) + (j29 * j41);
        long j47 = (j33 * j41) + (j34 * j40);
        v(new long[]{j12, j15, j18, j21, j25, j28, j32, j35, j39, j42, j43 + j43 + (j23 * j29) + (j30 * j22) + (j17 * j36) + (j37 * j16), (j27 * j29) + (j30 * j26) + (j23 * j33) + (j34 * j22) + (j20 * j36) + (j37 * j19) + (j17 * j40) + (j16 * j41), j44 + j44 + (j30 * j29) + (j23 * j36) + (j37 * j22), (j30 * j33) + (j34 * j29) + (j27 * j36) + (j37 * j26) + (j23 * j40) + (j22 * j41), j45 + j45 + (j30 * j36) + (j37 * j29), j46, j47 + j47 + (j37 * j36), (j36 * j41) + (j37 * j40), (j41 + j41) * j40}, jArr);
    }

    public static int C(byte[] bArr, int i10, com.google.android.gms.internal.measurement.P p10) {
        int a2 = a(bArr, i10, p10);
        int i11 = p10.f29856a;
        if (i11 < 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - a2) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            p10.f29858c = E.f31594b;
            return a2;
        }
        p10.f29858c = E.J(a2, i11, bArr);
        return a2 + i11;
    }

    public static void D(long[] jArr, long[] jArr2) {
        long j10 = jArr2[0];
        long j11 = j10 * j10;
        long j12 = jArr2[1];
        long j13 = (j10 + j10) * j12;
        long j14 = jArr2[2];
        long j15 = (j10 * j14) + (j12 * j12);
        long j16 = jArr2[3];
        long j17 = (j10 * j16) + (j12 * j14);
        long j18 = jArr2[4];
        long j19 = (j14 * j14) + (j12 * 4 * j16) + ((j10 + j10) * j18);
        long j20 = jArr2[5];
        long j21 = (j14 * j16) + (j12 * j18) + (j10 * j20);
        long j22 = jArr2[6];
        long j23 = (j16 * j16) + (j14 * j18) + (j10 * j22) + ((j12 + j12) * j20);
        long j24 = jArr2[7];
        long j25 = (j16 * j18) + (j14 * j20) + (j12 * j22) + (j10 * j24);
        long j26 = jArr2[8];
        long j27 = (j16 * j20) + (j12 * j24);
        long j28 = j27 + j27 + (j14 * j22) + (j10 * j26);
        long j29 = j28 + j28 + (j18 * j18);
        long j30 = jArr2[9];
        long j31 = (j18 * j20) + (j16 * j22) + (j14 * j24) + (j12 * j26) + (j10 * j30);
        long j32 = (j12 * j30) + (j16 * j24);
        long j33 = j32 + j32 + (j20 * j20) + (j18 * j22) + (j14 * j26);
        long j34 = (j20 * j22) + (j18 * j24) + (j16 * j26) + (j14 * j30);
        long j35 = (j16 * j30) + (j20 * j24);
        long j36 = j35 + j35 + (j18 * j26);
        long j37 = j36 + j36 + (j22 * j22);
        long j38 = (j22 * j24) + (j20 * j26) + (j18 * j30);
        long j39 = (j24 * j24) + (j22 * j26) + ((j20 + j20) * j30);
        long j40 = (j22 * j30) + (j24 * j26);
        v(new long[]{j11, j13, j15 + j15, j17 + j17, j19, j21 + j21, j23 + j23, j25 + j25, j29, j31 + j31, j33 + j33, j34 + j34, j37, j38 + j38, j39 + j39, j40 + j40, (j24 * 4 * j30) + (j26 * j26), (j26 + j26) * j30, (j30 + j30) * j30}, jArr);
    }

    public static int E(InterfaceC2580x0 interfaceC2580x0, byte[] bArr, int i10, int i11, com.google.android.gms.internal.measurement.P p10) {
        T b7 = interfaceC2580x0.b();
        int H4 = H(b7, interfaceC2580x0, bArr, i10, i11, p10);
        interfaceC2580x0.d(b7);
        p10.f29858c = b7;
        return H4;
    }

    public static long[] F(byte[] bArr) {
        long[] jArr = new long[10];
        for (int i10 = 0; i10 < 10; i10++) {
            int i11 = f32667c[i10];
            jArr[i10] = (((((bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8)) | ((bArr[i11 + 2] & 255) << 16)) | ((bArr[i11 + 3] & 255) << 24)) >> f32668d[i10]) & f32669e[i10 & 1];
        }
        return jArr;
    }

    public static byte[] G(long[] jArr) {
        long j10;
        int[] iArr;
        int i10;
        int[] iArr2;
        long[] copyOf = Arrays.copyOf(jArr, 10);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            j10 = 19;
            iArr = f32670f;
            if (i12 >= 2) {
                break;
            }
            int i13 = 0;
            while (i13 < 9) {
                long j11 = copyOf[i13];
                int i14 = -((int) (((j11 >> 31) & j11) >> iArr[i13 & 1]));
                copyOf[i13] = j11 + (i14 << r15);
                i13++;
                copyOf[i13] = copyOf[i13] - i14;
            }
            long j12 = copyOf[9];
            copyOf[9] = j12 + (r6 << 25);
            copyOf[0] = copyOf[0] - ((-((int) (((j12 >> 31) & j12) >> 25))) * 19);
            i12++;
        }
        long j13 = copyOf[0];
        copyOf[0] = j13 + (r3 << 26);
        copyOf[1] = copyOf[1] - (-((int) (((j13 >> 31) & j13) >> 26)));
        int i15 = 0;
        while (true) {
            iArr2 = f32669e;
            if (i15 >= 2) {
                break;
            }
            int i16 = i11;
            while (i16 < 9) {
                long j14 = copyOf[i16];
                int i17 = i11;
                long j15 = j14 >> iArr[i16 & 1];
                copyOf[i16] = iArr2[r16] & j14;
                i16++;
                copyOf[i16] = copyOf[i16] + ((int) j15);
                i11 = i17;
                i15 = i15;
                j10 = j10;
            }
            i15++;
        }
        int i18 = i11;
        copyOf[9] = copyOf[9] & 33554431;
        copyOf[i18] = (((int) (r2 >> 25)) * j10) + copyOf[i18];
        int i19 = ~((((int) r4) - 67108845) >> 31);
        for (int i20 = 1; i20 < 10; i20++) {
            int i21 = ~(((int) copyOf[i20]) ^ iArr2[i20 & 1]);
            int i22 = i21 & (i21 << 16);
            int i23 = i22 & (i22 << 8);
            int i24 = i23 & (i23 << 4);
            int i25 = i24 & (i24 << 2);
            i19 &= (i25 & (i25 + i25)) >> 31;
        }
        copyOf[i18] = copyOf[i18] - (67108845 & i19);
        long j16 = 33554431 & i19;
        copyOf[1] = copyOf[1] - j16;
        for (i10 = 2; i10 < 10; i10 += 2) {
            copyOf[i10] = copyOf[i10] - (67108863 & i19);
            int i26 = i10 + 1;
            copyOf[i26] = copyOf[i26] - j16;
        }
        for (int i27 = i18; i27 < 10; i27++) {
            copyOf[i27] = copyOf[i27] << f32668d[i27];
        }
        byte[] bArr = new byte[32];
        for (int i28 = i18; i28 < 10; i28++) {
            int i29 = f32667c[i28];
            long j17 = bArr[i29];
            long j18 = copyOf[i28];
            bArr[i29] = (byte) (j17 | (j18 & 255));
            bArr[i29 + 1] = (byte) (bArr[r5] | ((j18 >> 8) & 255));
            bArr[i29 + 2] = (byte) (bArr[r5] | ((j18 >> 16) & 255));
            bArr[i29 + 3] = (byte) (bArr[r4] | ((j18 >> 24) & 255));
        }
        return bArr;
    }

    public static int H(Object obj, InterfaceC2580x0 interfaceC2580x0, byte[] bArr, int i10, int i11, com.google.android.gms.internal.measurement.P p10) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = o(i13, bArr, i12, p10);
            i13 = p10.f29856a;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i15 = p10.f29859d + 1;
        p10.f29859d = i15;
        if (i15 >= 100) {
            throw new C2392c0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i16 = i14 + i13;
        interfaceC2580x0.j(obj, bArr, i14, i16, p10);
        p10.f29859d--;
        p10.f29858c = obj;
        return i16;
    }

    public static int I(Object obj, InterfaceC2580x0 interfaceC2580x0, byte[] bArr, int i10, int i11, int i12, com.google.android.gms.internal.measurement.P p10) {
        C2491n0 c2491n0 = (C2491n0) interfaceC2580x0;
        int i13 = p10.f29859d + 1;
        p10.f29859d = i13;
        if (i13 >= 100) {
            throw new C2392c0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int x10 = c2491n0.x(obj, bArr, i10, i11, i12, p10);
        p10.f29859d--;
        p10.f29858c = obj;
        return x10;
    }

    public static int J(int i10, byte[] bArr, int i11, int i12, Z z5, com.google.android.gms.internal.measurement.P p10) {
        U u = (U) z5;
        int a2 = a(bArr, i11, p10);
        u.s(p10.f29856a);
        while (a2 < i12) {
            int a10 = a(bArr, a2, p10);
            if (i10 != p10.f29856a) {
                break;
            }
            a2 = a(bArr, a10, p10);
            u.s(p10.f29856a);
        }
        return a2;
    }

    public static int K(byte[] bArr, int i10, Z z5, com.google.android.gms.internal.measurement.P p10) {
        U u = (U) z5;
        int a2 = a(bArr, i10, p10);
        int i11 = p10.f29856a;
        if (i11 < 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - a2) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i12 = i11 + a2;
        while (a2 < i12) {
            a2 = a(bArr, a2, p10);
            u.s(p10.f29856a);
        }
        if (a2 == i12) {
            return a2;
        }
        throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int L(InterfaceC2580x0 interfaceC2580x0, int i10, byte[] bArr, int i11, int i12, Z z5, com.google.android.gms.internal.measurement.P p10) {
        int E10 = E(interfaceC2580x0, bArr, i11, i12, p10);
        z5.add(p10.f29858c);
        while (E10 < i12) {
            int a2 = a(bArr, E10, p10);
            if (i10 != p10.f29856a) {
                break;
            }
            E10 = E(interfaceC2580x0, bArr, a2, i12, p10);
            z5.add(p10.f29858c);
        }
        return E10;
    }

    public static int M(int i10, byte[] bArr, int i11, int i12, D0 d02, com.google.android.gms.internal.measurement.P p10) {
        if ((i10 >>> 3) == 0) {
            throw new C2392c0("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int t9 = t(bArr, i11, p10);
            d02.d(i10, Long.valueOf(p10.f29857b));
            return t9;
        }
        if (i13 == 1) {
            d02.d(i10, Long.valueOf(A(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int a2 = a(bArr, i11, p10);
            int i14 = p10.f29856a;
            if (i14 < 0) {
                throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - a2) {
                throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                d02.d(i10, E.f31594b);
            } else {
                d02.d(i10, E.J(a2, i14, bArr));
            }
            return a2 + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C2392c0("Protocol message contained an invalid tag (zero).");
            }
            d02.d(i10, Integer.valueOf(x(i11, bArr)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        D0 a10 = D0.a();
        int i16 = p10.f29859d + 1;
        p10.f29859d = i16;
        if (i16 >= 100) {
            throw new C2392c0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int a11 = a(bArr, i11, p10);
            int i18 = p10.f29856a;
            if (i18 == i15) {
                i17 = i18;
                i11 = a11;
                break;
            }
            i11 = M(i18, bArr, a11, i12, a10, p10);
            i17 = i18;
        }
        p10.f29859d--;
        if (i11 > i12 || i17 != i15) {
            throw new C2392c0("Failed to parse the message.");
        }
        d02.d(i10, a10);
        return i11;
    }

    public static int a(byte[] bArr, int i10, com.google.android.gms.internal.measurement.P p10) {
        int i11 = i10 + 1;
        byte b7 = bArr[i10];
        if (b7 < 0) {
            return o(b7, bArr, i11, p10);
        }
        p10.f29856a = b7;
        return i11;
    }

    public static final W2 b(Y2 y22, C2421f2 c2421f2) {
        C2394c2 c2394c2 = (C2394c2) c2421f2.j();
        int b7 = y22.b();
        c2394c2.b();
        ((C2421f2) c2394c2.f31925b).A(b7);
        return new W2(y22.b(), (C2421f2) c2394c2.e());
    }

    public static final C3067t c(Task task) {
        C3067t a2 = dl.J.a();
        task.b(G3.f31680a, new C2446i0(a2));
        return a2;
    }

    public static Object d(int i10) {
        if (i10 < 2 || i10 > 1073741824 || Integer.highestOneBit(i10) != i10) {
            throw new IllegalArgumentException(A.B.j(i10, "must be power of 2 between 2^1 and 2^30: ", new StringBuilder(String.valueOf(i10).length() + 41)));
        }
        return i10 <= 256 ? new byte[i10] : i10 <= 65536 ? new short[i10] : new int[i10];
    }

    public static final String e(EnumC2456j1 enumC2456j1) {
        if (enumC2456j1 != EnumC2456j1.UNRECOGNIZED) {
            int i10 = enumC2456j1.f32432a;
            return A.B.j(i10, "c", new StringBuilder(String.valueOf(i10).length() + 1));
        }
        enumC2456j1.getClass();
        AbstractC2374a0.a();
        throw null;
    }

    public static String f(String str, Object... objArr) {
        int length;
        int indexOf;
        StringBuilder sb2 = new StringBuilder(str.length() + (objArr.length * 16));
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = objArr.length;
            if (i10 >= length || (indexOf = str.indexOf("%s", i11)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i11, indexOf);
            sb2.append(r(objArr[i10]));
            i11 = indexOf + 2;
            i10++;
        }
        sb2.append((CharSequence) str, i11, str.length());
        if (i10 < length) {
            String str2 = " [";
            while (i10 < objArr.length) {
                sb2.append(str2);
                sb2.append(r(objArr[i10]));
                i10++;
                str2 = ", ";
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static String g(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length);
        for (byte b7 : bArr) {
            if (b7 == 34) {
                sb2.append("\\\"");
            } else if (b7 == 39) {
                sb2.append("\\'");
            } else if (b7 != 92) {
                switch (b7) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b7 < 32 || b7 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b7 >>> 6) & 3) + 48));
                            sb2.append((char) (((b7 >>> 3) & 7) + 48));
                            sb2.append((char) ((b7 & 7) + 48));
                            break;
                        } else {
                            sb2.append((char) b7);
                            break;
                        }
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static Provider h() {
        for (int i10 = 0; i10 < 3; i10++) {
            Provider provider = Security.getProvider(f32666b[i10]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    public static void i(int i10, Object obj) {
        if (obj == null) {
            throw new NullPointerException(A.B.j(i10, "at index ", new StringBuilder(String.valueOf(i10).length() + 9)));
        }
    }

    public static void j(long[] jArr, long[] jArr2, int i10) {
        for (int i11 = 0; i11 < 10; i11++) {
            int i12 = (int) jArr[i11];
            jArr[i11] = ((-i10) & (((int) jArr2[i11]) ^ i12)) ^ i12;
        }
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 0; i10 < 10; i10++) {
            jArr[i10] = jArr2[i10] + jArr3[i10];
        }
    }

    public static boolean l(int i10) {
        Boolean bool;
        if (i10 - 1 == 0) {
            return !AbstractC2389b6.a();
        }
        if (!AbstractC2389b6.a()) {
            return true;
        }
        try {
            bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            AbstractC2389b6.f32199a.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }

    public static int m(int i10, int i11) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i11 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i12 = i10 / i11;
        int i13 = i10 - (i11 * i12);
        if (i13 == 0) {
            return i12;
        }
        int i14 = ((i10 ^ i11) >> 31) | 1;
        switch (T5.f32034a[roundingMode.ordinal()]) {
            case 1:
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return i12;
            case 3:
                if (i14 >= 0) {
                    return i12;
                }
                break;
            case 4:
                break;
            case 5:
                if (i14 <= 0) {
                    return i12;
                }
                break;
            case 6:
            case 7:
            case 8:
                int abs = Math.abs(i13);
                int abs2 = abs - (Math.abs(i11) - abs);
                if (abs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i12;
                }
                if (abs2 <= 0) {
                    return i12;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i12 + i14;
    }

    public static int n(int i10, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i10] & 255 : obj instanceof short[] ? (char) ((short[]) obj)[i10] : ((int[]) obj)[i10];
    }

    public static int o(int i10, byte[] bArr, int i11, com.google.android.gms.internal.measurement.P p10) {
        byte b7 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b7 >= 0) {
            p10.f29856a = i13 | (b7 << 7);
            return i12;
        }
        int i14 = i13 | ((b7 & Byte.MAX_VALUE) << 7);
        int i15 = i11 + 2;
        byte b8 = bArr[i12];
        if (b8 >= 0) {
            p10.f29856a = i14 | (b8 << 14);
            return i15;
        }
        int i16 = i14 | ((b8 & Byte.MAX_VALUE) << 14);
        int i17 = i11 + 3;
        byte b10 = bArr[i15];
        if (b10 >= 0) {
            p10.f29856a = i16 | (b10 << 21);
            return i17;
        }
        int i18 = i16 | ((b10 & Byte.MAX_VALUE) << 21);
        int i19 = i11 + 4;
        byte b11 = bArr[i17];
        if (b11 >= 0) {
            p10.f29856a = i18 | (b11 << 28);
            return i19;
        }
        int i20 = i18 | ((b11 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                p10.f29856a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static final V2 p(Y2 y22, C2376a2 c2376a2) {
        Z1 z12 = (Z1) c2376a2.j();
        int b7 = y22.b();
        z12.b();
        ((C2376a2) z12.f31925b).x(b7);
        return new V2(y22.b(), (C2376a2) z12.e());
    }

    public static String q(EnumC2499o enumC2499o) {
        int ordinal = enumC2499o.ordinal();
        if (ordinal == 0) {
            return "SHA-1";
        }
        if (ordinal == 1) {
            return "SHA-224";
        }
        if (ordinal == 2) {
            return "SHA-256";
        }
        if (ordinal == 3) {
            return "SHA-384";
        }
        if (ordinal == 4) {
            return "SHA-512";
        }
        throw new GeneralSecurityException("Unsupported hash ".concat(enumC2499o.toString()));
    }

    public static String r(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e10) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String u = Rh.C.u(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(u), (Throwable) e10);
            String name2 = e10.getClass().getName();
            StringBuilder sb2 = new StringBuilder(u.length() + 8 + name2.length() + 1);
            A.B.z(sb2, "<", u, " threw ", name2);
            sb2.append(">");
            return sb2.toString();
        }
    }

    public static void s(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 0; i10 < 10; i10++) {
            jArr[i10] = jArr2[i10] - jArr3[i10];
        }
    }

    public static int t(byte[] bArr, int i10, com.google.android.gms.internal.measurement.P p10) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            p10.f29857b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b7 = bArr[i11];
        long j11 = (j10 & 127) | ((b7 & Byte.MAX_VALUE) << 7);
        int i13 = 7;
        while (b7 < 0) {
            int i14 = i12 + 1;
            i13 += 7;
            j11 |= (r10 & Byte.MAX_VALUE) << i13;
            b7 = bArr[i12];
            i12 = i14;
        }
        p10.f29857b = j11;
        return i12;
    }

    public static void u(int i10, int i11, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }

    public static void v(long[] jArr, long[] jArr2) {
        int length = jArr.length;
        if (length != 19) {
            long[] jArr3 = new long[19];
            System.arraycopy(jArr, 0, jArr3, 0, length);
            jArr = jArr3;
        }
        long j10 = jArr[8];
        long j11 = jArr[18];
        long j12 = j10 + (j11 << 4);
        jArr[8] = j12;
        long j13 = j11 + j11 + j12;
        jArr[8] = j13;
        jArr[8] = j13 + j11;
        long j14 = jArr[7];
        long j15 = jArr[17];
        long j16 = j14 + (j15 << 4);
        jArr[7] = j16;
        long j17 = j15 + j15 + j16;
        jArr[7] = j17;
        jArr[7] = j17 + j15;
        long j18 = jArr[6];
        long j19 = jArr[16];
        long j20 = j18 + (j19 << 4);
        jArr[6] = j20;
        long j21 = j19 + j19 + j20;
        jArr[6] = j21;
        jArr[6] = j21 + j19;
        long j22 = jArr[5];
        long j23 = jArr[15];
        long j24 = j22 + (j23 << 4);
        jArr[5] = j24;
        long j25 = j23 + j23 + j24;
        jArr[5] = j25;
        jArr[5] = j25 + j23;
        long j26 = jArr[4];
        long j27 = jArr[14];
        long j28 = j26 + (j27 << 4);
        jArr[4] = j28;
        long j29 = j27 + j27 + j28;
        jArr[4] = j29;
        jArr[4] = j29 + j27;
        long j30 = jArr[3];
        long j31 = jArr[13];
        long j32 = j30 + (j31 << 4);
        jArr[3] = j32;
        long j33 = j31 + j31 + j32;
        jArr[3] = j33;
        jArr[3] = j33 + j31;
        long j34 = jArr[2];
        long j35 = jArr[12];
        long j36 = j34 + (j35 << 4);
        jArr[2] = j36;
        long j37 = j35 + j35 + j36;
        jArr[2] = j37;
        jArr[2] = j37 + j35;
        long j38 = jArr[1];
        long j39 = jArr[11];
        long j40 = j38 + (j39 << 4);
        jArr[1] = j40;
        long j41 = j39 + j39 + j40;
        jArr[1] = j41;
        jArr[1] = j41 + j39;
        long j42 = jArr[0];
        long j43 = jArr[10];
        long j44 = j42 + (j43 << 4);
        jArr[0] = j44;
        long j45 = j43 + j43 + j44;
        jArr[0] = j45;
        jArr[0] = j45 + j43;
        y(jArr);
        System.arraycopy(jArr, 0, jArr2, 0, 10);
    }

    public static byte[] w(byte[] bArr) {
        int length;
        int i10 = 0;
        while (true) {
            length = bArr.length;
            if (i10 >= length || bArr[i10] != 0) {
                break;
            }
            i10++;
        }
        if (i10 == length) {
            i10 = length - 1;
        }
        int i11 = (bArr[i10] & 128) == 128 ? 1 : 0;
        int i12 = length - i10;
        byte[] bArr2 = new byte[i12 + i11];
        System.arraycopy(bArr, i10, bArr2, i11, i12);
        return bArr2;
    }

    public static int x(int i10, byte[] bArr) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static void y(long[] jArr) {
        jArr[10] = 0;
        int i10 = 0;
        while (i10 < 10) {
            long j10 = jArr[i10];
            long j11 = j10 / 67108864;
            jArr[i10] = j10 - (j11 << 26);
            int i11 = i10 + 1;
            long j12 = jArr[i11] + j11;
            jArr[i11] = j12;
            long j13 = j12 / 33554432;
            jArr[i11] = j12 - (j13 << 25);
            i10 += 2;
            jArr[i10] = jArr[i10] + j13;
        }
        long j14 = jArr[0];
        long j15 = jArr[10];
        long j16 = j14 + (j15 << 4);
        jArr[0] = j16;
        long j17 = j15 + j15 + j16;
        jArr[0] = j17;
        long j18 = j17 + j15;
        jArr[0] = j18;
        jArr[10] = 0;
        long j19 = j18 / 67108864;
        jArr[0] = j18 - (j19 << 26);
        jArr[1] = jArr[1] + j19;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (r5 != (-1)) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        u(r1, r7, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r12[r5] = (r12[r5] & r4) | (r7 & r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int z(java.lang.Object r8, java.lang.Object r9, int r10, java.lang.Object r11, int[] r12, java.lang.Object[] r13, java.lang.Object[] r14) {
        /*
            int r0 = com.google.android.recaptcha.internal.M6.j(r8)
            r1 = r0 & r10
            int r2 = n(r1, r11)
            r3 = -1
            if (r2 == 0) goto L3e
            int r4 = ~r10
            r0 = r0 & r4
            r5 = r3
        L10:
            int r2 = r2 + r3
            r6 = r12[r2]
            r7 = r6 & r10
            r6 = r6 & r4
            if (r6 != r0) goto L39
            r6 = r13[r2]
            boolean r6 = java.util.Objects.equals(r8, r6)
            if (r6 == 0) goto L39
            if (r14 == 0) goto L2a
            r6 = r14[r2]
            boolean r6 = java.util.Objects.equals(r9, r6)
            if (r6 == 0) goto L39
        L2a:
            if (r5 != r3) goto L30
            u(r1, r7, r11)
            return r2
        L30:
            r8 = r12[r5]
            r8 = r8 & r4
            r9 = r7 & r10
            r8 = r8 | r9
            r12[r5] = r8
            return r2
        L39:
            if (r7 == 0) goto L3e
            r5 = r2
            r2 = r7
            goto L10
        L3e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.AbstractC2550t6.z(java.lang.Object, java.lang.Object, int, java.lang.Object, int[], java.lang.Object[], java.lang.Object[]):int");
    }
}
