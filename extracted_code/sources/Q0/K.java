package Q0;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class K implements InterfaceC0716w {

    /* renamed from: a, reason: collision with root package name */
    public final S0.T f12577a;

    public K(S0.T t9) {
        this.f12577a = t9;
    }

    @Override // Q0.InterfaceC0716w
    public final void D(float[] fArr) {
        this.f12577a.f14706p.D(fArr);
    }

    @Override // Q0.InterfaceC0716w
    public final long J(long j10) {
        return this.f12577a.f14706p.J(C5364b.f(0L, a()));
    }

    @Override // Q0.InterfaceC0716w
    public final InterfaceC0716w M() {
        S0.T N02;
        if (!f()) {
            P0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        NodeCoordinator nodeCoordinator = this.f12577a.f14706p.f20990p.getOuterCoordinator$ui_release().f20992r;
        if (nodeCoordinator == null || (N02 = nodeCoordinator.N0()) == null) {
            return null;
        }
        return N02.f14709s;
    }

    @Override // Q0.InterfaceC0716w
    public final long O(long j10) {
        return this.f12577a.f14706p.O(C5364b.f(j10, a()));
    }

    public final long a() {
        S0.T t9 = this.f12577a;
        S0.T i10 = j0.i(t9);
        return C5364b.e(b(i10.f14709s, 0L), t9.f14706p.Y0(i10.f14706p, 0L));
    }

    public final long b(InterfaceC0716w interfaceC0716w, long j10) {
        boolean z5 = interfaceC0716w instanceof K;
        S0.T t9 = this.f12577a;
        if (!z5) {
            S0.T i10 = j0.i(t9);
            K k10 = i10.f14709s;
            NodeCoordinator nodeCoordinator = i10.f14706p;
            long b7 = b(k10, j10);
            long j11 = i10.f14707q;
            long e10 = C5364b.e(b7, (Float.floatToRawIntBits((int) (j11 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j11 >> 32)) << 32));
            if (!nodeCoordinator.P0().n) {
                P0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            nodeCoordinator.Z0();
            NodeCoordinator nodeCoordinator2 = nodeCoordinator.f20992r;
            if (nodeCoordinator2 != null) {
                nodeCoordinator = nodeCoordinator2;
            }
            return C5364b.f(e10, nodeCoordinator.Y0(interfaceC0716w, 0L));
        }
        S0.T t10 = ((K) interfaceC0716w).f12577a;
        NodeCoordinator nodeCoordinator3 = t10.f14706p;
        nodeCoordinator3.Z0();
        S0.T N02 = t9.f14706p.L0(nodeCoordinator3).N0();
        if (N02 != null) {
            long b8 = q1.n.b(q1.n.c(t10.H0(N02, false), q1.o.g(j10)), t9.H0(N02, false));
            return (Float.floatToRawIntBits((int) (b8 >> 32)) << 32) | (Float.floatToRawIntBits((int) (b8 & 4294967295L)) & 4294967295L);
        }
        S0.T i11 = j0.i(t10);
        long c2 = q1.n.c(q1.n.c(t10.H0(i11, false), i11.f14707q), q1.o.g(j10));
        S0.T i12 = j0.i(t9);
        long b10 = q1.n.b(c2, q1.n.c(t9.H0(i12, false), i12.f14707q));
        long floatToRawIntBits = Float.floatToRawIntBits((int) (b10 >> 32));
        long floatToRawIntBits2 = Float.floatToRawIntBits((int) (b10 & 4294967295L)) & 4294967295L;
        NodeCoordinator nodeCoordinator4 = i12.f14706p.f20992r;
        Intrinsics.checkNotNull(nodeCoordinator4);
        NodeCoordinator nodeCoordinator5 = i11.f14706p.f20992r;
        Intrinsics.checkNotNull(nodeCoordinator5);
        return nodeCoordinator4.Y0(nodeCoordinator5, floatToRawIntBits2 | (floatToRawIntBits << 32));
    }

    @Override // Q0.InterfaceC0716w
    public final long c(InterfaceC0716w interfaceC0716w, long j10) {
        return b(interfaceC0716w, j10);
    }

    @Override // Q0.InterfaceC0716w
    public final boolean f() {
        return this.f12577a.f14706p.P0().n;
    }

    @Override // Q0.InterfaceC0716w
    public final long g() {
        S0.T t9 = this.f12577a;
        return (t9.f12597a << 32) | (t9.f12598b & 4294967295L);
    }

    @Override // Q0.InterfaceC0716w
    public final long i(long j10) {
        return C5364b.f(this.f12577a.f14706p.i(j10), a());
    }

    @Override // Q0.InterfaceC0716w
    public final void q(InterfaceC0716w interfaceC0716w, float[] fArr) {
        this.f12577a.f14706p.q(interfaceC0716w, fArr);
    }

    @Override // Q0.InterfaceC0716w
    public final long u(long j10) {
        return C5364b.f(this.f12577a.f14706p.u(j10), a());
    }

    @Override // Q0.InterfaceC0716w
    public final C5365c v(InterfaceC0716w interfaceC0716w, boolean z5) {
        return this.f12577a.f14706p.v(interfaceC0716w, z5);
    }

    @Override // Q0.InterfaceC0716w
    public final long z(long j10) {
        return this.f12577a.f14706p.z(C5364b.f(j10, a()));
    }
}
