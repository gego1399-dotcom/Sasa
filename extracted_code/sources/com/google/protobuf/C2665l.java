package com.google.protobuf;

import java.util.Arrays;

/* renamed from: com.google.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2665l extends AbstractC2671o {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f33466c;

    /* renamed from: d, reason: collision with root package name */
    public int f33467d;

    /* renamed from: e, reason: collision with root package name */
    public int f33468e;

    /* renamed from: f, reason: collision with root package name */
    public int f33469f;

    /* renamed from: g, reason: collision with root package name */
    public final int f33470g;

    /* renamed from: h, reason: collision with root package name */
    public int f33471h;

    /* renamed from: i, reason: collision with root package name */
    public int f33472i = Integer.MAX_VALUE;

    public C2665l(byte[] bArr, int i10, int i11, boolean z5) {
        this.f33466c = bArr;
        this.f33467d = i11 + i10;
        this.f33469f = i10;
        this.f33470g = i10;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int A() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long B() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean C(int i10) {
        int z5;
        int U10 = B0.U(i10);
        int i11 = 0;
        if (U10 == 0) {
            int i12 = this.f33467d - this.f33469f;
            byte[] bArr = this.f33466c;
            if (i12 >= 10) {
                while (i11 < 10) {
                    int i13 = this.f33469f;
                    this.f33469f = i13 + 1;
                    if (bArr[i13] < 0) {
                        i11++;
                    }
                }
                throw W.d();
            }
            while (i11 < 10) {
                int i14 = this.f33469f;
                if (i14 == this.f33467d) {
                    throw W.g();
                }
                this.f33469f = i14 + 1;
                if (bArr[i14] < 0) {
                    i11++;
                }
            }
            throw W.d();
            return true;
        }
        if (U10 == 1) {
            J(8);
            return true;
        }
        if (U10 == 2) {
            J(F());
            return true;
        }
        if (U10 != 3) {
            if (U10 == 4) {
                return false;
            }
            if (U10 != 5) {
                throw W.c();
            }
            J(4);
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

    public final int D() {
        int i10 = this.f33469f;
        if (this.f33467d - i10 < 4) {
            throw W.g();
        }
        this.f33469f = i10 + 4;
        byte[] bArr = this.f33466c;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public final long E() {
        int i10 = this.f33469f;
        if (this.f33467d - i10 < 8) {
            throw W.g();
        }
        this.f33469f = i10 + 8;
        byte[] bArr = this.f33466c;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public final int F() {
        int i10;
        int i11 = this.f33469f;
        int i12 = this.f33467d;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f33466c;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f33469f = i13;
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
                this.f33469f = i14;
                return i10;
            }
        }
        return (int) H();
    }

    public final long G() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10 = this.f33469f;
        int i11 = this.f33467d;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f33466c;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f33469f = i12;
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
                this.f33469f = i13;
                return j10;
            }
        }
        return H();
    }

    public final long H() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            int i11 = this.f33469f;
            if (i11 == this.f33467d) {
                throw W.g();
            }
            this.f33469f = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f33466c[i11] & 128) == 0) {
                return j10;
            }
        }
        throw W.d();
    }

    public final void I() {
        int i10 = this.f33467d + this.f33468e;
        this.f33467d = i10;
        int i11 = i10 - this.f33470g;
        int i12 = this.f33472i;
        if (i11 <= i12) {
            this.f33468e = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f33468e = i13;
        this.f33467d = i10 - i13;
    }

    public final void J(int i10) {
        if (i10 >= 0) {
            int i11 = this.f33467d;
            int i12 = this.f33469f;
            if (i10 <= i11 - i12) {
                this.f33469f = i12 + i10;
                return;
            }
        }
        if (i10 >= 0) {
            throw W.g();
        }
        throw W.e();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final void a(int i10) {
        if (this.f33471h != i10) {
            throw new W("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int d() {
        return this.f33469f - this.f33470g;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean e() {
        return this.f33469f == this.f33467d;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final void h(int i10) {
        this.f33472i = i10;
        I();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int i(int i10) {
        if (i10 < 0) {
            throw W.e();
        }
        int d7 = d() + i10;
        if (d7 < 0) {
            throw W.f();
        }
        int i11 = this.f33472i;
        if (d7 > i11) {
            throw W.g();
        }
        this.f33472i = d7;
        I();
        return i11;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean j() {
        return G() != 0;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final C2659i k() {
        byte[] bArr;
        int F5 = F();
        byte[] bArr2 = this.f33466c;
        if (F5 > 0) {
            int i10 = this.f33467d;
            int i11 = this.f33469f;
            if (F5 <= i10 - i11) {
                C2659i r5 = AbstractC2663k.r(i11, F5, bArr2);
                this.f33469f += F5;
                return r5;
            }
        }
        if (F5 == 0) {
            return AbstractC2663k.f33463b;
        }
        if (F5 > 0) {
            int i12 = this.f33467d;
            int i13 = this.f33469f;
            if (F5 <= i12 - i13) {
                int i14 = F5 + i13;
                this.f33469f = i14;
                bArr = Arrays.copyOfRange(bArr2, i13, i14);
                C2659i c2659i = AbstractC2663k.f33463b;
                return new C2659i(bArr);
            }
        }
        if (F5 > 0) {
            throw W.g();
        }
        if (F5 != 0) {
            throw W.e();
        }
        bArr = V.f33407b;
        C2659i c2659i2 = AbstractC2663k.f33463b;
        return new C2659i(bArr);
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final double l() {
        return Double.longBitsToDouble(E());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int m() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int n() {
        return D();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long o() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final float p() {
        return Float.intBitsToFloat(D());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int q() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long r() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int t() {
        return D();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long u() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int v() {
        return AbstractC2671o.b(F());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long w() {
        return AbstractC2671o.c(G());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final String x() {
        int F5 = F();
        if (F5 > 0) {
            int i10 = this.f33467d;
            int i11 = this.f33469f;
            if (F5 <= i10 - i11) {
                String str = new String(this.f33466c, i11, F5, V.f33406a);
                this.f33469f += F5;
                return str;
            }
        }
        if (F5 == 0) {
            return "";
        }
        if (F5 < 0) {
            throw W.e();
        }
        throw W.g();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final String y() {
        int F5 = F();
        if (F5 > 0) {
            int i10 = this.f33467d;
            int i11 = this.f33469f;
            if (F5 <= i10 - i11) {
                String b7 = Q0.b(i11, F5, this.f33466c);
                this.f33469f += F5;
                return b7;
            }
        }
        if (F5 == 0) {
            return "";
        }
        if (F5 <= 0) {
            throw W.e();
        }
        throw W.g();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int z() {
        if (e()) {
            this.f33471h = 0;
            return 0;
        }
        int F5 = F();
        this.f33471h = F5;
        if (B0.T(F5) != 0) {
            return this.f33471h;
        }
        throw W.a();
    }
}
