package pl;

import A.B;
import Rh.C;
import java.io.EOFException;
import java.io.Flushable;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pl.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4601a implements InterfaceC4609i, AutoCloseable, Flushable {

    /* renamed from: a, reason: collision with root package name */
    public C4607g f54032a;

    /* renamed from: b, reason: collision with root package name */
    public C4607g f54033b;

    /* renamed from: c, reason: collision with root package name */
    public long f54034c;

    @Override // pl.InterfaceC4604d
    public final long U0(C4601a c4601a, long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(B.l("byteCount (", j10, ") < 0").toString());
        }
        long j11 = this.f54034c;
        if (j11 == 0) {
            return -1L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        c4601a.i(this, j10);
        return j10;
    }

    public final int a(int i10, int i11, byte[] bArr) {
        AbstractC4611k.a(bArr.length, i10, i11);
        C4607g c4607g = this.f54032a;
        if (c4607g == null) {
            return -1;
        }
        int min = Math.min(i11 - i10, c4607g.b());
        int i12 = (i10 + min) - i10;
        byte[] bArr2 = c4607g.f54047a;
        int i13 = c4607g.f54048b;
        ArraysKt.t(i10, i13, i13 + i12, bArr2, bArr);
        c4607g.f54048b += i12;
        this.f54034c -= min;
        if (AbstractC4611k.c(c4607g)) {
            c();
        }
        return min;
    }

    public final void b(C4601a sink, long j10) {
        Intrinsics.d(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(B.l("byteCount (", j10, ") < 0").toString());
        }
        long j11 = this.f54034c;
        if (j11 >= j10) {
            sink.i(this, j10);
        } else {
            sink.i(this, j11);
            throw new EOFException(C.l(this.f54034c, " bytes were written.", j0.f.n("Buffer exhausted before writing ", j10, " bytes. Only ")));
        }
    }

    public final void c() {
        C4607g c4607g = this.f54032a;
        Intrinsics.checkNotNull(c4607g);
        C4607g c4607g2 = c4607g.f54052f;
        this.f54032a = c4607g2;
        if (c4607g2 == null) {
            this.f54033b = null;
        } else {
            c4607g2.f54053g = null;
        }
        c4607g.f54052f = null;
        AbstractC4608h.a(c4607g);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    public final /* synthetic */ void d() {
        C4607g c4607g = this.f54033b;
        Intrinsics.checkNotNull(c4607g);
        C4607g c4607g2 = c4607g.f54053g;
        this.f54033b = c4607g2;
        if (c4607g2 == null) {
            this.f54032a = null;
        } else {
            c4607g2.f54052f = null;
        }
        c4607g.f54053g = null;
        AbstractC4608h.a(c4607g);
    }

    public final long e(InterfaceC4604d source) {
        Intrinsics.d(source, "source");
        long j10 = 0;
        while (true) {
            long U02 = source.U0(this, 8192L);
            if (U02 == -1) {
                return j10;
            }
            j10 += U02;
        }
    }

    public final long f(C4601a sink) {
        Intrinsics.d(sink, "sink");
        long j10 = this.f54034c;
        if (j10 > 0) {
            sink.i(this, j10);
        }
        return j10;
    }

    @Override // java.io.Flushable
    public final void flush() {
    }

    public final /* synthetic */ C4607g g(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException(C.j(i10, "unexpected capacity (", "), should be in range [1, 8192]").toString());
        }
        C4607g c4607g = this.f54033b;
        if (c4607g == null) {
            C4607g b7 = AbstractC4608h.b();
            this.f54032a = b7;
            this.f54033b = b7;
            return b7;
        }
        Intrinsics.checkNotNull(c4607g);
        if (c4607g.f54049c + i10 <= 8192 && c4607g.f54051e) {
            return c4607g;
        }
        C4607g b8 = AbstractC4608h.b();
        c4607g.e(b8);
        this.f54033b = b8;
        return b8;
    }

    public final void h(int i10, byte[] source) {
        Intrinsics.d(source, "source");
        int i11 = 0;
        AbstractC4611k.a(source.length, 0, i10);
        while (i11 < i10) {
            C4607g g8 = g(1);
            int min = Math.min(i10 - i11, g8.a()) + i11;
            ArraysKt.t(g8.f54049c, i11, min, source, g8.f54047a);
            g8.f54049c = (min - i11) + g8.f54049c;
            i11 = min;
        }
        this.f54034c += i10;
    }

    public final void i(C4601a c4601a, long j10) {
        C4607g b7;
        if (c4601a == this) {
            throw new IllegalArgumentException("source == this");
        }
        long j11 = c4601a.f54034c;
        if (0 > j11 || j11 < j10 || j10 < 0) {
            throw new IllegalArgumentException(C.l(j11, "))", j0.f.n("offset (0) and byteCount (", j10, ") are not within the range [0..size(")));
        }
        while (j10 > 0) {
            Intrinsics.checkNotNull(c4601a.f54032a);
            int i10 = 0;
            if (j10 < r0.b()) {
                C4607g c4607g = this.f54033b;
                if (c4607g != null && c4607g.f54051e) {
                    long j12 = c4607g.f54049c + j10;
                    AbstractC4611k abstractC4611k = c4607g.f54050d;
                    if (j12 - ((abstractC4611k == null || ((C4606f) abstractC4611k).f54046b <= 0) ? c4607g.f54048b : 0) <= 8192) {
                        C4607g c4607g2 = c4601a.f54032a;
                        Intrinsics.checkNotNull(c4607g2);
                        c4607g2.g(c4607g, (int) j10);
                        c4601a.f54034c -= j10;
                        this.f54034c += j10;
                        return;
                    }
                }
                C4607g c4607g3 = c4601a.f54032a;
                Intrinsics.checkNotNull(c4607g3);
                int i11 = (int) j10;
                if (i11 <= 0) {
                    c4607g3.getClass();
                } else if (i11 <= c4607g3.f54049c - c4607g3.f54048b) {
                    if (i11 >= 1024) {
                        b7 = c4607g3.f();
                    } else {
                        b7 = AbstractC4608h.b();
                        byte[] bArr = c4607g3.f54047a;
                        byte[] bArr2 = b7.f54047a;
                        int i12 = c4607g3.f54048b;
                        ArraysKt.t(0, i12, i12 + i11, bArr, bArr2);
                    }
                    b7.f54049c = b7.f54048b + i11;
                    c4607g3.f54048b += i11;
                    C4607g c4607g4 = c4607g3.f54053g;
                    if (c4607g4 != null) {
                        Intrinsics.checkNotNull(c4607g4);
                        c4607g4.e(b7);
                    } else {
                        b7.f54052f = c4607g3;
                        c4607g3.f54053g = b7;
                    }
                    c4601a.f54032a = b7;
                }
                throw new IllegalArgumentException("byteCount out of range");
            }
            C4607g c4607g5 = c4601a.f54032a;
            Intrinsics.checkNotNull(c4607g5);
            long b8 = c4607g5.b();
            C4607g d7 = c4607g5.d();
            c4601a.f54032a = d7;
            if (d7 == null) {
                c4601a.f54033b = null;
            }
            if (this.f54032a == null) {
                this.f54032a = c4607g5;
                this.f54033b = c4607g5;
            } else {
                C4607g c4607g6 = this.f54033b;
                Intrinsics.checkNotNull(c4607g6);
                c4607g6.e(c4607g5);
                C4607g c4607g7 = c4607g5.f54053g;
                if (c4607g7 == null) {
                    throw new IllegalStateException("cannot compact");
                }
                Intrinsics.checkNotNull(c4607g7);
                if (c4607g7.f54051e) {
                    int i13 = c4607g5.f54049c - c4607g5.f54048b;
                    C4607g c4607g8 = c4607g5.f54053g;
                    Intrinsics.checkNotNull(c4607g8);
                    int i14 = 8192 - c4607g8.f54049c;
                    C4607g c4607g9 = c4607g5.f54053g;
                    Intrinsics.checkNotNull(c4607g9);
                    AbstractC4611k abstractC4611k2 = c4607g9.f54050d;
                    if (abstractC4611k2 == null || ((C4606f) abstractC4611k2).f54046b <= 0) {
                        C4607g c4607g10 = c4607g5.f54053g;
                        Intrinsics.checkNotNull(c4607g10);
                        i10 = c4607g10.f54048b;
                    }
                    if (i13 <= i14 + i10) {
                        C4607g c4607g11 = c4607g5.f54053g;
                        Intrinsics.checkNotNull(c4607g11);
                        c4607g5.g(c4607g11, i13);
                        if (c4607g5.d() != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        AbstractC4608h.a(c4607g5);
                        c4607g5 = c4607g11;
                    }
                }
                this.f54033b = c4607g5;
                Intrinsics.checkNotNull(c4607g5);
                if (c4607g5.f54053g == null) {
                    this.f54032a = this.f54033b;
                }
            }
            c4601a.f54034c -= b8;
            this.f54034c += b8;
            j10 -= b8;
        }
    }

    public final void j(byte b7) {
        C4607g g8 = g(1);
        byte[] bArr = g8.f54047a;
        int i10 = g8.f54049c;
        g8.f54049c = i10 + 1;
        bArr[i10] = b7;
        this.f54034c++;
    }

    @Override // pl.InterfaceC4609i
    public final void n(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(B.k(j10, "byteCount: ").toString());
        }
        if (this.f54034c >= j10) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.f54034c + ", required: " + j10 + ')');
    }

    @Override // pl.InterfaceC4609i
    public final boolean n1() {
        return this.f54034c == 0;
    }

    @Override // pl.InterfaceC4609i
    public final C4605e peek() {
        return new C4605e(new C4603c(this));
    }

    @Override // pl.InterfaceC4609i
    public final byte readByte() {
        C4607g c4607g = this.f54032a;
        if (c4607g == null) {
            throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.f54034c + ", required: 1)");
        }
        int b7 = c4607g.b();
        if (b7 == 0) {
            c();
            return readByte();
        }
        byte[] bArr = c4607g.f54047a;
        int i10 = c4607g.f54048b;
        c4607g.f54048b = i10 + 1;
        byte b8 = bArr[i10];
        this.f54034c--;
        if (b7 == 1) {
            c();
        }
        return b8;
    }

    @Override // pl.InterfaceC4609i
    public final boolean request(long j10) {
        if (j10 >= 0) {
            return this.f54034c >= j10;
        }
        throw new IllegalArgumentException(B.l("byteCount: ", j10, " < 0").toString());
    }

    public final void skip(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(B.l("byteCount (", j10, ") < 0").toString());
        }
        long j11 = j10;
        while (j11 > 0) {
            C4607g c4607g = this.f54032a;
            if (c4607g == null) {
                throw new EOFException(B.l("Buffer exhausted before skipping ", j10, " bytes."));
            }
            int min = (int) Math.min(j11, c4607g.f54049c - c4607g.f54048b);
            long j12 = min;
            this.f54034c -= j12;
            j11 -= j12;
            int i10 = c4607g.f54048b + min;
            c4607g.f54048b = i10;
            if (i10 == c4607g.f54049c) {
                c();
            }
        }
    }

    public final String toString() {
        long j10 = this.f54034c;
        if (j10 == 0) {
            return "Buffer(size=0)";
        }
        long j11 = 64;
        int min = (int) Math.min(j11, j10);
        StringBuilder sb2 = new StringBuilder((min * 2) + (this.f54034c > j11 ? 1 : 0));
        int i10 = 0;
        for (C4607g c4607g = this.f54032a; c4607g != null; c4607g = c4607g.f54052f) {
            int i11 = 0;
            while (i10 < min && i11 < c4607g.b()) {
                int i12 = i11 + 1;
                byte c2 = c4607g.c(i11);
                i10++;
                char[] cArr = AbstractC4611k.f54061a;
                sb2.append(cArr[(c2 >> 4) & 15]);
                sb2.append(cArr[c2 & 15]);
                i11 = i12;
            }
        }
        if (this.f54034c > j11) {
            sb2.append((char) 8230);
        }
        return "Buffer(size=" + this.f54034c + " hex=" + ((Object) sb2) + ')';
    }

    @Override // pl.InterfaceC4609i
    public final C4601a y() {
        return this;
    }
}
