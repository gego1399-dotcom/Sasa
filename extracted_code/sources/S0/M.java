package S0;

import A0.AbstractC0073q;
import A0.C0064h;
import A0.C0067k;
import A0.C0070n;
import A0.InterfaceC0074s;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import q1.InterfaceC4633e;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class M implements C0.d {

    /* renamed from: a, reason: collision with root package name */
    public final C0.b f14674a = new C0.b();

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0883s f14675b;

    @Override // q1.InterfaceC4633e
    public final int F(float f6) {
        return this.f14674a.F(f6);
    }

    @Override // q1.InterfaceC4633e
    public final float G(long j10) {
        return this.f14674a.G(j10);
    }

    @Override // C0.d
    public final void H(long j10, long j11, long j12, long j13, C0.e eVar) {
        this.f14674a.H(j10, j11, j12, j13, eVar);
    }

    @Override // C0.d
    public final void K(C0064h c0064h, long j10, long j11, long j12, float f6, C0070n c0070n, int i10) {
        this.f14674a.K(c0064h, j10, j11, j12, f6, c0070n, i10);
    }

    @Override // C0.d
    public final void R(long j10, float f6, float f10, long j11, long j12, C0.e eVar) {
        this.f14674a.R(j10, f6, f10, j11, j12, eVar);
    }

    @Override // C0.d
    public final void T(long j10, float f6, long j11, C0.e eVar) {
        this.f14674a.T(j10, f6, j11, eVar);
    }

    public final void a() {
        C0.b bVar = this.f14674a;
        InterfaceC0074s v10 = bVar.f2201b.v();
        InterfaceC0879n interfaceC0879n = this.f14675b;
        if (interfaceC0879n == null) {
            throw AbstractC4307q.j("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        AbstractC4836q abstractC4836q = (AbstractC4836q) interfaceC0879n;
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a.f55003f;
        if (abstractC4836q2 != null && (abstractC4836q2.f55001d & 4) != 0) {
            while (abstractC4836q2 != null) {
                int i10 = abstractC4836q2.f55000c;
                if ((i10 & 2) != 0) {
                    break;
                } else if ((i10 & 4) != 0) {
                    break;
                } else {
                    abstractC4836q2 = abstractC4836q2.f55003f;
                }
            }
        }
        abstractC4836q2 = null;
        if (abstractC4836q2 == null) {
            NodeCoordinator e10 = AbstractC0880o.e(interfaceC0879n, 4);
            if (e10.P0() == abstractC4836q.f54998a) {
                e10 = e10.f20991q;
                Intrinsics.checkNotNull(e10);
            }
            e10.e1(v10, (D0.c) bVar.f2201b.f28678c);
            return;
        }
        j0.e eVar = null;
        while (abstractC4836q2 != null) {
            if (abstractC4836q2 instanceof InterfaceC0883s) {
                InterfaceC0883s interfaceC0883s = (InterfaceC0883s) abstractC4836q2;
                D0.c cVar = (D0.c) bVar.f2201b.f28678c;
                NodeCoordinator e11 = AbstractC0880o.e(interfaceC0883s, 4);
                long k10 = q1.s.k(e11.f12599c);
                LayoutNode layoutNode = e11.f20990p;
                layoutNode.getClass();
                N.a(layoutNode).getSharedDrawScope().b(v10, k10, e11, interfaceC0883s, cVar);
            } else if ((abstractC4836q2.f55000c & 4) != 0 && (abstractC4836q2 instanceof AbstractC0881p)) {
                int i11 = 0;
                for (AbstractC4836q abstractC4836q3 = ((AbstractC0881p) abstractC4836q2).f14868p; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55003f) {
                    if ((abstractC4836q3.f55000c & 4) != 0) {
                        i11++;
                        if (i11 == 1) {
                            abstractC4836q2 = abstractC4836q3;
                        } else {
                            if (eVar == null) {
                                eVar = new j0.e(new AbstractC4836q[16]);
                            }
                            if (abstractC4836q2 != null) {
                                eVar.b(abstractC4836q2);
                                abstractC4836q2 = null;
                            }
                            eVar.b(abstractC4836q3);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            abstractC4836q2 = AbstractC0880o.b(eVar);
        }
    }

    @Override // q1.InterfaceC4633e
    public final float a0(int i10) {
        return this.f14674a.a0(i10);
    }

    public final void b(InterfaceC0074s interfaceC0074s, long j10, NodeCoordinator nodeCoordinator, InterfaceC0883s interfaceC0883s, D0.c cVar) {
        InterfaceC0883s interfaceC0883s2 = this.f14675b;
        this.f14675b = interfaceC0883s;
        q1.t tVar = nodeCoordinator.f20990p.f20971y;
        C0.b bVar = this.f14674a;
        com.google.android.gms.auth.api.signin.internal.i iVar = bVar.f2201b;
        C0.a aVar = ((C0.b) iVar.f28679d).f2200a;
        InterfaceC4633e interfaceC4633e = aVar.f2196a;
        q1.t tVar2 = aVar.f2197b;
        InterfaceC0074s v10 = iVar.v();
        com.google.android.gms.auth.api.signin.internal.i iVar2 = bVar.f2201b;
        long G5 = iVar2.G();
        D0.c cVar2 = (D0.c) iVar2.f28678c;
        iVar2.M(nodeCoordinator);
        iVar2.N(tVar);
        iVar2.L(interfaceC0074s);
        iVar2.O(j10);
        iVar2.f28678c = cVar;
        interfaceC0074s.k();
        try {
            interfaceC0883s.I(this);
            interfaceC0074s.i();
            iVar2.M(interfaceC4633e);
            iVar2.N(tVar2);
            iVar2.L(v10);
            iVar2.O(G5);
            iVar2.f28678c = cVar2;
            this.f14675b = interfaceC0883s2;
        } catch (Throwable th2) {
            interfaceC0074s.i();
            iVar2.M(interfaceC4633e);
            iVar2.N(tVar2);
            iVar2.L(v10);
            iVar2.O(G5);
            iVar2.f28678c = cVar2;
            throw th2;
        }
    }

    @Override // q1.InterfaceC4633e
    public final float b0(float f6) {
        return f6 / this.f14674a.getDensity();
    }

    @Override // C0.d
    public final long d() {
        return this.f14674a.d();
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f14674a.f0();
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f14674a.getDensity();
    }

    @Override // C0.d
    public final q1.t getLayoutDirection() {
        return this.f14674a.f2200a.f2197b;
    }

    @Override // q1.InterfaceC4633e
    public final float i0(float f6) {
        return this.f14674a.getDensity() * f6;
    }

    @Override // C0.d
    public final com.google.android.gms.auth.api.signin.internal.i j0() {
        return this.f14674a.f2201b;
    }

    @Override // q1.InterfaceC4633e
    public final long k(float f6) {
        return this.f14674a.k(f6);
    }

    @Override // q1.InterfaceC4633e
    public final long l(long j10) {
        return this.f14674a.l(j10);
    }

    @Override // q1.InterfaceC4633e
    public final float m(long j10) {
        return this.f14674a.m(j10);
    }

    @Override // C0.d
    public final void n(C0067k c0067k, long j10, C0.e eVar) {
        this.f14674a.n(c0067k, j10, eVar);
    }

    @Override // C0.d
    public final long o0() {
        return this.f14674a.o0();
    }

    @Override // C0.d
    public final void p(long j10, long j11, long j12, float f6) {
        this.f14674a.p(j10, j11, j12, f6);
    }

    @Override // q1.InterfaceC4633e
    public final long r0(long j10) {
        return this.f14674a.r0(j10);
    }

    @Override // q1.InterfaceC4633e
    public final long s(float f6) {
        return this.f14674a.s(f6);
    }

    @Override // C0.d
    public final void t0(long j10, long j11, long j12, float f6, int i10) {
        this.f14674a.t0(j10, j11, j12, f6, i10);
    }

    @Override // C0.d
    public final void w0(C0067k c0067k, AbstractC0073q abstractC0073q, float f6, C0.e eVar, int i10) {
        this.f14674a.w0(c0067k, abstractC0073q, f6, eVar, i10);
    }
}
