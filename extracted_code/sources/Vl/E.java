package Vl;

import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class E implements InterfaceC1021l {

    /* renamed from: a, reason: collision with root package name */
    public final K f17113a;

    /* renamed from: b, reason: collision with root package name */
    public final C1019j f17114b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17115c;

    public E(K source) {
        Intrinsics.d(source, "source");
        this.f17113a = source;
        this.f17114b = new C1019j();
    }

    @Override // Vl.K
    public final M B() {
        return this.f17113a.B();
    }

    @Override // Vl.InterfaceC1021l
    public final String D0() {
        return a0(Long.MAX_VALUE);
    }

    @Override // Vl.InterfaceC1021l
    public final boolean H0(long j10, C1022m bytes) {
        Intrinsics.d(bytes, "bytes");
        int c2 = bytes.c();
        if (this.f17115c) {
            throw new IllegalStateException("closed");
        }
        if (c2 >= 0 && c2 <= bytes.c()) {
            return c2 == 0 || Wl.j.a(this, bytes, c2, 1L) != -1;
        }
        return false;
    }

    @Override // Vl.InterfaceC1021l
    public final String H1(Charset charset) {
        K k10 = this.f17113a;
        C1019j c1019j = this.f17114b;
        c1019j.S(k10);
        return c1019j.l(c1019j.f17162b, charset);
    }

    @Override // Vl.K
    public final long J1(C1019j sink, long j10) {
        Intrinsics.d(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount < 0: ").toString());
        }
        if (this.f17115c) {
            throw new IllegalStateException("closed");
        }
        C1019j c1019j = this.f17114b;
        if (c1019j.f17162b == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.f17113a.J1(c1019j, 8192L) == -1) {
                return -1L;
            }
        }
        return c1019j.J1(sink, Math.min(j10, c1019j.f17162b));
    }

    @Override // Vl.InterfaceC1021l
    public final C1022m X0(long j10) {
        n(j10);
        return this.f17114b.X0(j10);
    }

    @Override // Vl.InterfaceC1021l
    public final void Y0(C1019j c1019j, long j10) {
        C1019j c1019j2 = this.f17114b;
        try {
            n(j10);
            c1019j2.Y0(c1019j, j10);
        } catch (EOFException e10) {
            c1019j.S(c1019j2);
            throw e10;
        }
    }

    public final long a(byte b7, long j10, long j11) {
        if (this.f17115c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j11) {
            throw new IllegalArgumentException(A.B.k(j11, "fromIndex=0 toIndex=").toString());
        }
        long j12 = 0;
        while (j12 < j11) {
            C1019j c1019j = this.f17114b;
            byte b8 = b7;
            long j13 = j11;
            long f6 = c1019j.f(b8, j12, j13);
            if (f6 == -1) {
                long j14 = c1019j.f17162b;
                if (j14 >= j13 || this.f17113a.J1(c1019j, 8192L) == -1) {
                    break;
                }
                j12 = Math.max(j12, j14);
                b7 = b8;
                j11 = j13;
            } else {
                return f6;
            }
        }
        return -1L;
    }

    @Override // Vl.InterfaceC1021l
    public final String a0(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "limit < 0: ").toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long a2 = a((byte) 10, 0L, j11);
        C1019j c1019j = this.f17114b;
        if (a2 != -1) {
            return Wl.a.c(c1019j, a2);
        }
        if (j11 < Long.MAX_VALUE && request(j11) && c1019j.e(j11 - 1) == 13 && request(j11 + 1) && c1019j.e(j11) == 10) {
            return Wl.a.c(c1019j, j11);
        }
        C1019j c1019j2 = new C1019j();
        c1019j.d(c1019j2, 0L, Math.min(32, c1019j.f17162b));
        throw new EOFException("\\n not found: limit=" + Math.min(c1019j.f17162b, j10) + " content=" + c1019j2.X0(c1019j2.f17162b).d() + (char) 8230);
    }

    public final int b() {
        n(4L);
        int readInt = this.f17114b.readInt();
        return ((readInt & 255) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    public final long c() {
        n(8L);
        long readLong = this.f17114b.readLong();
        return ((readLong & 255) << 56) | (((-72057594037927936L) & readLong) >>> 56) | ((71776119061217280L & readLong) >>> 40) | ((280375465082880L & readLong) >>> 24) | ((1095216660480L & readLong) >>> 8) | ((DefaultColors.PRIMARY & readLong) << 8) | ((16711680 & readLong) << 24) | ((65280 & readLong) << 40);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f17115c) {
            return;
        }
        this.f17115c = true;
        this.f17113a.close();
        this.f17114b.a();
    }

    public final short d() {
        n(2L);
        return this.f17114b.k();
    }

    public final String e(long j10) {
        n(j10);
        C1019j c1019j = this.f17114b;
        c1019j.getClass();
        return c1019j.l(j10, kotlin.text.a.f50919a);
    }

    @Override // Vl.InterfaceC1021l
    public final long i2(C1022m bytes) {
        Intrinsics.d(bytes, "bytes");
        return Wl.j.b(this, bytes);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f17115c;
    }

    @Override // Vl.InterfaceC1021l
    public final int k2(z options) {
        Intrinsics.d(options, "options");
        if (this.f17115c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            C1019j c1019j = this.f17114b;
            int d7 = Wl.a.d(c1019j, options, true);
            if (d7 != -2) {
                if (d7 != -1) {
                    c1019j.skip(options.f17197a[d7].c());
                    return d7;
                }
            } else if (this.f17113a.J1(c1019j, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // Vl.InterfaceC1021l
    public final void n(long j10) {
        if (!request(j10)) {
            throw new EOFException();
        }
    }

    public final boolean n1() {
        if (this.f17115c) {
            throw new IllegalStateException("closed");
        }
        C1019j c1019j = this.f17114b;
        return c1019j.n1() && this.f17113a.J1(c1019j, 8192L) == -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        androidx.room.I.P(16);
        r1 = java.lang.Integer.toString(r2, 16);
        kotlin.jvm.internal.Intrinsics.c(r1, "toString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r1));
     */
    @Override // Vl.InterfaceC1021l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long n2() {
        /*
            r6 = this;
            r0 = 1
            r6.n(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r6.request(r2)
            Vl.j r3 = r6.f17114b
            if (r2 == 0) goto L4e
            long r4 = (long) r0
            byte r2 = r3.e(r4)
            r4 = 48
            if (r2 < r4) goto L1e
            r4 = 57
            if (r2 <= r4) goto L2f
        L1e:
            r4 = 97
            if (r2 < r4) goto L26
            r4 = 102(0x66, float:1.43E-43)
            if (r2 <= r4) goto L2f
        L26:
            r4 = 65
            if (r2 < r4) goto L31
            r4 = 70
            if (r2 <= r4) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L6
        L31:
            if (r0 == 0) goto L34
            goto L4e
        L34:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r1 = 16
            androidx.room.I.P(r1)
            java.lang.String r1 = java.lang.Integer.toString(r2, r1)
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.c(r1, r2)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L4e:
            long r0 = r3.n2()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Vl.E.n2():long");
    }

    @Override // Vl.InterfaceC1021l
    public final E peek() {
        return AbstractC1011b.c(new B(this));
    }

    @Override // Vl.InterfaceC1021l
    public final InputStream q2() {
        return new D(this);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        Intrinsics.d(sink, "sink");
        C1019j c1019j = this.f17114b;
        if (c1019j.f17162b == 0 && this.f17113a.J1(c1019j, 8192L) == -1) {
            return -1;
        }
        return c1019j.read(sink);
    }

    @Override // Vl.InterfaceC1021l
    public final byte readByte() {
        n(1L);
        return this.f17114b.readByte();
    }

    @Override // Vl.InterfaceC1021l
    public final void readFully(byte[] sink) {
        C1019j c1019j = this.f17114b;
        Intrinsics.d(sink, "sink");
        try {
            n(sink.length);
            c1019j.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (true) {
                long j10 = c1019j.f17162b;
                if (j10 <= 0) {
                    throw e10;
                }
                int read = c1019j.read(sink, i10, (int) j10);
                if (read == -1) {
                    throw new AssertionError();
                }
                i10 += read;
            }
        }
    }

    @Override // Vl.InterfaceC1021l
    public final int readInt() {
        n(4L);
        return this.f17114b.readInt();
    }

    @Override // Vl.InterfaceC1021l
    public final long readLong() {
        n(8L);
        return this.f17114b.readLong();
    }

    @Override // Vl.InterfaceC1021l
    public final short readShort() {
        n(2L);
        return this.f17114b.readShort();
    }

    @Override // Vl.InterfaceC1021l
    public final boolean request(long j10) {
        C1019j c1019j;
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount < 0: ").toString());
        }
        if (this.f17115c) {
            throw new IllegalStateException("closed");
        }
        do {
            c1019j = this.f17114b;
            if (c1019j.f17162b >= j10) {
                return true;
            }
        } while (this.f17113a.J1(c1019j, 8192L) != -1);
        return false;
    }

    @Override // Vl.InterfaceC1021l
    public final void skip(long j10) {
        if (this.f17115c) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            C1019j c1019j = this.f17114b;
            if (c1019j.f17162b == 0 && this.f17113a.J1(c1019j, 8192L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j10, c1019j.f17162b);
            c1019j.skip(min);
            j10 -= min;
        }
    }

    public final String toString() {
        return "buffer(" + this.f17113a + ')';
    }

    @Override // Vl.InterfaceC1021l
    public final long u1(C1022m targetBytes) {
        Intrinsics.d(targetBytes, "targetBytes");
        if (this.f17115c) {
            throw new IllegalStateException("closed");
        }
        long j10 = 0;
        while (true) {
            C1019j c1019j = this.f17114b;
            long g8 = c1019j.g(j10, targetBytes);
            if (g8 != -1) {
                return g8;
            }
            long j11 = c1019j.f17162b;
            if (this.f17113a.J1(c1019j, 8192L) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, j11);
        }
    }

    @Override // Vl.InterfaceC1021l
    public final C1019j y() {
        return this.f17114b;
    }

    @Override // Vl.InterfaceC1021l
    public final long y1(InterfaceC1020k interfaceC1020k) {
        C1019j c1019j;
        long j10 = 0;
        while (true) {
            K k10 = this.f17113a;
            c1019j = this.f17114b;
            if (k10.J1(c1019j, 8192L) == -1) {
                break;
            }
            long c2 = c1019j.c();
            if (c2 > 0) {
                j10 += c2;
                interfaceC1020k.G1(c1019j, c2);
            }
        }
        long j11 = c1019j.f17162b;
        if (j11 <= 0) {
            return j10;
        }
        long j12 = j10 + j11;
        interfaceC1020k.G1(c1019j, j11);
        return j12;
    }
}
