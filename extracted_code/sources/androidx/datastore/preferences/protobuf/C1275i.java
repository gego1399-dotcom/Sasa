package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1275i extends Bd.f {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f21280c;

    /* renamed from: d, reason: collision with root package name */
    public int f21281d;

    /* renamed from: e, reason: collision with root package name */
    public int f21282e;

    /* renamed from: f, reason: collision with root package name */
    public int f21283f;

    /* renamed from: g, reason: collision with root package name */
    public final int f21284g;

    /* renamed from: h, reason: collision with root package name */
    public int f21285h;

    /* renamed from: i, reason: collision with root package name */
    public int f21286i = Integer.MAX_VALUE;

    public C1275i(byte[] bArr, int i10, int i11, boolean z5) {
        this.f21280c = bArr;
        this.f21281d = i11 + i10;
        this.f21283f = i10;
        this.f21284g = i10;
    }

    public final int A() {
        int i10 = this.f21283f;
        if (this.f21281d - i10 < 4) {
            throw C.e();
        }
        this.f21283f = i10 + 4;
        byte[] bArr = this.f21280c;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public final long B() {
        int i10 = this.f21283f;
        if (this.f21281d - i10 < 8) {
            throw C.e();
        }
        this.f21283f = i10 + 8;
        byte[] bArr = this.f21280c;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public final int C() {
        int i10;
        int i11 = this.f21283f;
        int i12 = this.f21281d;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f21280c;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f21283f = i13;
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
                this.f21283f = i14;
                return i10;
            }
        }
        return (int) E();
    }

    public final long D() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10 = this.f21283f;
        int i11 = this.f21281d;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f21280c;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f21283f = i12;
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
                this.f21283f = i13;
                return j10;
            }
        }
        return E();
    }

    public final long E() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            int i11 = this.f21283f;
            if (i11 == this.f21281d) {
                throw C.e();
            }
            this.f21283f = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f21280c[i11] & 128) == 0) {
                return j10;
            }
        }
        throw C.c();
    }

    public final void F() {
        int i10 = this.f21281d + this.f21282e;
        this.f21281d = i10;
        int i11 = i10 - this.f21284g;
        int i12 = this.f21286i;
        if (i11 <= i12) {
            this.f21282e = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f21282e = i13;
        this.f21281d = i10 - i13;
    }

    public final void G(int i10) {
        if (i10 >= 0) {
            int i11 = this.f21281d;
            int i12 = this.f21283f;
            if (i10 <= i11 - i12) {
                this.f21283f = i12 + i10;
                return;
            }
        }
        if (i10 >= 0) {
            throw C.e();
        }
        throw C.d();
    }

    @Override // Bd.f
    public final void a(int i10) {
        if (this.f21285h != i10) {
            throw new C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // Bd.f
    public final int b() {
        return this.f21283f - this.f21284g;
    }

    @Override // Bd.f
    public final boolean c() {
        return this.f21283f == this.f21281d;
    }

    @Override // Bd.f
    public final void d(int i10) {
        this.f21286i = i10;
        F();
    }

    @Override // Bd.f
    public final int e(int i10) {
        if (i10 < 0) {
            throw C.d();
        }
        int b7 = b() + i10;
        if (b7 < 0) {
            throw new C("Failed to parse the message.");
        }
        int i11 = this.f21286i;
        if (b7 > i11) {
            throw C.e();
        }
        this.f21286i = b7;
        F();
        return i11;
    }

    @Override // Bd.f
    public final boolean f() {
        return D() != 0;
    }

    @Override // Bd.f
    public final C1273g g() {
        byte[] bArr;
        int C9 = C();
        byte[] bArr2 = this.f21280c;
        if (C9 > 0) {
            int i10 = this.f21281d;
            int i11 = this.f21283f;
            if (C9 <= i10 - i11) {
                C1273g r5 = C1273g.r(i11, C9, bArr2);
                this.f21283f += C9;
                return r5;
            }
        }
        if (C9 == 0) {
            return C1273g.f21270c;
        }
        if (C9 > 0) {
            int i12 = this.f21281d;
            int i13 = this.f21283f;
            if (C9 <= i12 - i13) {
                int i14 = C9 + i13;
                this.f21283f = i14;
                bArr = Arrays.copyOfRange(bArr2, i13, i14);
                C1273g c1273g = C1273g.f21270c;
                return new C1273g(bArr);
            }
        }
        if (C9 > 0) {
            throw C.e();
        }
        if (C9 != 0) {
            throw C.d();
        }
        bArr = B.f21201b;
        C1273g c1273g2 = C1273g.f21270c;
        return new C1273g(bArr);
    }

    @Override // Bd.f
    public final double h() {
        return Double.longBitsToDouble(B());
    }

    @Override // Bd.f
    public final int i() {
        return C();
    }

    @Override // Bd.f
    public final int j() {
        return A();
    }

    @Override // Bd.f
    public final long k() {
        return B();
    }

    @Override // Bd.f
    public final float l() {
        return Float.intBitsToFloat(A());
    }

    @Override // Bd.f
    public final int m() {
        return C();
    }

    @Override // Bd.f
    public final long n() {
        return D();
    }

    @Override // Bd.f
    public final int o() {
        return A();
    }

    @Override // Bd.f
    public final long p() {
        return B();
    }

    @Override // Bd.f
    public final int q() {
        int C9 = C();
        return (-(C9 & 1)) ^ (C9 >>> 1);
    }

    @Override // Bd.f
    public final long r() {
        long D10 = D();
        return (-(D10 & 1)) ^ (D10 >>> 1);
    }

    @Override // Bd.f
    public final String s() {
        int C9 = C();
        if (C9 > 0) {
            int i10 = this.f21281d;
            int i11 = this.f21283f;
            if (C9 <= i10 - i11) {
                String str = new String(this.f21280c, i11, C9, B.f21200a);
                this.f21283f += C9;
                return str;
            }
        }
        if (C9 == 0) {
            return "";
        }
        if (C9 < 0) {
            throw C.d();
        }
        throw C.e();
    }

    @Override // Bd.f
    public final String t() {
        int C9 = C();
        if (C9 > 0) {
            int i10 = this.f21281d;
            int i11 = this.f21283f;
            if (C9 <= i10 - i11) {
                String M8 = q0.f21318a.M(i11, C9, this.f21280c);
                this.f21283f += C9;
                return M8;
            }
        }
        if (C9 == 0) {
            return "";
        }
        if (C9 <= 0) {
            throw C.d();
        }
        throw C.e();
    }

    @Override // Bd.f
    public final int u() {
        if (c()) {
            this.f21285h = 0;
            return 0;
        }
        int C9 = C();
        this.f21285h = C9;
        if ((C9 >>> 3) != 0) {
            return C9;
        }
        throw new C("Protocol message contained an invalid tag (zero).");
    }

    @Override // Bd.f
    public final int v() {
        return C();
    }

    @Override // Bd.f
    public final long w() {
        return D();
    }

    @Override // Bd.f
    public final boolean x(int i10) {
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 != 0) {
            if (i11 == 1) {
                G(8);
                return true;
            }
            if (i11 == 2) {
                G(C());
                return true;
            }
            if (i11 == 3) {
                y();
                a(((i10 >>> 3) << 3) | 4);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw C.b();
            }
            G(4);
            return true;
        }
        int i13 = this.f21281d - this.f21283f;
        byte[] bArr = this.f21280c;
        if (i13 >= 10) {
            while (i12 < 10) {
                int i14 = this.f21283f;
                this.f21283f = i14 + 1;
                if (bArr[i14] < 0) {
                    i12++;
                }
            }
            throw C.c();
        }
        while (i12 < 10) {
            int i15 = this.f21283f;
            if (i15 == this.f21281d) {
                throw C.e();
            }
            this.f21283f = i15 + 1;
            if (bArr[i15] < 0) {
                i12++;
            }
        }
        throw C.c();
        return true;
    }
}
