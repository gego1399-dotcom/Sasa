package Vl;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Vl.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1019j implements InterfaceC1021l, InterfaceC1020k, Cloneable, ByteChannel {

    /* renamed from: a, reason: collision with root package name */
    public F f17161a;

    /* renamed from: b, reason: collision with root package name */
    public long f17162b;

    @Override // Vl.K
    public final M B() {
        return M.f17128d;
    }

    public final void C(long j10) {
        boolean z5;
        if (j10 == 0) {
            v(48);
            return;
        }
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                i0("-9223372036854775808");
                return;
            }
            z5 = true;
        } else {
            z5 = false;
        }
        byte[] bArr = Wl.a.f18098a;
        int numberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j10)) * 10) >>> 5;
        int i10 = numberOfLeadingZeros + (j10 > Wl.a.f18099b[numberOfLeadingZeros] ? 1 : 0);
        if (z5) {
            i10++;
        }
        F q5 = q(i10);
        byte[] bArr2 = q5.f17116a;
        int i11 = q5.f17118c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr2[i11] = Wl.a.f18098a[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z5) {
            bArr2[i11 - 1] = 45;
        }
        q5.f17118c += i10;
        this.f17162b += i10;
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k C1(int i10, byte[] bArr) {
        write(bArr, 0, i10);
        return this;
    }

    @Override // Vl.InterfaceC1021l
    public final String D0() {
        return a0(Long.MAX_VALUE);
    }

    @Override // Vl.I
    public final void G1(C1019j source, long j10) {
        F f6;
        F b7;
        Intrinsics.d(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC1011b.e(source.f17162b, 0L, j10);
        while (j10 > 0) {
            F f10 = source.f17161a;
            Intrinsics.checkNotNull(f10);
            int i10 = f10.f17118c;
            F f11 = source.f17161a;
            Intrinsics.checkNotNull(f11);
            long j11 = i10 - f11.f17117b;
            int i11 = 0;
            if (j10 < j11) {
                F f12 = this.f17161a;
                if (f12 != null) {
                    Intrinsics.checkNotNull(f12);
                    f6 = f12.f17122g;
                } else {
                    f6 = null;
                }
                if (f6 != null && f6.f17120e) {
                    if ((f6.f17118c + j10) - (f6.f17119d ? 0 : f6.f17117b) <= 8192) {
                        F f13 = source.f17161a;
                        Intrinsics.checkNotNull(f13);
                        f13.d(f6, (int) j10);
                        source.f17162b -= j10;
                        this.f17162b += j10;
                        return;
                    }
                }
                F f14 = source.f17161a;
                Intrinsics.checkNotNull(f14);
                int i12 = (int) j10;
                if (i12 <= 0) {
                    f14.getClass();
                } else if (i12 <= f14.f17118c - f14.f17117b) {
                    if (i12 >= 1024) {
                        b7 = f14.c();
                    } else {
                        b7 = G.b();
                        byte[] bArr = f14.f17116a;
                        byte[] bArr2 = b7.f17116a;
                        int i13 = f14.f17117b;
                        ArraysKt.t(0, i13, i13 + i12, bArr, bArr2);
                    }
                    b7.f17118c = b7.f17117b + i12;
                    f14.f17117b += i12;
                    F f15 = f14.f17122g;
                    Intrinsics.checkNotNull(f15);
                    f15.b(b7);
                    source.f17161a = b7;
                }
                throw new IllegalArgumentException("byteCount out of range");
            }
            F f16 = source.f17161a;
            Intrinsics.checkNotNull(f16);
            long j12 = f16.f17118c - f16.f17117b;
            source.f17161a = f16.a();
            F f17 = this.f17161a;
            if (f17 == null) {
                this.f17161a = f16;
                f16.f17122g = f16;
                f16.f17121f = f16;
            } else {
                Intrinsics.checkNotNull(f17);
                F f18 = f17.f17122g;
                Intrinsics.checkNotNull(f18);
                f18.b(f16);
                F f19 = f16.f17122g;
                if (f19 == f16) {
                    throw new IllegalStateException("cannot compact");
                }
                Intrinsics.checkNotNull(f19);
                if (f19.f17120e) {
                    int i14 = f16.f17118c - f16.f17117b;
                    F f20 = f16.f17122g;
                    Intrinsics.checkNotNull(f20);
                    int i15 = 8192 - f20.f17118c;
                    F f21 = f16.f17122g;
                    Intrinsics.checkNotNull(f21);
                    if (!f21.f17119d) {
                        F f22 = f16.f17122g;
                        Intrinsics.checkNotNull(f22);
                        i11 = f22.f17117b;
                    }
                    if (i14 <= i15 + i11) {
                        F f23 = f16.f17122g;
                        Intrinsics.checkNotNull(f23);
                        f16.d(f23, i14);
                        f16.a();
                        G.a(f16);
                    }
                }
            }
            source.f17162b -= j12;
            this.f17162b += j12;
            j10 -= j12;
        }
    }

    @Override // Vl.InterfaceC1021l
    public final boolean H0(long j10, C1022m bytes) {
        Intrinsics.d(bytes, "bytes");
        return h(j10, bytes, bytes.c());
    }

    @Override // Vl.InterfaceC1021l
    public final String H1(Charset charset) {
        return l(this.f17162b, charset);
    }

    @Override // Vl.K
    public final long J1(C1019j sink, long j10) {
        Intrinsics.d(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount < 0: ").toString());
        }
        long j11 = this.f17162b;
        if (j11 == 0) {
            return -1L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        sink.G1(this, j10);
        return j10;
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k K1(long j10) {
        T(j10);
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k M() {
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k O1(int i10, int i11, String str) {
        g0(i10, i11, str);
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k Q0(long j10) {
        C(j10);
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final long S(K source) {
        Intrinsics.d(source, "source");
        long j10 = 0;
        while (true) {
            long J1 = source.J1(this, 8192L);
            if (J1 == -1) {
                return j10;
            }
            j10 += J1;
        }
    }

    public final void T(long j10) {
        if (j10 == 0) {
            v(48);
            return;
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + 3) / 4);
        F q5 = q(i10);
        byte[] bArr = q5.f17116a;
        int i11 = q5.f17118c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = Wl.a.f18098a[(int) (15 & j10)];
            j10 >>>= 4;
        }
        q5.f17118c += i10;
        this.f17162b += i10;
    }

    public final void X(int i10) {
        F q5 = q(4);
        byte[] bArr = q5.f17116a;
        int i11 = q5.f17118c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        q5.f17118c = i11 + 4;
        this.f17162b += 4;
    }

    @Override // Vl.InterfaceC1021l
    public final C1022m X0(long j10) {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount: ").toString());
        }
        if (this.f17162b < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new C1022m(j(j10));
        }
        C1022m p10 = p((int) j10);
        skip(j10);
        return p10;
    }

    @Override // Vl.InterfaceC1021l
    public final void Y0(C1019j c1019j, long j10) {
        long j11 = this.f17162b;
        if (j11 >= j10) {
            c1019j.G1(this, j10);
        } else {
            c1019j.G1(this, j11);
            throw new EOFException();
        }
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k Z1(C1022m c1022m) {
        u(c1022m);
        return this;
    }

    public final void a() {
        skip(this.f17162b);
    }

    @Override // Vl.InterfaceC1021l
    public final String a0(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "limit < 0: ").toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long f6 = f((byte) 10, 0L, j11);
        if (f6 != -1) {
            return Wl.a.c(this, f6);
        }
        if (j11 < this.f17162b && e(j11 - 1) == 13 && e(j11) == 10) {
            return Wl.a.c(this, j11);
        }
        C1019j c1019j = new C1019j();
        d(c1019j, 0L, Math.min(32, this.f17162b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f17162b, j10) + " content=" + c1019j.X0(c1019j.f17162b).d() + (char) 8230);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1019j clone() {
        C1019j c1019j = new C1019j();
        if (this.f17162b == 0) {
            return c1019j;
        }
        F f6 = this.f17161a;
        Intrinsics.checkNotNull(f6);
        F c2 = f6.c();
        c1019j.f17161a = c2;
        c2.f17122g = c2;
        c2.f17121f = c2;
        for (F f10 = f6.f17121f; f10 != f6; f10 = f10.f17121f) {
            F f11 = c2.f17122g;
            Intrinsics.checkNotNull(f11);
            Intrinsics.checkNotNull(f10);
            f11.b(f10.c());
        }
        c1019j.f17162b = this.f17162b;
        return c1019j;
    }

    public final long c() {
        long j10 = this.f17162b;
        if (j10 == 0) {
            return 0L;
        }
        F f6 = this.f17161a;
        Intrinsics.checkNotNull(f6);
        F f10 = f6.f17122g;
        Intrinsics.checkNotNull(f10);
        return (f10.f17118c >= 8192 || !f10.f17120e) ? j10 : j10 - (r3 - f10.f17117b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, Vl.I
    public final void close() {
    }

    public final void d(C1019j out, long j10, long j11) {
        Intrinsics.d(out, "out");
        long j12 = j10;
        AbstractC1011b.e(this.f17162b, j12, j11);
        if (j11 == 0) {
            return;
        }
        out.f17162b += j11;
        F f6 = this.f17161a;
        while (true) {
            Intrinsics.checkNotNull(f6);
            long j13 = f6.f17118c - f6.f17117b;
            if (j12 < j13) {
                break;
            }
            j12 -= j13;
            f6 = f6.f17121f;
        }
        F f10 = f6;
        long j14 = j11;
        while (j14 > 0) {
            Intrinsics.checkNotNull(f10);
            F c2 = f10.c();
            int i10 = c2.f17117b + ((int) j12);
            c2.f17117b = i10;
            c2.f17118c = Math.min(i10 + ((int) j14), c2.f17118c);
            F f11 = out.f17161a;
            if (f11 == null) {
                c2.f17122g = c2;
                c2.f17121f = c2;
                out.f17161a = c2;
            } else {
                Intrinsics.checkNotNull(f11);
                F f12 = f11.f17122g;
                Intrinsics.checkNotNull(f12);
                f12.b(c2);
            }
            j14 -= c2.f17118c - c2.f17117b;
            f10 = f10.f17121f;
            j12 = 0;
        }
    }

    public final byte e(long j10) {
        AbstractC1011b.e(this.f17162b, j10, 1L);
        F f6 = this.f17161a;
        if (f6 == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        long j11 = this.f17162b;
        if (j11 - j10 < j10) {
            while (j11 > j10) {
                f6 = f6.f17122g;
                Intrinsics.checkNotNull(f6);
                j11 -= f6.f17118c - f6.f17117b;
            }
            Intrinsics.checkNotNull(f6);
            return f6.f17116a[(int) ((f6.f17117b + j10) - j11)];
        }
        long j12 = 0;
        while (true) {
            long j13 = (f6.f17118c - f6.f17117b) + j12;
            if (j13 > j10) {
                Intrinsics.checkNotNull(f6);
                return f6.f17116a[(int) ((f6.f17117b + j10) - j12)];
            }
            f6 = f6.f17121f;
            Intrinsics.checkNotNull(f6);
            j12 = j13;
        }
    }

    public final void e0(int i10) {
        F q5 = q(2);
        byte[] bArr = q5.f17116a;
        int i11 = q5.f17118c;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        q5.f17118c = i11 + 2;
        this.f17162b += 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1019j)) {
            return false;
        }
        long j10 = this.f17162b;
        C1019j c1019j = (C1019j) obj;
        if (j10 != c1019j.f17162b) {
            return false;
        }
        if (j10 == 0) {
            return true;
        }
        F f6 = this.f17161a;
        Intrinsics.checkNotNull(f6);
        F f10 = c1019j.f17161a;
        Intrinsics.checkNotNull(f10);
        int i10 = f6.f17117b;
        int i11 = f10.f17117b;
        long j11 = 0;
        while (j11 < this.f17162b) {
            long min = Math.min(f6.f17118c - i10, f10.f17118c - i11);
            long j12 = 0;
            while (j12 < min) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (f6.f17116a[i10] != f10.f17116a[i11]) {
                    return false;
                }
                j12++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == f6.f17118c) {
                f6 = f6.f17121f;
                Intrinsics.checkNotNull(f6);
                i10 = f6.f17117b;
            }
            if (i11 == f10.f17118c) {
                f10 = f10.f17121f;
                Intrinsics.checkNotNull(f10);
                i11 = f10.f17117b;
            }
            j11 += min;
        }
        return true;
    }

    public final long f(byte b7, long j10, long j11) {
        F f6;
        long j12 = 0;
        if (0 > j10 || j10 > j11) {
            StringBuilder sb2 = new StringBuilder("size=");
            sb2.append(this.f17162b);
            A.B.y(sb2, " fromIndex=", j10, " toIndex=");
            sb2.append(j11);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        long j13 = this.f17162b;
        if (j11 > j13) {
            j11 = j13;
        }
        if (j10 == j11 || (f6 = this.f17161a) == null) {
            return -1L;
        }
        if (j13 - j10 < j10) {
            while (j13 > j10) {
                f6 = f6.f17122g;
                Intrinsics.checkNotNull(f6);
                j13 -= f6.f17118c - f6.f17117b;
            }
            while (j13 < j11) {
                byte[] bArr = f6.f17116a;
                int min = (int) Math.min(f6.f17118c, (f6.f17117b + j11) - j13);
                for (int i10 = (int) ((f6.f17117b + j10) - j13); i10 < min; i10++) {
                    if (bArr[i10] == b7) {
                        return (i10 - f6.f17117b) + j13;
                    }
                }
                j13 += f6.f17118c - f6.f17117b;
                f6 = f6.f17121f;
                Intrinsics.checkNotNull(f6);
                j10 = j13;
            }
            return -1L;
        }
        while (true) {
            long j14 = (f6.f17118c - f6.f17117b) + j12;
            if (j14 > j10) {
                break;
            }
            f6 = f6.f17121f;
            Intrinsics.checkNotNull(f6);
            j12 = j14;
        }
        while (j12 < j11) {
            byte[] bArr2 = f6.f17116a;
            int min2 = (int) Math.min(f6.f17118c, (f6.f17117b + j11) - j12);
            for (int i11 = (int) ((f6.f17117b + j10) - j12); i11 < min2; i11++) {
                if (bArr2[i11] == b7) {
                    return (i11 - f6.f17117b) + j12;
                }
            }
            j12 += f6.f17118c - f6.f17117b;
            f6 = f6.f17121f;
            Intrinsics.checkNotNull(f6);
            j10 = j12;
        }
        return -1L;
    }

    @Override // Vl.InterfaceC1020k, Vl.I, java.io.Flushable
    public final void flush() {
    }

    public final long g(long j10, C1022m targetBytes) {
        Intrinsics.d(targetBytes, "targetBytes");
        long j11 = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "fromIndex < 0: ").toString());
        }
        F f6 = this.f17161a;
        if (f6 == null) {
            return -1L;
        }
        long j12 = this.f17162b;
        if (j12 - j10 < j10) {
            while (j12 > j10) {
                f6 = f6.f17122g;
                Intrinsics.checkNotNull(f6);
                j12 -= f6.f17118c - f6.f17117b;
            }
            if (targetBytes.c() == 2) {
                byte h6 = targetBytes.h(0);
                byte h10 = targetBytes.h(1);
                while (j12 < this.f17162b) {
                    byte[] bArr = f6.f17116a;
                    int i10 = f6.f17118c;
                    for (int i11 = (int) ((f6.f17117b + j10) - j12); i11 < i10; i11++) {
                        byte b7 = bArr[i11];
                        if (b7 == h6 || b7 == h10) {
                            return (i11 - f6.f17117b) + j12;
                        }
                    }
                    j12 += f6.f17118c - f6.f17117b;
                    f6 = f6.f17121f;
                    Intrinsics.checkNotNull(f6);
                    j10 = j12;
                }
            } else {
                byte[] g8 = targetBytes.g();
                while (j12 < this.f17162b) {
                    byte[] bArr2 = f6.f17116a;
                    int i12 = f6.f17118c;
                    for (int i13 = (int) ((f6.f17117b + j10) - j12); i13 < i12; i13++) {
                        byte b8 = bArr2[i13];
                        for (byte b10 : g8) {
                            if (b8 == b10) {
                                return (i13 - f6.f17117b) + j12;
                            }
                        }
                    }
                    j12 += f6.f17118c - f6.f17117b;
                    f6 = f6.f17121f;
                    Intrinsics.checkNotNull(f6);
                    j10 = j12;
                }
            }
            return -1L;
        }
        while (true) {
            long j13 = (f6.f17118c - f6.f17117b) + j11;
            if (j13 > j10) {
                break;
            }
            f6 = f6.f17121f;
            Intrinsics.checkNotNull(f6);
            j11 = j13;
        }
        if (targetBytes.c() == 2) {
            byte h11 = targetBytes.h(0);
            byte h12 = targetBytes.h(1);
            while (j11 < this.f17162b) {
                byte[] bArr3 = f6.f17116a;
                int i14 = f6.f17118c;
                for (int i15 = (int) ((f6.f17117b + j10) - j11); i15 < i14; i15++) {
                    byte b11 = bArr3[i15];
                    if (b11 == h11 || b11 == h12) {
                        return (i15 - f6.f17117b) + j11;
                    }
                }
                j11 += f6.f17118c - f6.f17117b;
                f6 = f6.f17121f;
                Intrinsics.checkNotNull(f6);
                j10 = j11;
            }
        } else {
            byte[] g9 = targetBytes.g();
            while (j11 < this.f17162b) {
                byte[] bArr4 = f6.f17116a;
                int i16 = f6.f17118c;
                for (int i17 = (int) ((f6.f17117b + j10) - j11); i17 < i16; i17++) {
                    byte b12 = bArr4[i17];
                    for (byte b13 : g9) {
                        if (b12 == b13) {
                            return (i17 - f6.f17117b) + j11;
                        }
                    }
                }
                j11 += f6.f17118c - f6.f17117b;
                f6 = f6.f17121f;
                Intrinsics.checkNotNull(f6);
                j10 = j11;
            }
        }
        return -1L;
    }

    public final void g0(int i10, int i11, String string) {
        char charAt;
        Intrinsics.d(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "beginIndex < 0: ").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(j0.f.g(i11, "endIndex < beginIndex: ", i10, " < ").toString());
        }
        if (i11 > string.length()) {
            StringBuilder l10 = j0.f.l(i11, "endIndex > string.length: ", " > ");
            l10.append(string.length());
            throw new IllegalArgumentException(l10.toString().toString());
        }
        while (i10 < i11) {
            char charAt2 = string.charAt(i10);
            if (charAt2 < 128) {
                F q5 = q(1);
                byte[] bArr = q5.f17116a;
                int i12 = q5.f17118c - i10;
                int min = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) charAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= min || (charAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) charAt;
                }
                int i14 = q5.f17118c;
                int i15 = (i12 + i10) - i14;
                q5.f17118c = i14 + i15;
                this.f17162b += i15;
            } else {
                if (charAt2 < 2048) {
                    F q10 = q(2);
                    byte[] bArr2 = q10.f17116a;
                    int i16 = q10.f17118c;
                    bArr2[i16] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((charAt2 & '?') | 128);
                    q10.f17118c = i16 + 2;
                    this.f17162b += 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    F q11 = q(3);
                    byte[] bArr3 = q11.f17116a;
                    int i17 = q11.f17118c;
                    bArr3[i17] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((charAt2 & '?') | 128);
                    q11.f17118c = i17 + 3;
                    this.f17162b += 3;
                } else {
                    int i18 = i10 + 1;
                    char charAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        v(63);
                        i10 = i18;
                    } else {
                        int i19 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        F q12 = q(4);
                        byte[] bArr4 = q12.f17116a;
                        int i20 = q12.f17118c;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        q12.f17118c = i20 + 4;
                        this.f17162b += 4;
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
    }

    public final boolean h(long j10, C1022m bytes, int i10) {
        Intrinsics.d(bytes, "bytes");
        if (i10 >= 0 && j10 >= 0 && i10 + j10 <= this.f17162b && i10 <= bytes.c()) {
            return i10 == 0 || Wl.a.a(this, bytes, j10, j10 + 1, i10) != -1;
        }
        return false;
    }

    public final int hashCode() {
        F f6 = this.f17161a;
        if (f6 == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = f6.f17118c;
            for (int i12 = f6.f17117b; i12 < i11; i12++) {
                i10 = (i10 * 31) + f6.f17116a[i12];
            }
            f6 = f6.f17121f;
            Intrinsics.checkNotNull(f6);
        } while (f6 != this.f17161a);
        return i10;
    }

    public final C1017h i(C1017h unsafeCursor) {
        Intrinsics.d(unsafeCursor, "unsafeCursor");
        byte[] bArr = Wl.a.f18098a;
        if (unsafeCursor == AbstractC1011b.f17137a) {
            unsafeCursor = new C1017h();
        }
        if (unsafeCursor.f17152a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.f17152a = this;
        unsafeCursor.f17153b = true;
        return unsafeCursor;
    }

    public final void i0(String string) {
        Intrinsics.d(string, "string");
        g0(0, string.length(), string);
    }

    @Override // Vl.InterfaceC1021l
    public final long i2(C1022m bytes) {
        Intrinsics.d(bytes, "bytes");
        byte[] bArr = Wl.a.f18098a;
        return Wl.a.a(this, bytes, 0L, Long.MAX_VALUE, bytes.c());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final byte[] j(long j10) {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount: ").toString());
        }
        if (this.f17162b < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    public final void j0(int i10) {
        if (i10 < 128) {
            v(i10);
            return;
        }
        if (i10 < 2048) {
            F q5 = q(2);
            byte[] bArr = q5.f17116a;
            int i11 = q5.f17118c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            q5.f17118c = i11 + 2;
            this.f17162b += 2;
            return;
        }
        if (55296 <= i10 && i10 < 57344) {
            v(63);
            return;
        }
        if (i10 < 65536) {
            F q10 = q(3);
            byte[] bArr2 = q10.f17116a;
            int i12 = q10.f17118c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            q10.f17118c = i12 + 3;
            this.f17162b += 3;
            return;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(AbstractC1011b.k(i10)));
        }
        F q11 = q(4);
        byte[] bArr3 = q11.f17116a;
        int i13 = q11.f17118c;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        q11.f17118c = i13 + 4;
        this.f17162b += 4;
    }

    public final short k() {
        short readShort = readShort();
        return (short) (((readShort & 255) << 8) | ((65280 & readShort) >>> 8));
    }

    @Override // Vl.InterfaceC1021l
    public final int k2(z options) {
        Intrinsics.d(options, "options");
        int d7 = Wl.a.d(this, options, false);
        if (d7 == -1) {
            return -1;
        }
        skip(options.f17197a[d7].c());
        return d7;
    }

    public final String l(long j10, Charset charset) {
        Intrinsics.d(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount: ").toString());
        }
        if (this.f17162b < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        F f6 = this.f17161a;
        Intrinsics.checkNotNull(f6);
        int i10 = f6.f17117b;
        if (i10 + j10 > f6.f17118c) {
            return new String(j(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(f6.f17116a, i10, i11, charset);
        int i12 = f6.f17117b + i11;
        f6.f17117b = i12;
        this.f17162b -= j10;
        if (i12 == f6.f17118c) {
            this.f17161a = f6.a();
            G.a(f6);
        }
        return str;
    }

    public final String m() {
        return l(this.f17162b, kotlin.text.a.f50919a);
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k m0(String str) {
        i0(str);
        return this;
    }

    @Override // Vl.InterfaceC1021l
    public final void n(long j10) {
        if (this.f17162b < j10) {
            throw new EOFException();
        }
    }

    public final boolean n1() {
        return this.f17162b == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2 A[EDGE_INSN: B:40:0x00a2->B:37:0x00a2 BREAK  A[LOOP:0: B:4:0x000c->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    @Override // Vl.InterfaceC1021l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long n2() {
        /*
            r15 = this;
            long r0 = r15.f17162b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La9
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            Vl.F r7 = r15.f17161a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            byte[] r8 = r7.f17116a
            int r9 = r7.f17117b
            int r10 = r7.f17118c
        L17:
            if (r9 >= r10) goto L8e
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L26
            r12 = 57
            if (r11 > r12) goto L26
            int r12 = r11 + (-48)
            goto L3b
        L26:
            r12 = 97
            if (r11 < r12) goto L31
            r12 = 102(0x66, float:1.43E-43)
            if (r11 > r12) goto L31
            int r12 = r11 + (-87)
            goto L3b
        L31:
            r12 = 65
            if (r11 < r12) goto L66
            r12 = 70
            if (r11 > r12) goto L66
            int r12 = r11 + (-55)
        L3b:
            r13 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r13 = r13 & r4
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11 = 4
            long r4 = r4 << r11
            long r11 = (long) r12
            long r4 = r4 | r11
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L4b:
            Vl.j r0 = new Vl.j
            r0.<init>()
            r0.T(r4)
            r0.v(r11)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.m()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L66:
            r6 = 1
            if (r1 == 0) goto L6a
            goto L8e
        L6a:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            int r2 = r11 >> 4
            r2 = r2 & 15
            char[] r3 = Wl.b.f18100a
            char r2 = r3[r2]
            r4 = r11 & 15
            char r3 = r3[r4]
            r4 = 2
            char[] r4 = new char[r4]
            r4[r0] = r2
            r4[r6] = r3
            java.lang.String r0 = new java.lang.String
            r0.<init>(r4)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L8e:
            if (r9 != r10) goto L9a
            Vl.F r8 = r7.a()
            r15.f17161a = r8
            Vl.G.a(r7)
            goto L9c
        L9a:
            r7.f17117b = r9
        L9c:
            if (r6 != 0) goto La2
            Vl.F r7 = r15.f17161a
            if (r7 != 0) goto Lc
        La2:
            long r2 = r15.f17162b
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.f17162b = r2
            return r4
        La9:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Vl.C1019j.n2():long");
    }

    public final int o() {
        int i10;
        int i11;
        int i12;
        if (this.f17162b == 0) {
            throw new EOFException();
        }
        byte e10 = e(0L);
        if ((e10 & 128) == 0) {
            i10 = e10 & Byte.MAX_VALUE;
            i12 = 0;
            i11 = 1;
        } else if ((e10 & 224) == 192) {
            i10 = e10 & 31;
            i11 = 2;
            i12 = 128;
        } else if ((e10 & 240) == 224) {
            i10 = e10 & 15;
            i11 = 3;
            i12 = 2048;
        } else {
            if ((e10 & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i10 = e10 & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (this.f17162b < j10) {
            StringBuilder l10 = j0.f.l(i11, "size < ", ": ");
            l10.append(this.f17162b);
            l10.append(" (to read code point prefixed 0x");
            char[] cArr = Wl.b.f18100a;
            l10.append(new String(new char[]{cArr[(e10 >> 4) & 15], cArr[e10 & 15]}));
            l10.append(')');
            throw new EOFException(l10.toString());
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte e11 = e(j11);
            if ((e11 & 192) != 128) {
                skip(j11);
                return 65533;
            }
            i10 = (i10 << 6) | (e11 & 63);
        }
        skip(j10);
        if (i10 <= 1114111 && ((55296 > i10 || i10 >= 57344) && i10 >= i12)) {
            return i10;
        }
        return 65533;
    }

    public final C1022m p(int i10) {
        if (i10 == 0) {
            return C1022m.f17163d;
        }
        AbstractC1011b.e(this.f17162b, 0L, i10);
        F f6 = this.f17161a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.checkNotNull(f6);
            int i14 = f6.f17118c;
            int i15 = f6.f17117b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            f6 = f6.f17121f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        F f10 = this.f17161a;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.checkNotNull(f10);
            bArr[i16] = f10.f17116a;
            i11 += f10.f17118c - f10.f17117b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = f10.f17117b;
            f10.f17119d = true;
            i16++;
            f10 = f10.f17121f;
        }
        return new H(bArr, iArr);
    }

    @Override // Vl.InterfaceC1021l
    public final E peek() {
        return AbstractC1011b.c(new B(this));
    }

    public final F q(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        F f6 = this.f17161a;
        if (f6 == null) {
            F b7 = G.b();
            this.f17161a = b7;
            b7.f17122g = b7;
            b7.f17121f = b7;
            return b7;
        }
        Intrinsics.checkNotNull(f6);
        F f10 = f6.f17122g;
        Intrinsics.checkNotNull(f10);
        if (f10.f17118c + i10 <= 8192 && f10.f17120e) {
            return f10;
        }
        F b8 = G.b();
        f10.b(b8);
        return b8;
    }

    @Override // Vl.InterfaceC1021l
    public final InputStream q2() {
        return new Ti.a(1, this);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        Intrinsics.d(sink, "sink");
        F f6 = this.f17161a;
        if (f6 == null) {
            return -1;
        }
        int min = Math.min(sink.remaining(), f6.f17118c - f6.f17117b);
        sink.put(f6.f17116a, f6.f17117b, min);
        int i10 = f6.f17117b + min;
        f6.f17117b = i10;
        this.f17162b -= min;
        if (i10 == f6.f17118c) {
            this.f17161a = f6.a();
            G.a(f6);
        }
        return min;
    }

    @Override // Vl.InterfaceC1021l
    public final byte readByte() {
        if (this.f17162b == 0) {
            throw new EOFException();
        }
        F f6 = this.f17161a;
        Intrinsics.checkNotNull(f6);
        int i10 = f6.f17117b;
        int i11 = f6.f17118c;
        int i12 = i10 + 1;
        byte b7 = f6.f17116a[i10];
        this.f17162b--;
        if (i12 != i11) {
            f6.f17117b = i12;
            return b7;
        }
        this.f17161a = f6.a();
        G.a(f6);
        return b7;
    }

    @Override // Vl.InterfaceC1021l
    public final void readFully(byte[] sink) {
        Intrinsics.d(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int read = read(sink, i10, sink.length - i10);
            if (read == -1) {
                throw new EOFException();
            }
            i10 += read;
        }
    }

    @Override // Vl.InterfaceC1021l
    public final int readInt() {
        if (this.f17162b < 4) {
            throw new EOFException();
        }
        F f6 = this.f17161a;
        Intrinsics.checkNotNull(f6);
        int i10 = f6.f17117b;
        int i11 = f6.f17118c;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = f6.f17116a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        this.f17162b -= 4;
        if (i14 != i11) {
            f6.f17117b = i14;
            return i15;
        }
        this.f17161a = f6.a();
        G.a(f6);
        return i15;
    }

    @Override // Vl.InterfaceC1021l
    public final long readLong() {
        if (this.f17162b < 8) {
            throw new EOFException();
        }
        F f6 = this.f17161a;
        Intrinsics.checkNotNull(f6);
        int i10 = f6.f17117b;
        int i11 = f6.f17118c;
        if (i11 - i10 < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = f6.f17116a;
        int i12 = i10 + 7;
        long j10 = ((bArr[i10] & 255) << 56) | ((bArr[i10 + 1] & 255) << 48) | ((bArr[i10 + 2] & 255) << 40) | ((bArr[i10 + 3] & 255) << 32) | ((bArr[i10 + 4] & 255) << 24) | ((bArr[i10 + 5] & 255) << 16) | ((bArr[i10 + 6] & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (bArr[i12] & 255);
        this.f17162b -= 8;
        if (i13 != i11) {
            f6.f17117b = i13;
            return j11;
        }
        this.f17161a = f6.a();
        G.a(f6);
        return j11;
    }

    @Override // Vl.InterfaceC1021l
    public final short readShort() {
        if (this.f17162b < 2) {
            throw new EOFException();
        }
        F f6 = this.f17161a;
        Intrinsics.checkNotNull(f6);
        int i10 = f6.f17117b;
        int i11 = f6.f17118c;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = f6.f17116a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        this.f17162b -= 2;
        if (i14 == i11) {
            this.f17161a = f6.a();
            G.a(f6);
        } else {
            f6.f17117b = i14;
        }
        return (short) i15;
    }

    @Override // Vl.InterfaceC1021l
    public final boolean request(long j10) {
        return this.f17162b >= j10;
    }

    @Override // Vl.InterfaceC1021l
    public final void skip(long j10) {
        while (j10 > 0) {
            F f6 = this.f17161a;
            if (f6 == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j10, f6.f17118c - f6.f17117b);
            long j11 = min;
            this.f17162b -= j11;
            j10 -= j11;
            int i10 = f6.f17117b + min;
            f6.f17117b = i10;
            if (i10 == f6.f17118c) {
                this.f17161a = f6.a();
                G.a(f6);
            }
        }
    }

    public final String toString() {
        long j10 = this.f17162b;
        if (j10 <= 2147483647L) {
            return p((int) j10).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f17162b).toString());
    }

    public final void u(C1022m byteString) {
        Intrinsics.d(byteString, "byteString");
        byteString.t(this, byteString.c());
    }

    @Override // Vl.InterfaceC1021l
    public final long u1(C1022m targetBytes) {
        Intrinsics.d(targetBytes, "targetBytes");
        return g(0L, targetBytes);
    }

    public final void v(int i10) {
        F q5 = q(1);
        byte[] bArr = q5.f17116a;
        int i11 = q5.f17118c;
        q5.f17118c = i11 + 1;
        bArr[i11] = (byte) i10;
        this.f17162b++;
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k write(byte[] bArr) {
        m3write(bArr);
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k writeByte(int i10) {
        v(i10);
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k writeInt(int i10) {
        X(i10);
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final /* bridge */ /* synthetic */ InterfaceC1020k writeShort(int i10) {
        e0(i10);
        return this;
    }

    @Override // Vl.InterfaceC1021l
    public final C1019j y() {
        return this;
    }

    @Override // Vl.InterfaceC1021l
    public final long y1(InterfaceC1020k interfaceC1020k) {
        long j10 = this.f17162b;
        if (j10 > 0) {
            interfaceC1020k.G1(this, j10);
        }
        return j10;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        Intrinsics.d(source, "source");
        int remaining = source.remaining();
        int i10 = remaining;
        while (i10 > 0) {
            F q5 = q(1);
            int min = Math.min(i10, 8192 - q5.f17118c);
            source.get(q5.f17116a, q5.f17118c, min);
            i10 -= min;
            q5.f17118c += min;
        }
        this.f17162b += remaining;
        return remaining;
    }

    /* renamed from: write, reason: collision with other method in class */
    public final void m3write(byte[] source) {
        Intrinsics.d(source, "source");
        write(source, 0, source.length);
    }

    public final int read(byte[] sink, int i10, int i11) {
        Intrinsics.d(sink, "sink");
        AbstractC1011b.e(sink.length, i10, i11);
        F f6 = this.f17161a;
        if (f6 == null) {
            return -1;
        }
        int min = Math.min(i11, f6.f17118c - f6.f17117b);
        byte[] bArr = f6.f17116a;
        int i12 = f6.f17117b;
        ArraysKt.t(i10, i12, i12 + min, bArr, sink);
        int i13 = f6.f17117b + min;
        f6.f17117b = i13;
        this.f17162b -= min;
        if (i13 == f6.f17118c) {
            this.f17161a = f6.a();
            G.a(f6);
        }
        return min;
    }

    public final void write(byte[] source, int i10, int i11) {
        Intrinsics.d(source, "source");
        long j10 = i11;
        AbstractC1011b.e(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            F q5 = q(1);
            int min = Math.min(i12 - i10, 8192 - q5.f17118c);
            int i13 = i10 + min;
            ArraysKt.t(q5.f17118c, i10, i13, source, q5.f17116a);
            q5.f17118c += min;
            i10 = i13;
        }
        this.f17162b += j10;
    }
}
