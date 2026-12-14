package com.google.protobuf;

/* renamed from: com.google.protobuf.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2675q extends AbstractC2680t {

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f33510f;

    /* renamed from: g, reason: collision with root package name */
    public final int f33511g;

    /* renamed from: h, reason: collision with root package name */
    public int f33512h;

    public C2675q(int i10, byte[] bArr) {
        if (((bArr.length - i10) | i10) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
        }
        this.f33510f = bArr;
        this.f33512h = 0;
        this.f33511g = i10;
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final int L0() {
        return this.f33511g - this.f33512h;
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void M0(byte b7) {
        try {
            byte[] bArr = this.f33510f;
            int i10 = this.f33512h;
            this.f33512h = i10 + 1;
            bArr[i10] = b7;
        } catch (IndexOutOfBoundsException e10) {
            throw new r(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f33512h), Integer.valueOf(this.f33511g), 1), e10);
        }
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void N0(int i10, boolean z5) {
        b1(i10, 0);
        M0(z5 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void O0(int i10, byte[] bArr) {
        d1(i10);
        g1(bArr, 0, i10);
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
        b1(i10, 5);
        S0(i11);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void S0(int i10) {
        try {
            byte[] bArr = this.f33510f;
            int i11 = this.f33512h;
            int i12 = i11 + 1;
            this.f33512h = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f33512h = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f33512h = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f33512h = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new r(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f33512h), Integer.valueOf(this.f33511g), 1), e10);
        }
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void T0(int i10, long j10) {
        b1(i10, 1);
        U0(j10);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void U0(long j10) {
        try {
            byte[] bArr = this.f33510f;
            int i10 = this.f33512h;
            int i11 = i10 + 1;
            this.f33512h = i11;
            bArr[i10] = (byte) (((int) j10) & 255);
            int i12 = i10 + 2;
            this.f33512h = i12;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
            int i13 = i10 + 3;
            this.f33512h = i13;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
            int i14 = i10 + 4;
            this.f33512h = i14;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
            int i15 = i10 + 5;
            this.f33512h = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f33512h = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f33512h = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f33512h = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new r(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f33512h), Integer.valueOf(this.f33511g), 1), e10);
        }
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void V0(int i10, int i11) {
        b1(i10, 0);
        W0(i11);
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
        int i10 = this.f33512h;
        try {
            int F02 = AbstractC2680t.F0(str.length() * 3);
            int F03 = AbstractC2680t.F0(str.length());
            byte[] bArr = this.f33510f;
            if (F03 != F02) {
                d1(Q0.c(str));
                this.f33512h = Q0.f33405a.Q(str, bArr, this.f33512h, L0());
                return;
            }
            int i11 = i10 + F03;
            this.f33512h = i11;
            int Q7 = Q0.f33405a.Q(str, bArr, i11, L0());
            this.f33512h = i10;
            d1((Q7 - i10) - F03);
            this.f33512h = Q7;
        } catch (P0 e10) {
            this.f33512h = i10;
            I0(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new r(e11);
        }
    }

    @Override // com.google.protobuf.B0
    public final void b0(int i10, int i11, byte[] bArr) {
        g1(bArr, i10, i11);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void b1(int i10, int i11) {
        d1((i10 << 3) | i11);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void c1(int i10, int i11) {
        b1(i10, 0);
        d1(i11);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void d1(int i10) {
        while (true) {
            int i11 = i10 & (-128);
            byte[] bArr = this.f33510f;
            if (i11 == 0) {
                int i12 = this.f33512h;
                this.f33512h = i12 + 1;
                bArr[i12] = (byte) i10;
                return;
            } else {
                try {
                    int i13 = this.f33512h;
                    this.f33512h = i13 + 1;
                    bArr[i13] = (byte) ((i10 & 127) | 128);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new r(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f33512h), Integer.valueOf(this.f33511g), 1), e10);
                }
            }
            throw new r(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f33512h), Integer.valueOf(this.f33511g), 1), e10);
        }
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void e1(int i10, long j10) {
        b1(i10, 0);
        f1(j10);
    }

    @Override // com.google.protobuf.AbstractC2680t
    public final void f1(long j10) {
        boolean z5 = AbstractC2680t.f33523e;
        byte[] bArr = this.f33510f;
        if (z5 && L0() >= 10) {
            while ((j10 & (-128)) != 0) {
                int i10 = this.f33512h;
                this.f33512h = i10 + 1;
                N0.k(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            int i11 = this.f33512h;
            this.f33512h = i11 + 1;
            N0.k(bArr, i11, (byte) j10);
            return;
        }
        while ((j10 & (-128)) != 0) {
            try {
                int i12 = this.f33512h;
                this.f33512h = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) & 127) | 128);
                j10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new r(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f33512h), Integer.valueOf(this.f33511g), 1), e10);
            }
        }
        int i13 = this.f33512h;
        this.f33512h = i13 + 1;
        bArr[i13] = (byte) j10;
    }

    public final void g1(byte[] bArr, int i10, int i11) {
        try {
            System.arraycopy(bArr, i10, this.f33510f, this.f33512h, i11);
            this.f33512h += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new r(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f33512h), Integer.valueOf(this.f33511g), Integer.valueOf(i11)), e10);
        }
    }
}
