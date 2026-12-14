package com.google.android.gms.internal.measurement;

import java.io.OutputStream;

/* renamed from: com.google.android.gms.internal.measurement.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2125b0 extends AbstractC2135c0 {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f30150c;

    /* renamed from: d, reason: collision with root package name */
    public final int f30151d;

    /* renamed from: e, reason: collision with root package name */
    public int f30152e;

    /* renamed from: f, reason: collision with root package name */
    public final OutputStream f30153f;

    public C2125b0(OutputStream outputStream, int i10) {
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f30153f = outputStream;
        if (i10 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i10, 20)];
        this.f30150c = bArr;
        this.f30151d = bArr.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void A0(int i10, byte[] bArr) {
        E0(i10);
        N0(0, i10, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void B0(M m) {
        AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) m;
        E0(abstractC2245n0.l());
        abstractC2245n0.d(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void C0(byte b7) {
        if (this.f30152e == this.f30151d) {
            P0();
        }
        int i10 = this.f30152e;
        this.f30150c[i10] = b7;
        this.f30152e = i10 + 1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void D0(int i10) {
        if (i10 >= 0) {
            E0(i10);
        } else {
            G0(i10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void E0(int i10) {
        O0(5);
        R0(i10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void F0(int i10) {
        O0(4);
        L0(i10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void G0(long j10) {
        O0(10);
        K0(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void H0(long j10) {
        O0(8);
        M0(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void I0(String str) {
        int length = str.length() * 3;
        int n02 = AbstractC2135c0.n0(length);
        int i10 = n02 + length;
        int i11 = this.f30151d;
        if (i10 > i11) {
            byte[] bArr = new byte[length];
            int c2 = AbstractC2176g1.c(str, bArr, 0, length);
            E0(c2);
            N0(0, c2, bArr);
            return;
        }
        if (i10 > i11 - this.f30152e) {
            P0();
        }
        int n03 = AbstractC2135c0.n0(str.length());
        int i12 = this.f30152e;
        byte[] bArr2 = this.f30150c;
        try {
            if (n03 == n02) {
                int i13 = i12 + n03;
                this.f30152e = i13;
                int c4 = AbstractC2176g1.c(str, bArr2, i13, i11 - i13);
                this.f30152e = i12;
                R0((c4 - i12) - n03);
                this.f30152e = c4;
            } else {
                int b7 = AbstractC2176g1.b(str);
                R0(b7);
                this.f30152e = AbstractC2176g1.c(str, bArr2, this.f30152e, b7);
            }
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new C2115a0(e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final int J0() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    public final void K0(long j10) {
        boolean z5 = AbstractC2135c0.f30164b;
        byte[] bArr = this.f30150c;
        if (z5) {
            while (true) {
                int i10 = (int) j10;
                if ((j10 & (-128)) == 0) {
                    int i11 = this.f30152e;
                    this.f30152e = i11 + 1;
                    AbstractC2156e1.k(bArr, i11, (byte) i10);
                    return;
                } else {
                    int i12 = this.f30152e;
                    this.f30152e = i12 + 1;
                    AbstractC2156e1.k(bArr, i12, (byte) (i10 | 128));
                    j10 >>>= 7;
                }
            }
        } else {
            while (true) {
                int i13 = (int) j10;
                if ((j10 & (-128)) == 0) {
                    int i14 = this.f30152e;
                    this.f30152e = i14 + 1;
                    bArr[i14] = (byte) i13;
                    return;
                } else {
                    int i15 = this.f30152e;
                    this.f30152e = i15 + 1;
                    bArr[i15] = (byte) (i13 | 128);
                    j10 >>>= 7;
                }
            }
        }
    }

    public final void L0(int i10) {
        int i11 = this.f30152e;
        byte[] bArr = this.f30150c;
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 3] = (byte) (i10 >> 24);
        this.f30152e = i11 + 4;
    }

    public final void M0(long j10) {
        int i10 = this.f30152e;
        byte[] bArr = this.f30150c;
        bArr[i10] = (byte) j10;
        bArr[i10 + 1] = (byte) (j10 >> 8);
        bArr[i10 + 2] = (byte) (j10 >> 16);
        bArr[i10 + 3] = (byte) (j10 >> 24);
        bArr[i10 + 4] = (byte) (j10 >> 32);
        bArr[i10 + 5] = (byte) (j10 >> 40);
        bArr[i10 + 6] = (byte) (j10 >> 48);
        bArr[i10 + 7] = (byte) (j10 >> 56);
        this.f30152e = i10 + 8;
    }

    public final void N0(int i10, int i11, byte[] bArr) {
        int i12 = this.f30152e;
        int i13 = this.f30151d;
        int i14 = i13 - i12;
        byte[] bArr2 = this.f30150c;
        if (i14 >= i11) {
            System.arraycopy(bArr, i10, bArr2, i12, i11);
            this.f30152e += i11;
            return;
        }
        System.arraycopy(bArr, i10, bArr2, i12, i14);
        int i15 = i10 + i14;
        this.f30152e = i13;
        P0();
        int i16 = i11 - i14;
        if (i16 > i13) {
            this.f30153f.write(bArr, i15, i16);
        } else {
            System.arraycopy(bArr, i15, bArr2, 0, i16);
            this.f30152e = i16;
        }
    }

    public final void O0(int i10) {
        if (this.f30151d - this.f30152e < i10) {
            P0();
        }
    }

    public final void P0() {
        this.f30153f.write(this.f30150c, 0, this.f30152e);
        this.f30152e = 0;
    }

    public final void Q0() {
        if (this.f30152e > 0) {
            P0();
        }
    }

    public final void R0(int i10) {
        boolean z5 = AbstractC2135c0.f30164b;
        byte[] bArr = this.f30150c;
        if (z5) {
            while ((i10 & (-128)) != 0) {
                int i11 = this.f30152e;
                this.f30152e = i11 + 1;
                AbstractC2156e1.k(bArr, i11, (byte) (i10 | 128));
                i10 >>>= 7;
            }
            int i12 = this.f30152e;
            this.f30152e = i12 + 1;
            AbstractC2156e1.k(bArr, i12, (byte) i10);
            return;
        }
        while ((i10 & (-128)) != 0) {
            int i13 = this.f30152e;
            this.f30152e = i13 + 1;
            bArr[i13] = (byte) (i10 | 128);
            i10 >>>= 7;
        }
        int i14 = this.f30152e;
        this.f30152e = i14 + 1;
        bArr[i14] = (byte) i10;
    }

    @Override // kotlin.jvm.internal.j
    public final void m0(int i10, int i11, byte[] bArr) {
        N0(i10, i11, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void q0(int i10, int i11) {
        E0((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void r0(int i10, int i11) {
        O0(20);
        R0(i10 << 3);
        if (i11 >= 0) {
            R0(i11);
        } else {
            K0(i11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void s0(int i10, int i11) {
        O0(20);
        R0(i10 << 3);
        R0(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void t0(int i10, int i11) {
        O0(14);
        R0((i10 << 3) | 5);
        L0(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void u0(int i10, long j10) {
        O0(20);
        R0(i10 << 3);
        K0(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void v0(int i10, long j10) {
        O0(18);
        R0((i10 << 3) | 1);
        M0(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void w0(int i10, boolean z5) {
        O0(11);
        R0(i10 << 3);
        int i11 = this.f30152e;
        this.f30150c[i11] = z5 ? (byte) 1 : (byte) 0;
        this.f30152e = i11 + 1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void x0(int i10, String str) {
        E0((i10 << 3) | 2);
        I0(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void y0(int i10, V v10) {
        E0((i10 << 3) | 2);
        z0(v10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void z0(V v10) {
        E0(v10.n());
        v10.t(this);
    }
}
