package C2;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f2395d = {'\r', '\n'};

    /* renamed from: e, reason: collision with root package name */
    public static final char[] f2396e = {'\n'};

    /* renamed from: f, reason: collision with root package name */
    public static final hd.S f2397f = hd.S.z(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f2398g = new AtomicBoolean();

    /* renamed from: a, reason: collision with root package name */
    public byte[] f2399a;

    /* renamed from: b, reason: collision with root package name */
    public int f2400b;

    /* renamed from: c, reason: collision with root package name */
    public int f2401c;

    public y() {
        this.f2399a = P.f2294b;
    }

    public static int b(int i10, int i11, int i12, int i13) {
        byte b7 = (byte) i12;
        return androidx.room.I.b1((byte) 0, kc.d.q(((i10 & 7) << 2) | ((i11 & 48) >> 4)), kc.d.q(((((byte) i11) & 15) << 4) | ((b7 & 60) >> 2)), kc.d.q(((b7 & 3) << 6) | (((byte) i13) & 63)));
    }

    public static int d(Charset charset) {
        P4.y.i("Unsupported charset: %s", charset, f2397f.contains(charset));
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    public static boolean e(byte b7) {
        return (b7 & 192) == 128;
    }

    public final int A() {
        f(4);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        int i11 = i10 + 1;
        this.f2400b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f2400b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f2400b = i10 + 4;
        return i13;
    }

    public final long B() {
        f(4);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        this.f2400b = i10 + 1;
        this.f2400b = i10 + 2;
        this.f2400b = i10 + 3;
        long j10 = ((bArr[i10] & 255) << 24) | ((bArr[r3] & 255) << 16) | ((bArr[r8] & 255) << 8);
        this.f2400b = i10 + 4;
        return (bArr[r5] & 255) | j10;
    }

    public final int C() {
        f(3);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        int i11 = i10 + 1;
        this.f2400b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f2400b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f2400b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    public final int D() {
        int m = m();
        if (m >= 0) {
            return m;
        }
        throw new IllegalStateException(j0.f.f(m, "Top bit not zero: "));
    }

    public final int E() {
        long j10 = 0;
        for (int i10 = 0; i10 < 9; i10++) {
            if (this.f2400b == this.f2401c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long z5 = z();
            j10 |= (127 & z5) << (i10 * 7);
            if ((z5 & 128) == 0) {
                break;
            }
        }
        return androidx.room.I.R(j10);
    }

    public final long F() {
        long t9 = t();
        if (t9 >= 0) {
            return t9;
        }
        throw new IllegalStateException(A.B.k(t9, "Top bit not zero: "));
    }

    public final int G() {
        f(2);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        int i11 = i10 + 1;
        this.f2400b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f2400b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    public final long H() {
        int i10;
        f(1);
        long j10 = this.f2399a[this.f2400b];
        int i11 = 7;
        while (true) {
            if (i11 < 0) {
                break;
            }
            if (((1 << i11) & j10) != 0) {
                i11--;
            } else if (i11 < 6) {
                j10 &= r6 - 1;
                i10 = 7 - i11;
            } else if (i11 == 7) {
                i10 = 1;
            }
        }
        i10 = 0;
        if (i10 == 0) {
            throw new NumberFormatException(A.B.k(j10, "Invalid UTF-8 sequence first byte: "));
        }
        f(i10);
        for (int i12 = 1; i12 < i10; i12++) {
            if ((this.f2399a[this.f2400b + i12] & 192) != 128) {
                throw new NumberFormatException(A.B.k(j10, "Invalid UTF-8 sequence continuation byte: "));
            }
            j10 = (j10 << 6) | (r4 & 63);
        }
        this.f2400b += i10;
        return j10;
    }

    public final Charset I() {
        if (a() >= 3) {
            byte[] bArr = this.f2399a;
            int i10 = this.f2400b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f2400b = i10 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f2399a;
        int i11 = this.f2400b;
        byte b7 = bArr2[i11];
        if (b7 == -2 && bArr2[i11 + 1] == -1) {
            this.f2400b = i11 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b7 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f2400b = i11 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void J(int i10) {
        byte[] bArr = this.f2399a;
        if (bArr.length < i10) {
            bArr = new byte[i10];
        }
        K(i10, bArr);
    }

    public final void K(int i10, byte[] bArr) {
        this.f2399a = bArr;
        this.f2401c = i10;
        this.f2400b = 0;
    }

    public final void L(int i10) {
        P4.y.k(i10 >= 0 && i10 <= this.f2399a.length);
        this.f2401c = i10;
    }

    public final void M(int i10) {
        P4.y.k(i10 >= 0 && i10 <= this.f2401c);
        this.f2400b = i10;
    }

    public final void N(int i10) {
        M(this.f2400b + i10);
    }

    public final int a() {
        return Math.max(this.f2401c - this.f2400b, 0);
    }

    public final void c(int i10) {
        byte[] bArr = this.f2399a;
        if (i10 > bArr.length) {
            this.f2399a = Arrays.copyOf(bArr, i10);
        }
    }

    public final void f(int i10) {
        if (!f2398g.get() || a() >= i10) {
            return;
        }
        StringBuilder l10 = j0.f.l(i10, "bytesNeeded= ", ", bytesLeft=");
        l10.append(a());
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public final char g(int i10, ByteOrder byteOrder) {
        f(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f2399a;
            int i11 = this.f2400b + i10;
            return io.sentry.config.a.C(bArr[i11], bArr[i11 + 1]);
        }
        byte[] bArr2 = this.f2399a;
        int i12 = this.f2400b + i10;
        return io.sentry.config.a.C(bArr2[i12 + 1], bArr2[i12]);
    }

    public final int h(Charset charset) {
        int i10;
        int N4;
        P4.y.i("Unsupported charset: %s", charset, f2397f.contains(charset));
        if (a() < d(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f2400b + ", limit=" + this.f2401c);
        }
        int i11 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b7 = this.f2399a[this.f2400b];
            if ((b7 & 128) != 0) {
                return 0;
            }
            i10 = kc.d.N(b7);
        } else if (charset.equals(StandardCharsets.UTF_8)) {
            byte b8 = this.f2399a[this.f2400b];
            int i12 = (b8 & 128) == 0 ? 1 : ((b8 & 224) == 192 && a() >= 2 && e(this.f2399a[this.f2400b + 1])) ? 2 : ((this.f2399a[this.f2400b] & 240) == 224 && a() >= 3 && e(this.f2399a[this.f2400b + 1]) && e(this.f2399a[this.f2400b + 2])) ? 3 : ((this.f2399a[this.f2400b] & 248) == 240 && a() >= 4 && e(this.f2399a[this.f2400b + 1]) && e(this.f2399a[this.f2400b + 2]) && e(this.f2399a[this.f2400b + 3])) ? 4 : 0;
            if (i12 == 1) {
                N4 = kc.d.N(this.f2399a[this.f2400b]);
            } else if (i12 == 2) {
                byte[] bArr = this.f2399a;
                int i13 = this.f2400b;
                N4 = b(0, 0, bArr[i13], bArr[i13 + 1]);
            } else if (i12 == 3) {
                byte[] bArr2 = this.f2399a;
                int i14 = this.f2400b;
                N4 = b(0, bArr2[i14] & 15, bArr2[i14 + 1], bArr2[i14 + 2]);
            } else {
                if (i12 != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f2399a;
                int i15 = this.f2400b;
                N4 = b(bArr3[i15], bArr3[i15 + 1], bArr3[i15 + 2], bArr3[i15 + 3]);
            }
            i11 = i12;
            i10 = N4;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char g8 = g(0, byteOrder);
            if (!Character.isHighSurrogate(g8) || a() < 4) {
                i10 = g8;
                i11 = 2;
            } else {
                i10 = Character.toCodePoint(g8, g(2, byteOrder));
                i11 = 4;
            }
        }
        return (i10 << 8) | i11;
    }

    public final int i() {
        if (a() >= 4) {
            int m = m();
            this.f2400b -= 4;
            return m;
        }
        throw new IndexOutOfBoundsException("position=" + this.f2400b + ", limit=" + this.f2401c);
    }

    public final int j() {
        f(1);
        return this.f2399a[this.f2400b] & 255;
    }

    public final void k(int i10, int i11, byte[] bArr) {
        f(i11);
        System.arraycopy(this.f2399a, this.f2400b, bArr, i10, i11);
        this.f2400b += i11;
    }

    public final char l(Charset charset, char[] cArr) {
        int h6;
        if (a() < d(charset) || (h6 = h(charset)) == 0) {
            return (char) 0;
        }
        int p10 = kotlin.jvm.internal.j.p(h6 >>> 8);
        if (Character.isSupplementaryCodePoint(p10)) {
            return (char) 0;
        }
        char x10 = io.sentry.config.a.x(p10);
        if (!io.sentry.config.a.y(cArr, x10)) {
            return (char) 0;
        }
        this.f2400b = androidx.room.I.R(h6 & 255) + this.f2400b;
        return x10;
    }

    public final int m() {
        f(4);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        int i11 = i10 + 1;
        this.f2400b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f2400b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f2400b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f2400b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    public final String n(Charset charset) {
        int i10;
        P4.y.i("Unsupported charset: %s", charset, f2397f.contains(charset));
        if (a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            I();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i10 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i10 = 2;
        }
        int i11 = this.f2400b;
        while (true) {
            int i12 = this.f2401c;
            if (i11 >= i12 - (i10 - 1)) {
                i11 = i12;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && P.O(this.f2399a[i11])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.f2399a;
                if (bArr[i11] == 0 && P.O(bArr[i11 + 1])) {
                    break;
                }
            }
            if (charset.equals(StandardCharsets.UTF_16LE)) {
                byte[] bArr2 = this.f2399a;
                if (bArr2[i11 + 1] == 0 && P.O(bArr2[i11])) {
                    break;
                }
            }
            i11 += i10;
        }
        String x10 = x(i11 - this.f2400b, charset);
        if (this.f2400b != this.f2401c && l(charset, f2395d) == '\r') {
            l(charset, f2396e);
        }
        return x10;
    }

    public final int o() {
        f(4);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        int i11 = i10 + 1;
        this.f2400b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f2400b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f2400b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f2400b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    public final long p() {
        f(8);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        this.f2400b = i10 + 1;
        this.f2400b = i10 + 2;
        this.f2400b = i10 + 3;
        long j10 = (bArr[i10] & 255) | ((bArr[r3] & 255) << 8) | ((bArr[r8] & 255) << 16);
        this.f2400b = i10 + 4;
        long j11 = j10 | ((bArr[r5] & 255) << 24);
        this.f2400b = i10 + 5;
        long j12 = j11 | ((bArr[r8] & 255) << 32);
        this.f2400b = i10 + 6;
        long j13 = j12 | ((bArr[r5] & 255) << 40);
        this.f2400b = i10 + 7;
        long j14 = j13 | ((bArr[r8] & 255) << 48);
        this.f2400b = i10 + 8;
        return ((bArr[r5] & 255) << 56) | j14;
    }

    public final long q() {
        f(4);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        this.f2400b = i10 + 1;
        this.f2400b = i10 + 2;
        this.f2400b = i10 + 3;
        long j10 = (bArr[i10] & 255) | ((bArr[r3] & 255) << 8) | ((bArr[r8] & 255) << 16);
        this.f2400b = i10 + 4;
        return ((bArr[r5] & 255) << 24) | j10;
    }

    public final int r() {
        int o3 = o();
        if (o3 >= 0) {
            return o3;
        }
        throw new IllegalStateException(j0.f.f(o3, "Top bit not zero: "));
    }

    public final int s() {
        f(2);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        int i11 = i10 + 1;
        this.f2400b = i11;
        int i12 = bArr[i10] & 255;
        this.f2400b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public final long t() {
        f(8);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        this.f2400b = i10 + 1;
        this.f2400b = i10 + 2;
        this.f2400b = i10 + 3;
        long j10 = ((bArr[i10] & 255) << 56) | ((bArr[r3] & 255) << 48) | ((bArr[r8] & 255) << 40);
        this.f2400b = i10 + 4;
        long j11 = j10 | ((bArr[r5] & 255) << 32);
        this.f2400b = i10 + 5;
        long j12 = j11 | ((bArr[r8] & 255) << 24);
        this.f2400b = i10 + 6;
        long j13 = j12 | ((bArr[r5] & 255) << 16);
        this.f2400b = i10 + 7;
        long j14 = j13 | ((bArr[r8] & 255) << 8);
        this.f2400b = i10 + 8;
        return (bArr[r5] & 255) | j14;
    }

    public final String u() {
        if (a() == 0) {
            return null;
        }
        int i10 = this.f2400b;
        while (i10 < this.f2401c && this.f2399a[i10] != 0) {
            i10++;
        }
        byte[] bArr = this.f2399a;
        int i11 = this.f2400b;
        String str = P.f2293a;
        String str2 = new String(bArr, i11, i10 - i11, StandardCharsets.UTF_8);
        this.f2400b = i10;
        if (i10 < this.f2401c) {
            this.f2400b = i10 + 1;
        }
        return str2;
    }

    public final String v(int i10) {
        f(i10);
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f2400b;
        int i12 = (i11 + i10) - 1;
        int i13 = (i12 >= this.f2401c || this.f2399a[i12] != 0) ? i10 : i10 - 1;
        byte[] bArr = this.f2399a;
        String str = P.f2293a;
        String str2 = new String(bArr, i11, i13, StandardCharsets.UTF_8);
        this.f2400b += i10;
        return str2;
    }

    public final short w() {
        f(2);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        int i11 = i10 + 1;
        this.f2400b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f2400b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public final String x(int i10, Charset charset) {
        f(i10);
        String str = new String(this.f2399a, this.f2400b, i10, charset);
        this.f2400b += i10;
        return str;
    }

    public final int y() {
        return (z() << 21) | (z() << 14) | (z() << 7) | z();
    }

    public final int z() {
        f(1);
        byte[] bArr = this.f2399a;
        int i10 = this.f2400b;
        this.f2400b = i10 + 1;
        return bArr[i10] & 255;
    }

    public y(int i10) {
        this.f2399a = new byte[i10];
        this.f2401c = i10;
    }

    public y(byte[] bArr) {
        this.f2399a = bArr;
        this.f2401c = bArr.length;
    }

    public y(int i10, byte[] bArr) {
        this.f2399a = bArr;
        this.f2401c = i10;
    }
}
