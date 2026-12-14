package A;

import B.A0;
import B.B0;
import h0.InterfaceC3475b0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: A.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0054x extends k0 {

    /* renamed from: o, reason: collision with root package name */
    public B0 f215o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC3475b0 f216p;

    /* renamed from: q, reason: collision with root package name */
    public C0055y f217q;

    /* renamed from: r, reason: collision with root package name */
    public long f218r;

    @Override // t0.AbstractC4836q
    public final void E0() {
        this.f218r = androidx.compose.animation.a.f20659a;
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        long j11;
        Q0.b0 L10 = l10.L(j10);
        if (o3.B()) {
            j11 = (L10.f12597a << 32) | (L10.f12598b & 4294967295L);
        } else {
            B0 b0 = this.f215o;
            if (b0 == null) {
                j11 = (L10.f12597a << 32) | (L10.f12598b & 4294967295L);
                this.f218r = j11;
            } else {
                long j12 = (L10.f12598b & 4294967295L) | (L10.f12597a << 32);
                Intrinsics.checkNotNull(b0);
                A0 a2 = b0.a(new C0053w(this, j12, 0), new C0053w(this, j12, 1));
                this.f217q.getClass();
                j11 = ((q1.r) a2.getValue()).f54258a;
                this.f218r = ((q1.r) a2.getValue()).f54258a;
            }
        }
        return o3.Q((int) (j11 >> 32), (int) (4294967295L & j11), kotlin.collections.t.f50853a, new C0052v(this, L10, j11));
    }
}
