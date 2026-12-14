package D;

import B.C0132e;
import Q0.InterfaceC0716w;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.AbstractC0882q;
import S0.C0871h0;
import S0.D0;
import S0.F0;
import S0.I0;
import S0.InterfaceC0878m;
import S0.InterfaceC0884t;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1111k;
import a1.InterfaceC1098A;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import dl.C3059o0;
import dl.InterfaceC3061p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class K extends AbstractC0881p implements D0, InterfaceC0884t, InterfaceC0878m, S0.o0, I0 {

    /* renamed from: w, reason: collision with root package name */
    public static final k0 f2835w = new k0();

    /* renamed from: q, reason: collision with root package name */
    public G.j f2836q;

    /* renamed from: r, reason: collision with root package name */
    public final Function1 f2837r;

    /* renamed from: s, reason: collision with root package name */
    public G.d f2838s;

    /* renamed from: t, reason: collision with root package name */
    public L.u f2839t;
    public InterfaceC0716w u;

    /* renamed from: v, reason: collision with root package name */
    public final y0.v f2840v;

    public K(G.j jVar, int i10, C0230c c0230c) {
        this.f2836q = jVar;
        this.f2837r = c0230c;
        y0.x xVar = new y0.x(i10, 4, new J(2, this, K.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, 0));
        K0(xVar);
        this.f2840v = xVar;
    }

    @Override // S0.o0
    public final void D() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AbstractC0882q.p(this, new C0132e(2, objectRef, this));
        L.u uVar = (L.u) objectRef.f50892a;
        if (((y0.x) this.f2840v).M0().a()) {
            L.u uVar2 = this.f2839t;
            if (uVar2 != null) {
                uVar2.b();
            }
            if (uVar != null) {
                uVar.a();
            } else {
                uVar = null;
            }
            this.f2839t = uVar;
        }
    }

    @Override // t0.AbstractC4836q
    public final void E0() {
        L.u uVar = this.f2839t;
        if (uVar != null) {
            uVar.b();
        }
        this.f2839t = null;
    }

    public final void N0(G.j jVar, G.i iVar) {
        if (!this.n) {
            jVar.b(iVar);
            return;
        }
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) ((il.d) y0()).f47216a.get(C3059o0.f43021a);
        dl.J.x(y0(), null, null, new A.F(jVar, iVar, interfaceC3061p0 != null ? interfaceC3061p0.l(new B.M(8, jVar, iVar)) : null, null, 3), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final L O0() {
        I0 i02;
        C0871h0 c0871h0;
        if (this.n) {
            if (!this.f54998a.n) {
                P0.a.b("visitAncestors called on an unattached node");
            }
            AbstractC4836q abstractC4836q = this.f54998a.f55002e;
            LayoutNode g8 = AbstractC0880o.g(this);
            loop0: while (true) {
                if (g8 == null) {
                    i02 = null;
                    break;
                }
                if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 262144) != 0) {
                    while (abstractC4836q != null) {
                        if ((abstractC4836q.f55000c & 262144) != 0) {
                            AbstractC0881p abstractC0881p = abstractC4836q;
                            ?? r5 = 0;
                            while (abstractC0881p != 0) {
                                if (abstractC0881p instanceof I0) {
                                    i02 = (I0) abstractC0881p;
                                    if (Intrinsics.areEqual(L.f2841p, i02.g())) {
                                        break loop0;
                                    }
                                } else if ((abstractC0881p.f55000c & 262144) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                    AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                                    int i10 = 0;
                                    abstractC0881p = abstractC0881p;
                                    r5 = r5;
                                    while (abstractC4836q2 != null) {
                                        if ((abstractC4836q2.f55000c & 262144) != 0) {
                                            i10++;
                                            r5 = r5;
                                            if (i10 == 1) {
                                                abstractC0881p = abstractC4836q2;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC0881p != 0) {
                                                    r5.b(abstractC0881p);
                                                    abstractC0881p = 0;
                                                }
                                                r5.b(abstractC4836q2);
                                            }
                                        }
                                        abstractC4836q2 = abstractC4836q2.f55003f;
                                        abstractC0881p = abstractC0881p;
                                        r5 = r5;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                abstractC0881p = AbstractC0880o.b(r5);
                            }
                        }
                        abstractC4836q = abstractC4836q.f55002e;
                    }
                }
                g8 = g8.v();
                abstractC4836q = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
            }
            if (i02 instanceof L) {
                return (L) i02;
            }
        }
        return null;
    }

    public final void P0(G.j jVar) {
        G.d dVar;
        if (Intrinsics.areEqual(this.f2836q, jVar)) {
            return;
        }
        G.j jVar2 = this.f2836q;
        if (jVar2 != null && (dVar = this.f2838s) != null) {
            jVar2.b(new G.e(dVar));
        }
        this.f2838s = null;
        this.f2836q = jVar;
    }

    @Override // S0.I0
    public final Object g() {
        return f2835w;
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        boolean a2 = ((y0.x) this.f2840v).M0().a();
        Rj.x[] xVarArr = a1.x.f19737a;
        a1.z zVar = a1.v.f19722k;
        Rj.x xVar = a1.x.f19737a[4];
        zVar.a(interfaceC1098A, Boolean.valueOf(a2));
        C1111k c1111k = (C1111k) interfaceC1098A;
        c1111k.s(AbstractC1110j.f19650v, new C1101a(null, new I(0, this, K.class, "requestFocus", "requestFocus()Z", 0, 0)));
    }

    @Override // S0.InterfaceC0884t
    public final void v0(NodeCoordinator nodeCoordinator) {
        L O02;
        this.u = nodeCoordinator;
        if (((y0.x) this.f2840v).M0().a()) {
            if (!nodeCoordinator.P0().n) {
                L O03 = O0();
                if (O03 != null) {
                    O03.K0(null);
                    return;
                }
                return;
            }
            InterfaceC0716w interfaceC0716w = this.u;
            if (interfaceC0716w != null) {
                Intrinsics.checkNotNull(interfaceC0716w);
                if (!interfaceC0716w.f() || (O02 = O0()) == null) {
                    return;
                }
                O02.K0(this.u);
            }
        }
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
