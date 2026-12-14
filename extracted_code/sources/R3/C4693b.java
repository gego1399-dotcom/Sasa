package r3;

import fe.C3304a;
import k3.C4009A;
import k3.k;
import k3.n;
import k3.o;
import k3.p;

/* renamed from: r3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4693b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final n f54528a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54529b;

    public C4693b(int i10) {
        boolean z5 = (i10 & 1) != 0;
        this.f54529b = z5;
        if (z5) {
            this.f54528a = new C4009A(-1, -1, "image/heif");
        } else {
            this.f54528a = new C4692a();
        }
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f54528a.a(j10, j11);
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f54528a.b(pVar);
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        return this.f54529b ? AbstractC4694c.n((k) oVar, false) : this.f54528a.c(oVar);
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        return this.f54528a.d(oVar, c3304a);
    }

    @Override // k3.n
    public final void release() {
        this.f54528a.release();
    }
}
