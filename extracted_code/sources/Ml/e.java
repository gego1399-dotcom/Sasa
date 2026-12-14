package Ml;

import Vl.AbstractC1011b;
import Vl.C;
import Vl.C1019j;
import Vl.F;
import Vl.G;
import Vl.I;
import Vl.InterfaceC1020k;
import Vl.M;
import Vl.s;
import Wl.j;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e implements I {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10450a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10451b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f10452c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f10453d;

    public e(C1019j c1019j, Deflater deflater) {
        this.f10452c = AbstractC1011b.b(c1019j);
        this.f10453d = deflater;
    }

    @Override // Vl.I
    public final M B() {
        switch (this.f10450a) {
            case 0:
                return (s) this.f10452c;
            default:
                return ((C) this.f10452c).f17109a.B();
        }
    }

    @Override // Vl.I
    public final void G1(C1019j source, long j10) {
        switch (this.f10450a) {
            case 0:
                Intrinsics.d(source, "source");
                if (this.f10451b) {
                    throw new IllegalStateException("closed");
                }
                Hl.b.c(source.f17162b, 0L, j10);
                ((InterfaceC1020k) ((g) this.f10453d).f10461f).G1(source, j10);
                return;
            default:
                Deflater deflater = (Deflater) this.f10453d;
                Intrinsics.d(source, "source");
                AbstractC1011b.e(source.f17162b, 0L, j10);
                while (j10 > 0) {
                    F f6 = source.f17161a;
                    Intrinsics.checkNotNull(f6);
                    int min = (int) Math.min(j10, f6.f17118c - f6.f17117b);
                    deflater.setInput(f6.f17116a, f6.f17117b, min);
                    a(false);
                    long j11 = min;
                    source.f17162b -= j11;
                    int i10 = f6.f17117b + min;
                    f6.f17117b = i10;
                    if (i10 == f6.f17118c) {
                        source.f17161a = f6.a();
                        G.a(f6);
                    }
                    j10 -= j11;
                }
                deflater.setInput(j.f18142a, 0, 0);
                return;
        }
    }

    public void a(boolean z5) {
        F q5;
        int deflate;
        Deflater deflater = (Deflater) this.f10453d;
        C c2 = (C) this.f10452c;
        C1019j c1019j = c2.f17110b;
        while (true) {
            q5 = c1019j.q(1);
            byte[] bArr = q5.f17116a;
            if (z5) {
                try {
                    int i10 = q5.f17118c;
                    deflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                int i11 = q5.f17118c;
                deflate = deflater.deflate(bArr, i11, 8192 - i11);
            }
            if (deflate > 0) {
                q5.f17118c += deflate;
                c1019j.f17162b += deflate;
                c2.a();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (q5.f17117b == q5.f17118c) {
            c1019j.f17161a = q5.a();
            G.a(q5);
        }
    }

    @Override // Vl.I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f10450a) {
            case 0:
                g gVar = (g) this.f10453d;
                if (this.f10451b) {
                    return;
                }
                this.f10451b = true;
                s sVar = (s) this.f10452c;
                M m = sVar.f17182e;
                sVar.f17182e = M.f17128d;
                m.a();
                m.b();
                gVar.f10457b = 3;
                return;
            default:
                Deflater deflater = (Deflater) this.f10453d;
                if (this.f10451b) {
                    return;
                }
                try {
                    deflater.finish();
                    a(false);
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    deflater.end();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                try {
                    ((C) this.f10452c).close();
                } catch (Throwable th4) {
                    if (th == null) {
                        th = th4;
                    }
                }
                this.f10451b = true;
                if (th != null) {
                    throw th;
                }
                return;
        }
    }

    @Override // Vl.I, java.io.Flushable
    public final void flush() {
        switch (this.f10450a) {
            case 0:
                if (!this.f10451b) {
                    ((InterfaceC1020k) ((g) this.f10453d).f10461f).flush();
                    break;
                }
                break;
            default:
                a(true);
                ((C) this.f10452c).flush();
                break;
        }
    }

    public String toString() {
        switch (this.f10450a) {
            case 1:
                return "DeflaterSink(" + ((C) this.f10452c) + ')';
            default:
                return super.toString();
        }
    }

    public e(g gVar) {
        this.f10453d = gVar;
        this.f10452c = new s(((InterfaceC1020k) gVar.f10461f).B());
    }
}
