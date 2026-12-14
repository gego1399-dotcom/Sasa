package c3;

import java.util.concurrent.atomic.AtomicReference;
import z2.InterfaceC5383i;

/* loaded from: classes.dex */
public final class S implements k3.F {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f23303a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f23304b;

    /* renamed from: c, reason: collision with root package name */
    public final k3.m f23305c = new k3.m();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f23306d = new AtomicReference(Q.f23299a);

    public S(d0 d0Var) {
        this.f23303a = d0Var;
        this.f23304b = d0Var;
    }

    @Override // k3.F
    public final int a(InterfaceC5383i interfaceC5383i, int i10, boolean z5) {
        return h().a(interfaceC5383i, i10, z5);
    }

    @Override // k3.F
    public final void b(androidx.media3.common.b bVar) {
        this.f23303a.b(bVar);
    }

    @Override // k3.F
    public final void c(int i10, C2.y yVar) {
        h().c(i10, yVar);
    }

    @Override // k3.F
    public final void d(long j10, int i10, int i11, int i12, k3.E e10) {
        h().d(j10, i10, i11, i12, e10);
        AtomicReference atomicReference = this.f23306d;
        if (atomicReference.get() == Q.f23300b) {
            this.f23304b.E(false);
            atomicReference.set(Q.f23301c);
        }
    }

    @Override // k3.F
    public final void e(long j10) {
    }

    @Override // k3.F
    public final void f(C2.y yVar, int i10, int i11) {
        h().f(yVar, i10, i11);
    }

    @Override // k3.F
    public final int g(InterfaceC5383i interfaceC5383i, int i10, boolean z5) {
        return h().g(interfaceC5383i, i10, z5);
    }

    public final k3.F h() {
        return this.f23306d.get() == Q.f23301c ? this.f23305c : this.f23304b;
    }
}
