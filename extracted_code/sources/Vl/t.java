package Vl;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class t implements K {

    /* renamed from: a, reason: collision with root package name */
    public byte f17183a;

    /* renamed from: b, reason: collision with root package name */
    public final E f17184b;

    /* renamed from: c, reason: collision with root package name */
    public final Inflater f17185c;

    /* renamed from: d, reason: collision with root package name */
    public final u f17186d;

    /* renamed from: e, reason: collision with root package name */
    public final CRC32 f17187e;

    public t(K source) {
        Intrinsics.d(source, "source");
        E e10 = new E(source);
        this.f17184b = e10;
        Inflater inflater = new Inflater(true);
        this.f17185c = inflater;
        this.f17186d = new u(e10, inflater);
        this.f17187e = new CRC32();
    }

    public static void a(int i10, int i11, String str) {
        if (i11 == i10) {
            return;
        }
        StringBuilder o3 = j0.f.o(str, ": actual 0x");
        o3.append(StringsKt.M1(8, AbstractC1011b.k(i11)));
        o3.append(" != expected 0x");
        o3.append(StringsKt.M1(8, AbstractC1011b.k(i10)));
        throw new IOException(o3.toString());
    }

    @Override // Vl.K
    public final M B() {
        return this.f17184b.f17113a.B();
    }

    @Override // Vl.K
    public final long J1(C1019j sink, long j10) {
        t tVar = this;
        Intrinsics.d(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount < 0: ").toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        byte b7 = tVar.f17183a;
        CRC32 crc32 = tVar.f17187e;
        E e10 = tVar.f17184b;
        if (b7 == 0) {
            e10.n(10L);
            C1019j c1019j = e10.f17114b;
            byte e11 = c1019j.e(3L);
            boolean z5 = ((e11 >> 1) & 1) == 1;
            if (z5) {
                tVar.b(c1019j, 0L, 10L);
            }
            a(8075, e10.readShort(), "ID1ID2");
            e10.skip(8L);
            if (((e11 >> 2) & 1) == 1) {
                e10.n(2L);
                if (z5) {
                    b(c1019j, 0L, 2L);
                }
                long k10 = c1019j.k() & 65535;
                e10.n(k10);
                if (z5) {
                    b(c1019j, 0L, k10);
                }
                e10.skip(k10);
            }
            if (((e11 >> 3) & 1) == 1) {
                long a2 = e10.a((byte) 0, 0L, Long.MAX_VALUE);
                if (a2 == -1) {
                    throw new EOFException();
                }
                if (z5) {
                    b(c1019j, 0L, a2 + 1);
                }
                e10.skip(a2 + 1);
            }
            if (((e11 >> 4) & 1) == 1) {
                long a10 = e10.a((byte) 0, 0L, Long.MAX_VALUE);
                if (a10 == -1) {
                    throw new EOFException();
                }
                if (z5) {
                    tVar = this;
                    tVar.b(c1019j, 0L, a10 + 1);
                } else {
                    tVar = this;
                }
                e10.skip(a10 + 1);
            } else {
                tVar = this;
            }
            if (z5) {
                a(e10.d(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            tVar.f17183a = (byte) 1;
        }
        if (tVar.f17183a == 1) {
            long j11 = sink.f17162b;
            long J1 = tVar.f17186d.J1(sink, j10);
            if (J1 != -1) {
                tVar.b(sink, j11, J1);
                return J1;
            }
            tVar.f17183a = (byte) 2;
        }
        if (tVar.f17183a == 2) {
            a(e10.b(), (int) crc32.getValue(), "CRC");
            a(e10.b(), (int) tVar.f17185c.getBytesWritten(), "ISIZE");
            tVar.f17183a = (byte) 3;
            if (!e10.n1()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    public final void b(C1019j c1019j, long j10, long j11) {
        F f6 = c1019j.f17161a;
        Intrinsics.checkNotNull(f6);
        while (true) {
            int i10 = f6.f17118c;
            int i11 = f6.f17117b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= i10 - i11;
            f6 = f6.f17121f;
            Intrinsics.checkNotNull(f6);
        }
        while (j11 > 0) {
            int min = (int) Math.min(f6.f17118c - r6, j11);
            this.f17187e.update(f6.f17116a, (int) (f6.f17117b + j10), min);
            j11 -= min;
            f6 = f6.f17121f;
            Intrinsics.checkNotNull(f6);
            j10 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f17186d.close();
    }
}
