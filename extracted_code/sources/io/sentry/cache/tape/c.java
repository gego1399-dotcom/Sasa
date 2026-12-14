package io.sentry.cache.tape;

import Ak.A;
import Sh.s;
import java.nio.channels.FileChannel;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: a, reason: collision with root package name */
    public final h f49029a;

    /* renamed from: b, reason: collision with root package name */
    public final s f49030b = new s();

    /* renamed from: c, reason: collision with root package name */
    public final d f49031c;

    public c(h hVar, d dVar) {
        this.f49029a = hVar;
        this.f49031c = dVar;
    }

    @Override // io.sentry.cache.tape.e
    public final void c0(int i10) {
        this.f49029a.L0(i10);
    }

    @Override // io.sentry.cache.tape.e
    public final void clear() {
        this.f49029a.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f49029a.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3, types: [long] */
    /* JADX WARN: Type inference failed for: r28v4 */
    @Override // io.sentry.cache.tape.e
    public final void f(Comparable comparable) {
        long j10;
        boolean z5;
        long j11;
        long j12;
        long j13;
        long j14;
        s sVar = this.f49030b;
        sVar.reset();
        this.f49031c.i(comparable, sVar);
        byte[] b7 = sVar.b();
        int size = sVar.size();
        h hVar = this.f49029a;
        hVar.getClass();
        byte[] bArr = hVar.f49046g;
        if (b7 == null) {
            throw new NullPointerException("data == null");
        }
        if (size < 0 || size > b7.length) {
            throw new IndexOutOfBoundsException();
        }
        if (hVar.f49050k) {
            throw new IllegalStateException("closed");
        }
        int i10 = hVar.f49048i;
        if (i10 != -1 && hVar.f49043d == i10) {
            hVar.L0(1);
        }
        long j15 = size + 4;
        long j16 = hVar.f49042c;
        long j17 = 32;
        if (hVar.f49043d == 0) {
            z5 = 1;
            j10 = 4;
            j11 = 32;
        } else {
            f fVar = hVar.f49045f;
            long j18 = fVar.f49033a;
            int i11 = fVar.f49034b;
            j10 = 4;
            long j19 = hVar.f49044e.f49033a;
            if (j18 >= j19) {
                j11 = (j18 - j19) + 4 + i11 + 32;
                z5 = 1;
            } else {
                z5 = 1;
                j11 = (((j18 + 4) + i11) + j16) - j19;
            }
        }
        long j20 = j16 - j11;
        if (j20 < j15) {
            do {
                j20 += j16;
                j16 <<= z5;
            } while (j20 < j15);
            hVar.f49040a.setLength(j16);
            hVar.f49040a.getChannel().force(z5);
            long R02 = hVar.R0(hVar.f49045f.f49033a + j10 + r4.f49034b);
            if (R02 <= hVar.f49044e.f49033a) {
                FileChannel channel = hVar.f49040a.getChannel();
                channel.position(hVar.f49042c);
                j12 = R02 - 32;
                if (channel.transferTo(32L, j12, channel) != j12) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            } else {
                j12 = 0;
            }
            long j21 = hVar.f49045f.f49033a;
            long j22 = hVar.f49044e.f49033a;
            if (j21 < j22) {
                j14 = 0;
                long j23 = (hVar.f49042c + j21) - 32;
                j13 = j16;
                hVar.S0(hVar.f49043d, j13, j22, j23);
                hVar.f49045f = new f(j23, hVar.f49045f.f49034b);
            } else {
                j13 = j16;
                j14 = 0;
                hVar.S0(hVar.f49043d, j13, j22, j21);
            }
            hVar.f49042c = j13;
            long j24 = 32;
            long j25 = j12;
            while (j25 > j14) {
                int min = (int) Math.min(j25, 4096);
                hVar.P0(min, j24, h.f49039l);
                long j26 = min;
                j25 -= j26;
                j24 += j26;
            }
        }
        boolean z6 = hVar.f49043d == 0;
        if (!z6) {
            j17 = hVar.R0(hVar.f49045f.f49033a + j10 + r4.f49034b);
        }
        long j27 = j17;
        f fVar2 = new f(j27, size);
        h.V0(0, size, bArr);
        hVar.P0(4, j27, bArr);
        hVar.P0(size, j27 + j10, b7);
        hVar.S0(hVar.f49043d + 1, hVar.f49042c, z6 ? j27 : hVar.f49044e.f49033a, j27);
        hVar.f49045f = fVar2;
        hVar.f49043d++;
        hVar.f49047h++;
        if (z6) {
            hVar.f49044e = fVar2;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        h hVar = this.f49029a;
        hVar.getClass();
        return new A(this, new g(hVar));
    }

    @Override // io.sentry.cache.tape.e
    public final int size() {
        return this.f49029a.f49043d;
    }

    public final String toString() {
        return "FileObjectQueue{queueFile=" + this.f49029a + '}';
    }

    @Override // io.sentry.cache.tape.e
    public final void x0() {
        h hVar = this.f49029a;
        if (hVar.f49049j) {
            return;
        }
        hVar.f49040a.getChannel().force(false);
    }
}
