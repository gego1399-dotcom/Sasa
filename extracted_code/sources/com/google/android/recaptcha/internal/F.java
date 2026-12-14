package com.google.android.recaptcha.internal;

import R1.AbstractC0752d0;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class F extends AbstractC0752d0 {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f31641c;

    /* renamed from: d, reason: collision with root package name */
    public final int f31642d;

    /* renamed from: e, reason: collision with root package name */
    public int f31643e;

    /* renamed from: f, reason: collision with root package name */
    public int f31644f;

    /* renamed from: g, reason: collision with root package name */
    public final int f31645g;

    /* renamed from: h, reason: collision with root package name */
    public int f31646h;

    /* renamed from: i, reason: collision with root package name */
    public int f31647i = Integer.MAX_VALUE;

    public /* synthetic */ F(int i10, int i11, byte[] bArr) {
        this.f31641c = bArr;
        int i12 = i11 + i10;
        this.f31642d = i12;
        this.f31643e = i12;
        this.f31644f = i10;
        this.f31645g = i10;
    }

    @Override // R1.AbstractC0752d0
    public final String A() {
        int J10 = J();
        if (J10 > 0) {
            int i10 = this.f31643e;
            int i11 = this.f31644f;
            if (J10 <= i10 - i11) {
                String c2 = K0.c(i11, J10, this.f31641c);
                this.f31644f += J10;
                return c2;
            }
        }
        if (J10 == 0) {
            return "";
        }
        if (J10 <= 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // R1.AbstractC0752d0
    public final C B() {
        int J10 = J();
        byte[] bArr = this.f31641c;
        if (J10 > 0) {
            int i10 = this.f31643e;
            int i11 = this.f31644f;
            if (J10 <= i10 - i11) {
                C K5 = E.K(i11, J10, bArr);
                this.f31644f += J10;
                return K5;
            }
        }
        if (J10 == 0) {
            return E.f31594b;
        }
        if (J10 > 0) {
            int i12 = this.f31643e;
            int i13 = this.f31644f;
            if (J10 <= i12 - i13) {
                int i14 = J10 + i13;
                this.f31644f = i14;
                byte[] copyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                C c2 = E.f31594b;
                return copyOfRange.length == 0 ? E.f31594b : new C(copyOfRange);
            }
        }
        if (J10 <= 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // R1.AbstractC0752d0
    public final int D() {
        return J();
    }

    @Override // R1.AbstractC0752d0
    public final int E() {
        return J();
    }

    @Override // R1.AbstractC0752d0
    public final int F() {
        return M();
    }

    @Override // R1.AbstractC0752d0
    public final long G() {
        return N();
    }

    @Override // R1.AbstractC0752d0
    public final int H() {
        return AbstractC0752d0.n(J());
    }

    @Override // R1.AbstractC0752d0
    public final long I() {
        return AbstractC0752d0.o(K());
    }

    public final int J() {
        int i10;
        int i11 = this.f31644f;
        int i12 = this.f31643e;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f31641c;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f31644f = i13;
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
                this.f31644f = i14;
                return i10;
            }
        }
        return (int) L();
    }

    public final long K() {
        long j10;
        long j11;
        long j12;
        int i10 = this.f31644f;
        int i11 = this.f31643e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f31641c;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f31644f = i12;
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
                this.f31644f = i13;
                return j10;
            }
        }
        return L();
    }

    public final long L() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            int i11 = this.f31644f;
            if (i11 == this.f31643e) {
                throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f31644f = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f31641c[i11] & 128) == 0) {
                return j10;
            }
        }
        throw new C2392c0("CodedInputStream encountered a malformed varint.");
    }

    public final int M() {
        int i10 = this.f31644f;
        if (this.f31643e - i10 < 4) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f31644f = i10 + 4;
        byte[] bArr = this.f31641c;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public final long N() {
        int i10 = this.f31644f;
        if (this.f31643e - i10 < 8) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f31644f = i10 + 8;
        byte[] bArr = this.f31641c;
        long j10 = bArr[i10];
        long j11 = bArr[i10 + 2];
        long j12 = bArr[i10 + 3];
        return ((bArr[i10 + 6] & 255) << 48) | (j10 & 255) | ((bArr[i10 + 1] & 255) << 8) | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 7] & 255) << 56);
    }

    @Override // R1.AbstractC0752d0
    public final int i(int i10) {
        if (i10 < 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f31644f;
        int i12 = this.f31645g;
        int i13 = (i11 - i12) + i10;
        if (i13 < 0) {
            throw new C2392c0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i14 = this.f31647i;
        if (i13 > i14) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f31647i = i13;
        int i15 = this.f31642d;
        if (i13 <= i15 - i12) {
            this.f31643e = i13 + i12;
            return i14;
        }
        this.f31643e = i15;
        return i14;
    }

    @Override // R1.AbstractC0752d0
    public final void j(int i10) {
        this.f31647i = i10;
        int i11 = this.f31642d;
        int i12 = this.f31645g;
        if (i10 <= i11 - i12) {
            this.f31643e = i10 + i12;
        } else {
            this.f31643e = i11;
        }
    }

    @Override // R1.AbstractC0752d0
    public final boolean k() {
        return this.f31644f == this.f31643e;
    }

    @Override // R1.AbstractC0752d0
    public final int l() {
        return this.f31644f - this.f31645g;
    }

    @Override // R1.AbstractC0752d0
    public final int p() {
        if (k()) {
            this.f31646h = 0;
            return 0;
        }
        int J10 = J();
        this.f31646h = J10;
        if ((J10 >>> 3) != 0) {
            return J10;
        }
        throw new C2392c0("Protocol message contained an invalid tag (zero).");
    }

    @Override // R1.AbstractC0752d0
    public final void q() {
        if (this.f31646h != 0) {
            throw new C2392c0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // R1.AbstractC0752d0
    public final double r() {
        return Double.longBitsToDouble(N());
    }

    @Override // R1.AbstractC0752d0
    public final float s() {
        return Float.intBitsToFloat(M());
    }

    @Override // R1.AbstractC0752d0
    public final long t() {
        return K();
    }

    @Override // R1.AbstractC0752d0
    public final long u() {
        return K();
    }

    @Override // R1.AbstractC0752d0
    public final int v() {
        return J();
    }

    @Override // R1.AbstractC0752d0
    public final long w() {
        return N();
    }

    @Override // R1.AbstractC0752d0
    public final int x() {
        return M();
    }

    @Override // R1.AbstractC0752d0
    public final boolean y() {
        return K() != 0;
    }

    @Override // R1.AbstractC0752d0
    public final String z() {
        int J10 = J();
        if (J10 > 0) {
            int i10 = this.f31643e;
            int i11 = this.f31644f;
            if (J10 <= i10 - i11) {
                String str = new String(this.f31641c, i11, J10, StandardCharsets.UTF_8);
                this.f31644f += J10;
                return str;
            }
        }
        if (J10 == 0) {
            return "";
        }
        if (J10 < 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
