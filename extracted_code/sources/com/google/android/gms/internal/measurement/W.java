package com.google.android.gms.internal.measurement;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class W extends Y {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f30030d;

    /* renamed from: f, reason: collision with root package name */
    public int f30032f;

    /* renamed from: h, reason: collision with root package name */
    public int f30034h;

    /* renamed from: i, reason: collision with root package name */
    public int f30035i = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f30031e = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f30033g = 0;

    public /* synthetic */ W(byte[] bArr) {
        this.f30030d = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final U A() {
        int O6 = O();
        if (O6 > 0) {
            int i10 = this.f30031e;
            int i11 = this.f30033g;
            if (O6 <= i10 - i11) {
                U z5 = V.z(i11, O6, this.f30030d);
                this.f30033g += O6;
                return z5;
            }
        }
        if (O6 == 0) {
            return V.f30011b;
        }
        byte[] N4 = N(O6);
        U u = V.f30011b;
        return N4.length == 0 ? V.f30011b : new U(N4);
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final byte[] B() {
        return N(O());
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int C() {
        return O();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int D() {
        return O();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int E() {
        return L();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long F() {
        return M();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int G() {
        return Y.l(O());
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long H() {
        return Y.m(J());
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int I() {
        return O();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long J() {
        long j10;
        long j11;
        long j12;
        int i10 = this.f30033g;
        int i11 = this.f30031e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f30030d;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f30033g = i12;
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
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            long j13 = (-2080896) ^ i18;
                            i13 = i17;
                            j10 = j13;
                        } else {
                            i15 = i10 + 5;
                            long j14 = i18 ^ (bArr[i17] << 28);
                            if (j14 >= 0) {
                                j11 = 266354560;
                            } else {
                                int i19 = i10 + 6;
                                long j15 = j14 ^ (bArr[i15] << 35);
                                if (j15 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    i15 = i10 + 7;
                                    j14 = j15 ^ (bArr[i19] << 42);
                                    if (j14 >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        i19 = i10 + 8;
                                        j15 = j14 ^ (bArr[i15] << 49);
                                        if (j15 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            i15 = i10 + 9;
                                            j14 = j15 ^ (bArr[i19] << 56);
                                            if (j14 >= 0) {
                                                j11 = 71499008037633920L;
                                            } else {
                                                int i20 = i10 + 10;
                                                long j16 = j14 ^ (bArr[i15] << 63);
                                                if (j16 >= 0) {
                                                    j10 = j16 ^ (-9151873028817141888L);
                                                    i13 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                j10 = j15 ^ j12;
                                i13 = i19;
                            }
                            j10 = j14 ^ j11;
                        }
                    }
                    i13 = i15;
                }
                this.f30033g = i13;
                return j10;
            }
        }
        return K();
    }

    public final long K() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            int i11 = this.f30033g;
            if (i11 == this.f30031e) {
                throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f30033g = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f30030d[i11] & 128) == 0) {
                return j10;
            }
        }
        throw new C2364z0("CodedInputStream encountered a malformed varint.");
    }

    public final int L() {
        int i10 = this.f30033g;
        if (this.f30031e - i10 < 4) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f30033g = i10 + 4;
        byte[] bArr = this.f30030d;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public final long M() {
        int i10 = this.f30033g;
        if (this.f30031e - i10 < 8) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f30033g = i10 + 8;
        byte[] bArr = this.f30030d;
        long j10 = bArr[i10];
        long j11 = bArr[i10 + 2];
        long j12 = bArr[i10 + 3];
        return ((bArr[i10 + 6] & 255) << 48) | (j10 & 255) | ((bArr[i10 + 1] & 255) << 8) | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 7] & 255) << 56);
    }

    public final byte[] N(int i10) {
        if (i10 > 0) {
            int i11 = this.f30031e;
            int i12 = this.f30033g;
            if (i10 <= i11 - i12) {
                int i13 = i10 + i12;
                this.f30033g = i13;
                return Arrays.copyOfRange(this.f30030d, i12, i13);
            }
        }
        if (i10 > 0) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i10 == 0) {
            return AbstractC2324v0.f30464a;
        }
        throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final int O() {
        int i10;
        int i11 = this.f30033g;
        int i12 = this.f30031e;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f30030d;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f30033g = i13;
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
                this.f30033g = i14;
                return i10;
            }
        }
        return (int) K();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int c(int i10) {
        if (i10 < 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = i10 + this.f30033g;
        if (i11 < 0) {
            throw new C2364z0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i12 = this.f30035i;
        if (i11 > i12) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f30035i = i11;
        int i13 = this.f30031e + this.f30032f;
        this.f30031e = i13;
        if (i13 <= i11) {
            this.f30032f = 0;
            return i12;
        }
        int i14 = i13 - i11;
        this.f30032f = i14;
        this.f30031e = i13 - i14;
        return i12;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final void d(int i10) {
        this.f30035i = i10;
        int i11 = this.f30031e + this.f30032f;
        this.f30031e = i11;
        if (i11 <= i10) {
            this.f30032f = 0;
            return;
        }
        int i12 = i11 - i10;
        this.f30032f = i12;
        this.f30031e = i11 - i12;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int e() {
        int i10 = this.f30035i;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - this.f30033g;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final boolean f() {
        return this.f30033g == this.f30031e;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int g() {
        return this.f30033g;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int h(int i10, int i11, byte[] bArr) {
        if ((bArr.length - i10) - i11 < 0 || (i10 | i11) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return 0;
        }
        int min = Math.min(i11, this.f30031e - this.f30033g);
        if (min == 0) {
            return -1;
        }
        System.arraycopy(this.f30030d, this.f30033g, bArr, i10, min);
        this.f30033g += min;
        return min;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final void i(int i10) {
        if (i10 >= 0) {
            int i11 = this.f30031e;
            int i12 = this.f30033g;
            if (i10 <= i11 - i12) {
                this.f30033g = i12 + i10;
                return;
            }
        }
        if (i10 >= 0) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int n() {
        if (f()) {
            this.f30034h = 0;
            return 0;
        }
        int O6 = O();
        this.f30034h = O6;
        if ((O6 >>> 3) != 0) {
            return O6;
        }
        throw new C2364z0("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final void o(int i10) {
        if (this.f30034h != i10) {
            throw new C2364z0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final boolean p(int i10) {
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 != 0) {
            if (i11 == 1) {
                i(8);
                return true;
            }
            if (i11 == 2) {
                i(O());
                return true;
            }
            if (i11 == 3) {
                k();
                o(((i10 >>> 3) << 3) | 4);
                return true;
            }
            if (i11 == 4) {
                if (this.f30082b == 0) {
                    o(0);
                }
                return false;
            }
            if (i11 != 5) {
                throw new C2354y0();
            }
            i(4);
            return true;
        }
        int i13 = this.f30031e - this.f30033g;
        byte[] bArr = this.f30030d;
        if (i13 >= 10) {
            while (i12 < 10) {
                int i14 = this.f30033g;
                this.f30033g = i14 + 1;
                if (bArr[i14] < 0) {
                    i12++;
                }
            }
            throw new C2364z0("CodedInputStream encountered a malformed varint.");
        }
        while (i12 < 10) {
            int i15 = this.f30033g;
            if (i15 == this.f30031e) {
                throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f30033g = i15 + 1;
            if (bArr[i15] < 0) {
                i12++;
            }
        }
        throw new C2364z0("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final double q() {
        return Double.longBitsToDouble(M());
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final float r() {
        return Float.intBitsToFloat(L());
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long s() {
        return J();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long t() {
        return J();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int u() {
        return O();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long v() {
        return M();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int w() {
        return L();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final boolean x() {
        return J() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final String y() {
        int O6 = O();
        if (O6 > 0) {
            int i10 = this.f30031e;
            int i11 = this.f30033g;
            if (O6 <= i10 - i11) {
                String str = new String(this.f30030d, i11, O6, StandardCharsets.UTF_8);
                this.f30033g += O6;
                return str;
            }
        }
        if (O6 == 0) {
            return "";
        }
        if (O6 < 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final String z() {
        int O6 = O();
        if (O6 > 0) {
            int i10 = this.f30031e;
            int i11 = this.f30033g;
            if (O6 <= i10 - i11) {
                String d7 = AbstractC2176g1.d(i11, O6, this.f30030d);
                this.f30033g += O6;
                return d7;
            }
        }
        if (O6 == 0) {
            return "";
        }
        if (O6 <= 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
