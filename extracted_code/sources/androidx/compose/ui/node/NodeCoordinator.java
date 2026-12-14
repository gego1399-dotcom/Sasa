package androidx.compose.ui.node;

import A0.AbstractC0060d;
import A0.AbstractC0069m;
import A0.B;
import A0.C0065i;
import A0.C0067k;
import A0.C0070n;
import A0.D;
import A0.F;
import A0.G;
import A0.H;
import A0.I;
import A0.InterfaceC0074s;
import A0.M;
import A0.N;
import A0.W;
import D0.e;
import M0.InterfaceC0591j;
import Q0.InterfaceC0716w;
import Q0.K;
import Q0.L;
import Q0.j0;
import S0.A;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.AbstractC0882q;
import S0.C0864e;
import S0.C0866f;
import S0.C0873i0;
import S0.C0875j0;
import S0.C0887w;
import S0.F0;
import S0.G0;
import S0.InterfaceC0883s;
import S0.l0;
import S0.s0;
import S0.u0;
import S0.v0;
import S0.x0;
import S0.z0;
import T0.D0;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.compose.ui.platform.AndroidComposeView;
import com.google.android.gms.auth.api.signin.internal.i;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mi.AbstractC4307q;
import nf.C4430a;
import q1.AbstractC4635g;
import q1.InterfaceC4633e;
import q1.n;
import q1.s;
import q1.t;
import r0.AbstractC4681f;
import t0.AbstractC4836q;
import y.C5244B;
import y.C5247E;
import y.C5248F;
import y.C5253K;
import y.T;
import z0.C5363a;
import z0.C5364b;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class NodeCoordinator extends c implements L, InterfaceC0716w, v0 {

    /* renamed from: K, reason: collision with root package name */
    public static final C0866f f20973K = C0866f.n;

    /* renamed from: L, reason: collision with root package name */
    public static final C0866f f20974L = C0866f.m;

    /* renamed from: M, reason: collision with root package name */
    public static final N f20975M;

    /* renamed from: N, reason: collision with root package name */
    public static final A f20976N;

    /* renamed from: O, reason: collision with root package name */
    public static final float[] f20977O;

    /* renamed from: P, reason: collision with root package name */
    public static final C0864e f20978P;

    /* renamed from: Q, reason: collision with root package name */
    public static final C0864e f20979Q;

    /* renamed from: B, reason: collision with root package name */
    public float f20981B;

    /* renamed from: C, reason: collision with root package name */
    public C5363a f20982C;

    /* renamed from: D, reason: collision with root package name */
    public A f20983D;

    /* renamed from: E, reason: collision with root package name */
    public D0.c f20984E;

    /* renamed from: F, reason: collision with root package name */
    public InterfaceC0074s f20985F;

    /* renamed from: G, reason: collision with root package name */
    public Ck.b f20986G;

    /* renamed from: I, reason: collision with root package name */
    public boolean f20988I;

    /* renamed from: J, reason: collision with root package name */
    public s0 f20989J;

    /* renamed from: p, reason: collision with root package name */
    public final LayoutNode f20990p;

    /* renamed from: q, reason: collision with root package name */
    public NodeCoordinator f20991q;

    /* renamed from: r, reason: collision with root package name */
    public NodeCoordinator f20992r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f20993s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f20994t;
    public Function1 u;

    /* renamed from: v, reason: collision with root package name */
    public InterfaceC4633e f20995v;

    /* renamed from: w, reason: collision with root package name */
    public t f20996w;

    /* renamed from: y, reason: collision with root package name */
    public Q0.N f20998y;

    /* renamed from: z, reason: collision with root package name */
    public C5247E f20999z;

    /* renamed from: x, reason: collision with root package name */
    public float f20997x = 0.8f;

    /* renamed from: A, reason: collision with root package name */
    public long f20980A = 0;

    /* renamed from: H, reason: collision with root package name */
    public final C0873i0 f20987H = new C0873i0(this, 1);

    static {
        N n = new N();
        n.f248b = 1.0f;
        n.f249c = 1.0f;
        n.f250d = 1.0f;
        long j10 = B.f225a;
        n.f252f = j10;
        n.f253g = j10;
        n.f255i = 8.0f;
        n.f256j = W.f283b;
        n.f257k = M.f243a;
        n.m = 9205357640488583168L;
        n.n = AbstractC4635g.a();
        n.f259o = t.f54259a;
        n.f260p = 3;
        f20975M = n;
        f20976N = new A();
        f20977O = F.a();
        f20978P = new C0864e(1);
        f20979Q = new C0864e(2);
    }

    public NodeCoordinator(LayoutNode layoutNode) {
        this.f20990p = layoutNode;
        this.f20995v = layoutNode.f20970x;
        this.f20996w = layoutNode.f20971y;
    }

    public static NodeCoordinator j1(InterfaceC0716w interfaceC0716w) {
        NodeCoordinator nodeCoordinator;
        K k10 = interfaceC0716w instanceof K ? (K) interfaceC0716w : null;
        if (k10 != null && (nodeCoordinator = k10.f12577a.f14706p) != null) {
            return nodeCoordinator;
        }
        Intrinsics.b(interfaceC0716w, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (NodeCoordinator) interfaceC0716w;
    }

    @Override // Q0.InterfaceC0716w
    public final void D(float[] fArr) {
        u0 a2 = S0.N.a(this.f20990p);
        NodeCoordinator j12 = j1(j0.h(this));
        n1(j12, fArr);
        if (a2 instanceof InterfaceC0591j) {
            ((AndroidComposeView) ((InterfaceC0591j) a2)).p(fArr);
            return;
        }
        long J10 = j12.J(0L);
        if ((9223372034707292159L & J10) != 9205357640488583168L) {
            F.f(fArr, Float.intBitsToFloat((int) (J10 >> 32)), Float.intBitsToFloat((int) (J10 & 4294967295L)));
        }
    }

    @Override // androidx.compose.ui.node.c
    public final void D0() {
        Z(this.f20980A, this.f20981B, this.u);
    }

    public final void E0(NodeCoordinator nodeCoordinator, C5363a c5363a, boolean z5) {
        if (nodeCoordinator == this) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.f20992r;
        if (nodeCoordinator2 != null) {
            nodeCoordinator2.E0(nodeCoordinator, c5363a, z5);
        }
        long j10 = this.f20980A;
        float f6 = (int) (j10 >> 32);
        c5363a.f58654a -= f6;
        c5363a.f58656c -= f6;
        float f10 = (int) (j10 & 4294967295L);
        c5363a.f58655b -= f10;
        c5363a.f58657d -= f10;
        s0 s0Var = this.f20989J;
        if (s0Var != null) {
            D0 d02 = (D0) s0Var;
            float[] a2 = d02.a();
            if (!d02.f15207s) {
                if (a2 == null) {
                    c5363a.f58654a = BitmapDescriptorFactory.HUE_RED;
                    c5363a.f58655b = BitmapDescriptorFactory.HUE_RED;
                    c5363a.f58656c = BitmapDescriptorFactory.HUE_RED;
                    c5363a.f58657d = BitmapDescriptorFactory.HUE_RED;
                } else {
                    F.c(a2, c5363a);
                }
            }
            if (this.f20994t && z5) {
                long j11 = this.f12599c;
                c5363a.a(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (int) (j11 >> 32), (int) (j11 & 4294967295L));
            }
        }
    }

    public final long F0(NodeCoordinator nodeCoordinator, long j10) {
        if (nodeCoordinator == this) {
            return j10;
        }
        NodeCoordinator nodeCoordinator2 = this.f20992r;
        return (nodeCoordinator2 == null || Intrinsics.areEqual(nodeCoordinator, nodeCoordinator2)) ? M0(j10) : M0(nodeCoordinator2.F0(nodeCoordinator, j10));
    }

    public final long G0(long j10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - X();
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - W();
        float max = Math.max(BitmapDescriptorFactory.HUE_RED, intBitsToFloat / 2.0f);
        float max2 = Math.max(BitmapDescriptorFactory.HUE_RED, intBitsToFloat2 / 2.0f);
        return (Float.floatToRawIntBits(max2) & 4294967295L) | (Float.floatToRawIntBits(max) << 32);
    }

    public final float H0(long j10, long j11) {
        if (X() >= Float.intBitsToFloat((int) (j11 >> 32)) && W() >= Float.intBitsToFloat((int) (j11 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long G02 = G0(j11);
        float intBitsToFloat = Float.intBitsToFloat((int) (G02 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (G02 & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
        float max = Math.max(BitmapDescriptorFactory.HUE_RED, intBitsToFloat3 < BitmapDescriptorFactory.HUE_RED ? -intBitsToFloat3 : intBitsToFloat3 - X());
        long floatToRawIntBits = (Float.floatToRawIntBits(Math.max(BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (j10 & 4294967295L)) < BitmapDescriptorFactory.HUE_RED ? -r9 : r9 - W())) & 4294967295L) | (Float.floatToRawIntBits(max) << 32);
        if (intBitsToFloat > BitmapDescriptorFactory.HUE_RED || intBitsToFloat2 > BitmapDescriptorFactory.HUE_RED) {
            int i10 = (int) (floatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i10) <= intBitsToFloat) {
                int i11 = (int) (floatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i11) <= intBitsToFloat2) {
                    float intBitsToFloat4 = Float.intBitsToFloat(i10);
                    float intBitsToFloat5 = Float.intBitsToFloat(i11);
                    return (intBitsToFloat5 * intBitsToFloat5) + (intBitsToFloat4 * intBitsToFloat4);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void I0(InterfaceC0074s interfaceC0074s, D0.c cVar) {
        boolean z5;
        Canvas canvas;
        boolean z6;
        boolean z10;
        float f6;
        s0 s0Var = this.f20989J;
        if (s0Var == null) {
            long j10 = this.f20980A;
            float f10 = (int) (j10 >> 32);
            float f11 = (int) (j10 & 4294967295L);
            interfaceC0074s.h(f10, f11);
            J0(interfaceC0074s, cVar);
            interfaceC0074s.h(-f10, -f11);
            return;
        }
        D0 d02 = (D0) s0Var;
        C0.b bVar = d02.m;
        d02.f();
        d02.f15208t = d02.f15191a.f3058a.K() > BitmapDescriptorFactory.HUE_RED;
        i iVar = bVar.f2201b;
        iVar.L(interfaceC0074s);
        iVar.f28678c = cVar;
        D0.c cVar2 = d02.f15191a;
        InterfaceC0074s v10 = bVar.j0().v();
        D0.c cVar3 = (D0.c) bVar.j0().f28678c;
        e eVar = cVar2.f3058a;
        if (cVar2.f3074s) {
            return;
        }
        cVar2.a();
        if (!eVar.h()) {
            try {
                cVar2.f3058a.w(cVar2.f3059b, cVar2.f3060c, cVar2, cVar2.f3062e);
            } catch (Throwable unused) {
            }
        }
        boolean z11 = eVar.K() > BitmapDescriptorFactory.HUE_RED;
        if (z11) {
            v10.j();
        }
        Canvas a2 = AbstractC0060d.a(v10);
        boolean isHardwareAccelerated = a2.isHardwareAccelerated();
        if (!isHardwareAccelerated) {
            long j11 = cVar2.f3075t;
            float f12 = (int) (j11 >> 32);
            float f13 = (int) (j11 & 4294967295L);
            long j12 = cVar2.u;
            float f14 = ((int) (j12 >> 32)) + f12;
            float f15 = f13 + ((int) (j12 & 4294967295L));
            float alpha = eVar.getAlpha();
            C0070n e10 = eVar.e();
            int v11 = eVar.v();
            if (alpha < 1.0f || v11 != 3 || e10 != null || eVar.d() == 1) {
                C0065i c0065i = cVar2.f3071p;
                if (c0065i == null) {
                    c0065i = M.g();
                    cVar2.f3071p = c0065i;
                }
                c0065i.g(alpha);
                c0065i.h(v11);
                c0065i.j(e10);
                f6 = f12;
                a2.saveLayer(f6, f13, f14, f15, (Paint) c0065i.f304b);
            } else {
                a2.save();
                f6 = f12;
            }
            a2.translate(f6, f13);
            a2.concat(eVar.t());
        }
        boolean z12 = !isHardwareAccelerated && cVar2.f3077w;
        if (z12) {
            v10.k();
            M d7 = cVar2.d();
            if (d7 instanceof H) {
                InterfaceC0074s.f(v10, ((H) d7).f234e);
            } else if (d7 instanceof I) {
                C0067k c0067k = cVar2.m;
                if (c0067k != null) {
                    c0067k.f309a.rewind();
                } else {
                    c0067k = AbstractC0069m.a();
                    cVar2.m = c0067k;
                }
                C0067k.a(c0067k, ((I) d7).f235e);
                v10.n(c0067k);
            } else {
                if (!(d7 instanceof G)) {
                    throw new NoWhenBranchMatchedException();
                }
                v10.n(((G) d7).f233e);
            }
        }
        if (cVar3 != null) {
            D0.a aVar = cVar3.f3073r;
            if (!aVar.f3050a) {
                D.a("Only add dependencies during a tracking");
            }
            C5253K c5253k = (C5253K) aVar.f3053d;
            if (c5253k != null) {
                Intrinsics.checkNotNull(c5253k);
                c5253k.a(cVar2);
            } else if (((D0.c) aVar.f3051b) != null) {
                C5253K c5253k2 = T.f57899a;
                C5253K c5253k3 = new C5253K();
                D0.c cVar4 = (D0.c) aVar.f3051b;
                Intrinsics.checkNotNull(cVar4);
                c5253k3.a(cVar4);
                c5253k3.a(cVar2);
                aVar.f3053d = c5253k3;
                aVar.f3051b = null;
            } else {
                aVar.f3051b = cVar2;
            }
            C5253K c5253k4 = (C5253K) aVar.f3054e;
            if (c5253k4 != null) {
                Intrinsics.checkNotNull(c5253k4);
                z10 = !c5253k4.l(cVar2);
            } else if (((D0.c) aVar.f3052c) != cVar2) {
                z10 = true;
            } else {
                aVar.f3052c = null;
                z10 = false;
            }
            if (z10) {
                cVar2.f3072q++;
            }
        }
        if (AbstractC0060d.a(v10).isHardwareAccelerated()) {
            z5 = z11;
            canvas = a2;
            z6 = z12;
            eVar.a(v10);
        } else {
            C0.b bVar2 = cVar2.f3070o;
            if (bVar2 == null) {
                bVar2 = new C0.b();
                cVar2.f3070o = bVar2;
            }
            i iVar2 = bVar2.f2201b;
            InterfaceC4633e interfaceC4633e = cVar2.f3059b;
            t tVar = cVar2.f3060c;
            long k10 = s.k(cVar2.u);
            C0.a aVar2 = ((C0.b) iVar2.f28679d).f2200a;
            InterfaceC4633e interfaceC4633e2 = aVar2.f2196a;
            t tVar2 = aVar2.f2197b;
            InterfaceC0074s v12 = iVar2.v();
            canvas = a2;
            z6 = z12;
            long G5 = iVar2.G();
            z5 = z11;
            D0.c cVar5 = (D0.c) iVar2.f28678c;
            iVar2.M(interfaceC4633e);
            iVar2.N(tVar);
            iVar2.L(v10);
            iVar2.O(k10);
            iVar2.f28678c = cVar2;
            v10.k();
            try {
                cVar2.c(bVar2);
            } finally {
                v10.i();
                iVar2.M(interfaceC4633e2);
                iVar2.N(tVar2);
                iVar2.L(v12);
                iVar2.O(G5);
                iVar2.f28678c = cVar5;
            }
        }
        if (z6) {
            v10.i();
        }
        if (z5) {
            v10.l();
        }
        if (isHardwareAccelerated) {
            return;
        }
        canvas.restore();
    }

    @Override // Q0.InterfaceC0716w
    public final long J(long j10) {
        if (!P0().n) {
            P0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((AndroidComposeView) S0.N.a(this.f20990p)).q(O(j10));
    }

    public final void J0(InterfaceC0074s interfaceC0074s, D0.c cVar) {
        InterfaceC0074s interfaceC0074s2;
        D0.c cVar2;
        AbstractC4836q Q02 = Q0(4);
        if (Q02 == null) {
            e1(interfaceC0074s, cVar);
            return;
        }
        LayoutNode layoutNode = this.f20990p;
        layoutNode.getClass();
        S0.M sharedDrawScope = S0.N.a(layoutNode).getSharedDrawScope();
        long k10 = s.k(this.f12599c);
        sharedDrawScope.getClass();
        j0.e eVar = null;
        while (Q02 != null) {
            if (Q02 instanceof InterfaceC0883s) {
                interfaceC0074s2 = interfaceC0074s;
                cVar2 = cVar;
                sharedDrawScope.b(interfaceC0074s2, k10, this, (InterfaceC0883s) Q02, cVar2);
            } else {
                interfaceC0074s2 = interfaceC0074s;
                cVar2 = cVar;
                if ((Q02.f55000c & 4) != 0 && (Q02 instanceof AbstractC0881p)) {
                    int i10 = 0;
                    for (AbstractC4836q abstractC4836q = ((AbstractC0881p) Q02).f14868p; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
                        if ((abstractC4836q.f55000c & 4) != 0) {
                            i10++;
                            if (i10 == 1) {
                                Q02 = abstractC4836q;
                            } else {
                                if (eVar == null) {
                                    eVar = new j0.e(new AbstractC4836q[16]);
                                }
                                if (Q02 != null) {
                                    eVar.b(Q02);
                                    Q02 = null;
                                }
                                eVar.b(abstractC4836q);
                            }
                        }
                    }
                    if (i10 == 1) {
                        interfaceC0074s = interfaceC0074s2;
                        cVar = cVar2;
                    }
                }
            }
            Q02 = AbstractC0880o.b(eVar);
            interfaceC0074s = interfaceC0074s2;
            cVar = cVar2;
        }
    }

    public abstract void K0();

    public final NodeCoordinator L0(NodeCoordinator nodeCoordinator) {
        LayoutNode layoutNode = nodeCoordinator.f20990p;
        LayoutNode layoutNode2 = this.f20990p;
        if (layoutNode == layoutNode2) {
            AbstractC4836q P02 = nodeCoordinator.P0();
            AbstractC4836q P03 = P0();
            if (!P03.f54998a.n) {
                P0.a.b("visitLocalAncestors called on an unattached node");
            }
            for (AbstractC4836q abstractC4836q = P03.f54998a.f55002e; abstractC4836q != null; abstractC4836q = abstractC4836q.f55002e) {
                if ((abstractC4836q.f55000c & 2) != 0 && abstractC4836q == P02) {
                    return nodeCoordinator;
                }
            }
            return this;
        }
        while (layoutNode.f20962o > layoutNode2.f20962o) {
            layoutNode = layoutNode.v();
            Intrinsics.checkNotNull(layoutNode);
        }
        LayoutNode layoutNode3 = layoutNode2;
        while (layoutNode3.f20962o > layoutNode.f20962o) {
            layoutNode3 = layoutNode3.v();
            Intrinsics.checkNotNull(layoutNode3);
        }
        while (layoutNode != layoutNode3) {
            layoutNode = layoutNode.v();
            layoutNode3 = layoutNode3.v();
            if (layoutNode == null || layoutNode3 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (layoutNode3 != layoutNode2) {
            if (layoutNode != nodeCoordinator.f20990p) {
                return (a) layoutNode.f20938E.f14817d;
            }
            return nodeCoordinator;
        }
        return this;
    }

    @Override // Q0.InterfaceC0716w
    public final InterfaceC0716w M() {
        if (!P0().n) {
            P0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        Z0();
        return this.f20990p.getOuterCoordinator$ui_release().f20992r;
    }

    public final long M0(long j10) {
        long j11 = this.f20980A;
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - ((int) (j11 >> 32));
        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - ((int) (j11 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        s0 s0Var = this.f20989J;
        return s0Var != null ? ((D0) s0Var).c(floatToRawIntBits, true) : floatToRawIntBits;
    }

    public abstract S0.T N0();

    @Override // Q0.InterfaceC0716w
    public final long O(long j10) {
        if (!P0().n) {
            P0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        Z0();
        for (NodeCoordinator nodeCoordinator = this; nodeCoordinator != null; nodeCoordinator = nodeCoordinator.f20992r) {
            j10 = nodeCoordinator.k1(j10);
        }
        return j10;
    }

    public final long O0() {
        return this.f20995v.r0(this.f20990p.f20972z.d());
    }

    @Override // S0.v0
    public final boolean P() {
        return (this.f20989J == null || this.f20993s || !this.f20990p.J()) ? false : true;
    }

    public abstract AbstractC4836q P0();

    public final AbstractC4836q Q0(int i10) {
        boolean g8 = l0.g(i10);
        AbstractC4836q P02 = P0();
        if (!g8 && (P02 = P02.f55002e) == null) {
            return null;
        }
        for (AbstractC4836q R02 = R0(g8); R02 != null && (R02.f55001d & i10) != 0; R02 = R02.f55003f) {
            if ((R02.f55000c & i10) != 0) {
                return R02;
            }
            if (R02 == P02) {
                return null;
            }
        }
        return null;
    }

    public final AbstractC4836q R0(boolean z5) {
        AbstractC4836q P02;
        LayoutNode layoutNode = this.f20990p;
        if (layoutNode.getOuterCoordinator$ui_release() == this) {
            return (AbstractC4836q) layoutNode.f20938E.f14820g;
        }
        if (!z5) {
            NodeCoordinator nodeCoordinator = this.f20992r;
            if (nodeCoordinator != null) {
                return nodeCoordinator.P0();
            }
            return null;
        }
        NodeCoordinator nodeCoordinator2 = this.f20992r;
        if (nodeCoordinator2 == null || (P02 = nodeCoordinator2.P0()) == null) {
            return null;
        }
        return P02.f55003f;
    }

    public final void S0(AbstractC4836q abstractC4836q, C0864e c0864e, long j10, C0887w c0887w, int i10, boolean z5) {
        if (abstractC4836q == null) {
            V0(c0864e, j10, c0887w, i10, z5);
            return;
        }
        int i11 = c0887w.f14888c;
        C5248F c5248f = c0887w.f14886a;
        c0887w.n(i11 + 1, c5248f.f57894b);
        c0887w.f14888c++;
        c5248f.g(abstractC4836q);
        c0887w.f14887b.a(AbstractC0882q.a(-1.0f, z5, false));
        S0(AbstractC0882q.c(abstractC4836q, c0864e.c()), c0864e, j10, c0887w, i10, z5);
        c0887w.f14888c = i11;
    }

    public final void T0(AbstractC4836q abstractC4836q, C0864e c0864e, long j10, C0887w c0887w, int i10, boolean z5, float f6) {
        if (abstractC4836q == null) {
            V0(c0864e, j10, c0887w, i10, z5);
            return;
        }
        int i11 = c0887w.f14888c;
        C5248F c5248f = c0887w.f14886a;
        c0887w.n(i11 + 1, c5248f.f57894b);
        c0887w.f14888c++;
        c5248f.g(abstractC4836q);
        c0887w.f14887b.a(AbstractC0882q.a(f6, z5, false));
        d1(AbstractC0882q.c(abstractC4836q, c0864e.c()), c0864e, j10, c0887w, i10, z5, f6, true);
        c0887w.f14888c = i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c2, code lost:
    
        if (S0.AbstractC0882q.d(r18.f(), S0.AbstractC0882q.a(r2, r7, false)) > 0) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U0(S0.C0864e r15, long r16, S0.C0887w r18, int r19, boolean r20) {
        /*
            r14 = this;
            r3 = r16
            r5 = r18
            r6 = r19
            int r0 = r15.c()
            t0.q r1 = r14.Q0(r0)
            boolean r0 = r14.q1(r3)
            r8 = 0
            r9 = 2139095040(0x7f800000, float:Infinity)
            r10 = 2147483647(0x7fffffff, float:NaN)
            r11 = 1
            if (r0 != 0) goto L4b
            if (r6 != r11) goto L4a
            long r11 = r14.O0()
            float r0 = r14.H0(r3, r11)
            int r2 = java.lang.Float.floatToRawIntBits(r0)
            r2 = r2 & r10
            if (r2 >= r9) goto L4a
            int r2 = r5.f14888c
            int r7 = kotlin.collections.CollectionsKt.O(r5)
            if (r2 != r7) goto L35
            goto L43
        L35:
            long r7 = S0.AbstractC0882q.a(r0, r8, r8)
            long r9 = r5.f()
            int r2 = S0.AbstractC0882q.d(r9, r7)
            if (r2 <= 0) goto L4a
        L43:
            r7 = 0
            r2 = r15
            r8 = r0
            r0 = r14
            r0.T0(r1, r2, r3, r5, r6, r7, r8)
        L4a:
            return
        L4b:
            if (r1 != 0) goto L51
            r14.V0(r15, r16, r18, r19, r20)
            return
        L51:
            r0 = 32
            long r2 = r16 >> r0
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r16 & r2
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r3 = 0
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 < 0) goto L8f
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 < 0) goto L8f
            int r3 = r14.X()
            float r3 = (float) r3
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L8f
            int r0 = r14.W()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L8f
            r0 = r14
            r2 = r15
            r3 = r16
            r5 = r18
            r6 = r19
            r7 = r20
            r0.S0(r1, r2, r3, r5, r6, r7)
            return
        L8f:
            r3 = r16
            r5 = r18
            r6 = r19
            if (r6 != r11) goto La0
            long r12 = r14.O0()
            float r2 = r14.H0(r3, r12)
            goto La2
        La0:
            r2 = 2139095040(0x7f800000, float:Infinity)
        La2:
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            r7 = r7 & r10
            if (r7 >= r9) goto Lc9
            int r7 = r5.f14888c
            int r9 = kotlin.collections.CollectionsKt.O(r5)
            if (r7 != r9) goto Lb4
            r7 = r20
            goto Lc4
        Lb4:
            r7 = r20
            long r9 = S0.AbstractC0882q.a(r2, r7, r8)
            long r12 = r5.f()
            int r9 = S0.AbstractC0882q.d(r12, r9)
            if (r9 <= 0) goto Lcb
        Lc4:
            r9 = r11
        Lc5:
            r0 = r14
            r8 = r2
            r2 = r15
            goto Lcd
        Lc9:
            r7 = r20
        Lcb:
            r9 = r8
            goto Lc5
        Lcd:
            r0.d1(r1, r2, r3, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.U0(S0.e, long, S0.w, int, boolean):void");
    }

    public void V0(C0864e c0864e, long j10, C0887w c0887w, int i10, boolean z5) {
        NodeCoordinator nodeCoordinator = this.f20991q;
        if (nodeCoordinator != null) {
            nodeCoordinator.U0(c0864e, nodeCoordinator.M0(j10), c0887w, i10, z5);
        }
    }

    public final void W0() {
        s0 s0Var = this.f20989J;
        if (s0Var != null) {
            s0Var.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = this.f20992r;
        if (nodeCoordinator != null) {
            nodeCoordinator.W0();
        }
    }

    public final boolean X0() {
        if (this.f20989J != null && this.f20997x <= BitmapDescriptorFactory.HUE_RED) {
            return true;
        }
        NodeCoordinator nodeCoordinator = this.f20992r;
        if (nodeCoordinator != null) {
            return nodeCoordinator.X0();
        }
        return false;
    }

    public final long Y0(InterfaceC0716w interfaceC0716w, long j10) {
        if (interfaceC0716w instanceof K) {
            K k10 = (K) interfaceC0716w;
            k10.f12577a.f14706p.Z0();
            return k10.b(this, j10 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        NodeCoordinator j12 = j1(interfaceC0716w);
        j12.Z0();
        NodeCoordinator L02 = L0(j12);
        while (j12 != L02) {
            j10 = j12.k1(j10);
            j12 = j12.f20992r;
            Intrinsics.checkNotNull(j12);
        }
        return F0(L02, j10);
    }

    public final void Z0() {
        this.f20990p.f20939F.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r7v7, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void a1() {
        AbstractC4836q abstractC4836q;
        boolean g8 = l0.g(128);
        AbstractC4836q R02 = R0(g8);
        if (R02 == null || (R02.f54998a.f55001d & 128) == 0) {
            return;
        }
        AbstractC4681f j10 = C4430a.j();
        Function1 e10 = j10 != null ? j10.e() : null;
        AbstractC4681f n = C4430a.n(j10);
        try {
            if (g8) {
                abstractC4836q = P0();
            } else {
                abstractC4836q = P0().f55002e;
                if (abstractC4836q == null) {
                    Unit unit = Unit.INSTANCE;
                    C4430a.r(j10, n, e10);
                }
            }
            for (AbstractC4836q R03 = R0(g8); R03 != null && (R03.f55001d & 128) != 0; R03 = R03.f55003f) {
                if ((R03.f55000c & 128) != 0) {
                    AbstractC0881p abstractC0881p = R03;
                    ?? r82 = 0;
                    while (abstractC0881p != 0) {
                        if (abstractC0881p instanceof S0.B) {
                            ((S0.B) abstractC0881p).i(this.f12599c);
                        } else if ((abstractC0881p.f55000c & 128) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                            AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                            int i10 = 0;
                            abstractC0881p = abstractC0881p;
                            r82 = r82;
                            while (abstractC4836q2 != null) {
                                if ((abstractC4836q2.f55000c & 128) != 0) {
                                    i10++;
                                    r82 = r82;
                                    if (i10 == 1) {
                                        abstractC0881p = abstractC4836q2;
                                    } else {
                                        if (r82 == 0) {
                                            r82 = new j0.e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC0881p != 0) {
                                            r82.b(abstractC0881p);
                                            abstractC0881p = 0;
                                        }
                                        r82.b(abstractC4836q2);
                                    }
                                }
                                abstractC4836q2 = abstractC4836q2.f55003f;
                                abstractC0881p = abstractC0881p;
                                r82 = r82;
                            }
                            if (i10 == 1) {
                            }
                        }
                        abstractC0881p = AbstractC0880o.b(r82);
                    }
                }
                if (R03 == abstractC4836q) {
                    break;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            C4430a.r(j10, n, e10);
        } catch (Throwable th2) {
            C4430a.r(j10, n, e10);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    public final void b1() {
        boolean g8 = l0.g(128);
        AbstractC4836q P02 = P0();
        if (!g8 && (P02 = P02.f55002e) == null) {
            return;
        }
        for (AbstractC4836q R02 = R0(g8); R02 != null && (R02.f55001d & 128) != 0; R02 = R02.f55003f) {
            if ((R02.f55000c & 128) != 0) {
                AbstractC0881p abstractC0881p = R02;
                ?? r5 = 0;
                while (abstractC0881p != 0) {
                    if (abstractC0881p instanceof S0.B) {
                        ((S0.B) abstractC0881p).c0(this);
                    } else if ((abstractC0881p.f55000c & 128) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                        AbstractC4836q abstractC4836q = abstractC0881p.f14868p;
                        int i10 = 0;
                        abstractC0881p = abstractC0881p;
                        r5 = r5;
                        while (abstractC4836q != null) {
                            if ((abstractC4836q.f55000c & 128) != 0) {
                                i10++;
                                r5 = r5;
                                if (i10 == 1) {
                                    abstractC0881p = abstractC4836q;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new j0.e(new AbstractC4836q[16]);
                                    }
                                    if (abstractC0881p != 0) {
                                        r5.b(abstractC0881p);
                                        abstractC0881p = 0;
                                    }
                                    r5.b(abstractC4836q);
                                }
                            }
                            abstractC4836q = abstractC4836q.f55003f;
                            abstractC0881p = abstractC0881p;
                            r5 = r5;
                        }
                        if (i10 == 1) {
                        }
                    }
                    abstractC0881p = AbstractC0880o.b(r5);
                }
            }
            if (R02 == P02) {
                return;
            }
        }
    }

    @Override // Q0.InterfaceC0716w
    public final long c(InterfaceC0716w interfaceC0716w, long j10) {
        return Y0(interfaceC0716w, j10);
    }

    public final void c1() {
        this.f20993s = true;
        this.f20987H.invoke();
        h1();
        if (n.a(this.f20980A, 0L)) {
            return;
        }
        this.f20990p.Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    public final void d1(AbstractC4836q abstractC4836q, C0864e c0864e, long j10, C0887w c0887w, int i10, boolean z5, float f6, boolean z6) {
        AbstractC4836q b7;
        if (abstractC4836q == null) {
            V0(c0864e, j10, c0887w, i10, z5);
            return;
        }
        int i11 = i10;
        if (i11 == 3 || i11 == 4) {
            AbstractC0881p abstractC0881p = abstractC4836q;
            j0.e eVar = null;
            while (true) {
                if (abstractC0881p == 0) {
                    break;
                }
                if (abstractC0881p instanceof z0) {
                    long N4 = ((z0) abstractC0881p).N();
                    int i12 = (int) (j10 >> 32);
                    float intBitsToFloat = Float.intBitsToFloat(i12);
                    LayoutNode layoutNode = this.f20990p;
                    t tVar = layoutNode.f20971y;
                    int i13 = G0.f14651b;
                    long j11 = Long.MIN_VALUE & N4;
                    if (intBitsToFloat >= (-((j11 == 0 || tVar == t.f54259a) ? C0864e.b(0, N4) : C0864e.b(2, N4)))) {
                        if (Float.intBitsToFloat(i12) < X() + ((j11 == 0 || layoutNode.f20971y == t.f54259a) ? C0864e.b(2, N4) : C0864e.b(0, N4))) {
                            int i14 = (int) (j10 & 4294967295L);
                            if (Float.intBitsToFloat(i14) >= (-C0864e.b(1, N4))) {
                                if (Float.intBitsToFloat(i14) < C0864e.b(3, N4) + W()) {
                                    C0875j0 c0875j0 = new C0875j0(this, abstractC4836q, c0864e, j10, c0887w, i11, z5, f6, z6);
                                    C5244B c5244b = c0887w.f14887b;
                                    C5248F c5248f = c0887w.f14886a;
                                    if (c0887w.f14888c == CollectionsKt.O(c0887w)) {
                                        int i15 = c0887w.f14888c;
                                        c0887w.n(i15 + 1, c5248f.f57894b);
                                        c0887w.f14888c++;
                                        c5248f.g(abstractC4836q);
                                        c5244b.a(AbstractC0882q.a(BitmapDescriptorFactory.HUE_RED, z5, true));
                                        c0875j0.invoke();
                                        c0887w.f14888c = i15;
                                        return;
                                    }
                                    long f10 = c0887w.f();
                                    int i16 = c0887w.f14888c;
                                    if (!AbstractC0882q.l(f10)) {
                                        if (AbstractC0882q.h(f10) > BitmapDescriptorFactory.HUE_RED) {
                                            int i17 = c0887w.f14888c;
                                            c0887w.n(i17 + 1, c5248f.f57894b);
                                            c0887w.f14888c++;
                                            c5248f.g(abstractC4836q);
                                            c5244b.a(AbstractC0882q.a(BitmapDescriptorFactory.HUE_RED, z5, true));
                                            c0875j0.invoke();
                                            c0887w.f14888c = i17;
                                            return;
                                        }
                                        return;
                                    }
                                    int O6 = CollectionsKt.O(c0887w);
                                    c0887w.f14888c = O6;
                                    c0887w.n(O6 + 1, c5248f.f57894b);
                                    c0887w.f14888c++;
                                    c5248f.g(abstractC4836q);
                                    c5244b.a(AbstractC0882q.a(BitmapDescriptorFactory.HUE_RED, z5, true));
                                    c0875j0.invoke();
                                    c0887w.f14888c = O6;
                                    if (AbstractC0882q.h(c0887w.f()) < BitmapDescriptorFactory.HUE_RED) {
                                        c0887w.n(i16 + 1, c0887w.f14888c + 1);
                                    }
                                    c0887w.f14888c = i16;
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    if ((abstractC0881p.f55000c & 16) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                        AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                        int i18 = 0;
                        b7 = abstractC0881p;
                        eVar = eVar;
                        while (abstractC4836q2 != null) {
                            if ((abstractC4836q2.f55000c & 16) != 0) {
                                i18++;
                                eVar = eVar;
                                if (i18 == 1) {
                                    b7 = abstractC4836q2;
                                } else {
                                    if (eVar == null) {
                                        eVar = new j0.e(new AbstractC4836q[16]);
                                    }
                                    if (b7 != null) {
                                        eVar.b(b7);
                                        b7 = null;
                                    }
                                    eVar.b(abstractC4836q2);
                                }
                            }
                            abstractC4836q2 = abstractC4836q2.f55003f;
                            b7 = b7;
                            eVar = eVar;
                        }
                        if (i18 == 1) {
                            i11 = i10;
                            abstractC0881p = b7;
                            eVar = eVar;
                        }
                    }
                    b7 = AbstractC0880o.b(eVar);
                    i11 = i10;
                    abstractC0881p = b7;
                    eVar = eVar;
                }
            }
        }
        if (z6) {
            T0(abstractC4836q, c0864e, j10, c0887w, i10, z5, f6);
            return;
        }
        switch (c0864e.f14785a) {
            case 1:
                ?? r5 = 0;
                AbstractC0881p abstractC0881p2 = abstractC4836q;
                while (abstractC0881p2 != 0) {
                    if (abstractC0881p2 instanceof z0) {
                        ((z0) abstractC0881p2).u();
                    } else if ((abstractC0881p2.f55000c & 16) != 0 && (abstractC0881p2 instanceof AbstractC0881p)) {
                        AbstractC4836q abstractC4836q3 = abstractC0881p2.f14868p;
                        int i19 = 0;
                        abstractC0881p2 = abstractC0881p2;
                        r5 = r5;
                        while (abstractC4836q3 != null) {
                            if ((abstractC4836q3.f55000c & 16) != 0) {
                                i19++;
                                r5 = r5;
                                if (i19 == 1) {
                                    abstractC0881p2 = abstractC4836q3;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new j0.e(new AbstractC4836q[16]);
                                    }
                                    if (abstractC0881p2 != 0) {
                                        r5.b(abstractC0881p2);
                                        abstractC0881p2 = 0;
                                    }
                                    r5.b(abstractC4836q3);
                                }
                            }
                            abstractC4836q3 = abstractC4836q3.f55003f;
                            abstractC0881p2 = abstractC0881p2;
                            r5 = r5;
                        }
                        if (i19 == 1) {
                        }
                    }
                    abstractC0881p2 = AbstractC0880o.b(r5);
                }
                break;
        }
        d1(AbstractC0882q.c(abstractC4836q, c0864e.c()), c0864e, j10, c0887w, i10, z5, f6, false);
    }

    public abstract void e1(InterfaceC0074s interfaceC0074s, D0.c cVar);

    @Override // Q0.InterfaceC0716w
    public final boolean f() {
        return P0().n;
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f20990p.f20970x.f0();
    }

    public final void f1(long j10, float f6, Function1 function1) {
        o1(function1, false);
        boolean a2 = n.a(this.f20980A, j10);
        LayoutNode layoutNode = this.f20990p;
        if (!a2) {
            ((AndroidComposeView) S0.N.a(layoutNode)).I(-4.0f);
            this.f20980A = j10;
            layoutNode.f20939F.f14690p.n0();
            s0 s0Var = this.f20989J;
            if (s0Var != null) {
                ((D0) s0Var).d(j10);
            } else {
                NodeCoordinator nodeCoordinator = this.f20992r;
                if (nodeCoordinator != null) {
                    nodeCoordinator.W0();
                }
            }
            layoutNode.Q();
            c.B0(this);
            u0 u0Var = layoutNode.m;
            if (u0Var != null) {
                ((AndroidComposeView) u0Var).v(layoutNode);
            }
        }
        this.f20981B = f6;
        if (!this.f21012k) {
            n0(v0());
        }
        if (this == layoutNode.getOuterCoordinator$ui_release()) {
            S0.N.a(layoutNode).getRectManager().g(layoutNode, !layoutNode.f20939F.f14690p.f14767k);
        }
    }

    @Override // Q0.InterfaceC0716w
    public final long g() {
        return this.f12599c;
    }

    public final void g1(C5363a c5363a, boolean z5, boolean z6) {
        s0 s0Var = this.f20989J;
        if (s0Var != null) {
            if (this.f20994t) {
                if (z6) {
                    long O02 = O0();
                    float intBitsToFloat = Float.intBitsToFloat((int) (O02 >> 32)) / 2.0f;
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (O02 & 4294967295L)) / 2.0f;
                    long j10 = this.f12599c;
                    c5363a.a(-intBitsToFloat, -intBitsToFloat2, ((int) (j10 >> 32)) + intBitsToFloat, ((int) (j10 & 4294967295L)) + intBitsToFloat2);
                } else if (z5) {
                    long j11 = this.f12599c;
                    c5363a.a(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (int) (j11 >> 32), (int) (j11 & 4294967295L));
                }
                if (c5363a.b()) {
                    return;
                }
            }
            D0 d02 = (D0) s0Var;
            float[] b7 = d02.b();
            if (!d02.f15207s) {
                if (b7 == null) {
                    c5363a.f58654a = BitmapDescriptorFactory.HUE_RED;
                    c5363a.f58655b = BitmapDescriptorFactory.HUE_RED;
                    c5363a.f58656c = BitmapDescriptorFactory.HUE_RED;
                    c5363a.f58657d = BitmapDescriptorFactory.HUE_RED;
                } else {
                    F.c(b7, c5363a);
                }
            }
        }
        long j12 = this.f20980A;
        float f6 = (int) (j12 >> 32);
        c5363a.f58654a += f6;
        c5363a.f58656c += f6;
        float f10 = (int) (j12 & 4294967295L);
        c5363a.f58655b += f10;
        c5363a.f58657d += f10;
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f20990p.f20970x.getDensity();
    }

    @Override // Q0.r
    public final t getLayoutDirection() {
        return this.f20990p.f20971y;
    }

    public final void h1() {
        if (this.f20989J != null) {
            o1(null, false);
            this.f20990p.Z(false);
        }
    }

    @Override // Q0.InterfaceC0716w
    public final long i(long j10) {
        if (!P0().n) {
            P0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        InterfaceC0716w h6 = j0.h(this);
        AndroidComposeView androidComposeView = (AndroidComposeView) S0.N.a(this.f20990p);
        androidComposeView.z();
        return Y0(h6, C5364b.e(F.b(j10, androidComposeView.f21044T), h6.O(0L)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00e2, code lost:
    
        if (r2.f57851e != 0) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [j0.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i1(Q0.N r20) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.i1(Q0.N):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // Q0.b0, Q0.L
    public final Object j() {
        LayoutNode layoutNode = this.f20990p;
        if (!layoutNode.f20938E.n(64)) {
            return null;
        }
        P0();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (AbstractC4836q abstractC4836q = (F0) layoutNode.f20938E.f14819f; abstractC4836q != null; abstractC4836q = abstractC4836q.f55002e) {
            if ((abstractC4836q.f55000c & 64) != 0) {
                ?? r6 = 0;
                AbstractC0881p abstractC0881p = abstractC4836q;
                while (abstractC0881p != 0) {
                    if (abstractC0881p instanceof x0) {
                        objectRef.f50892a = ((x0) abstractC0881p).M(layoutNode.f20970x, objectRef.f50892a);
                    } else if ((abstractC0881p.f55000c & 64) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                        AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                        int i10 = 0;
                        abstractC0881p = abstractC0881p;
                        r6 = r6;
                        while (abstractC4836q2 != null) {
                            if ((abstractC4836q2.f55000c & 64) != 0) {
                                i10++;
                                r6 = r6;
                                if (i10 == 1) {
                                    abstractC0881p = abstractC4836q2;
                                } else {
                                    if (r6 == 0) {
                                        r6 = new j0.e(new AbstractC4836q[16]);
                                    }
                                    if (abstractC0881p != 0) {
                                        r6.b(abstractC0881p);
                                        abstractC0881p = 0;
                                    }
                                    r6.b(abstractC4836q2);
                                }
                            }
                            abstractC4836q2 = abstractC4836q2.f55003f;
                            abstractC0881p = abstractC0881p;
                            r6 = r6;
                        }
                        if (i10 == 1) {
                        }
                    }
                    abstractC0881p = AbstractC0880o.b(r6);
                }
            }
        }
        return objectRef.f50892a;
    }

    public final long k1(long j10) {
        s0 s0Var = this.f20989J;
        if (s0Var != null) {
            j10 = ((D0) s0Var).c(j10, false);
        }
        long j11 = this.f20980A;
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) + ((int) (j11 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public final C5365c l1() {
        if (P0().n) {
            InterfaceC0716w h6 = j0.h(this);
            C5363a c5363a = this.f20982C;
            if (c5363a == null) {
                c5363a = new C5363a();
                this.f20982C = c5363a;
            }
            long G02 = G0(O0());
            int i10 = (int) (G02 >> 32);
            c5363a.f58654a = -Float.intBitsToFloat(i10);
            int i11 = (int) (G02 & 4294967295L);
            c5363a.f58655b = -Float.intBitsToFloat(i11);
            c5363a.f58656c = Float.intBitsToFloat(i10) + X();
            c5363a.f58657d = Float.intBitsToFloat(i11) + W();
            NodeCoordinator nodeCoordinator = this;
            while (nodeCoordinator != h6) {
                nodeCoordinator.g1(c5363a, false, true);
                if (!c5363a.b()) {
                    nodeCoordinator = nodeCoordinator.f20992r;
                    Intrinsics.checkNotNull(nodeCoordinator);
                }
            }
            return new C5365c(c5363a.f58654a, c5363a.f58655b, c5363a.f58656c, c5363a.f58657d);
        }
        return C5365c.f58659e;
    }

    public final void m1(NodeCoordinator nodeCoordinator, float[] fArr) {
        float[] a2;
        if (Intrinsics.areEqual(nodeCoordinator, this)) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.f20992r;
        Intrinsics.checkNotNull(nodeCoordinator2);
        nodeCoordinator2.m1(nodeCoordinator, fArr);
        if (!n.a(this.f20980A, 0L)) {
            float[] fArr2 = f20977O;
            F.d(fArr2);
            long j10 = this.f20980A;
            F.f(fArr2, -((int) (j10 >> 32)), -((int) (j10 & 4294967295L)));
            F.e(fArr, fArr2);
        }
        s0 s0Var = this.f20989J;
        if (s0Var == null || (a2 = ((D0) s0Var).a()) == null) {
            return;
        }
        F.e(fArr, a2);
    }

    public final void n1(NodeCoordinator nodeCoordinator, float[] fArr) {
        NodeCoordinator nodeCoordinator2 = this;
        while (!Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator)) {
            s0 s0Var = nodeCoordinator2.f20989J;
            if (s0Var != null) {
                F.e(fArr, ((D0) s0Var).b());
            }
            if (!n.a(nodeCoordinator2.f20980A, 0L)) {
                float[] fArr2 = f20977O;
                F.d(fArr2);
                F.f(fArr2, (int) (r1 >> 32), (int) (r1 & 4294967295L));
                F.e(fArr, fArr2);
            }
            nodeCoordinator2 = nodeCoordinator2.f20992r;
            Intrinsics.checkNotNull(nodeCoordinator2);
        }
    }

    public final void o1(Function1 function1, boolean z5) {
        u0 u0Var;
        j0.e eVar;
        Reference poll;
        Ck.b bVar;
        j0.e eVar2;
        Reference poll2;
        Object obj;
        LayoutNode layoutNode = this.f20990p;
        boolean z6 = (!z5 && this.u == function1 && Intrinsics.areEqual(this.f20995v, layoutNode.f20970x) && this.f20996w == layoutNode.f20971y) ? false : true;
        this.f20995v = layoutNode.f20970x;
        this.f20996w = layoutNode.f20971y;
        boolean J10 = layoutNode.J();
        C0873i0 c0873i0 = this.f20987H;
        if (!J10 || function1 == null) {
            this.u = null;
            s0 s0Var = this.f20989J;
            if (s0Var != null) {
                D0 d02 = (D0) s0Var;
                AndroidComposeView androidComposeView = d02.f15193c;
                if (!M.o(d02.b())) {
                    layoutNode.Q();
                }
                d02.f15194d = null;
                d02.f15195e = null;
                d02.f15197g = true;
                if (d02.f15200j) {
                    d02.f15200j = false;
                    androidComposeView.t(d02, false);
                }
                A0.A a2 = d02.f15192b;
                if (a2 != null) {
                    a2.b(d02.f15191a);
                    Y.i iVar = androidComposeView.f21072j1;
                    do {
                        ReferenceQueue referenceQueue = (ReferenceQueue) iVar.f18535b;
                        eVar = (j0.e) iVar.f18534a;
                        poll = referenceQueue.poll();
                        if (poll != null) {
                            eVar.m(poll);
                        }
                    } while (poll != null);
                    eVar.b(new WeakReference(d02, (ReferenceQueue) iVar.f18535b));
                    androidComposeView.f21094x.remove(d02);
                }
                layoutNode.f20942I = true;
                c0873i0.invoke();
                if (P0().n && layoutNode.K() && (u0Var = layoutNode.m) != null) {
                    ((AndroidComposeView) u0Var).v(layoutNode);
                }
            }
            this.f20989J = null;
            this.f20988I = false;
            return;
        }
        this.u = function1;
        if (this.f20989J != null) {
            if (z6 && p1(true)) {
                layoutNode.Q();
                S0.N.a(layoutNode).getRectManager().f(layoutNode);
                return;
            }
            return;
        }
        u0 a10 = S0.N.a(layoutNode);
        Ck.b bVar2 = this.f20986G;
        if (bVar2 == null) {
            Ck.b bVar3 = new Ck.b(2, this, new C0873i0(this, 0));
            this.f20986G = bVar3;
            bVar = bVar3;
        } else {
            bVar = bVar2;
        }
        AndroidComposeView androidComposeView2 = (AndroidComposeView) a10;
        Y.i iVar2 = androidComposeView2.f21072j1;
        do {
            ReferenceQueue referenceQueue2 = (ReferenceQueue) iVar2.f18535b;
            eVar2 = (j0.e) iVar2.f18534a;
            poll2 = referenceQueue2.poll();
            if (poll2 != null) {
                eVar2.m(poll2);
            }
        } while (poll2 != null);
        while (true) {
            int i10 = eVar2.f49737c;
            if (i10 == 0) {
                obj = null;
                break;
            } else {
                obj = ((Reference) eVar2.n(i10 - 1)).get();
                if (obj != null) {
                    break;
                }
            }
        }
        s0 s0Var2 = (s0) obj;
        if (s0Var2 != null) {
            D0 d03 = (D0) s0Var2;
            A0.A a11 = d03.f15192b;
            if (a11 == null) {
                throw AbstractC4307q.j("currently reuse is only supported when we manage the layer lifecycle");
            }
            if (!d03.f15191a.f3074s) {
                P0.a.a("layer should have been released before reuse");
            }
            d03.f15191a = a11.a();
            d03.f15197g = false;
            d03.f15194d = bVar;
            d03.f15195e = c0873i0;
            d03.f15205q = false;
            d03.f15206r = false;
            d03.f15207s = true;
            F.d(d03.f15198h);
            float[] fArr = d03.f15199i;
            if (fArr != null) {
                F.d(fArr);
            }
            d03.f15203o = W.f283b;
            d03.f15208t = false;
            long j10 = Integer.MAX_VALUE;
            d03.f15196f = (j10 & 4294967295L) | (j10 << 32);
            d03.f15204p = null;
            d03.n = 0;
        } else {
            s0Var2 = new D0(androidComposeView2.getGraphicsContext().a(), androidComposeView2.getGraphicsContext(), androidComposeView2, bVar, c0873i0);
        }
        D0 d04 = (D0) s0Var2;
        d04.e(this.f12599c);
        d04.d(this.f20980A);
        this.f20989J = s0Var2;
        p1(true);
        layoutNode.f20942I = true;
        c0873i0.invoke();
    }

    @Override // androidx.compose.ui.node.c
    public final c p0() {
        return this.f20991q;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p1(boolean r33) {
        /*
            Method dump skipped, instructions count: 1113
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.p1(boolean):boolean");
    }

    @Override // Q0.InterfaceC0716w
    public final void q(InterfaceC0716w interfaceC0716w, float[] fArr) {
        NodeCoordinator j12 = j1(interfaceC0716w);
        j12.Z0();
        NodeCoordinator L02 = L0(j12);
        F.d(fArr);
        j12.n1(L02, fArr);
        m1(L02, fArr);
    }

    @Override // androidx.compose.ui.node.c, S0.InterfaceC0861c0
    public final LayoutNode q0() {
        return this.f20990p;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean q1(long r26) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.q1(long):boolean");
    }

    @Override // androidx.compose.ui.node.c
    public final InterfaceC0716w s0() {
        return this;
    }

    @Override // Q0.InterfaceC0716w
    public final long u(long j10) {
        if (!P0().n) {
            P0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return Y0(j0.h(this), ((AndroidComposeView) S0.N.a(this.f20990p)).D(j10));
    }

    @Override // androidx.compose.ui.node.c
    public final boolean u0() {
        return this.f20998y != null;
    }

    @Override // Q0.InterfaceC0716w
    public final C5365c v(InterfaceC0716w interfaceC0716w, boolean z5) {
        if (!P0().n) {
            P0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!interfaceC0716w.f()) {
            P0.a.b("LayoutCoordinates " + interfaceC0716w + " is not attached!");
        }
        NodeCoordinator j12 = j1(interfaceC0716w);
        j12.Z0();
        NodeCoordinator L02 = L0(j12);
        C5363a c5363a = this.f20982C;
        if (c5363a == null) {
            c5363a = new C5363a();
            this.f20982C = c5363a;
        }
        c5363a.f58654a = BitmapDescriptorFactory.HUE_RED;
        c5363a.f58655b = BitmapDescriptorFactory.HUE_RED;
        c5363a.f58656c = (int) (interfaceC0716w.g() >> 32);
        c5363a.f58657d = (int) (interfaceC0716w.g() & 4294967295L);
        while (j12 != L02) {
            j12.g1(c5363a, z5, false);
            if (c5363a.b()) {
                return C5365c.f58659e;
            }
            j12 = j12.f20992r;
            Intrinsics.checkNotNull(j12);
        }
        E0(L02, c5363a, z5);
        return new C5365c(c5363a.f58654a, c5363a.f58655b, c5363a.f58656c, c5363a.f58657d);
    }

    @Override // androidx.compose.ui.node.c
    public final Q0.N v0() {
        Q0.N n = this.f20998y;
        if (n != null) {
            return n;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // androidx.compose.ui.node.c
    public final c y0() {
        return this.f20992r;
    }

    @Override // Q0.InterfaceC0716w
    public final long z(long j10) {
        long O6 = O(j10);
        AndroidComposeView androidComposeView = (AndroidComposeView) S0.N.a(this.f20990p);
        androidComposeView.z();
        return F.b(O6, androidComposeView.f21042S);
    }

    @Override // androidx.compose.ui.node.c
    public final long z0() {
        return this.f20980A;
    }
}
