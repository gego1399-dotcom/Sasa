package Vl;

import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class D extends InputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f17112a;

    public D(E e10) {
        this.f17112a = e10;
    }

    @Override // java.io.InputStream
    public final int available() {
        E e10 = this.f17112a;
        if (e10.f17115c) {
            throw new IOException("closed");
        }
        return (int) Math.min(e10.f17114b.f17162b, Integer.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f17112a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        E e10 = this.f17112a;
        C1019j c1019j = e10.f17114b;
        if (e10.f17115c) {
            throw new IOException("closed");
        }
        if (c1019j.f17162b == 0 && e10.f17113a.J1(c1019j, 8192L) == -1) {
            return -1;
        }
        return c1019j.readByte() & 255;
    }

    public final String toString() {
        return this.f17112a + ".inputStream()";
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public final long transferTo(OutputStream out) {
        Intrinsics.d(out, "out");
        E e10 = this.f17112a;
        C1019j c1019j = e10.f17114b;
        if (e10.f17115c) {
            throw new IOException("closed");
        }
        long j10 = 0;
        long j11 = 0;
        while (true) {
            if (c1019j.f17162b == j10 && e10.f17113a.J1(c1019j, 8192L) == -1) {
                return j11;
            }
            long j12 = c1019j.f17162b;
            j11 += j12;
            AbstractC1011b.e(j12, 0L, j12);
            F f6 = c1019j.f17161a;
            while (j12 > j10) {
                Intrinsics.checkNotNull(f6);
                int min = (int) Math.min(j12, f6.f17118c - f6.f17117b);
                out.write(f6.f17116a, f6.f17117b, min);
                int i10 = f6.f17117b + min;
                f6.f17117b = i10;
                long j13 = min;
                c1019j.f17162b -= j13;
                j12 -= j13;
                if (i10 == f6.f17118c) {
                    F a2 = f6.a();
                    c1019j.f17161a = a2;
                    G.a(f6);
                    f6 = a2;
                }
                j10 = 0;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] data, int i10, int i11) {
        Intrinsics.d(data, "data");
        E e10 = this.f17112a;
        C1019j c1019j = e10.f17114b;
        if (!e10.f17115c) {
            AbstractC1011b.e(data.length, i10, i11);
            if (c1019j.f17162b == 0 && e10.f17113a.J1(c1019j, 8192L) == -1) {
                return -1;
            }
            return c1019j.read(data, i10, i11);
        }
        throw new IOException("closed");
    }
}
