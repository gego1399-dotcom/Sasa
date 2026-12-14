package com.google.crypto.tink.shaded.protobuf;

import java.util.logging.Logger;

/* renamed from: com.google.crypto.tink.shaded.protobuf.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2618m extends za.f {

    /* renamed from: g, reason: collision with root package name */
    public static final Logger f32955g = Logger.getLogger(C2618m.class.getName());

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f32956h = q0.f32969e;

    /* renamed from: c, reason: collision with root package name */
    public C2620o f32957c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f32958d;

    /* renamed from: e, reason: collision with root package name */
    public final int f32959e;

    /* renamed from: f, reason: collision with root package name */
    public int f32960f;

    public C2618m(int i10, byte[] bArr) {
        super(14);
        if (((bArr.length - i10) | i10) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
        }
        this.f32958d = bArr;
        this.f32960f = 0;
        this.f32959e = i10;
    }

    public static int X0(int i10, AbstractC2615j abstractC2615j) {
        return Y0(abstractC2615j) + e1(i10);
    }

    public static int Y0(AbstractC2615j abstractC2615j) {
        int size = abstractC2615j.size();
        return f1(size) + size;
    }

    public static int Z0(int i10) {
        return e1(i10) + 4;
    }

    public static int a1(int i10) {
        return e1(i10) + 8;
    }

    public static int b1(int i10, AbstractC2606a abstractC2606a, e0 e0Var) {
        int e12 = e1(i10) * 2;
        abstractC2606a.getClass();
        A a2 = (A) abstractC2606a;
        int i11 = a2.memoizedSerializedSize;
        if (i11 == -1) {
            i11 = e0Var.i(abstractC2606a);
            a2.memoizedSerializedSize = i11;
        }
        return i11 + e12;
    }

    public static int c1(int i10) {
        if (i10 >= 0) {
            return f1(i10);
        }
        return 10;
    }

    public static int d1(String str) {
        int length;
        try {
            length = t0.b(str);
        } catch (s0 unused) {
            length = str.getBytes(E.f32870b).length;
        }
        return f1(length) + length;
    }

    public static int e1(int i10) {
        return f1(i10 << 3);
    }

    public static int f1(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int g1(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public final void h1(byte b7) {
        try {
            byte[] bArr = this.f32958d;
            int i10 = this.f32960f;
            this.f32960f = i10 + 1;
            bArr[i10] = b7;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2619n(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f32960f), Integer.valueOf(this.f32959e), 1), e10);
        }
    }

    public final void i1(byte[] bArr, int i10, int i11) {
        try {
            System.arraycopy(bArr, i10, this.f32958d, this.f32960f, i11);
            this.f32960f += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2619n(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f32960f), Integer.valueOf(this.f32959e), Integer.valueOf(i11)), e10);
        }
    }

    public final void j1(int i10, int i11) {
        o1(i10, 5);
        k1(i11);
    }

    public final void k1(int i10) {
        try {
            byte[] bArr = this.f32958d;
            int i11 = this.f32960f;
            int i12 = i11 + 1;
            this.f32960f = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f32960f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f32960f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f32960f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new C2619n(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f32960f), Integer.valueOf(this.f32959e), 1), e10);
        }
    }

    public final void l1(int i10, long j10) {
        o1(i10, 1);
        m1(j10);
    }

    public final void m1(long j10) {
        try {
            byte[] bArr = this.f32958d;
            int i10 = this.f32960f;
            int i11 = i10 + 1;
            this.f32960f = i11;
            bArr[i10] = (byte) (((int) j10) & 255);
            int i12 = i10 + 2;
            this.f32960f = i12;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
            int i13 = i10 + 3;
            this.f32960f = i13;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
            int i14 = i10 + 4;
            this.f32960f = i14;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
            int i15 = i10 + 5;
            this.f32960f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f32960f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f32960f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f32960f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new C2619n(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f32960f), Integer.valueOf(this.f32959e), 1), e10);
        }
    }

    public final void n1(int i10) {
        if (i10 >= 0) {
            p1(i10);
        } else {
            r1(i10);
        }
    }

    public final void o1(int i10, int i11) {
        p1((i10 << 3) | i11);
    }

    public final void p1(int i10) {
        boolean z5 = f32956h;
        int i11 = this.f32959e;
        byte[] bArr = this.f32958d;
        if (z5 && !AbstractC2608c.a()) {
            int i12 = this.f32960f;
            if (i11 - i12 >= 5) {
                if ((i10 & (-128)) == 0) {
                    this.f32960f = i12 + 1;
                    q0.k(bArr, i12, (byte) i10);
                    return;
                }
                this.f32960f = i12 + 1;
                q0.k(bArr, i12, (byte) (i10 | 128));
                int i13 = i10 >>> 7;
                if ((i13 & (-128)) == 0) {
                    int i14 = this.f32960f;
                    this.f32960f = i14 + 1;
                    q0.k(bArr, i14, (byte) i13);
                    return;
                }
                int i15 = this.f32960f;
                this.f32960f = i15 + 1;
                q0.k(bArr, i15, (byte) (i13 | 128));
                int i16 = i10 >>> 14;
                if ((i16 & (-128)) == 0) {
                    int i17 = this.f32960f;
                    this.f32960f = i17 + 1;
                    q0.k(bArr, i17, (byte) i16);
                    return;
                }
                int i18 = this.f32960f;
                this.f32960f = i18 + 1;
                q0.k(bArr, i18, (byte) (i16 | 128));
                int i19 = i10 >>> 21;
                if ((i19 & (-128)) == 0) {
                    int i20 = this.f32960f;
                    this.f32960f = i20 + 1;
                    q0.k(bArr, i20, (byte) i19);
                    return;
                } else {
                    int i21 = this.f32960f;
                    this.f32960f = i21 + 1;
                    q0.k(bArr, i21, (byte) (i19 | 128));
                    int i22 = this.f32960f;
                    this.f32960f = i22 + 1;
                    q0.k(bArr, i22, (byte) (i10 >>> 28));
                    return;
                }
            }
        }
        while ((i10 & (-128)) != 0) {
            try {
                int i23 = this.f32960f;
                this.f32960f = i23 + 1;
                bArr[i23] = (byte) ((i10 & 127) | 128);
                i10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new C2619n(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f32960f), Integer.valueOf(i11), 1), e10);
            }
        }
        int i24 = this.f32960f;
        this.f32960f = i24 + 1;
        bArr[i24] = (byte) i10;
    }

    public final void q1(int i10, long j10) {
        o1(i10, 0);
        r1(j10);
    }

    public final void r1(long j10) {
        boolean z5 = f32956h;
        int i10 = this.f32959e;
        byte[] bArr = this.f32958d;
        if (z5 && i10 - this.f32960f >= 10) {
            while ((j10 & (-128)) != 0) {
                int i11 = this.f32960f;
                this.f32960f = i11 + 1;
                q0.k(bArr, i11, (byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            int i12 = this.f32960f;
            this.f32960f = i12 + 1;
            q0.k(bArr, i12, (byte) j10);
            return;
        }
        while ((j10 & (-128)) != 0) {
            try {
                int i13 = this.f32960f;
                this.f32960f = i13 + 1;
                bArr[i13] = (byte) ((((int) j10) & 127) | 128);
                j10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new C2619n(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f32960f), Integer.valueOf(i10), 1), e10);
            }
        }
        int i14 = this.f32960f;
        this.f32960f = i14 + 1;
        bArr[i14] = (byte) j10;
    }
}
