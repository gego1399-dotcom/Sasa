package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2616k extends com.google.android.gms.internal.measurement.Y {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f32943d;

    /* renamed from: e, reason: collision with root package name */
    public int f32944e;

    /* renamed from: f, reason: collision with root package name */
    public int f32945f;

    /* renamed from: g, reason: collision with root package name */
    public int f32946g;

    /* renamed from: h, reason: collision with root package name */
    public final int f32947h;

    /* renamed from: i, reason: collision with root package name */
    public int f32948i;

    /* renamed from: j, reason: collision with root package name */
    public int f32949j;

    public C2616k(byte[] bArr, int i10, int i11, boolean z5) {
        this.f30082b = 100;
        this.f32949j = Integer.MAX_VALUE;
        this.f32943d = bArr;
        this.f32944e = i11 + i10;
        this.f32946g = i10;
        this.f32947h = i10;
    }

    public final int K() {
        return this.f32946g - this.f32947h;
    }

    public final boolean L() {
        return this.f32946g == this.f32944e;
    }

    public final int M(int i10) {
        if (i10 < 0) {
            throw F.d();
        }
        int K5 = K() + i10;
        if (K5 < 0) {
            throw F.e();
        }
        int i11 = this.f32949j;
        if (K5 > i11) {
            throw F.f();
        }
        this.f32949j = K5;
        U();
        return i11;
    }

    public final boolean N() {
        return R() != 0;
    }

    public final int O() {
        int i10 = this.f32946g;
        if (this.f32944e - i10 < 4) {
            throw F.f();
        }
        this.f32946g = i10 + 4;
        byte[] bArr = this.f32943d;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public final long P() {
        int i10 = this.f32946g;
        if (this.f32944e - i10 < 8) {
            throw F.f();
        }
        this.f32946g = i10 + 8;
        byte[] bArr = this.f32943d;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public final int Q() {
        int i10;
        int i11 = this.f32946g;
        int i12 = this.f32944e;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f32943d;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f32946g = i13;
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
                this.f32946g = i14;
                return i10;
            }
        }
        return (int) S();
    }

    public final long R() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10 = this.f32946g;
        int i11 = this.f32944e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f32943d;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f32946g = i12;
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
                this.f32946g = i13;
                return j10;
            }
        }
        return S();
    }

    public final long S() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            int i11 = this.f32946g;
            if (i11 == this.f32944e) {
                throw F.f();
            }
            this.f32946g = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f32943d[i11] & 128) == 0) {
                return j10;
            }
        }
        throw F.c();
    }

    public final int T() {
        if (L()) {
            this.f32948i = 0;
            return 0;
        }
        int Q7 = Q();
        this.f32948i = Q7;
        if ((Q7 >>> 3) != 0) {
            return Q7;
        }
        throw new F("Protocol message contained an invalid tag (zero).");
    }

    public final void U() {
        int i10 = this.f32944e + this.f32945f;
        this.f32944e = i10;
        int i11 = i10 - this.f32947h;
        int i12 = this.f32949j;
        if (i11 <= i12) {
            this.f32945f = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f32945f = i13;
        this.f32944e = i10 - i13;
    }
}
