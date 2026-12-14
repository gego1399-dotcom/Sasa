package Ak;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Ak.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0109f {

    /* renamed from: c, reason: collision with root package name */
    public int f912c;

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f914e;

    /* renamed from: f, reason: collision with root package name */
    public int f915f;

    /* renamed from: i, reason: collision with root package name */
    public int f918i;

    /* renamed from: h, reason: collision with root package name */
    public int f917h = Integer.MAX_VALUE;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f910a = new byte[4096];

    /* renamed from: b, reason: collision with root package name */
    public int f911b = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f913d = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f916g = 0;

    public C0109f(InputStream inputStream) {
        this.f914e = inputStream;
    }

    public final void a(int i10) {
        if (this.f915f != i10) {
            throw new C0122t("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int b() {
        int i10 = this.f917h;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f916g + this.f913d);
    }

    public final void c(int i10) {
        this.f917h = i10;
        o();
    }

    public final int d(int i10) {
        if (i10 < 0) {
            throw new C0122t("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f916g + this.f913d + i10;
        int i12 = this.f917h;
        if (i11 > i12) {
            throw C0122t.a();
        }
        this.f917h = i11;
        o();
        return i12;
    }

    public final x e() {
        int k10 = k();
        int i10 = this.f911b;
        int i11 = this.f913d;
        if (k10 > i10 - i11 || k10 <= 0) {
            return k10 == 0 ? AbstractC0108e.f909a : new x(h(k10));
        }
        byte[] bArr = new byte[k10];
        System.arraycopy(this.f910a, i11, bArr, 0, k10);
        x xVar = new x(bArr);
        this.f913d += k10;
        return xVar;
    }

    public final int f() {
        return k();
    }

    public final AbstractC0105b g(z zVar, C0113j c0113j) {
        int k10 = k();
        if (this.f918i >= 64) {
            throw new C0122t("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int d7 = d(k10);
        this.f918i++;
        AbstractC0105b abstractC0105b = (AbstractC0105b) zVar.a(this, c0113j);
        a(0);
        this.f918i--;
        c(d7);
        return abstractC0105b;
    }

    public final byte[] h(int i10) {
        if (i10 <= 0) {
            if (i10 == 0) {
                return AbstractC0121s.f943a;
            }
            throw new C0122t("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f916g;
        int i12 = this.f913d;
        int i13 = i11 + i12 + i10;
        int i14 = this.f917h;
        if (i13 > i14) {
            r((i14 - i11) - i12);
            throw C0122t.a();
        }
        byte[] bArr = this.f910a;
        if (i10 < 4096) {
            byte[] bArr2 = new byte[i10];
            int i15 = this.f911b - i12;
            System.arraycopy(bArr, i12, bArr2, 0, i15);
            this.f913d = this.f911b;
            int i16 = i10 - i15;
            if (i16 > 0) {
                p(i16);
            }
            System.arraycopy(bArr, 0, bArr2, i15, i16);
            this.f913d = i16;
            return bArr2;
        }
        int i17 = this.f911b;
        this.f916g = i11 + i17;
        this.f913d = 0;
        this.f911b = 0;
        int i18 = i17 - i12;
        int i19 = i10 - i18;
        ArrayList arrayList = new ArrayList();
        while (i19 > 0) {
            int min = Math.min(i19, 4096);
            byte[] bArr3 = new byte[min];
            int i20 = 0;
            while (i20 < min) {
                int read = this.f914e.read(bArr3, i20, min - i20);
                if (read == -1) {
                    throw C0122t.a();
                }
                this.f916g += read;
                i20 += read;
            }
            i19 -= min;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i10];
        System.arraycopy(bArr, i12, bArr4, 0, i18);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr5 = (byte[]) it.next();
            System.arraycopy(bArr5, 0, bArr4, i18, bArr5.length);
            i18 += bArr5.length;
        }
        return bArr4;
    }

    public final int i() {
        int i10 = this.f913d;
        if (this.f911b - i10 < 4) {
            p(4);
            i10 = this.f913d;
        }
        this.f913d = i10 + 4;
        byte[] bArr = this.f910a;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public final long j() {
        int i10 = this.f913d;
        if (this.f911b - i10 < 8) {
            p(8);
            i10 = this.f913d;
        }
        this.f913d = i10 + 8;
        byte[] bArr = this.f910a;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public final int k() {
        int i10;
        int i11 = this.f913d;
        int i12 = this.f911b;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f910a;
            byte b7 = bArr[i11];
            if (b7 >= 0) {
                this.f913d = i13;
                return b7;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b7;
                long j10 = i15;
                if (j10 < 0) {
                    i10 = (int) ((-128) ^ j10);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    long j11 = i17;
                    if (j11 >= 0) {
                        i10 = (int) (16256 ^ j11);
                    } else {
                        int i18 = i11 + 4;
                        long j12 = i17 ^ (bArr[i16] << 21);
                        if (j12 < 0) {
                            i10 = (int) ((-2080896) ^ j12);
                        } else {
                            i16 = i11 + 5;
                            int i19 = (int) ((r1 ^ (r2 << 28)) ^ 266354560);
                            if (bArr[i18] < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i20 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i20;
                                                    i10 = i19;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i19;
                            }
                            i10 = i19;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f913d = i14;
                return i10;
            }
        }
        return (int) m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long l() {
        /*
            Method dump skipped, instructions count: 196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ak.C0109f.l():long");
    }

    public final long m() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.f913d == this.f911b) {
                p(1);
            }
            int i11 = this.f913d;
            this.f913d = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f910a[i11] & 128) == 0) {
                return j10;
            }
        }
        throw new C0122t("CodedInputStream encountered a malformed varint.");
    }

    public final int n() {
        if (this.f913d == this.f911b && !s(1)) {
            this.f915f = 0;
            return 0;
        }
        int k10 = k();
        this.f915f = k10;
        if ((k10 >>> 3) != 0) {
            return k10;
        }
        throw new C0122t("Protocol message contained an invalid tag (zero).");
    }

    public final void o() {
        int i10 = this.f911b + this.f912c;
        this.f911b = i10;
        int i11 = this.f916g + i10;
        int i12 = this.f917h;
        if (i11 <= i12) {
            this.f912c = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f912c = i13;
        this.f911b = i10 - i13;
    }

    public final void p(int i10) {
        if (!s(i10)) {
            throw C0122t.a();
        }
    }

    public final boolean q(int i10, C0111h c0111h) {
        int n;
        int i11 = i10 & 7;
        if (i11 == 0) {
            long l10 = l();
            c0111h.L(i10);
            c0111h.M(l10);
            return true;
        }
        if (i11 == 1) {
            long j10 = j();
            c0111h.L(i10);
            c0111h.K(j10);
            return true;
        }
        if (i11 == 2) {
            x e10 = e();
            c0111h.L(i10);
            c0111h.L(e10.size());
            c0111h.H(e10);
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw new C0122t("Protocol message tag had invalid wire type.");
            }
            int i12 = i();
            c0111h.L(i10);
            c0111h.J(i12);
            return true;
        }
        c0111h.L(i10);
        do {
            n = n();
            if (n == 0) {
                break;
            }
        } while (q(n, c0111h));
        int i13 = ((i10 >>> 3) << 3) | 4;
        a(i13);
        c0111h.L(i13);
        return true;
    }

    public final void r(int i10) {
        int i11 = this.f911b;
        int i12 = this.f913d;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.f913d = i12 + i10;
            return;
        }
        if (i10 < 0) {
            throw new C0122t("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i14 = this.f916g;
        int i15 = i14 + i12 + i10;
        int i16 = this.f917h;
        if (i15 > i16) {
            r((i16 - i14) - i12);
            throw C0122t.a();
        }
        this.f913d = i11;
        p(1);
        while (true) {
            int i17 = i10 - i13;
            int i18 = this.f911b;
            if (i17 <= i18) {
                this.f913d = i17;
                return;
            } else {
                i13 += i18;
                this.f913d = i18;
                p(1);
            }
        }
    }

    public final boolean s(int i10) {
        InputStream inputStream;
        int i11 = this.f913d;
        int i12 = i11 + i10;
        int i13 = this.f911b;
        if (i12 <= i13) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f916g + i11 + i10 <= this.f917h && (inputStream = this.f914e) != null) {
            byte[] bArr = this.f910a;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f916g += i11;
                this.f911b -= i11;
                this.f913d = 0;
            }
            int i14 = this.f911b;
            int read = inputStream.read(bArr, i14, bArr.length - i14);
            if (read == 0 || read < -1 || read > bArr.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(read);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (read > 0) {
                this.f911b += read;
                if ((this.f916g + i10) - 67108864 > 0) {
                    throw new C0122t("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                o();
                if (this.f911b >= i10) {
                    return true;
                }
                return s(i10);
            }
        }
        return false;
    }
}
