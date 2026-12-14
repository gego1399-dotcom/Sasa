package com.google.android.gms.internal.measurement;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class X extends Y {

    /* renamed from: d, reason: collision with root package name */
    public final InputStream f30066d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f30067e;

    /* renamed from: f, reason: collision with root package name */
    public int f30068f;

    /* renamed from: g, reason: collision with root package name */
    public int f30069g;

    /* renamed from: h, reason: collision with root package name */
    public int f30070h;

    /* renamed from: i, reason: collision with root package name */
    public int f30071i;

    /* renamed from: j, reason: collision with root package name */
    public int f30072j;

    /* renamed from: k, reason: collision with root package name */
    public int f30073k = Integer.MAX_VALUE;

    public /* synthetic */ X(int i10, InputStream inputStream) {
        this.f30066d = inputStream;
        this.f30067e = new byte[i10 < 8 ? 8 : i10];
        this.f30068f = 0;
        this.f30070h = 0;
        this.f30072j = 0;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final U A() {
        int I10 = I();
        int i10 = this.f30068f;
        int i11 = this.f30070h;
        int i12 = i10 - i11;
        byte[] bArr = this.f30067e;
        if (I10 <= i12 && I10 > 0) {
            U z5 = V.z(i11, I10, bArr);
            this.f30070h += I10;
            return z5;
        }
        if (I10 == 0) {
            return V.f30011b;
        }
        if (I10 < 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] O6 = O(I10);
        if (O6 != null) {
            return V.z(0, O6.length, O6);
        }
        int i13 = this.f30070h;
        int i14 = this.f30068f;
        int i15 = i14 - i13;
        this.f30072j += i14;
        this.f30070h = 0;
        this.f30068f = 0;
        ArrayList P5 = P(I10 - i15);
        byte[] bArr2 = new byte[I10];
        System.arraycopy(bArr, i13, bArr2, 0, i15);
        Iterator it = P5.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i15, length);
            i15 += length;
        }
        try {
            U u = V.f30011b;
            return I10 == 0 ? V.f30011b : new U(bArr2);
        } catch (C2364z0 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final byte[] B() {
        int I10 = I();
        int i10 = this.f30068f;
        int i11 = this.f30070h;
        if (I10 > i10 - i11 || I10 <= 0) {
            if (I10 >= 0) {
                return N(I10);
            }
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] copyOfRange = Arrays.copyOfRange(this.f30067e, i11, i11 + I10);
        this.f30070h += I10;
        return copyOfRange;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int C() {
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int D() {
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int E() {
        return R();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long F() {
        return S();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int G() {
        return Y.l(I());
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long H() {
        return Y.m(J());
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int I() {
        int i10;
        int i11 = this.f30070h;
        int i12 = this.f30068f;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f30067e;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f30070h = i13;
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
                this.f30070h = i14;
                return i10;
            }
        }
        return (int) Q();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long J() {
        long j10;
        long j11;
        long j12;
        int i10 = this.f30070h;
        int i11 = this.f30068f;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f30067e;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f30070h = i12;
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
                this.f30070h = i13;
                return j10;
            }
        }
        return Q();
    }

    public final void K() {
        int i10 = this.f30068f + this.f30069g;
        this.f30068f = i10;
        int i11 = this.f30072j + i10;
        int i12 = this.f30073k;
        if (i11 <= i12) {
            this.f30069g = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f30069g = i13;
        this.f30068f = i10 - i13;
    }

    public final void L(int i10) {
        if (M(i10)) {
            return;
        }
        if (i10 <= (Integer.MAX_VALUE - this.f30072j) - this.f30070h) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new C2364z0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    public final boolean M(int i10) {
        InputStream inputStream = this.f30066d;
        int i11 = this.f30070h;
        int i12 = i11 + i10;
        int i13 = this.f30068f;
        if (i12 <= i13) {
            throw new IllegalStateException(Rh.C.t(new StringBuilder(String.valueOf(i10).length() + 66), "refillBuffer() called when ", i10, " bytes were already available in buffer"));
        }
        int i14 = this.f30072j;
        if (i10 > (Integer.MAX_VALUE - i14) - i11 || i14 + i11 + i10 > this.f30073k) {
            return false;
        }
        byte[] bArr = this.f30067e;
        if (i11 > 0) {
            if (i13 > i11) {
                System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
            }
            i14 = this.f30072j + i11;
            this.f30072j = i14;
            i13 = this.f30068f - i11;
            this.f30068f = i13;
            this.f30070h = 0;
        }
        try {
            int read = inputStream.read(bArr, i13, Math.min(bArr.length - i13, (Integer.MAX_VALUE - i14) - i13));
            if (read != 0 && read >= -1 && read <= bArr.length) {
                if (read <= 0) {
                    return false;
                }
                this.f30068f += read;
                K();
                return this.f30068f >= i10 || M(i10);
            }
            String valueOf = String.valueOf(inputStream.getClass());
            StringBuilder sb2 = new StringBuilder(String.valueOf(read).length() + valueOf.length() + 39 + 41);
            sb2.append(valueOf);
            sb2.append("#read(byte[]) returned invalid result: ");
            sb2.append(read);
            sb2.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb2.toString());
        } catch (C2364z0 e10) {
            e10.f30513a = true;
            throw e10;
        }
    }

    public final byte[] N(int i10) {
        byte[] O6 = O(i10);
        if (O6 != null) {
            return O6;
        }
        int i11 = this.f30070h;
        int i12 = this.f30068f;
        int i13 = i12 - i11;
        this.f30072j += i12;
        this.f30070h = 0;
        this.f30068f = 0;
        ArrayList P5 = P(i10 - i13);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f30067e, i11, bArr, 0, i13);
        Iterator it = P5.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i13, length);
            i13 += length;
        }
        return bArr;
    }

    public final byte[] O(int i10) {
        if (i10 == 0) {
            return AbstractC2324v0.f30464a;
        }
        int i11 = this.f30072j;
        int i12 = this.f30070h;
        int i13 = i11 + i12 + i10;
        if ((-2147483647) + i13 > 0) {
            throw new C2364z0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i14 = this.f30073k;
        if (i13 > i14) {
            i((i14 - i11) - i12);
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i15 = this.f30068f - i12;
        int i16 = i10 - i15;
        InputStream inputStream = this.f30066d;
        if (i16 >= 4096) {
            try {
                if (i16 > inputStream.available()) {
                    return null;
                }
            } catch (C2364z0 e10) {
                e10.f30513a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f30067e, this.f30070h, bArr, 0, i15);
        this.f30072j += this.f30068f;
        this.f30070h = 0;
        this.f30068f = 0;
        while (i15 < i10) {
            try {
                int read = inputStream.read(bArr, i15, i10 - i15);
                if (read == -1) {
                    throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.f30072j += read;
                i15 += read;
            } catch (C2364z0 e11) {
                e11.f30513a = true;
                throw e11;
            }
        }
        return bArr;
    }

    public final ArrayList P(int i10) {
        ArrayList arrayList = new ArrayList();
        while (i10 > 0) {
            int min = Math.min(i10, 4096);
            byte[] bArr = new byte[min];
            int i11 = 0;
            while (i11 < min) {
                try {
                    int read = this.f30066d.read(bArr, i11, min - i11);
                    if (read == -1) {
                        throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.f30072j += read;
                    i11 += read;
                } catch (C2364z0 e10) {
                    e10.f30513a = true;
                    throw e10;
                }
            }
            i10 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final long Q() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.f30070h == this.f30068f) {
                L(1);
            }
            int i11 = this.f30070h;
            this.f30070h = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f30067e[i11] & 128) == 0) {
                return j10;
            }
        }
        throw new C2364z0("CodedInputStream encountered a malformed varint.");
    }

    public final int R() {
        int i10 = this.f30070h;
        if (this.f30068f - i10 < 4) {
            L(4);
            i10 = this.f30070h;
        }
        this.f30070h = i10 + 4;
        byte[] bArr = this.f30067e;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public final long S() {
        int i10 = this.f30070h;
        if (this.f30068f - i10 < 8) {
            L(8);
            i10 = this.f30070h;
        }
        this.f30070h = i10 + 8;
        byte[] bArr = this.f30067e;
        long j10 = bArr[i10];
        long j11 = bArr[i10 + 2];
        long j12 = bArr[i10 + 3];
        return ((bArr[i10 + 6] & 255) << 48) | (j10 & 255) | ((bArr[i10 + 1] & 255) << 8) | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 7] & 255) << 56);
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int c(int i10) {
        if (i10 < 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f30072j + this.f30070h + i10;
        if (i11 < 0) {
            throw new C2364z0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i12 = this.f30073k;
        if (i11 > i12) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f30073k = i11;
        K();
        return i12;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final void d(int i10) {
        this.f30073k = i10;
        K();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int e() {
        int i10 = this.f30073k;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f30072j + this.f30070h);
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final boolean f() {
        return this.f30070h == this.f30068f && !M(1);
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int g() {
        return this.f30072j + this.f30070h;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int h(int i10, int i11, byte[] bArr) {
        if ((bArr.length - i10) - i11 < 0 || (i10 | i11) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f30068f;
        int i13 = this.f30070h;
        int i14 = i12 - i13;
        if (i14 > 0) {
            int min = Math.min(i11, i14);
            System.arraycopy(this.f30067e, this.f30070h, bArr, i10, min);
            this.f30070h += min;
            return min;
        }
        int min2 = Math.min(i11, (this.f30073k - this.f30072j) - i13);
        if (min2 <= 0) {
            return -1;
        }
        try {
            int read = this.f30066d.read(bArr, i10, min2);
            if (read != -1) {
                this.f30072j += read;
            }
            return read;
        } catch (C2364z0 e10) {
            e10.f30513a = true;
            throw e10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final void i(int i10) {
        InputStream inputStream = this.f30066d;
        int i11 = this.f30068f;
        int i12 = this.f30070h;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.f30070h = i12 + i10;
            return;
        }
        if (i10 < 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i14 = this.f30072j;
        int i15 = i14 + i12;
        int i16 = this.f30073k;
        if (i15 + i10 > i16) {
            i((i16 - i14) - i12);
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f30072j = i15;
        this.f30068f = 0;
        this.f30070h = 0;
        while (i13 < i10) {
            long j10 = i10 - i13;
            try {
                try {
                    long skip = inputStream.skip(j10);
                    if (skip < 0 || skip > j10) {
                        String valueOf = String.valueOf(inputStream.getClass());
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
                } catch (C2364z0 e10) {
                    e10.f30513a = true;
                    throw e10;
                }
            } catch (Throwable th2) {
                this.f30072j += i13;
                K();
                throw th2;
            }
        }
        this.f30072j += i13;
        K();
        if (i13 >= i10) {
            return;
        }
        int i17 = this.f30068f;
        int i18 = i17 - this.f30070h;
        this.f30070h = i17;
        L(1);
        while (true) {
            int i19 = i10 - i18;
            int i20 = this.f30068f;
            if (i19 <= i20) {
                this.f30070h = i19;
                return;
            } else {
                i18 += i20;
                this.f30070h = i20;
                L(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int n() {
        if (f()) {
            this.f30071i = 0;
            return 0;
        }
        int I10 = I();
        this.f30071i = I10;
        if ((I10 >>> 3) != 0) {
            return I10;
        }
        throw new C2364z0("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final void o(int i10) {
        if (this.f30071i != i10) {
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
                i(I());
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
        int i13 = this.f30068f - this.f30070h;
        byte[] bArr = this.f30067e;
        if (i13 >= 10) {
            while (i12 < 10) {
                int i14 = this.f30070h;
                this.f30070h = i14 + 1;
                if (bArr[i14] < 0) {
                    i12++;
                }
            }
            throw new C2364z0("CodedInputStream encountered a malformed varint.");
        }
        while (i12 < 10) {
            if (this.f30070h == this.f30068f) {
                L(1);
            }
            int i15 = this.f30070h;
            this.f30070h = i15 + 1;
            if (bArr[i15] < 0) {
                i12++;
            }
        }
        throw new C2364z0("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final double q() {
        return Double.longBitsToDouble(S());
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final float r() {
        return Float.intBitsToFloat(R());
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
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final long v() {
        return S();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final int w() {
        return R();
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final boolean x() {
        return J() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final String y() {
        int I10 = I();
        byte[] bArr = this.f30067e;
        if (I10 > 0) {
            int i10 = this.f30068f;
            int i11 = this.f30070h;
            if (I10 <= i10 - i11) {
                String str = new String(bArr, i11, I10, StandardCharsets.UTF_8);
                this.f30070h += I10;
                return str;
            }
        }
        if (I10 == 0) {
            return "";
        }
        if (I10 < 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (I10 > this.f30068f) {
            return new String(N(I10), StandardCharsets.UTF_8);
        }
        L(I10);
        String str2 = new String(bArr, this.f30070h, I10, StandardCharsets.UTF_8);
        this.f30070h += I10;
        return str2;
    }

    @Override // com.google.android.gms.internal.measurement.Y
    public final String z() {
        int I10 = I();
        int i10 = this.f30070h;
        int i11 = this.f30068f;
        int i12 = i11 - i10;
        byte[] bArr = this.f30067e;
        if (I10 <= i12 && I10 > 0) {
            this.f30070h = i10 + I10;
        } else {
            if (I10 == 0) {
                return "";
            }
            if (I10 < 0) {
                throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i10 = 0;
            if (I10 <= i11) {
                L(I10);
                this.f30070h = I10;
            } else {
                bArr = N(I10);
            }
        }
        return AbstractC2176g1.d(i10, I10, bArr);
    }
}
