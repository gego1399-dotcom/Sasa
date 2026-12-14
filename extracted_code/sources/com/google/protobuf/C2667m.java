package com.google.protobuf;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.protobuf.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2667m extends AbstractC2671o {

    /* renamed from: c, reason: collision with root package name */
    public final InputStream f33473c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f33474d;

    /* renamed from: e, reason: collision with root package name */
    public int f33475e;

    /* renamed from: f, reason: collision with root package name */
    public int f33476f;

    /* renamed from: g, reason: collision with root package name */
    public int f33477g;

    /* renamed from: h, reason: collision with root package name */
    public int f33478h;

    /* renamed from: i, reason: collision with root package name */
    public int f33479i;

    /* renamed from: j, reason: collision with root package name */
    public int f33480j = Integer.MAX_VALUE;

    public C2667m(InputStream inputStream) {
        V.a(inputStream, "input");
        this.f33473c = inputStream;
        this.f33474d = new byte[4096];
        this.f33475e = 0;
        this.f33477g = 0;
        this.f33479i = 0;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int A() {
        return I();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long B() {
        return J();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean C(int i10) {
        int z5;
        int U10 = B0.U(i10);
        int i11 = 0;
        if (U10 == 0) {
            int i12 = this.f33475e - this.f33477g;
            byte[] bArr = this.f33474d;
            if (i12 >= 10) {
                while (i11 < 10) {
                    int i13 = this.f33477g;
                    this.f33477g = i13 + 1;
                    if (bArr[i13] < 0) {
                        i11++;
                    }
                }
                throw W.d();
            }
            while (i11 < 10) {
                if (this.f33477g == this.f33475e) {
                    M(1);
                }
                int i14 = this.f33477g;
                this.f33477g = i14 + 1;
                if (bArr[i14] < 0) {
                    i11++;
                }
            }
            throw W.d();
            return true;
        }
        if (U10 == 1) {
            N(8);
            return true;
        }
        if (U10 == 2) {
            N(I());
            return true;
        }
        if (U10 != 3) {
            if (U10 == 4) {
                return false;
            }
            if (U10 != 5) {
                throw W.c();
            }
            N(4);
            return true;
        }
        do {
            z5 = z();
            if (z5 == 0) {
                break;
            }
        } while (C(z5));
        a(B0.W(B0.T(i10), 4));
        return true;
    }

    public final byte[] D(int i10) {
        byte[] E10 = E(i10);
        if (E10 != null) {
            return E10;
        }
        int i11 = this.f33477g;
        int i12 = this.f33475e;
        int i13 = i12 - i11;
        this.f33479i += i12;
        this.f33477g = 0;
        this.f33475e = 0;
        ArrayList F5 = F(i10 - i13);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f33474d, i11, bArr, 0, i13);
        Iterator it = F5.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i13, bArr2.length);
            i13 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] E(int i10) {
        if (i10 == 0) {
            return V.f33407b;
        }
        if (i10 < 0) {
            throw W.e();
        }
        int i11 = this.f33479i;
        int i12 = this.f33477g;
        int i13 = i11 + i12 + i10;
        if (i13 - Integer.MAX_VALUE > 0) {
            throw new W("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i14 = this.f33480j;
        if (i13 > i14) {
            N((i14 - i11) - i12);
            throw W.g();
        }
        int i15 = this.f33475e - i12;
        int i16 = i10 - i15;
        InputStream inputStream = this.f33473c;
        if (i16 >= 4096) {
            try {
                if (i16 > inputStream.available()) {
                    return null;
                }
            } catch (W e10) {
                e10.f33415a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f33474d, this.f33477g, bArr, 0, i15);
        this.f33479i += this.f33475e;
        this.f33477g = 0;
        this.f33475e = 0;
        while (i15 < i10) {
            try {
                int read = inputStream.read(bArr, i15, i10 - i15);
                if (read == -1) {
                    throw W.g();
                }
                this.f33479i += read;
                i15 += read;
            } catch (W e11) {
                e11.f33415a = true;
                throw e11;
            }
        }
        return bArr;
    }

    public final ArrayList F(int i10) {
        ArrayList arrayList = new ArrayList();
        while (i10 > 0) {
            int min = Math.min(i10, 4096);
            byte[] bArr = new byte[min];
            int i11 = 0;
            while (i11 < min) {
                int read = this.f33473c.read(bArr, i11, min - i11);
                if (read == -1) {
                    throw W.g();
                }
                this.f33479i += read;
                i11 += read;
            }
            i10 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int G() {
        int i10 = this.f33477g;
        if (this.f33475e - i10 < 4) {
            M(4);
            i10 = this.f33477g;
        }
        this.f33477g = i10 + 4;
        byte[] bArr = this.f33474d;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public final long H() {
        int i10 = this.f33477g;
        if (this.f33475e - i10 < 8) {
            M(8);
            i10 = this.f33477g;
        }
        this.f33477g = i10 + 8;
        byte[] bArr = this.f33474d;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public final int I() {
        int i10;
        int i11 = this.f33477g;
        int i12 = this.f33475e;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f33474d;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f33477g = i13;
                return b7;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b7;
                if (i15 < 0) {
                    i10 = i15 ^ (-128);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    if (i17 >= 0) {
                        i10 = i17 ^ 16256;
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        if (i19 < 0) {
                            i10 = (-2080896) ^ i19;
                        } else {
                            i16 = i11 + 5;
                            byte b8 = bArr[i18];
                            int i20 = (i19 ^ (b8 << 28)) ^ 266354560;
                            if (b8 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f33477g = i14;
                return i10;
            }
        }
        return (int) K();
    }

    public final long J() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10 = this.f33477g;
        int i11 = this.f33475e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f33474d;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f33477g = i12;
                return b7;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b7;
                if (i14 < 0) {
                    j10 = i14 ^ (-128);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    if (i16 >= 0) {
                        j10 = i16 ^ 16256;
                        i13 = i15;
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            j13 = (-2080896) ^ i18;
                        } else {
                            long j14 = i18;
                            i13 = i10 + 5;
                            long j15 = j14 ^ (bArr[i17] << 28);
                            if (j15 >= 0) {
                                j12 = 266354560;
                            } else {
                                i17 = i10 + 6;
                                long j16 = j15 ^ (bArr[i13] << 35);
                                if (j16 < 0) {
                                    j11 = -34093383808L;
                                } else {
                                    i13 = i10 + 7;
                                    j15 = j16 ^ (bArr[i17] << 42);
                                    if (j15 >= 0) {
                                        j12 = 4363953127296L;
                                    } else {
                                        i17 = i10 + 8;
                                        j16 = j15 ^ (bArr[i13] << 49);
                                        if (j16 < 0) {
                                            j11 = -558586000294016L;
                                        } else {
                                            i13 = i10 + 9;
                                            long j17 = (j16 ^ (bArr[i17] << 56)) ^ 71499008037633920L;
                                            if (j17 < 0) {
                                                int i19 = i10 + 10;
                                                if (bArr[i13] >= 0) {
                                                    i13 = i19;
                                                }
                                            }
                                            j10 = j17;
                                        }
                                    }
                                }
                                j13 = j11 ^ j16;
                            }
                            j10 = j12 ^ j15;
                        }
                        i13 = i17;
                        j10 = j13;
                    }
                }
                this.f33477g = i13;
                return j10;
            }
        }
        return K();
    }

    public final long K() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.f33477g == this.f33475e) {
                M(1);
            }
            int i11 = this.f33477g;
            this.f33477g = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f33474d[i11] & 128) == 0) {
                return j10;
            }
        }
        throw W.d();
    }

    public final void L() {
        int i10 = this.f33475e + this.f33476f;
        this.f33475e = i10;
        int i11 = this.f33479i + i10;
        int i12 = this.f33480j;
        if (i11 <= i12) {
            this.f33476f = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f33476f = i13;
        this.f33475e = i10 - i13;
    }

    public final void M(int i10) {
        if (O(i10)) {
            return;
        }
        if (i10 <= (Integer.MAX_VALUE - this.f33479i) - this.f33477g) {
            throw W.g();
        }
        throw new W("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void N(int i10) {
        int i11 = this.f33475e;
        int i12 = this.f33477g;
        if (i10 <= i11 - i12 && i10 >= 0) {
            this.f33477g = i12 + i10;
            return;
        }
        InputStream inputStream = this.f33473c;
        if (i10 < 0) {
            throw W.e();
        }
        int i13 = this.f33479i;
        int i14 = i13 + i12;
        int i15 = i14 + i10;
        int i16 = this.f33480j;
        if (i15 > i16) {
            N((i16 - i13) - i12);
            throw W.g();
        }
        this.f33479i = i14;
        int i17 = i11 - i12;
        this.f33475e = 0;
        this.f33477g = 0;
        while (i17 < i10) {
            long j10 = i10 - i17;
            try {
                try {
                    long skip = inputStream.skip(j10);
                    if (skip < 0 || skip > j10) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i17 += (int) skip;
                    }
                } catch (W e10) {
                    e10.f33415a = true;
                    throw e10;
                }
            } catch (Throwable th2) {
                this.f33479i += i17;
                L();
                throw th2;
            }
        }
        this.f33479i += i17;
        L();
        if (i17 >= i10) {
            return;
        }
        int i18 = this.f33475e;
        int i19 = i18 - this.f33477g;
        this.f33477g = i18;
        M(1);
        while (true) {
            int i20 = i10 - i19;
            int i21 = this.f33475e;
            if (i20 <= i21) {
                this.f33477g = i20;
                return;
            } else {
                i19 += i21;
                this.f33477g = i21;
                M(1);
            }
        }
    }

    public final boolean O(int i10) {
        InputStream inputStream = this.f33473c;
        int i11 = this.f33477g;
        int i12 = i11 + i10;
        int i13 = this.f33475e;
        if (i12 <= i13) {
            throw new IllegalStateException(Rh.C.j(i10, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i14 = this.f33479i;
        if (i10 <= (Integer.MAX_VALUE - i14) - i11 && i14 + i11 + i10 <= this.f33480j) {
            byte[] bArr = this.f33474d;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f33479i += i11;
                this.f33475e -= i11;
                this.f33477g = 0;
            }
            int i15 = this.f33475e;
            try {
                int read = inputStream.read(bArr, i15, Math.min(bArr.length - i15, (Integer.MAX_VALUE - this.f33479i) - i15));
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f33475e += read;
                    L();
                    if (this.f33475e >= i10) {
                        return true;
                    }
                    return O(i10);
                }
            } catch (W e10) {
                e10.f33415a = true;
                throw e10;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final void a(int i10) {
        if (this.f33478h != i10) {
            throw new W("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int d() {
        return this.f33479i + this.f33477g;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean e() {
        return this.f33477g == this.f33475e && !O(1);
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final void h(int i10) {
        this.f33480j = i10;
        L();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int i(int i10) {
        if (i10 < 0) {
            throw W.e();
        }
        int i11 = this.f33479i + this.f33477g + i10;
        int i12 = this.f33480j;
        if (i11 > i12) {
            throw W.g();
        }
        this.f33480j = i11;
        L();
        return i12;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean j() {
        return J() != 0;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final C2659i k() {
        int I10 = I();
        int i10 = this.f33475e;
        int i11 = this.f33477g;
        int i12 = i10 - i11;
        byte[] bArr = this.f33474d;
        if (I10 <= i12 && I10 > 0) {
            C2659i r5 = AbstractC2663k.r(i11, I10, bArr);
            this.f33477g += I10;
            return r5;
        }
        if (I10 == 0) {
            return AbstractC2663k.f33463b;
        }
        byte[] E10 = E(I10);
        if (E10 != null) {
            return AbstractC2663k.r(0, E10.length, E10);
        }
        int i13 = this.f33477g;
        int i14 = this.f33475e;
        int i15 = i14 - i13;
        this.f33479i += i14;
        this.f33477g = 0;
        this.f33475e = 0;
        ArrayList F5 = F(I10 - i15);
        byte[] bArr2 = new byte[I10];
        System.arraycopy(bArr, i13, bArr2, 0, i15);
        Iterator it = F5.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i15, bArr3.length);
            i15 += bArr3.length;
        }
        C2659i c2659i = AbstractC2663k.f33463b;
        return new C2659i(bArr2);
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final double l() {
        return Double.longBitsToDouble(H());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int m() {
        return I();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int n() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long o() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final float p() {
        return Float.intBitsToFloat(G());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int q() {
        return I();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long r() {
        return J();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int t() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long u() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int v() {
        return AbstractC2671o.b(I());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long w() {
        return AbstractC2671o.c(J());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final String x() {
        int I10 = I();
        byte[] bArr = this.f33474d;
        if (I10 > 0) {
            int i10 = this.f33475e;
            int i11 = this.f33477g;
            if (I10 <= i10 - i11) {
                String str = new String(bArr, i11, I10, V.f33406a);
                this.f33477g += I10;
                return str;
            }
        }
        if (I10 == 0) {
            return "";
        }
        if (I10 > this.f33475e) {
            return new String(D(I10), V.f33406a);
        }
        M(I10);
        String str2 = new String(bArr, this.f33477g, I10, V.f33406a);
        this.f33477g += I10;
        return str2;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final String y() {
        int I10 = I();
        int i10 = this.f33477g;
        int i11 = this.f33475e;
        int i12 = i11 - i10;
        byte[] bArr = this.f33474d;
        if (I10 <= i12 && I10 > 0) {
            this.f33477g = i10 + I10;
        } else {
            if (I10 == 0) {
                return "";
            }
            i10 = 0;
            if (I10 <= i11) {
                M(I10);
                this.f33477g = I10;
            } else {
                bArr = D(I10);
            }
        }
        return Q0.b(i10, I10, bArr);
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int z() {
        if (e()) {
            this.f33478h = 0;
            return 0;
        }
        int I10 = I();
        this.f33478h = I10;
        if (B0.T(I10) != 0) {
            return this.f33478h;
        }
        throw W.a();
    }
}
