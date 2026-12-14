package com.google.protobuf;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public abstract class B0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Ak.E f33363a = new Ak.E(1);

    /* renamed from: b, reason: collision with root package name */
    public static final Ak.F f33364b = new Ak.F(1);

    public static int A(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        C2650d0 c2650d0 = (C2650d0) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            M8 = O(bArr, M8, p10);
            c2650d0.n(p10.f29376b);
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public static int B(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        K k10 = (K) u;
        int M8 = M(bArr, i11, p10);
        k10.n(AbstractC2671o.b(p10.f29375a));
        while (M8 < i12) {
            int M10 = M(bArr, M8, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            M8 = M(bArr, M10, p10);
            k10.n(AbstractC2671o.b(p10.f29375a));
        }
        return M8;
    }

    public static int C(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        C2650d0 c2650d0 = (C2650d0) u;
        int O6 = O(bArr, i11, p10);
        c2650d0.n(AbstractC2671o.c(p10.f29376b));
        while (O6 < i12) {
            int M8 = M(bArr, O6, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            O6 = O(bArr, M8, p10);
            c2650d0.n(AbstractC2671o.c(p10.f29376b));
        }
        return O6;
    }

    public static int D(byte[] bArr, int i10, com.google.android.gms.internal.auth.P p10) {
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a;
        if (i11 < 0) {
            throw W.e();
        }
        if (i11 == 0) {
            p10.f29377c = "";
            return M8;
        }
        p10.f29377c = new String(bArr, M8, i11, V.f33406a);
        return M8 + i11;
    }

    public static int E(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        int M8 = M(bArr, i11, p10);
        int i13 = p10.f29375a;
        if (i13 < 0) {
            throw W.e();
        }
        if (i13 == 0) {
            u.add("");
        } else {
            u.add(new String(bArr, M8, i13, V.f33406a));
            M8 += i13;
        }
        while (M8 < i12) {
            int M10 = M(bArr, M8, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            M8 = M(bArr, M10, p10);
            int i14 = p10.f29375a;
            if (i14 < 0) {
                throw W.e();
            }
            if (i14 == 0) {
                u.add("");
            } else {
                u.add(new String(bArr, M8, i14, V.f33406a));
                M8 += i14;
            }
        }
        return M8;
    }

    public static int F(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        int M8 = M(bArr, i11, p10);
        int i13 = p10.f29375a;
        if (i13 < 0) {
            throw W.e();
        }
        if (i13 == 0) {
            u.add("");
        } else {
            int i14 = M8 + i13;
            if (Q0.f33405a.Z(M8, i14, bArr) != 0) {
                throw W.b();
            }
            u.add(new String(bArr, M8, i13, V.f33406a));
            M8 = i14;
        }
        while (M8 < i12) {
            int M10 = M(bArr, M8, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            M8 = M(bArr, M10, p10);
            int i15 = p10.f29375a;
            if (i15 < 0) {
                throw W.e();
            }
            if (i15 == 0) {
                u.add("");
            } else {
                int i16 = M8 + i15;
                if (Q0.f33405a.Z(M8, i16, bArr) != 0) {
                    throw W.b();
                }
                u.add(new String(bArr, M8, i15, V.f33406a));
                M8 = i16;
            }
        }
        return M8;
    }

    public static int G(byte[] bArr, int i10, com.google.android.gms.internal.auth.P p10) {
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a;
        if (i11 < 0) {
            throw W.e();
        }
        if (i11 == 0) {
            p10.f29377c = "";
            return M8;
        }
        p10.f29377c = Q0.f33405a.I(M8, i11, bArr);
        return M8 + i11;
    }

    public static int H(int i10, byte[] bArr, int i11, int i12, F0 f02, com.google.android.gms.internal.auth.P p10) {
        if ((i10 >>> 3) == 0) {
            throw W.a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int O6 = O(bArr, i11, p10);
            f02.f(i10, Long.valueOf(p10.f29376b));
            return O6;
        }
        if (i13 == 1) {
            f02.f(i10, Long.valueOf(k(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int M8 = M(bArr, i11, p10);
            int i14 = p10.f29375a;
            if (i14 < 0) {
                throw W.e();
            }
            if (i14 > bArr.length - M8) {
                throw W.g();
            }
            if (i14 == 0) {
                f02.f(i10, AbstractC2663k.f33463b);
            } else {
                f02.f(i10, AbstractC2663k.r(M8, i14, bArr));
            }
            return M8 + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw W.a();
            }
            f02.f(i10, Integer.valueOf(i(i11, bArr)));
            return i11 + 4;
        }
        F0 f03 = new F0();
        int i15 = (i10 & (-8)) | 4;
        int i16 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int M10 = M(bArr, i11, p10);
            i16 = p10.f29375a;
            if (i16 == i15) {
                i11 = M10;
                break;
            }
            i11 = H(i16, bArr, M10, i12, f03, p10);
        }
        if (i11 > i12 || i16 != i15) {
            throw W.f();
        }
        f02.f(i10, f03);
        return i11;
    }

    public static String J(int i10, ByteBuffer byteBuffer, int i11) {
        if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        int i12 = i10 + i11;
        char[] cArr = new char[i11];
        int i13 = 0;
        while (i10 < i12) {
            byte b7 = byteBuffer.get(i10);
            if (b7 < 0) {
                break;
            }
            i10++;
            cArr[i13] = (char) b7;
            i13++;
        }
        int i14 = i13;
        while (i10 < i12) {
            int i15 = i10 + 1;
            byte b8 = byteBuffer.get(i10);
            if (b8 >= 0) {
                int i16 = i14 + 1;
                cArr[i14] = (char) b8;
                int i17 = i15;
                while (i17 < i12) {
                    byte b10 = byteBuffer.get(i17);
                    if (b10 < 0) {
                        break;
                    }
                    i17++;
                    cArr[i16] = (char) b10;
                    i16++;
                }
                i14 = i16;
                i10 = i17;
            } else if (b8 < -32) {
                if (i15 >= i12) {
                    throw W.b();
                }
                i10 += 2;
                b(b8, byteBuffer.get(i15), cArr, i14);
                i14++;
            } else if (b8 < -16) {
                if (i15 >= i12 - 1) {
                    throw W.b();
                }
                int i18 = i10 + 2;
                i10 += 3;
                c(b8, byteBuffer.get(i15), byteBuffer.get(i18), cArr, i14);
                i14++;
            } else {
                if (i15 >= i12 - 2) {
                    throw W.b();
                }
                byte b11 = byteBuffer.get(i15);
                int i19 = i10 + 3;
                byte b12 = byteBuffer.get(i10 + 2);
                i10 += 4;
                a(b8, b11, b12, byteBuffer.get(i19), cArr, i14);
                i14 += 2;
            }
        }
        return new String(cArr, 0, i14);
    }

    public static int L(int i10, byte[] bArr, int i11, com.google.android.gms.internal.auth.P p10) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b7 = bArr[i11];
        if (b7 >= 0) {
            p10.f29375a = i12 | (b7 << 7);
            return i13;
        }
        int i14 = i12 | ((b7 & Byte.MAX_VALUE) << 7);
        int i15 = i11 + 2;
        byte b8 = bArr[i13];
        if (b8 >= 0) {
            p10.f29375a = i14 | (b8 << 14);
            return i15;
        }
        int i16 = i14 | ((b8 & Byte.MAX_VALUE) << 14);
        int i17 = i11 + 3;
        byte b10 = bArr[i15];
        if (b10 >= 0) {
            p10.f29375a = i16 | (b10 << 21);
            return i17;
        }
        int i18 = i16 | ((b10 & Byte.MAX_VALUE) << 21);
        int i19 = i11 + 4;
        byte b11 = bArr[i17];
        if (b11 >= 0) {
            p10.f29375a = i18 | (b11 << 28);
            return i19;
        }
        int i20 = i18 | ((b11 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                p10.f29375a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int M(byte[] bArr, int i10, com.google.android.gms.internal.auth.P p10) {
        int i11 = i10 + 1;
        byte b7 = bArr[i10];
        if (b7 < 0) {
            return L(b7, bArr, i11, p10);
        }
        p10.f29375a = b7;
        return i11;
    }

    public static int N(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        K k10 = (K) u;
        int M8 = M(bArr, i11, p10);
        k10.n(p10.f29375a);
        while (M8 < i12) {
            int M10 = M(bArr, M8, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            M8 = M(bArr, M10, p10);
            k10.n(p10.f29375a);
        }
        return M8;
    }

    public static int O(byte[] bArr, int i10, com.google.android.gms.internal.auth.P p10) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            p10.f29376b = j10;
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
        p10.f29376b = j11;
        return i12;
    }

    public static int P(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        C2650d0 c2650d0 = (C2650d0) u;
        int O6 = O(bArr, i11, p10);
        c2650d0.n(p10.f29376b);
        while (O6 < i12) {
            int M8 = M(bArr, O6, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            O6 = O(bArr, M8, p10);
            c2650d0.n(p10.f29376b);
        }
        return O6;
    }

    public static String R(AbstractC2663k abstractC2663k) {
        StringBuilder sb2 = new StringBuilder(abstractC2663k.size());
        for (int i10 = 0; i10 < abstractC2663k.size(); i10++) {
            byte f6 = abstractC2663k.f(i10);
            if (f6 == 34) {
                sb2.append("\\\"");
            } else if (f6 == 39) {
                sb2.append("\\'");
            } else if (f6 != 92) {
                switch (f6) {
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
                        if (f6 < 32 || f6 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((f6 >>> 6) & 3) + 48));
                            sb2.append((char) (((f6 >>> 3) & 7) + 48));
                            sb2.append((char) ((f6 & 7) + 48));
                            break;
                        } else {
                            sb2.append((char) f6);
                            break;
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static String S(String str) {
        return R(AbstractC2663k.s(str));
    }

    public static int T(int i10) {
        return i10 >>> 3;
    }

    public static int U(int i10) {
        return i10 & 7;
    }

    public static boolean V(byte b7) {
        return b7 > -65;
    }

    public static int W(int i10, int i11) {
        return (i10 << 3) | i11;
    }

    public static int X(Object obj, y0 y0Var, byte[] bArr, int i10, int i11, int i12, com.google.android.gms.internal.auth.P p10) {
        int K5 = ((C2674p0) y0Var).K(obj, bArr, i10, i11, i12, p10);
        p10.f29377c = obj;
        return K5;
    }

    public static int Y(Object obj, y0 y0Var, byte[] bArr, int i10, int i11, com.google.android.gms.internal.auth.P p10) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = L(i13, bArr, i12, p10);
            i13 = p10.f29375a;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw W.g();
        }
        int i15 = i14 + i13;
        y0Var.f(obj, bArr, i14, i15, p10);
        p10.f29377c = obj;
        return i15;
    }

    public static void a(byte b7, byte b8, byte b10, byte b11, char[] cArr, int i10) {
        if (!V(b8)) {
            if ((((b8 + 112) + (b7 << 28)) >> 30) == 0 && !V(b10) && !V(b11)) {
                int i11 = ((b7 & 7) << 18) | ((b8 & 63) << 12) | ((b10 & 63) << 6) | (b11 & 63);
                cArr[i10] = (char) ((i11 >>> 10) + 55232);
                cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
                return;
            }
        }
        throw W.b();
    }

    public static int a0(int i10, byte[] bArr, int i11, int i12, com.google.android.gms.internal.auth.P p10) {
        if ((i10 >>> 3) == 0) {
            throw W.a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return O(bArr, i11, p10);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return M(bArr, i11, p10) + p10.f29375a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw W.a();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = M(bArr, i11, p10);
            i15 = p10.f29375a;
            if (i15 == i14) {
                break;
            }
            i11 = a0(i15, bArr, i11, i12, p10);
        }
        if (i11 > i12 || i15 != i14) {
            throw W.f();
        }
        return i11;
    }

    public static void b(byte b7, byte b8, char[] cArr, int i10) {
        if (b7 < -62 || V(b8)) {
            throw W.b();
        }
        cArr[i10] = (char) (((b7 & 31) << 6) | (b8 & 63));
    }

    public static void c(byte b7, byte b8, byte b10, char[] cArr, int i10) {
        if (V(b8) || ((b7 == -32 && b8 < -96) || ((b7 == -19 && b8 >= -96) || V(b10)))) {
            throw W.b();
        }
        cArr[i10] = (char) (((b7 & 15) << 12) | ((b8 & 63) << 6) | (b10 & 63));
    }

    public static int d(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        C2653f c2653f = (C2653f) u;
        int O6 = O(bArr, i11, p10);
        c2653f.n(p10.f29376b != 0);
        while (O6 < i12) {
            int M8 = M(bArr, O6, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            O6 = O(bArr, M8, p10);
            c2653f.n(p10.f29376b != 0);
        }
        return O6;
    }

    public static int e(byte[] bArr, int i10, com.google.android.gms.internal.auth.P p10) {
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a;
        if (i11 < 0) {
            throw W.e();
        }
        if (i11 > bArr.length - M8) {
            throw W.g();
        }
        if (i11 == 0) {
            p10.f29377c = AbstractC2663k.f33463b;
            return M8;
        }
        p10.f29377c = AbstractC2663k.r(M8, i11, bArr);
        return M8 + i11;
    }

    public static int f(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        int M8 = M(bArr, i11, p10);
        int i13 = p10.f29375a;
        if (i13 < 0) {
            throw W.e();
        }
        if (i13 > bArr.length - M8) {
            throw W.g();
        }
        if (i13 == 0) {
            u.add(AbstractC2663k.f33463b);
        } else {
            u.add(AbstractC2663k.r(M8, i13, bArr));
            M8 += i13;
        }
        while (M8 < i12) {
            int M10 = M(bArr, M8, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            M8 = M(bArr, M10, p10);
            int i14 = p10.f29375a;
            if (i14 < 0) {
                throw W.e();
            }
            if (i14 > bArr.length - M8) {
                throw W.g();
            }
            if (i14 == 0) {
                u.add(AbstractC2663k.f33463b);
            } else {
                u.add(AbstractC2663k.r(M8, i14, bArr));
                M8 += i14;
            }
        }
        return M8;
    }

    public static double g(int i10, byte[] bArr) {
        return Double.longBitsToDouble(k(i10, bArr));
    }

    public static int h(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        C2682u c2682u = (C2682u) u;
        c2682u.n(g(i11, bArr));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int M8 = M(bArr, i13, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            c2682u.n(Double.longBitsToDouble(k(M8, bArr)));
            i13 = M8 + 8;
        }
        return i13;
    }

    public static int i(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static int j(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        K k10 = (K) u;
        k10.n(i(i11, bArr));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int M8 = M(bArr, i13, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            k10.n(i(M8, bArr));
            i13 = M8 + 4;
        }
        return i13;
    }

    public static long k(int i10, byte[] bArr) {
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public static int l(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        C2650d0 c2650d0 = (C2650d0) u;
        c2650d0.n(k(i11, bArr));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int M8 = M(bArr, i13, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            c2650d0.n(k(M8, bArr));
            i13 = M8 + 8;
        }
        return i13;
    }

    public static float m(int i10, byte[] bArr) {
        return Float.intBitsToFloat(i(i10, bArr));
    }

    public static int n(int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        C c2 = (C) u;
        c2.n(m(i11, bArr));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int M8 = M(bArr, i13, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            c2.n(Float.intBitsToFloat(i(M8, bArr)));
            i13 = M8 + 4;
        }
        return i13;
    }

    public static int o(y0 y0Var, byte[] bArr, int i10, int i11, int i12, com.google.android.gms.internal.auth.P p10) {
        Object c2 = y0Var.c();
        int X10 = X(c2, y0Var, bArr, i10, i11, i12, p10);
        y0Var.a(c2);
        p10.f29377c = c2;
        return X10;
    }

    public static int p(y0 y0Var, int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        int i13 = (i10 & (-8)) | 4;
        int o3 = o(y0Var, bArr, i11, i12, i13, p10);
        u.add(p10.f29377c);
        while (o3 < i12) {
            int M8 = M(bArr, o3, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            o3 = o(y0Var, bArr, M8, i12, i13, p10);
            u.add(p10.f29377c);
        }
        return o3;
    }

    public static int q(y0 y0Var, byte[] bArr, int i10, int i11, com.google.android.gms.internal.auth.P p10) {
        Object c2 = y0Var.c();
        int Y10 = Y(c2, y0Var, bArr, i10, i11, p10);
        y0Var.a(c2);
        p10.f29377c = c2;
        return Y10;
    }

    public static int r(y0 y0Var, int i10, byte[] bArr, int i11, int i12, U u, com.google.android.gms.internal.auth.P p10) {
        int q5 = q(y0Var, bArr, i11, i12, p10);
        u.add(p10.f29377c);
        while (q5 < i12) {
            int M8 = M(bArr, q5, p10);
            if (i10 != p10.f29375a) {
                break;
            }
            q5 = q(y0Var, bArr, M8, i12, p10);
            u.add(p10.f29377c);
        }
        return q5;
    }

    public static int s(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        C2653f c2653f = (C2653f) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            M8 = O(bArr, M8, p10);
            c2653f.n(p10.f29376b != 0);
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public static int t(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        C2682u c2682u = (C2682u) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            c2682u.n(Double.longBitsToDouble(k(M8, bArr)));
            M8 += 8;
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public static int u(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        K k10 = (K) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            k10.n(i(M8, bArr));
            M8 += 4;
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public static int v(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        C2650d0 c2650d0 = (C2650d0) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            c2650d0.n(k(M8, bArr));
            M8 += 8;
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public static int w(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        C c2 = (C) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            c2.n(Float.intBitsToFloat(i(M8, bArr)));
            M8 += 4;
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public static int x(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        K k10 = (K) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            M8 = M(bArr, M8, p10);
            k10.n(AbstractC2671o.b(p10.f29375a));
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public static int y(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        C2650d0 c2650d0 = (C2650d0) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            M8 = O(bArr, M8, p10);
            c2650d0.n(AbstractC2671o.c(p10.f29376b));
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public static int z(byte[] bArr, int i10, U u, com.google.android.gms.internal.auth.P p10) {
        K k10 = (K) u;
        int M8 = M(bArr, i10, p10);
        int i11 = p10.f29375a + M8;
        while (M8 < i11) {
            M8 = M(bArr, M8, p10);
            k10.n(p10.f29375a);
        }
        if (M8 == i11) {
            return M8;
        }
        throw W.g();
    }

    public abstract String I(int i10, int i11, byte[] bArr);

    public abstract String K(int i10, ByteBuffer byteBuffer, int i11);

    public abstract int Q(String str, byte[] bArr, int i10, int i11);

    public abstract int Z(int i10, int i11, byte[] bArr);

    public abstract void b0(int i10, int i11, byte[] bArr);
}
