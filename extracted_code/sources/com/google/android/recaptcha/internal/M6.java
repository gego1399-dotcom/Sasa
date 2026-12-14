package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Arrays;
import vi.C5066c;

/* loaded from: classes3.dex */
public abstract class M6 implements O6 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2398c6 f31854a = new C2398c6(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: b, reason: collision with root package name */
    public static final V2.r f31855b = new V2.r(25, new C5066c(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, 28), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f31856c = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    public static void A(V2.r rVar, Ve.a aVar, C2398c6 c2398c6) {
        C5066c c5066c = (C5066c) aVar.f17033b;
        C5066c c5066c2 = (C5066c) rVar.f16520b;
        long[] jArr = new long[10];
        long[] jArr2 = (long[]) c5066c2.f56856b;
        long[] jArr3 = (long[]) c5066c.f56857c;
        long[] jArr4 = (long[]) c5066c.f56856b;
        AbstractC2550t6.k(jArr2, jArr3, jArr4);
        long[] jArr5 = (long[]) c5066c2.f56857c;
        AbstractC2550t6.s(jArr5, jArr3, jArr4);
        AbstractC2550t6.B(jArr5, jArr5, c2398c6.f32227a);
        long[] jArr6 = c2398c6.f32228b;
        long[] jArr7 = (long[]) c5066c2.f56858d;
        AbstractC2550t6.B(jArr7, jArr2, jArr6);
        long[] jArr8 = (long[]) rVar.f16521c;
        AbstractC2550t6.B(jArr8, (long[]) aVar.f17034c, c2398c6.f32229c);
        c2398c6.a(jArr2, (long[]) c5066c.f56858d);
        AbstractC2550t6.k(jArr, jArr2, jArr2);
        AbstractC2550t6.s(jArr2, jArr7, jArr5);
        AbstractC2550t6.k(jArr5, jArr7, jArr5);
        AbstractC2550t6.s(jArr7, jArr, jArr8);
        AbstractC2550t6.k(jArr8, jArr, jArr8);
    }

    public static void B(V2.r rVar, C5066c c5066c) {
        C5066c c5066c2 = (C5066c) rVar.f16520b;
        long[] jArr = (long[]) c5066c2.f56856b;
        long[] jArr2 = (long[]) c5066c.f56856b;
        long[] jArr3 = new long[10];
        AbstractC2550t6.D(jArr, jArr2);
        long[] jArr4 = (long[]) c5066c2.f56858d;
        long[] jArr5 = (long[]) c5066c.f56857c;
        AbstractC2550t6.D(jArr4, jArr5);
        long[] jArr6 = (long[]) rVar.f16521c;
        AbstractC2550t6.D(jArr6, (long[]) c5066c.f56858d);
        AbstractC2550t6.k(jArr6, jArr6, jArr6);
        long[] jArr7 = (long[]) c5066c2.f56857c;
        AbstractC2550t6.k(jArr7, jArr2, jArr5);
        AbstractC2550t6.D(jArr3, jArr7);
        AbstractC2550t6.k(jArr7, jArr4, jArr);
        AbstractC2550t6.s(jArr4, jArr4, jArr);
        AbstractC2550t6.s(jArr, jArr3, jArr7);
        AbstractC2550t6.s(jArr6, jArr6, jArr4);
    }

    public static int C(int i10, int i11) {
        int i12 = (~(i10 ^ i11)) & 255;
        int i13 = i12 & (i12 << 4);
        int i14 = i13 & (i13 << 2);
        return (i14 & (i14 + i14)) >> 7;
    }

    public static void D(C2398c6 c2398c6, int i10, byte b7) {
        C2398c6[][] c2398c6Arr = AbstractC2416e6.f32297d;
        int i11 = (b7 & 255) >> 7;
        int i12 = (-i11) & b7;
        int i13 = b7 - (i12 + i12);
        c2398c6.b(c2398c6Arr[i10][0], C(i13, 1));
        c2398c6.b(c2398c6Arr[i10][1], C(i13, 2));
        c2398c6.b(c2398c6Arr[i10][2], C(i13, 3));
        c2398c6.b(c2398c6Arr[i10][3], C(i13, 4));
        c2398c6.b(c2398c6Arr[i10][4], C(i13, 5));
        c2398c6.b(c2398c6Arr[i10][5], C(i13, 6));
        c2398c6.b(c2398c6Arr[i10][6], C(i13, 7));
        c2398c6.b(c2398c6Arr[i10][7], C(i13, 8));
        long[] jArr = c2398c6.f32229c;
        long[] jArr2 = c2398c6.f32227a;
        long[] jArr3 = c2398c6.f32228b;
        long[] copyOf = Arrays.copyOf(jArr3, 10);
        long[] copyOf2 = Arrays.copyOf(jArr2, 10);
        long[] copyOf3 = Arrays.copyOf(jArr, 10);
        for (int i14 = 0; i14 < copyOf3.length; i14++) {
            copyOf3[i14] = -copyOf3[i14];
        }
        AbstractC2550t6.j(jArr2, copyOf, i11);
        AbstractC2550t6.j(jArr3, copyOf2, i11);
        AbstractC2550t6.j(jArr, copyOf3, i11);
    }

    public static byte[] E(byte[] bArr) {
        int i10;
        byte[] bArr2 = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            bArr2[i11] = (byte) (1 & ((bArr[i11 >> 3] & 255) >> (i11 & 7)));
        }
        for (int i12 = 0; i12 < 256; i12++) {
            if (bArr2[i12] != 0) {
                for (int i13 = 1; i13 <= 6 && (i10 = i12 + i13) < 256; i13++) {
                    byte b7 = bArr2[i10];
                    if (b7 != 0) {
                        byte b8 = bArr2[i12];
                        int i14 = b7 << i13;
                        int i15 = b8 + i14;
                        if (i15 <= 15) {
                            bArr2[i12] = (byte) i15;
                            bArr2[i10] = 0;
                        } else {
                            int i16 = b8 - i14;
                            if (i16 >= -15) {
                                bArr2[i12] = (byte) i16;
                                while (true) {
                                    if (i10 >= 256) {
                                        break;
                                    }
                                    if (bArr2[i10] == 0) {
                                        bArr2[i10] = 1;
                                        break;
                                    }
                                    bArr2[i10] = 0;
                                    i10++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    public static long F(int i10, byte[] bArr) {
        return ((bArr[i10 + 2] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8);
    }

    public static long G(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | F(i10, bArr);
    }

    public static int a(int i10) {
        return (int) (Integer.rotateLeft((int) (i10 * (-862048943)), 15) * 461845907);
    }

    public static final C2592y3 b(Exception exc, C2592y3 c2592y3) {
        return exc instanceof dl.K0 ? new C2592y3(C2583x3.f32727B0, C2583x3.f32762c, exc.getMessage(), 8) : exc instanceof C2592y3 ? (C2592y3) exc : c2592y3;
    }

    public static void e(EnumC2499o enumC2499o) {
        int ordinal = enumC2499o.ordinal();
        if (ordinal != 2 && ordinal != 3 && ordinal != 4) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(enumC2499o.name())));
        }
    }

    public static void f(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 != null) {
            return;
        }
        String obj3 = obj.toString();
        throw new NullPointerException(Rh.C.u(new StringBuilder(obj3.length() + 26), "null value in entry: ", obj3, "=null"));
    }

    public static byte[] g(String str) {
        byte[] bArr = new byte[19];
        for (int i10 = 0; i10 < 19; i10++) {
            int i11 = i10 + i10;
            int digit = Character.digit(str.charAt(i11), 16);
            int digit2 = Character.digit(str.charAt(i11 + 1), 16);
            if (digit == -1 || digit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i10] = (byte) ((digit * 16) + digit2);
        }
        return bArr;
    }

    public static byte[] h(BigInteger bigInteger) {
        if (bigInteger.signum() != -1) {
            return bigInteger.toByteArray();
        }
        throw new IllegalArgumentException("n must not be negative");
    }

    public static byte[] i(byte[]... bArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 2; i11++) {
            int length = bArr[i11].length;
            if (i10 > Integer.MAX_VALUE - length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            i10 += length;
        }
        byte[] bArr2 = new byte[i10];
        int i12 = 0;
        for (int i13 = 0; i13 < 2; i13++) {
            byte[] bArr3 = bArr[i13];
            int length2 = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i12, length2);
            i12 += length2;
        }
        return bArr2;
    }

    public static int j(Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }

    public static int k(String str) {
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && str.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i11 >= length) {
                break;
            }
            char charAt = str.charAt(i11);
            if (charAt < 2048) {
                i12 += (127 - charAt) >>> 31;
                i11++;
            } else {
                try {
                    int i13 = K0.f31801a;
                    int length2 = str.length();
                    while (i11 < length2) {
                        char charAt2 = str.charAt(i11);
                        if (charAt2 < 2048) {
                            i10 += (127 - charAt2) >>> 31;
                        } else {
                            i10 += 2;
                            if (charAt2 >= 55296 && charAt2 <= 57343) {
                                if (Character.codePointAt(str, i11) < 65536) {
                                    throw new J0(com.google.android.gms.internal.measurement.P.d(length2, i11, (byte) 32, "Unpaired surrogate at index ", " of "));
                                }
                                i11++;
                            }
                        }
                        i11++;
                    }
                    i12 += i10;
                } catch (J0 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
        }
        if (i12 >= length) {
            return i12;
        }
        long j10 = i12 + 4294967296L;
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 34);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(j10);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static void n(int i10) {
        if (i10 < 2048) {
            throw new GeneralSecurityException(String.format("Modulus size is %d; only modulus size >= 2048-bit is supported", Integer.valueOf(i10)));
        }
        if (AbstractC2389b6.a() && i10 != 2048 && i10 != 3072) {
            throw new GeneralSecurityException(String.format("Modulus size is %d; only modulus size of 2048- or 3072-bit is supported in FIPS mode.", Integer.valueOf(i10)));
        }
    }

    public static void o(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 29 + String.valueOf(i10).length());
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static final void p(E e10, ArrayDeque arrayDeque) {
        if (!e10.H()) {
            if (!(e10 instanceof C2571w0)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(e10.getClass())));
            }
            C2571w0 c2571w0 = (C2571w0) e10;
            p(c2571w0.f32708d, arrayDeque);
            p(c2571w0.f32709e, arrayDeque);
            return;
        }
        int binarySearch = Arrays.binarySearch(C2571w0.f32706h, e10.s());
        if (binarySearch < 0) {
            binarySearch = (-(binarySearch + 1)) - 1;
        }
        int M8 = C2571w0.M(binarySearch + 1);
        if (arrayDeque.isEmpty() || ((E) arrayDeque.peek()).s() >= M8) {
            arrayDeque.push(e10);
            return;
        }
        int M10 = C2571w0.M(binarySearch);
        E e11 = (E) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((E) arrayDeque.peek()).s() < M10) {
            e11 = new C2571w0((E) arrayDeque.pop(), e11);
        }
        C2571w0 c2571w02 = new C2571w0(e11, e10);
        while (!arrayDeque.isEmpty()) {
            int binarySearch2 = Arrays.binarySearch(C2571w0.f32706h, c2571w02.f32707c);
            if (binarySearch2 < 0) {
                binarySearch2 = (-(binarySearch2 + 1)) - 1;
            }
            if (((E) arrayDeque.peek()).s() >= C2571w0.M(binarySearch2 + 1)) {
                break;
            } else {
                c2571w02 = new C2571w0((E) arrayDeque.pop(), c2571w02);
            }
        }
        arrayDeque.push(c2571w02);
    }

    public static byte[] q(BigInteger bigInteger, int i10) {
        if (bigInteger.signum() == -1) {
            throw new IllegalArgumentException("integer must be nonnegative");
        }
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i10) {
            return byteArray;
        }
        int i11 = i10 + 1;
        if (length > i11) {
            throw new GeneralSecurityException("integer too large");
        }
        if (length == i11) {
            if (byteArray[0] == 0) {
                return Arrays.copyOfRange(byteArray, 1, length);
            }
            throw new GeneralSecurityException("integer too large");
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(byteArray, 0, bArr, i10 - length, length);
        return bArr;
    }

    public static void r(String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(str);
        }
    }

    public static void s(BigInteger bigInteger) {
        if (!bigInteger.testBit(0)) {
            throw new GeneralSecurityException("Public exponent must be odd.");
        }
        if (bigInteger.compareTo(BigInteger.valueOf(65536L)) <= 0) {
            throw new GeneralSecurityException("Public exponent must be greater than 65536.");
        }
    }

    public static void t(int i10, int i11) {
        String f6;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                f6 = AbstractC2550t6.f("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(A.B.j(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
                }
                f6 = AbstractC2550t6.f("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(f6);
        }
    }

    public static boolean u(byte b7) {
        return b7 > -65;
    }

    public static /* synthetic */ boolean v(long[] jArr) {
        long[] jArr2 = new long[11];
        System.arraycopy(jArr, 0, jArr2, 0, 10);
        AbstractC2550t6.y(jArr2);
        byte[] G5 = AbstractC2550t6.G(jArr2);
        for (int i10 = 0; i10 < 32; i10++) {
            if (G5[i10] != 0) {
                return true;
            }
        }
        return false;
    }

    public static void w(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(z(i10, i11, "index"));
        }
    }

    public static void x(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException((i10 < 0 || i10 > i12) ? z(i10, i12, "start index") : (i11 < 0 || i11 > i12) ? z(i11, i12, "end index") : AbstractC2550t6.f("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    public static void y(V2.r rVar, Ve.a aVar, C2398c6 c2398c6) {
        C5066c c5066c = (C5066c) aVar.f17033b;
        C5066c c5066c2 = (C5066c) rVar.f16520b;
        long[] jArr = new long[10];
        long[] jArr2 = (long[]) c5066c2.f56856b;
        long[] jArr3 = (long[]) c5066c.f56857c;
        long[] jArr4 = (long[]) c5066c.f56856b;
        AbstractC2550t6.k(jArr2, jArr3, jArr4);
        long[] jArr5 = (long[]) c5066c2.f56857c;
        AbstractC2550t6.s(jArr5, jArr3, jArr4);
        AbstractC2550t6.B(jArr5, jArr5, c2398c6.f32228b);
        long[] jArr6 = c2398c6.f32227a;
        long[] jArr7 = (long[]) c5066c2.f56858d;
        AbstractC2550t6.B(jArr7, jArr2, jArr6);
        long[] jArr8 = (long[]) rVar.f16521c;
        AbstractC2550t6.B(jArr8, (long[]) aVar.f17034c, c2398c6.f32229c);
        c2398c6.a(jArr2, (long[]) c5066c.f56858d);
        AbstractC2550t6.k(jArr, jArr2, jArr2);
        AbstractC2550t6.s(jArr2, jArr7, jArr5);
        AbstractC2550t6.k(jArr5, jArr7, jArr5);
        AbstractC2550t6.k(jArr7, jArr, jArr8);
        AbstractC2550t6.s(jArr8, jArr, jArr8);
    }

    public static String z(int i10, int i11, String str) {
        if (i10 < 0) {
            return AbstractC2550t6.f("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return AbstractC2550t6.f("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(A.B.j(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.recaptcha.internal.E5 c(java.lang.String r7) {
        /*
            r6 = this;
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            r1 = r6
            com.google.android.recaptcha.internal.M5 r1 = (com.google.android.recaptcha.internal.M5) r1
            boolean r2 = r1.f31852f
            int r3 = r1.f31851e
            java.security.MessageDigest r1 = r1.f31850d
            if (r2 == 0) goto L19
            androidx.appcompat.widget.a r2 = new androidx.appcompat.widget.a     // Catch: java.lang.CloneNotSupportedException -> L19
            java.lang.Object r4 = r1.clone()     // Catch: java.lang.CloneNotSupportedException -> L19
            java.security.MessageDigest r4 = (java.security.MessageDigest) r4     // Catch: java.lang.CloneNotSupportedException -> L19
            r2.<init>(r4, r3)     // Catch: java.lang.CloneNotSupportedException -> L19
            goto L26
        L19:
            androidx.appcompat.widget.a r2 = new androidx.appcompat.widget.a
            java.lang.String r1 = r1.getAlgorithm()
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.security.NoSuchAlgorithmException -> L6f
            r2.<init>(r1, r3)
        L26:
            java.lang.Object r1 = r2.f20477c
            java.security.MessageDigest r1 = (java.security.MessageDigest) r1
            java.lang.String r7 = r7.toString()
            byte[] r7 = r7.getBytes(r0)
            r7.getClass()
            int r0 = r7.length
            boolean r3 = r2.f20476b
            r4 = 1
            r3 = r3 ^ r4
            java.lang.String r5 = "Cannot re-use a Hasher after calling hash() on it"
            r(r5, r3)
            r3 = 0
            r1.update(r7, r3, r0)
            boolean r7 = r2.f20476b
            r7 = r7 ^ r4
            r(r5, r7)
            r2.f20476b = r4
            int r7 = r2.f20475a
            int r0 = r1.getDigestLength()
            if (r7 != r0) goto L5f
            byte[] r7 = r1.digest()
            char[] r0 = com.google.android.recaptcha.internal.E5.f31639a
            com.google.android.recaptcha.internal.C5 r0 = new com.google.android.recaptcha.internal.C5
            r0.<init>(r7)
            goto L6e
        L5f:
            byte[] r0 = r1.digest()
            byte[] r7 = java.util.Arrays.copyOf(r0, r7)
            char[] r0 = com.google.android.recaptcha.internal.E5.f31639a
            com.google.android.recaptcha.internal.C5 r0 = new com.google.android.recaptcha.internal.C5
            r0.<init>(r7)
        L6e:
            return r0
        L6f:
            r7 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.M6.c(java.lang.String):com.google.android.recaptcha.internal.E5");
    }

    public abstract W5 d();

    public abstract D5 l(int i10, byte[] bArr);

    public abstract Integer m();
}
