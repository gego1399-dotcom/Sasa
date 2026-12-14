package Vl;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Vl.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1013d implements I {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17138a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17139b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f17140c;

    public /* synthetic */ C1013d(int i10, Object obj, Object obj2) {
        this.f17138a = i10;
        this.f17139b = obj;
        this.f17140c = obj2;
    }

    @Override // Vl.I
    public final M B() {
        switch (this.f17138a) {
            case 0:
                return (J) this.f17139b;
            default:
                return (M) this.f17140c;
        }
    }

    @Override // Vl.I
    public final void G1(C1019j source, long j10) {
        long j11;
        int i10 = this.f17138a;
        Object obj = this.f17139b;
        Object obj2 = this.f17140c;
        Intrinsics.d(source, "source");
        switch (i10) {
            case 0:
                AbstractC1011b.e(source.f17162b, 0L, j10);
                for (long j12 = j10; j12 > 0; j12 -= j11) {
                    F f6 = source.f17161a;
                    Intrinsics.checkNotNull(f6);
                    j11 = 0;
                    while (true) {
                        if (j11 < 65536) {
                            j11 += f6.f17118c - f6.f17117b;
                            if (j11 >= j12) {
                                j11 = j12;
                            } else {
                                f6 = f6.f17121f;
                                Intrinsics.checkNotNull(f6);
                            }
                        }
                    }
                    J j13 = (J) obj;
                    C1013d c1013d = (C1013d) obj2;
                    j13.i();
                    try {
                        c1013d.G1(source, j11);
                        Unit unit = Unit.INSTANCE;
                        if (j13.j()) {
                            throw j13.l(null);
                        }
                    } catch (IOException e10) {
                        if (!j13.j()) {
                            throw e10;
                        }
                        throw j13.l(e10);
                    } finally {
                        j13.j();
                    }
                }
                return;
            default:
                AbstractC1011b.e(source.f17162b, 0L, j10);
                long j14 = j10;
                while (j14 > 0) {
                    ((M) obj2).f();
                    F f10 = source.f17161a;
                    Intrinsics.checkNotNull(f10);
                    int min = (int) Math.min(j14, f10.f17118c - f10.f17117b);
                    ((OutputStream) obj).write(f10.f17116a, f10.f17117b, min);
                    int i11 = f10.f17117b + min;
                    f10.f17117b = i11;
                    long j15 = min;
                    j14 -= j15;
                    source.f17162b -= j15;
                    if (i11 == f10.f17118c) {
                        source.f17161a = f10.a();
                        G.a(f10);
                    }
                }
                return;
        }
    }

    @Override // Vl.I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.f17138a;
        Object obj = this.f17139b;
        switch (i10) {
            case 0:
                J j10 = (J) obj;
                C1013d c1013d = (C1013d) this.f17140c;
                j10.i();
                try {
                    c1013d.close();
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
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // Vl.I, java.io.Flushable
    public final void flush() {
        int i10 = this.f17138a;
        Object obj = this.f17139b;
        switch (i10) {
            case 0:
                J j10 = (J) obj;
                C1013d c1013d = (C1013d) this.f17140c;
                j10.i();
                try {
                    c1013d.flush();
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
                ((OutputStream) obj).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f17138a) {
            case 0:
                return "AsyncTimeout.sink(" + ((C1013d) this.f17140c) + ')';
            default:
                return "sink(" + ((OutputStream) this.f17139b) + ')';
        }
    }
}
