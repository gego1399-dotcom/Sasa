package com.google.android.recaptcha.internal;

import R1.AbstractC0752d0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class G extends AbstractC0752d0 {

    /* renamed from: c, reason: collision with root package name */
    public final C2401d0 f31667c;

    /* renamed from: f, reason: collision with root package name */
    public int f31670f;

    /* renamed from: h, reason: collision with root package name */
    public int f31672h;

    /* renamed from: j, reason: collision with root package name */
    public int f31674j = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f31668d = new byte[4096];

    /* renamed from: e, reason: collision with root package name */
    public int f31669e = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f31671g = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f31673i = 0;

    public /* synthetic */ G(C2401d0 c2401d0) {
        this.f31667c = c2401d0;
    }

    @Override // R1.AbstractC0752d0
    public final String A() {
        int O6 = O();
        int i10 = this.f31671g;
        int i11 = this.f31669e;
        int i12 = i11 - i10;
        byte[] bArr = this.f31668d;
        if (O6 <= i12 && O6 > 0) {
            this.f31671g = i10 + O6;
        } else {
            if (O6 == 0) {
                return "";
            }
            if (O6 < 0) {
                throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i10 = 0;
            if (O6 <= i11) {
                J(O6);
                this.f31671g = O6;
            } else {
                bArr = L(O6);
            }
        }
        return K0.c(i10, O6, bArr);
    }

    @Override // R1.AbstractC0752d0
    public final C B() {
        int O6 = O();
        int i10 = this.f31669e;
        int i11 = this.f31671g;
        int i12 = i10 - i11;
        byte[] bArr = this.f31668d;
        if (O6 <= i12 && O6 > 0) {
            C K5 = E.K(i11, O6, bArr);
            this.f31671g += O6;
            return K5;
        }
        if (O6 == 0) {
            return E.f31594b;
        }
        if (O6 < 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] M8 = M(O6);
        if (M8 != null) {
            return E.K(0, M8.length, M8);
        }
        int i13 = this.f31671g;
        int i14 = this.f31669e;
        int i15 = i14 - i13;
        this.f31673i += i14;
        this.f31671g = 0;
        this.f31669e = 0;
        ArrayList N4 = N(O6 - i15);
        byte[] bArr2 = new byte[O6];
        System.arraycopy(bArr, i13, bArr2, 0, i15);
        Iterator it = N4.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i15, length);
            i15 += length;
        }
        try {
            return O6 == 0 ? E.f31594b : new C(bArr2);
        } catch (C2392c0 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    @Override // R1.AbstractC0752d0
    public final int D() {
        return O();
    }

    @Override // R1.AbstractC0752d0
    public final int E() {
        return O();
    }

    @Override // R1.AbstractC0752d0
    public final int F() {
        return R();
    }

    @Override // R1.AbstractC0752d0
    public final long G() {
        return S();
    }

    @Override // R1.AbstractC0752d0
    public final int H() {
        return AbstractC0752d0.n(O());
    }

    @Override // R1.AbstractC0752d0
    public final long I() {
        return AbstractC0752d0.o(P());
    }

    public final void J(int i10) {
        if (K(i10)) {
            return;
        }
        if (i10 <= (Integer.MAX_VALUE - this.f31673i) - this.f31671g) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new C2392c0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    public final boolean K(int i10) {
        C2401d0 c2401d0 = this.f31667c;
        int i11 = this.f31671g;
        int i12 = i11 + i10;
        int i13 = this.f31669e;
        if (i12 <= i13) {
            throw new IllegalStateException(Rh.C.t(new StringBuilder(String.valueOf(i10).length() + 66), "refillBuffer() called when ", i10, " bytes were already available in buffer"));
        }
        int i14 = this.f31673i;
        if (i10 <= (Integer.MAX_VALUE - i14) - i11 && i14 + i11 + i10 <= this.f31674j) {
            byte[] bArr = this.f31668d;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                i14 = this.f31673i + i11;
                this.f31673i = i14;
                i13 = this.f31669e - i11;
                this.f31669e = i13;
                this.f31671g = 0;
            }
            try {
                int read = c2401d0.read(bArr, i13, Math.min(4096 - i13, (Integer.MAX_VALUE - i14) - i13));
                if (read == 0 || read < -1 || read > 4096) {
                    String valueOf = String.valueOf(C2401d0.class);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(read).length() + valueOf.length() + 39 + 41);
                    sb2.append(valueOf);
                    sb2.append("#read(byte[]) returned invalid result: ");
                    sb2.append(read);
                    sb2.append("\nThe InputStream implementation is buggy.");
                    throw new IllegalStateException(sb2.toString());
                }
                if (read > 0) {
                    this.f31669e += read;
                    U();
                    if (this.f31669e >= i10 || K(i10)) {
                        return true;
                    }
                }
            } catch (C2392c0 e10) {
                e10.f32216a = true;
                throw e10;
            }
        }
        return false;
    }

    public final byte[] L(int i10) {
        byte[] M8 = M(i10);
        if (M8 != null) {
            return M8;
        }
        int i11 = this.f31671g;
        int i12 = this.f31669e;
        int i13 = i12 - i11;
        this.f31673i += i12;
        this.f31671g = 0;
        this.f31669e = 0;
        ArrayList N4 = N(i10 - i13);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f31668d, i11, bArr, 0, i13);
        Iterator it = N4.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i13, length);
            i13 += length;
        }
        return bArr;
    }

    public final byte[] M(int i10) {
        if (i10 == 0) {
            return AbstractC2374a0.f32155a;
        }
        int i11 = this.f31673i;
        int i12 = this.f31671g;
        int i13 = i11 + i12 + i10;
        if ((-2147483647) + i13 > 0) {
            throw new C2392c0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i14 = this.f31674j;
        if (i13 > i14) {
            T((i14 - i11) - i12);
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i15 = this.f31669e - i12;
        int i16 = i10 - i15;
        C2401d0 c2401d0 = this.f31667c;
        if (i16 >= 4096) {
            try {
                if (i16 > c2401d0.available()) {
                    return null;
                }
            } catch (C2392c0 e10) {
                e10.f32216a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f31668d, this.f31671g, bArr, 0, i15);
        this.f31673i += this.f31669e;
        this.f31671g = 0;
        this.f31669e = 0;
        while (i15 < i10) {
            try {
                int read = c2401d0.read(bArr, i15, i10 - i15);
                if (read == -1) {
                    throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.f31673i += read;
                i15 += read;
            } catch (C2392c0 e11) {
                e11.f32216a = true;
                throw e11;
            }
        }
        return bArr;
    }

    public final ArrayList N(int i10) {
        ArrayList arrayList = new ArrayList();
        while (i10 > 0) {
            int min = Math.min(i10, 4096);
            byte[] bArr = new byte[min];
            int i11 = 0;
            while (i11 < min) {
                try {
                    int read = this.f31667c.read(bArr, i11, min - i11);
                    if (read == -1) {
                        throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.f31673i += read;
                    i11 += read;
                } catch (C2392c0 e10) {
                    e10.f32216a = true;
                    throw e10;
                }
            }
            i10 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int O() {
        int i10;
        int i11 = this.f31671g;
        int i12 = this.f31669e;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f31668d;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f31671g = i13;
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
                this.f31671g = i14;
                return i10;
            }
        }
        return (int) Q();
    }

    public final long P() {
        long j10;
        long j11;
        long j12;
        int i10 = this.f31671g;
        int i11 = this.f31669e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f31668d;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f31671g = i12;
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
                this.f31671g = i13;
                return j10;
            }
        }
        return Q();
    }

    public final long Q() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.f31671g == this.f31669e) {
                J(1);
            }
            int i11 = this.f31671g;
            this.f31671g = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f31668d[i11] & 128) == 0) {
                return j10;
            }
        }
        throw new C2392c0("CodedInputStream encountered a malformed varint.");
    }

    public final int R() {
        int i10 = this.f31671g;
        if (this.f31669e - i10 < 4) {
            J(4);
            i10 = this.f31671g;
        }
        this.f31671g = i10 + 4;
        byte[] bArr = this.f31668d;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public final long S() {
        int i10 = this.f31671g;
        if (this.f31669e - i10 < 8) {
            J(8);
            i10 = this.f31671g;
        }
        this.f31671g = i10 + 8;
        byte[] bArr = this.f31668d;
        long j10 = bArr[i10];
        long j11 = bArr[i10 + 2];
        long j12 = bArr[i10 + 3];
        return ((bArr[i10 + 6] & 255) << 48) | (j10 & 255) | ((bArr[i10 + 1] & 255) << 8) | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 7] & 255) << 56);
    }

    public final void T(int i10) {
        C2401d0 c2401d0 = this.f31667c;
        int i11 = this.f31669e;
        int i12 = this.f31671g;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.f31671g = i12 + i10;
            return;
        }
        if (i10 < 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i14 = this.f31673i;
        int i15 = i14 + i12;
        int i16 = this.f31674j;
        if (i15 + i10 > i16) {
            T((i16 - i14) - i12);
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f31673i = i15;
        this.f31669e = 0;
        this.f31671g = 0;
        while (i13 < i10) {
            long j10 = i10 - i13;
            try {
                try {
                    long skip = c2401d0.skip(j10);
                    if (skip < 0 || skip > j10) {
                        String valueOf = String.valueOf(C2401d0.class);
                        StringBuilder sb2 = new StringBuilder(valueOf.length() + 31 + String.valueOf(skip).length() + 41);
                        sb2.append(valueOf);
                        sb2.append("#skip returned invalid result: ");
                        sb2.append(skip);
                        sb2.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb2.toString());
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i13 += (int) skip;
                    }
                } catch (C2392c0 e10) {
                    e10.f32216a = true;
                    throw e10;
                }
            } catch (Throwable th2) {
                this.f31673i += i13;
                U();
                throw th2;
            }
        }
        this.f31673i += i13;
        U();
        if (i13 >= i10) {
            return;
        }
        int i17 = this.f31669e;
        int i18 = i17 - this.f31671g;
        this.f31671g = i17;
        J(1);
        while (true) {
            int i19 = i10 - i18;
            int i20 = this.f31669e;
            if (i19 <= i20) {
                this.f31671g = i19;
                return;
            } else {
                i18 += i20;
                this.f31671g = i20;
                J(1);
            }
        }
    }

    public final void U() {
        int i10 = this.f31669e + this.f31670f;
        this.f31669e = i10;
        int i11 = this.f31673i + i10;
        int i12 = this.f31674j;
        if (i11 <= i12) {
            this.f31670f = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f31670f = i13;
        this.f31669e = i10 - i13;
    }

    @Override // R1.AbstractC0752d0
    public final int i(int i10) {
        if (i10 < 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f31673i + this.f31671g + i10;
        if (i11 < 0) {
            throw new C2392c0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i12 = this.f31674j;
        if (i11 > i12) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f31674j = i11;
        U();
        return i12;
    }

    @Override // R1.AbstractC0752d0
    public final void j(int i10) {
        this.f31674j = i10;
        U();
    }

    @Override // R1.AbstractC0752d0
    public final boolean k() {
        return this.f31671g == this.f31669e && !K(1);
    }

    @Override // R1.AbstractC0752d0
    public final int l() {
        return this.f31673i + this.f31671g;
    }

    @Override // R1.AbstractC0752d0
    public final int p() {
        if (k()) {
            this.f31672h = 0;
            return 0;
        }
        int O6 = O();
        this.f31672h = O6;
        if ((O6 >>> 3) != 0) {
            return O6;
        }
        throw new C2392c0("Protocol message contained an invalid tag (zero).");
    }

    @Override // R1.AbstractC0752d0
    public final void q() {
        if (this.f31672h != 0) {
            throw new C2392c0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // R1.AbstractC0752d0
    public final double r() {
        return Double.longBitsToDouble(S());
    }

    @Override // R1.AbstractC0752d0
    public final float s() {
        return Float.intBitsToFloat(R());
    }

    @Override // R1.AbstractC0752d0
    public final long t() {
        return P();
    }

    @Override // R1.AbstractC0752d0
    public final long u() {
        return P();
    }

    @Override // R1.AbstractC0752d0
    public final int v() {
        return O();
    }

    @Override // R1.AbstractC0752d0
    public final long w() {
        return S();
    }

    @Override // R1.AbstractC0752d0
    public final int x() {
        return R();
    }

    @Override // R1.AbstractC0752d0
    public final boolean y() {
        return P() != 0;
    }

    @Override // R1.AbstractC0752d0
    public final String z() {
        int O6 = O();
        byte[] bArr = this.f31668d;
        if (O6 > 0) {
            int i10 = this.f31669e;
            int i11 = this.f31671g;
            if (O6 <= i10 - i11) {
                String str = new String(bArr, i11, O6, StandardCharsets.UTF_8);
                this.f31671g += O6;
                return str;
            }
        }
        if (O6 == 0) {
            return "";
        }
        if (O6 < 0) {
            throw new C2392c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (O6 > this.f31669e) {
            return new String(L(O6), StandardCharsets.UTF_8);
        }
        J(O6);
        String str2 = new String(bArr, this.f31671g, O6, StandardCharsets.UTF_8);
        this.f31671g += O6;
        return str2;
    }
}
