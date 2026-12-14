package L2;

import C2.P;
import C2.y;
import android.os.Handler;
import c3.a0;
import c3.d0;
import k3.E;
import k3.F;
import t3.C4849a;
import v3.C5018a;
import z2.D;
import z2.InterfaceC5383i;

/* loaded from: classes3.dex */
public final class p implements F {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f9650a;

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f9651b = new io.sentry.internal.debugmeta.b(10);

    /* renamed from: c, reason: collision with root package name */
    public final C4849a f9652c = new C4849a(1);

    /* renamed from: d, reason: collision with root package name */
    public long f9653d = -9223372036854775807L;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f9654e;

    public p(q qVar, g3.b bVar) {
        this.f9654e = qVar;
        this.f9650a = new d0(bVar, null, null);
    }

    @Override // k3.F
    public final void b(androidx.media3.common.b bVar) {
        this.f9650a.b(bVar);
    }

    @Override // k3.F
    public final void d(long j10, int i10, int i11, int i12, E e10) {
        long i13;
        long j11;
        this.f9650a.d(j10, i10, i11, i12, e10);
        while (this.f9650a.x(false)) {
            C4849a c4849a = this.f9652c;
            c4849a.k();
            if (this.f9650a.C(this.f9651b, c4849a, 0, false) == -4) {
                c4849a.p();
            } else {
                c4849a = null;
            }
            if (c4849a != null) {
                long j12 = c4849a.f6106f;
                D c2 = this.f9654e.f9657c.c(c4849a);
                if (c2 != null) {
                    C5018a c5018a = (C5018a) c2.f58760a[0];
                    String str = c5018a.f56616a;
                    String str2 = c5018a.f56617b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j11 = P.T(P.s(c5018a.f56620e));
                        } catch (z2.F unused) {
                            j11 = -9223372036854775807L;
                        }
                        if (j11 != -9223372036854775807L) {
                            o oVar = new o(j12, j11);
                            Handler handler = this.f9654e.f9658d;
                            handler.sendMessage(handler.obtainMessage(1, oVar));
                        }
                    }
                }
            }
        }
        d0 d0Var = this.f9650a;
        a0 a0Var = d0Var.f23415a;
        synchronized (d0Var) {
            int i14 = d0Var.f23431s;
            i13 = i14 == 0 ? -1L : d0Var.i(i14);
        }
        a0Var.a(i13);
    }

    @Override // k3.F
    public final void f(y yVar, int i10, int i11) {
        this.f9650a.f(yVar, i10, 0);
    }

    @Override // k3.F
    public final int g(InterfaceC5383i interfaceC5383i, int i10, boolean z5) {
        return this.f9650a.a(interfaceC5383i, i10, z5);
    }
}
