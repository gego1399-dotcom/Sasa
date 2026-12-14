package Vl;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class u implements K {

    /* renamed from: a, reason: collision with root package name */
    public final E f17188a;

    /* renamed from: b, reason: collision with root package name */
    public final Inflater f17189b;

    /* renamed from: c, reason: collision with root package name */
    public int f17190c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17191d;

    public u(E e10, Inflater inflater) {
        this.f17188a = e10;
        this.f17189b = inflater;
    }

    @Override // Vl.K
    public final M B() {
        return this.f17188a.f17113a.B();
    }

    @Override // Vl.K
    public final long J1(C1019j sink, long j10) {
        Intrinsics.d(sink, "sink");
        do {
            long a2 = a(sink, j10);
            if (a2 > 0) {
                return a2;
            }
            Inflater inflater = this.f17189b;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f17188a.n1());
        throw new EOFException("source exhausted prematurely");
    }

    public final long a(C1019j sink, long j10) {
        Inflater inflater = this.f17189b;
        Intrinsics.d(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount < 0: ").toString());
        }
        if (this.f17191d) {
            throw new IllegalStateException("closed");
        }
        if (j10 != 0) {
            try {
                F q5 = sink.q(1);
                int min = (int) Math.min(j10, 8192 - q5.f17118c);
                boolean needsInput = inflater.needsInput();
                E e10 = this.f17188a;
                if (needsInput && !e10.n1()) {
                    F f6 = e10.f17114b.f17161a;
                    Intrinsics.checkNotNull(f6);
                    int i10 = f6.f17118c;
                    int i11 = f6.f17117b;
                    int i12 = i10 - i11;
                    this.f17190c = i12;
                    inflater.setInput(f6.f17116a, i11, i12);
                }
                int inflate = inflater.inflate(q5.f17116a, q5.f17118c, min);
                int i13 = this.f17190c;
                if (i13 != 0) {
                    int remaining = i13 - inflater.getRemaining();
                    this.f17190c -= remaining;
                    e10.skip(remaining);
                }
                if (inflate > 0) {
                    q5.f17118c += inflate;
                    long j11 = inflate;
                    sink.f17162b += j11;
                    return j11;
                }
                if (q5.f17117b == q5.f17118c) {
                    sink.f17161a = q5.a();
                    G.a(q5);
                }
            } catch (DataFormatException e11) {
                throw new IOException(e11);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f17191d) {
            return;
        }
        this.f17189b.end();
        this.f17191d = true;
        this.f17188a.close();
    }
}
