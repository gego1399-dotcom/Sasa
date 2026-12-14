package Vl;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Vl.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1023n implements K {

    /* renamed from: a, reason: collision with root package name */
    public final v f17167a;

    /* renamed from: b, reason: collision with root package name */
    public long f17168b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17169c;

    public C1023n(v vVar, long j10) {
        this.f17167a = vVar;
        this.f17168b = j10;
    }

    @Override // Vl.K
    public final M B() {
        return M.f17128d;
    }

    @Override // Vl.K
    public final long J1(C1019j sink, long j10) {
        long j11;
        long j12;
        int i10;
        Intrinsics.d(sink, "sink");
        if (this.f17169c) {
            throw new IllegalStateException("closed");
        }
        v vVar = this.f17167a;
        long j13 = this.f17168b;
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "byteCount < 0: ").toString());
        }
        long j14 = j10 + j13;
        long j15 = j13;
        while (true) {
            if (j15 >= j14) {
                j11 = -1;
                break;
            }
            F q5 = sink.q(1);
            byte[] array = q5.f17116a;
            int i11 = q5.f17118c;
            j11 = -1;
            int min = (int) Math.min(j14 - j15, 8192 - i11);
            synchronized (vVar) {
                Intrinsics.d(array, "array");
                vVar.f17195d.seek(j15);
                i10 = 0;
                while (true) {
                    if (i10 >= min) {
                        break;
                    }
                    int read = vVar.f17195d.read(array, i11, min - i10);
                    if (read != -1) {
                        i10 += read;
                    } else if (i10 == 0) {
                        i10 = -1;
                    }
                }
            }
            if (i10 == -1) {
                if (q5.f17117b == q5.f17118c) {
                    sink.f17161a = q5.a();
                    G.a(q5);
                }
                if (j13 == j15) {
                    j12 = -1;
                }
            } else {
                q5.f17118c += i10;
                long j16 = i10;
                j15 += j16;
                sink.f17162b += j16;
            }
        }
        j12 = j15 - j13;
        if (j12 != j11) {
            this.f17168b += j12;
        }
        return j12;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        v vVar = this.f17167a;
        if (this.f17169c) {
            return;
        }
        this.f17169c = true;
        ReentrantLock reentrantLock = vVar.f17194c;
        reentrantLock.lock();
        try {
            int i10 = vVar.f17193b - 1;
            vVar.f17193b = i10;
            if (i10 == 0 && vVar.f17192a) {
                Unit unit = Unit.INSTANCE;
                synchronized (vVar) {
                    vVar.f17195d.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
