package F;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class N extends I {

    /* renamed from: A, reason: collision with root package name */
    public EnumC0338i0 f4570A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f4571B;

    /* renamed from: C, reason: collision with root package name */
    public Kj.n f4572C;

    /* renamed from: D, reason: collision with root package name */
    public Kj.n f4573D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f4574E;

    /* renamed from: z, reason: collision with root package name */
    public O f4575z;

    @Override // F.I
    public final Object R0(G g8, H h6) {
        O o3 = this.f4575z;
        D.f0 f0Var = D.f0.f2907a;
        Object a2 = o3.a(new A.F(g8, this, (Continuation) null, 6), h6);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }

    @Override // F.I
    public final void S0(long j10) {
        if (!this.n || Intrinsics.areEqual(this.f4572C, L.f4557a)) {
            return;
        }
        dl.J.x(y0(), null, dl.H.f42935d, new M(this, j10, null, 0), 1);
    }

    @Override // F.I
    public final void T0(long j10) {
        if (!this.n || Intrinsics.areEqual(this.f4573D, L.f4558b)) {
            return;
        }
        dl.J.x(y0(), null, dl.H.f42935d, new M(this, j10, null, 1), 1);
    }

    @Override // F.I
    public final boolean U0() {
        return this.f4571B;
    }
}
