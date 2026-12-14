package androidx.datastore.preferences.protobuf;

import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1276j extends Bd.f {

    /* renamed from: c, reason: collision with root package name */
    public final FileInputStream f21287c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f21288d;

    /* renamed from: e, reason: collision with root package name */
    public int f21289e;

    /* renamed from: f, reason: collision with root package name */
    public int f21290f;

    /* renamed from: g, reason: collision with root package name */
    public int f21291g;

    /* renamed from: h, reason: collision with root package name */
    public int f21292h;

    /* renamed from: i, reason: collision with root package name */
    public int f21293i;

    /* renamed from: j, reason: collision with root package name */
    public int f21294j = Integer.MAX_VALUE;

    public C1276j(FileInputStream fileInputStream) {
        Charset charset = B.f21200a;
        this.f21287c = fileInputStream;
        this.f21288d = new byte[4096];
        this.f21289e = 0;
        this.f21291g = 0;
        this.f21293i = 0;
    }

    public final byte[] A(int i10) {
        byte[] B10 = B(i10);
        if (B10 != null) {
            return B10;
        }
        int i11 = this.f21291g;
        int i12 = this.f21289e;
        int i13 = i12 - i11;
        this.f21293i += i12;
        this.f21291g = 0;
        this.f21289e = 0;
        ArrayList C9 = C(i10 - i13);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f21288d, i11, bArr, 0, i13);
        Iterator it = C9.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i13, bArr2.length);
            i13 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] B(int i10) {
        if (i10 == 0) {
            return B.f21201b;
        }
        if (i10 < 0) {
            throw C.d();
        }
        int i11 = this.f21293i;
        int i12 = this.f21291g;
        int i13 = i11 + i12 + i10;
        if (i13 - Integer.MAX_VALUE > 0) {
            throw new C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i14 = this.f21294j;
        if (i13 > i14) {
            K((i14 - i11) - i12);
            throw C.e();
        }
        int i15 = this.f21289e - i12;
        int i16 = i10 - i15;
        FileInputStream fileInputStream = this.f21287c;
        if (i16 >= 4096) {
            try {
                if (i16 > fileInputStream.available()) {
                    return null;
                }
            } catch (C e10) {
                e10.f21202a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f21288d, this.f21291g, bArr, 0, i15);
        this.f21293i += this.f21289e;
        this.f21291g = 0;
        this.f21289e = 0;
        while (i15 < i10) {
            try {
                int read = fileInputStream.read(bArr, i15, i10 - i15);
                if (read == -1) {
                    throw C.e();
                }
                this.f21293i += read;
                i15 += read;
            } catch (C e11) {
                e11.f21202a = true;
                throw e11;
            }
        }
        return bArr;
    }

    public final ArrayList C(int i10) {
        ArrayList arrayList = new ArrayList();
        while (i10 > 0) {
            int min = Math.min(i10, 4096);
            byte[] bArr = new byte[min];
            int i11 = 0;
            while (i11 < min) {
                int read = this.f21287c.read(bArr, i11, min - i11);
                if (read == -1) {
                    throw C.e();
                }
                this.f21293i += read;
                i11 += read;
            }
            i10 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int D() {
        int i10 = this.f21291g;
        if (this.f21289e - i10 < 4) {
            J(4);
            i10 = this.f21291g;
        }
        this.f21291g = i10 + 4;
        byte[] bArr = this.f21288d;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public final long E() {
        int i10 = this.f21291g;
        if (this.f21289e - i10 < 8) {
            J(8);
            i10 = this.f21291g;
        }
        this.f21291g = i10 + 8;
        byte[] bArr = this.f21288d;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public final int F() {
        int i10;
        int i11 = this.f21291g;
        int i12 = this.f21289e;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f21288d;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f21291g = i13;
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
                this.f21291g = i14;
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
        int i10 = this.f21291g;
        int i11 = this.f21289e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f21288d;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                this.f21291g = i12;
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
                this.f21291g = i13;
                return j10;
            }
        }
        return H();
    }

    public final long H() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.f21291g == this.f21289e) {
                J(1);
            }
            int i11 = this.f21291g;
            this.f21291g = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f21288d[i11] & 128) == 0) {
                return j10;
            }
        }
        throw C.c();
    }

    public final void I() {
        int i10 = this.f21289e + this.f21290f;
        this.f21289e = i10;
        int i11 = this.f21293i + i10;
        int i12 = this.f21294j;
        if (i11 <= i12) {
            this.f21290f = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f21290f = i13;
        this.f21289e = i10 - i13;
    }

    public final void J(int i10) {
        if (L(i10)) {
            return;
        }
        if (i10 <= (Integer.MAX_VALUE - this.f21293i) - this.f21291g) {
            throw C.e();
        }
        throw new C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void K(int i10) {
        int i11 = this.f21289e;
        int i12 = this.f21291g;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.f21291g = i12 + i10;
            return;
        }
        FileInputStream fileInputStream = this.f21287c;
        if (i10 < 0) {
            throw C.d();
        }
        int i14 = this.f21293i;
        int i15 = i14 + i12;
        int i16 = i15 + i10;
        int i17 = this.f21294j;
        if (i16 > i17) {
            K((i17 - i14) - i12);
            throw C.e();
        }
        this.f21293i = i15;
        this.f21289e = 0;
        this.f21291g = 0;
        while (i13 < i10) {
            long j10 = i10 - i13;
            try {
                try {
                    long skip = fileInputStream.skip(j10);
                    if (skip < 0 || skip > j10) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i13 += (int) skip;
                    }
                } catch (C e10) {
                    e10.f21202a = true;
                    throw e10;
                }
            } catch (Throwable th2) {
                this.f21293i += i13;
                I();
                throw th2;
            }
        }
        this.f21293i += i13;
        I();
        if (i13 >= i10) {
            return;
        }
        int i18 = this.f21289e;
        int i19 = i18 - this.f21291g;
        this.f21291g = i18;
        J(1);
        while (true) {
            int i20 = i10 - i19;
            int i21 = this.f21289e;
            if (i20 <= i21) {
                this.f21291g = i20;
                return;
            } else {
                i19 += i21;
                this.f21291g = i21;
                J(1);
            }
        }
    }

    public final boolean L(int i10) {
        FileInputStream fileInputStream = this.f21287c;
        int i11 = this.f21291g;
        int i12 = i11 + i10;
        int i13 = this.f21289e;
        if (i12 <= i13) {
            throw new IllegalStateException(Rh.C.j(i10, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i14 = this.f21293i;
        if (i10 <= (Integer.MAX_VALUE - i14) - i11 && i14 + i11 + i10 <= this.f21294j) {
            byte[] bArr = this.f21288d;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f21293i += i11;
                this.f21289e -= i11;
                this.f21291g = 0;
            }
            int i15 = this.f21289e;
            try {
                int read = fileInputStream.read(bArr, i15, Math.min(bArr.length - i15, (Integer.MAX_VALUE - this.f21293i) - i15));
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f21289e += read;
                    I();
                    if (this.f21289e >= i10) {
                        return true;
                    }
                    return L(i10);
                }
            } catch (C e10) {
                e10.f21202a = true;
                throw e10;
            }
        }
        return false;
    }

    @Override // Bd.f
    public final void a(int i10) {
        if (this.f21292h != i10) {
            throw new C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // Bd.f
    public final int b() {
        return this.f21293i + this.f21291g;
    }

    @Override // Bd.f
    public final boolean c() {
        return this.f21291g == this.f21289e && !L(1);
    }

    @Override // Bd.f
    public final void d(int i10) {
        this.f21294j = i10;
        I();
    }

    @Override // Bd.f
    public final int e(int i10) {
        if (i10 < 0) {
            throw C.d();
        }
        int i11 = this.f21293i + this.f21291g + i10;
        if (i11 < 0) {
            throw new C("Failed to parse the message.");
        }
        int i12 = this.f21294j;
        if (i11 > i12) {
            throw C.e();
        }
        this.f21294j = i11;
        I();
        return i12;
    }

    @Override // Bd.f
    public final boolean f() {
        return G() != 0;
    }

    @Override // Bd.f
    public final C1273g g() {
        int F5 = F();
        int i10 = this.f21289e;
        int i11 = this.f21291g;
        int i12 = i10 - i11;
        byte[] bArr = this.f21288d;
        if (F5 <= i12 && F5 > 0) {
            C1273g r5 = C1273g.r(i11, F5, bArr);
            this.f21291g += F5;
            return r5;
        }
        if (F5 == 0) {
            return C1273g.f21270c;
        }
        if (F5 < 0) {
            throw C.d();
        }
        byte[] B10 = B(F5);
        if (B10 != null) {
            return C1273g.r(0, B10.length, B10);
        }
        int i13 = this.f21291g;
        int i14 = this.f21289e;
        int i15 = i14 - i13;
        this.f21293i += i14;
        this.f21291g = 0;
        this.f21289e = 0;
        ArrayList C9 = C(F5 - i15);
        byte[] bArr2 = new byte[F5];
        System.arraycopy(bArr, i13, bArr2, 0, i15);
        Iterator it = C9.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i15, bArr3.length);
            i15 += bArr3.length;
        }
        C1273g c1273g = C1273g.f21270c;
        return new C1273g(bArr2);
    }

    @Override // Bd.f
    public final double h() {
        return Double.longBitsToDouble(E());
    }

    @Override // Bd.f
    public final int i() {
        return F();
    }

    @Override // Bd.f
    public final int j() {
        return D();
    }

    @Override // Bd.f
    public final long k() {
        return E();
    }

    @Override // Bd.f
    public final float l() {
        return Float.intBitsToFloat(D());
    }

    @Override // Bd.f
    public final int m() {
        return F();
    }

    @Override // Bd.f
    public final long n() {
        return G();
    }

    @Override // Bd.f
    public final int o() {
        return D();
    }

    @Override // Bd.f
    public final long p() {
        return E();
    }

    @Override // Bd.f
    public final int q() {
        int F5 = F();
        return (-(F5 & 1)) ^ (F5 >>> 1);
    }

    @Override // Bd.f
    public final long r() {
        long G5 = G();
        return (-(G5 & 1)) ^ (G5 >>> 1);
    }

    @Override // Bd.f
    public final String s() {
        int F5 = F();
        byte[] bArr = this.f21288d;
        if (F5 > 0) {
            int i10 = this.f21289e;
            int i11 = this.f21291g;
            if (F5 <= i10 - i11) {
                String str = new String(bArr, i11, F5, B.f21200a);
                this.f21291g += F5;
                return str;
            }
        }
        if (F5 == 0) {
            return "";
        }
        if (F5 < 0) {
            throw C.d();
        }
        if (F5 > this.f21289e) {
            return new String(A(F5), B.f21200a);
        }
        J(F5);
        String str2 = new String(bArr, this.f21291g, F5, B.f21200a);
        this.f21291g += F5;
        return str2;
    }

    @Override // Bd.f
    public final String t() {
        int F5 = F();
        int i10 = this.f21291g;
        int i11 = this.f21289e;
        int i12 = i11 - i10;
        byte[] bArr = this.f21288d;
        if (F5 <= i12 && F5 > 0) {
            this.f21291g = i10 + F5;
        } else {
            if (F5 == 0) {
                return "";
            }
            if (F5 < 0) {
                throw C.d();
            }
            i10 = 0;
            if (F5 <= i11) {
                J(F5);
                this.f21291g = F5;
            } else {
                bArr = A(F5);
            }
        }
        return q0.f21318a.M(i10, F5, bArr);
    }

    @Override // Bd.f
    public final int u() {
        if (c()) {
            this.f21292h = 0;
            return 0;
        }
        int F5 = F();
        this.f21292h = F5;
        if ((F5 >>> 3) != 0) {
            return F5;
        }
        throw new C("Protocol message contained an invalid tag (zero).");
    }

    @Override // Bd.f
    public final int v() {
        return F();
    }

    @Override // Bd.f
    public final long w() {
        return G();
    }

    @Override // Bd.f
    public final boolean x(int i10) {
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 != 0) {
            if (i11 == 1) {
                K(8);
                return true;
            }
            if (i11 == 2) {
                K(F());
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
            K(4);
            return true;
        }
        int i13 = this.f21289e - this.f21291g;
        byte[] bArr = this.f21288d;
        if (i13 >= 10) {
            while (i12 < 10) {
                int i14 = this.f21291g;
                this.f21291g = i14 + 1;
                if (bArr[i14] < 0) {
                    i12++;
                }
            }
            throw C.c();
        }
        while (i12 < 10) {
            if (this.f21291g == this.f21289e) {
                J(1);
            }
            int i15 = this.f21291g;
            this.f21291g = i15 + 1;
            if (bArr[i15] < 0) {
                i12++;
            }
        }
        throw C.c();
        return true;
    }
}
