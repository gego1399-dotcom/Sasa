package Vl;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Vl.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1014e implements K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17141a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17142b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f17143c;

    public C1014e(InputStream input, M m) {
        Intrinsics.d(input, "input");
        this.f17142b = input;
        this.f17143c = m;
    }

    @Override // Vl.K
    public final M B() {
        switch (this.f17141a) {
            case 0:
                return (J) this.f17142b;
            default:
                return (M) this.f17143c;
        }
    }

    @Override // Vl.K
    public final long J1(C1019j sink, long j10) {
        switch (this.f17141a) {
            case 0:
                Intrinsics.d(sink, "sink");
                J j11 = (J) this.f17142b;
                C1014e c1014e = (C1014e) this.f17143c;
                j11.i();
                try {
                    long J1 = c1014e.J1(sink, j10);
                    if (j11.j()) {
                        throw j11.l(null);
                    }
                    return J1;
                } catch (IOException e10) {
                    if (j11.j()) {
                        throw j11.l(e10);
                    }
                    throw e10;
                } finally {
                    j11.j();
                }
            default:
                Intrinsics.d(sink, "sink");
                if (j10 == 0) {
                    return 0L;
                }
                if (j10 < 0) {
                    throw new IllegalArgumentException(A.B.k(j10, "byteCount < 0: ").toString());
                }
                try {
                    ((M) this.f17143c).f();
                    F q5 = sink.q(1);
                    int read = ((InputStream) this.f17142b).read(q5.f17116a, q5.f17118c, (int) Math.min(j10, 8192 - q5.f17118c));
                    if (read == -1) {
                        if (q5.f17117b == q5.f17118c) {
                            sink.f17161a = q5.a();
                            G.a(q5);
                        }
                        return -1L;
                    }
                    q5.f17118c += read;
                    long j12 = read;
                    sink.f17162b += j12;
                    return j12;
                } catch (AssertionError e11) {
                    if (AbstractC1011b.f(e11)) {
                        throw new IOException(e11);
                    }
                    throw e11;
                }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.f17141a;
        Object obj = this.f17142b;
        switch (i10) {
            case 0:
                J j10 = (J) obj;
                C1014e c1014e = (C1014e) this.f17143c;
                j10.i();
                try {
                    c1014e.close();
                    Unit unit = Unit.INSTANCE;
                    if (j10.j()) {
                        throw j10.l(null);
                    }
                    return;
                } catch (IOException e10) {
                    if (!j10.j()) {
                        throw e10;
                    }
                    throw j10.l(e10);
                } finally {
                    j10.j();
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f17141a) {
            case 0:
                return "AsyncTimeout.source(" + ((C1014e) this.f17143c) + ')';
            default:
                return "source(" + ((InputStream) this.f17142b) + ')';
        }
    }

    public C1014e(J j10, C1014e c1014e) {
        this.f17142b = j10;
        this.f17143c = c1014e;
    }
}
