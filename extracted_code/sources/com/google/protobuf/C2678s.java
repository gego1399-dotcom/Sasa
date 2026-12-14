package com.google.protobuf;

import java.io.OutputStream;

/* renamed from: com.google.protobuf.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2678s extends AbstractC2680t {

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f33516f;

    /* renamed from: g, reason: collision with root package name */
    public final int f33517g;

    /* renamed from: h, reason: collision with root package name */
    public int f33518h;

    /* renamed from: i, reason: collision with root package name */
    public final OutputStream f33519i;

    public C2678s(OutputStream outputStream, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i10, 20);
        this.f33516f = new byte[max];
        this.f33517g = max;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f33519i = outputStream;
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final int L0() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void M0(byte b7) {
        if (this.f33518h == this.f33517g) {
            l1();
        }
        int i10 = this.f33518h;
        this.f33518h = i10 + 1;
        this.f33516f[i10] = b7;
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void N0(int i10, boolean z5) {
        n1(11);
        i1(i10, 0);
        byte b7 = z5 ? (byte) 1 : (byte) 0;
        int i11 = this.f33518h;
        this.f33518h = i11 + 1;
        this.f33516f[i11] = b7;
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void O0(int i10, byte[] bArr) {
        d1(i10);
        o1(bArr, 0, i10);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void P0(int i10, AbstractC2663k abstractC2663k) {
        b1(i10, 2);
        Q0(abstractC2663k);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void Q0(AbstractC2663k abstractC2663k) {
        d1(abstractC2663k.size());
        abstractC2663k.D(this);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void R0(int i10, int i11) {
        n1(14);
        i1(i10, 5);
        g1(i11);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void S0(int i10) {
        n1(4);
        g1(i10);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void T0(int i10, long j10) {
        n1(18);
        i1(i10, 1);
        h1(j10);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void U0(long j10) {
        n1(8);
        h1(j10);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void V0(int i10, int i11) {
        n1(20);
        i1(i10, 0);
        if (i11 >= 0) {
            j1(i11);
        } else {
            k1(i11);
        }
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void W0(int i10) {
        if (i10 >= 0) {
            d1(i10);
        } else {
            f1(i10);
        }
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void X0(int i10, InterfaceC2668m0 interfaceC2668m0, y0 y0Var) {
        b1(i10, 2);
        d1(((AbstractC2647c) interfaceC2668m0).getSerializedSize(y0Var));
        y0Var.e(interfaceC2668m0, this.f33524c);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void Y0(InterfaceC2668m0 interfaceC2668m0) {
        d1(interfaceC2668m0.getSerializedSize());
        interfaceC2668m0.writeTo(this);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void Z0(int i10, String str) {
        b1(i10, 2);
        a1(str);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void a1(String str) {
        try {
            int length = str.length() * 3;
            int F02 = AbstractC2680t.F0(length);
            int i10 = F02 + length;
            int i11 = this.f33517g;
            if (i10 > i11) {
                byte[] bArr = new byte[length];
                int Q7 = Q0.f33405a.Q(str, bArr, 0, length);
                d1(Q7);
                o1(bArr, 0, Q7);
                return;
            }
            if (i10 > i11 - this.f33518h) {
                l1();
            }
            int F03 = AbstractC2680t.F0(str.length());
            int i12 = this.f33518h;
            byte[] bArr2 = this.f33516f;
            try {
                if (F03 == F02) {
                    int i13 = i12 + F03;
                    this.f33518h = i13;
                    int Q10 = Q0.f33405a.Q(str, bArr2, i13, i11 - i13);
                    this.f33518h = i12;
                    j1((Q10 - i12) - F03);
                    this.f33518h = Q10;
                } else {
                    int c2 = Q0.c(str);
                    j1(c2);
                    this.f33518h = Q0.f33405a.Q(str, bArr2, this.f33518h, c2);
                }
            } catch (P0 e10) {
                this.f33518h = i12;
                throw e10;
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new r(e11);
            }
        } catch (P0 e12) {
            I0(str, e12);
        }
    }

    @Override // com.google.protobuf.B0
    public final void b0(int i10, int i11, byte[] bArr) {
        o1(bArr, i10, i11);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void b1(int i10, int i11) {
        d1((i10 << 3) | i11);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void c1(int i10, int i11) {
        n1(20);
        i1(i10, 0);
        j1(i11);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void d1(int i10) {
        n1(5);
        j1(i10);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void e1(int i10, long j10) {
        n1(20);
        i1(i10, 0);
        k1(j10);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void f1(long j10) {
        n1(10);
        k1(j10);
    }

    public final void g1(int i10) {
        int i11 = this.f33518h;
        int i12 = i11 + 1;
        this.f33518h = i12;
        byte[] bArr = this.f33516f;
        bArr[i11] = (byte) (i10 & 255);
        int i13 = i11 + 2;
        this.f33518h = i13;
        bArr[i12] = (byte) ((i10 >> 8) & 255);
        int i14 = i11 + 3;
        this.f33518h = i14;
        bArr[i13] = (byte) ((i10 >> 16) & 255);
        this.f33518h = i11 + 4;
        bArr[i14] = (byte) ((i10 >> 24) & 255);
    }

    public final void h1(long j10) {
        int i10 = this.f33518h;
        int i11 = i10 + 1;
        this.f33518h = i11;
        byte[] bArr = this.f33516f;
        bArr[i10] = (byte) (j10 & 255);
        int i12 = i10 + 2;
        this.f33518h = i12;
        bArr[i11] = (byte) ((j10 >> 8) & 255);
        int i13 = i10 + 3;
        this.f33518h = i13;
        bArr[i12] = (byte) ((j10 >> 16) & 255);
        int i14 = i10 + 4;
        this.f33518h = i14;
        bArr[i13] = (byte) (255 & (j10 >> 24));
        int i15 = i10 + 5;
        this.f33518h = i15;
        bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
        int i16 = i10 + 6;
        this.f33518h = i16;
        bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
        int i17 = i10 + 7;
        this.f33518h = i17;
        bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
        this.f33518h = i10 + 8;
        bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
    }

    public final void i1(int i10, int i11) {
        j1((i10 << 3) | i11);
    }

    public final void j1(int i10) {
        boolean z5 = AbstractC2680t.f33523e;
        byte[] bArr = this.f33516f;
        if (z5) {
            while ((i10 & (-128)) != 0) {
                int i11 = this.f33518h;
                this.f33518h = i11 + 1;
                N0.k(bArr, i11, (byte) ((i10 & 127) | 128));
                i10 >>>= 7;
            }
            int i12 = this.f33518h;
            this.f33518h = i12 + 1;
            N0.k(bArr, i12, (byte) i10);
            return;
        }
        while ((i10 & (-128)) != 0) {
            int i13 = this.f33518h;
            this.f33518h = i13 + 1;
            bArr[i13] = (byte) ((i10 & 127) | 128);
            i10 >>>= 7;
        }
        int i14 = this.f33518h;
        this.f33518h = i14 + 1;
        bArr[i14] = (byte) i10;
    }

    public final void k1(long j10) {
        boolean z5 = AbstractC2680t.f33523e;
        byte[] bArr = this.f33516f;
        if (z5) {
            while ((j10 & (-128)) != 0) {
                int i10 = this.f33518h;
                this.f33518h = i10 + 1;
                N0.k(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            int i11 = this.f33518h;
            this.f33518h = i11 + 1;
            N0.k(bArr, i11, (byte) j10);
            return;
        }
        while ((j10 & (-128)) != 0) {
            int i12 = this.f33518h;
            this.f33518h = i12 + 1;
            bArr[i12] = (byte) ((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        int i13 = this.f33518h;
        this.f33518h = i13 + 1;
        bArr[i13] = (byte) j10;
    }

    public final void l1() {
        this.f33519i.write(this.f33516f, 0, this.f33518h);
        this.f33518h = 0;
    }

    public final void m1() {
        if (this.f33518h > 0) {
            l1();
        }
    }

    public final void n1(int i10) {
        if (this.f33517g - this.f33518h < i10) {
            l1();
        }
    }

    public final void o1(byte[] bArr, int i10, int i11) {
        int i12 = this.f33518h;
        int i13 = this.f33517g;
        int i14 = i13 - i12;
        byte[] bArr2 = this.f33516f;
        if (i14 >= i11) {
            System.arraycopy(bArr, i10, bArr2, i12, i11);
            this.f33518h += i11;
            return;
        }
        System.arraycopy(bArr, i10, bArr2, i12, i14);
        int i15 = i10 + i14;
        int i16 = i11 - i14;
        this.f33518h = i13;
        l1();
        if (i16 > i13) {
            this.f33519i.write(bArr, i15, i16);
        } else {
            System.arraycopy(bArr, i15, bArr2, 0, i16);
            this.f33518h = i16;
        }
    }
}
