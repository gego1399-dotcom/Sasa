package com.google.android.gms.internal.measurement;

import java.util.Locale;

/* loaded from: classes3.dex */
public final class Z extends AbstractC2135c0 {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f30105c;

    /* renamed from: d, reason: collision with root package name */
    public final int f30106d;

    /* renamed from: e, reason: collision with root package name */
    public int f30107e;

    public Z(int i10, byte[] bArr) {
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(j0.f.g(length, "Array range is invalid. Buffer.length=", i10, ", offset=0, length="));
        }
        this.f30105c = bArr;
        this.f30107e = 0;
        this.f30106d = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void A0(int i10, byte[] bArr) {
        E0(i10);
        K0(0, i10, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void B0(M m) {
        AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) m;
        E0(abstractC2245n0.l());
        abstractC2245n0.d(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void C0(byte b7) {
        int i10 = this.f30107e;
        try {
            int i11 = i10 + 1;
            try {
                this.f30105c[i10] = b7;
                this.f30107e = i11;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i10 = i11;
                throw new C2115a0(i10, this.f30106d, 1, e);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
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
        int i11;
        int i12 = this.f30107e;
        while (true) {
            int i13 = i10 & (-128);
            byte[] bArr = this.f30105c;
            if (i13 == 0) {
                i11 = i12 + 1;
                bArr[i12] = (byte) i10;
                this.f30107e = i11;
                return;
            } else {
                i11 = i12 + 1;
                try {
                    bArr[i12] = (byte) (i10 | 128);
                    i10 >>>= 7;
                    i12 = i11;
                } catch (IndexOutOfBoundsException e10) {
                    throw new C2115a0(i11, this.f30106d, 1, e10);
                }
            }
            throw new C2115a0(i11, this.f30106d, 1, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void F0(int i10) {
        int i11 = this.f30107e;
        try {
            byte[] bArr = this.f30105c;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f30107e = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2115a0(i11, this.f30106d, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void G0(long j10) {
        int i10;
        int i11 = this.f30107e;
        int i12 = this.f30106d;
        byte[] bArr = this.f30105c;
        if (!AbstractC2135c0.f30164b || i12 - i11 < 10) {
            long j11 = j10;
            while ((j11 & (-128)) != 0) {
                int i13 = i11 + 1;
                try {
                    bArr[i11] = (byte) (((int) j11) | 128);
                    j11 >>>= 7;
                    i11 = i13;
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                    i10 = i13;
                    throw new C2115a0(i10, i12, 1, e);
                }
            }
            i10 = i11 + 1;
            try {
                bArr[i11] = (byte) j11;
            } catch (IndexOutOfBoundsException e11) {
                e = e11;
                throw new C2115a0(i10, i12, 1, e);
            }
        } else {
            long j12 = j10;
            while ((j12 & (-128)) != 0) {
                AbstractC2156e1.k(bArr, i11, (byte) (((int) j12) | 128));
                j12 >>>= 7;
                i11++;
            }
            i10 = i11 + 1;
            AbstractC2156e1.k(bArr, i11, (byte) j12);
        }
        this.f30107e = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void H0(long j10) {
        int i10 = this.f30107e;
        try {
            byte[] bArr = this.f30105c;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f30107e = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2115a0(i10, this.f30106d, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void I0(String str) {
        int i10 = this.f30107e;
        try {
            int n02 = AbstractC2135c0.n0(str.length() * 3);
            int n03 = AbstractC2135c0.n0(str.length());
            byte[] bArr = this.f30105c;
            if (n03 != n02) {
                E0(AbstractC2176g1.b(str));
                int i11 = this.f30107e;
                this.f30107e = AbstractC2176g1.c(str, bArr, i11, bArr.length - i11);
            } else {
                int i12 = i10 + n03;
                this.f30107e = i12;
                int c2 = AbstractC2176g1.c(str, bArr, i12, bArr.length - i12);
                this.f30107e = i10;
                E0((c2 - i10) - n03);
                this.f30107e = c2;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new C2115a0(e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final int J0() {
        return this.f30106d - this.f30107e;
    }

    public final void K0(int i10, int i11, byte[] bArr) {
        try {
            System.arraycopy(bArr, i10, this.f30105c, this.f30107e, i11);
            this.f30107e += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2115a0(this.f30107e, this.f30106d, i11, e10);
        }
    }

    @Override // kotlin.jvm.internal.j
    public final void m0(int i10, int i11, byte[] bArr) {
        K0(i10, i11, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void q0(int i10, int i11) {
        E0((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void r0(int i10, int i11) {
        E0(i10 << 3);
        D0(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void s0(int i10, int i11) {
        E0(i10 << 3);
        E0(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void t0(int i10, int i11) {
        E0((i10 << 3) | 5);
        F0(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void u0(int i10, long j10) {
        E0(i10 << 3);
        G0(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void v0(int i10, long j10) {
        E0((i10 << 3) | 1);
        H0(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2135c0
    public final void w0(int i10, boolean z5) {
        E0(i10 << 3);
        C0(z5 ? (byte) 1 : (byte) 0);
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
