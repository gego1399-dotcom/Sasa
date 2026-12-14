package S0;

import Q0.C0707m;
import android.view.View;
import androidx.compose.ui.node.LayoutNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import j0.C3901b;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

/* renamed from: S0.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0882q {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f14871a = new q0(1);

    public static final long a(float f6, boolean z5, boolean z6) {
        return (((z5 ? 1L : 0L) | (z6 ? 2L : 0L)) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
    }

    public static final int b(androidx.compose.ui.node.c cVar, C0707m c0707m) {
        androidx.compose.ui.node.c p02 = cVar.p0();
        if (p02 == null) {
            P0.a.b("Child of " + cVar + " cannot be null when calculating alignment line");
        }
        if (cVar.v0().a().containsKey(c0707m)) {
            Integer num = (Integer) cVar.v0().a().get(c0707m);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int V10 = p02.V(c0707m);
            if (V10 != Integer.MIN_VALUE) {
                p02.f21011j = true;
                cVar.f21012k = true;
                cVar.D0();
                p02.f21011j = false;
                cVar.f21012k = false;
                return V10 + ((int) (c0707m instanceof C0707m ? p02.z0() & 4294967295L : p02.z0() >> 32));
            }
        }
        return LinearLayoutManager.INVALID_OFFSET;
    }

    public static final AbstractC4836q c(InterfaceC0879n interfaceC0879n, int i10) {
        AbstractC4836q abstractC4836q = ((AbstractC4836q) interfaceC0879n).f54998a.f55003f;
        if (abstractC4836q == null || (abstractC4836q.f55001d & i10) == 0) {
            return null;
        }
        while (abstractC4836q != null) {
            int i11 = abstractC4836q.f55000c;
            if ((i11 & 2) != 0) {
                return null;
            }
            if ((i11 & i10) != 0) {
                return abstractC4836q;
            }
            abstractC4836q = abstractC4836q.f55003f;
        }
        return null;
    }

    public static final int d(long j10, long j11) {
        boolean m = m(j10);
        if (m != m(j11)) {
            return m ? -1 : 1;
        }
        return (Math.min(h(j10), h(j11)) >= BitmapDescriptorFactory.HUE_RED && l(j10) != l(j11)) ? l(j10) ? -1 : 1 : (int) Math.signum(h(j10) - h(j11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object e(InterfaceC0878m interfaceC0878m, androidx.compose.runtime.e eVar) {
        if (!((AbstractC4836q) interfaceC0878m).f54998a.n) {
            P0.a.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        p0.f fVar = (p0.f) AbstractC0880o.g(interfaceC0878m).f20934A;
        fVar.getClass();
        return C3474b.o(fVar, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [S0.I0, S0.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [t0.q] */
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
    public static final I0 f(I0 i02) {
        C0871h0 c0871h0;
        AbstractC4836q abstractC4836q = (AbstractC4836q) i02;
        if (!abstractC4836q.f54998a.n) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a.f55002e;
        LayoutNode g8 = AbstractC0880o.g(i02);
        while (g8 != null) {
            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 262144) != 0) {
                while (abstractC4836q2 != null) {
                    if ((abstractC4836q2.f55000c & 262144) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q2;
                        ?? r5 = 0;
                        while (abstractC0881p != 0) {
                            if (abstractC0881p instanceof I0) {
                                I0 i03 = (I0) abstractC0881p;
                                if (Intrinsics.areEqual(i02.g(), i03.g()) && i02.getClass() == i03.getClass()) {
                                    return i03;
                                }
                            } else if ((abstractC0881p.f55000c & 262144) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                AbstractC4836q abstractC4836q3 = abstractC0881p.f14868p;
                                int i10 = 0;
                                abstractC0881p = abstractC0881p;
                                r5 = r5;
                                while (abstractC4836q3 != null) {
                                    if ((abstractC4836q3.f55000c & 262144) != 0) {
                                        i10++;
                                        r5 = r5;
                                        if (i10 == 1) {
                                            abstractC0881p = abstractC4836q3;
                                        } else {
                                            if (r5 == 0) {
                                                r5 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC0881p != 0) {
                                                r5.b(abstractC0881p);
                                                abstractC0881p = 0;
                                            }
                                            r5.b(abstractC4836q3);
                                        }
                                    }
                                    abstractC4836q3 = abstractC4836q3.f55003f;
                                    abstractC0881p = abstractC0881p;
                                    r5 = r5;
                                }
                                if (i10 == 1) {
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r5);
                        }
                    }
                    abstractC4836q2 = abstractC4836q2.f55002e;
                }
            }
            g8 = g8.v();
            abstractC4836q2 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
        }
        return null;
    }

    public static final ArrayList g(Q0.r rVar) {
        Intrinsics.b(rVar, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        LayoutNode q02 = ((InterfaceC0861c0) rVar).q0();
        boolean n = n(q02);
        List n3 = q02.n();
        C3901b c3901b = (C3901b) n3;
        ArrayList arrayList = new ArrayList(((j0.e) c3901b.f49727b).f49737c);
        int size = n3.size();
        for (int i10 = 0; i10 < size; i10++) {
            LayoutNode layoutNode = (LayoutNode) c3901b.get(i10);
            arrayList.add(n ? layoutNode.l() : layoutNode.m());
        }
        return arrayList;
    }

    public static final float h(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(InterfaceC0883s interfaceC0883s) {
        if (((AbstractC4836q) interfaceC0883s).f54998a.n) {
            AbstractC0880o.e(interfaceC0883s, 1).W0();
        }
    }

    public static final void j(C c2) {
        AbstractC0880o.g(c2).F();
    }

    public static final void k(D0 d02) {
        AbstractC0880o.g(d02).H();
    }

    public static final boolean l(long j10) {
        return (j10 & 2) != 0;
    }

    public static final boolean m(long j10) {
        return (j10 & 1) != 0;
    }

    public static final boolean n(LayoutNode layoutNode) {
        int ordinal = layoutNode.f20939F.f14680d.ordinal();
        if (ordinal == 0) {
            return false;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return false;
            }
            if (ordinal != 3) {
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                LayoutNode v10 = layoutNode.v();
                if (v10 != null) {
                    return n(v10);
                }
                throw new IllegalArgumentException("no parent for idle node");
            }
        }
        return true;
    }

    public static final boolean o(LayoutNode layoutNode) {
        if (layoutNode.f20956g == null) {
            return false;
        }
        LayoutNode v10 = layoutNode.v();
        return (v10 != null ? v10.f20956g : null) == null || layoutNode.f20939F.f14678b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p(AbstractC4836q abstractC4836q, Function0 function0) {
        p0 p0Var = abstractC4836q.f55004g;
        if (p0Var == null) {
            p0Var = new p0((o0) abstractC4836q);
            abstractC4836q.f55004g = p0Var;
        }
        AbstractC0880o.h(abstractC4836q).getSnapshotObserver().a(p0Var, p0.f14869b, function0);
    }

    public static final View q(InterfaceC0879n interfaceC0879n) {
        if (!((AbstractC4836q) interfaceC0879n).f54998a.n) {
            P0.a.b("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) N.a(AbstractC0880o.g(interfaceC0879n));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final void r(InterfaceC0879n interfaceC0879n, Object obj, Function1 function1) {
        C0871h0 c0871h0;
        AbstractC4836q abstractC4836q = (AbstractC4836q) interfaceC0879n;
        if (!abstractC4836q.f54998a.n) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a.f55002e;
        LayoutNode g8 = AbstractC0880o.g(interfaceC0879n);
        while (g8 != null) {
            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 262144) != 0) {
                while (abstractC4836q2 != null) {
                    if ((abstractC4836q2.f55000c & 262144) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q2;
                        ?? r42 = 0;
                        while (abstractC0881p != 0) {
                            if (abstractC0881p instanceof I0) {
                                I0 i02 = (I0) abstractC0881p;
                                if (!(Intrinsics.areEqual(obj, i02.g()) ? ((Boolean) function1.invoke(i02)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((abstractC0881p.f55000c & 262144) != 0) && (abstractC0881p instanceof AbstractC0881p)) {
                                    AbstractC4836q abstractC4836q3 = abstractC0881p.f14868p;
                                    int i10 = 0;
                                    abstractC0881p = abstractC0881p;
                                    r42 = r42;
                                    while (abstractC4836q3 != null) {
                                        if ((abstractC4836q3.f55000c & 262144) != 0) {
                                            i10++;
                                            r42 = r42;
                                            if (i10 == 1) {
                                                abstractC0881p = abstractC4836q3;
                                            } else {
                                                if (r42 == 0) {
                                                    r42 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC0881p != 0) {
                                                    r42.b(abstractC0881p);
                                                    abstractC0881p = 0;
                                                }
                                                r42.b(abstractC4836q3);
                                            }
                                        }
                                        abstractC4836q3 = abstractC4836q3.f55003f;
                                        abstractC0881p = abstractC0881p;
                                        r42 = r42;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r42);
                        }
                    }
                    abstractC4836q2 = abstractC4836q2.f55002e;
                }
            }
            g8 = g8.v();
            abstractC4836q2 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [S0.I0, S0.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [t0.q] */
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
    public static final void s(I0 i02, Function1 function1) {
        C0871h0 c0871h0;
        AbstractC4836q abstractC4836q = (AbstractC4836q) i02;
        if (!abstractC4836q.f54998a.n) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a.f55002e;
        LayoutNode g8 = AbstractC0880o.g(i02);
        while (g8 != null) {
            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 262144) != 0) {
                while (abstractC4836q2 != null) {
                    if ((abstractC4836q2.f55000c & 262144) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q2;
                        ?? r5 = 0;
                        while (abstractC0881p != 0) {
                            boolean z5 = true;
                            if (abstractC0881p instanceof I0) {
                                I0 i03 = (I0) abstractC0881p;
                                if (Intrinsics.areEqual(i02.g(), i03.g()) && i02.getClass() == i03.getClass()) {
                                    z5 = ((Boolean) function1.invoke(i03)).booleanValue();
                                }
                                if (!z5) {
                                    return;
                                }
                            } else {
                                if (((abstractC0881p.f55000c & 262144) != 0) && (abstractC0881p instanceof AbstractC0881p)) {
                                    AbstractC4836q abstractC4836q3 = abstractC0881p.f14868p;
                                    int i10 = 0;
                                    abstractC0881p = abstractC0881p;
                                    r5 = r5;
                                    while (abstractC4836q3 != null) {
                                        if ((abstractC4836q3.f55000c & 262144) != 0) {
                                            i10++;
                                            r5 = r5;
                                            if (i10 == 1) {
                                                abstractC0881p = abstractC4836q3;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC0881p != 0) {
                                                    r5.b(abstractC0881p);
                                                    abstractC0881p = 0;
                                                }
                                                r5.b(abstractC4836q3);
                                            }
                                        }
                                        abstractC4836q3 = abstractC4836q3.f55003f;
                                        abstractC0881p = abstractC0881p;
                                        r5 = r5;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r5);
                        }
                    }
                    abstractC4836q2 = abstractC4836q2.f55002e;
                }
            }
            g8 = g8.v();
            abstractC4836q2 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [S0.I0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void t(I0 i02, Function1 function1) {
        AbstractC4836q abstractC4836q = (AbstractC4836q) i02;
        if (!abstractC4836q.f54998a.n) {
            P0.a.b("visitSubtreeIf called on an unattached node");
        }
        j0.e eVar = new j0.e(new AbstractC4836q[16]);
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a;
        AbstractC4836q abstractC4836q3 = abstractC4836q2.f55003f;
        if (abstractC4836q3 == null) {
            AbstractC0880o.a(eVar, abstractC4836q2);
        } else {
            eVar.b(abstractC4836q3);
        }
        while (true) {
            int i10 = eVar.f49737c;
            if (i10 == 0) {
                return;
            }
            AbstractC4836q abstractC4836q4 = (AbstractC4836q) eVar.n(i10 - 1);
            if ((abstractC4836q4.f55001d & 262144) != 0) {
                for (AbstractC4836q abstractC4836q5 = abstractC4836q4; abstractC4836q5 != null; abstractC4836q5 = abstractC4836q5.f55003f) {
                    if ((abstractC4836q5.f55000c & 262144) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q5;
                        ?? r7 = 0;
                        while (abstractC0881p != 0) {
                            if (abstractC0881p instanceof I0) {
                                I0 i03 = (I0) abstractC0881p;
                                H0 h02 = (Intrinsics.areEqual(i02.g(), i03.g()) && i02.getClass() == i03.getClass()) ? (H0) function1.invoke(i03) : H0.f14653a;
                                if (h02 == H0.f14655c) {
                                    return;
                                }
                                if (h02 == H0.f14654b) {
                                    break;
                                }
                            } else if ((abstractC0881p.f55000c & 262144) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                AbstractC4836q abstractC4836q6 = abstractC0881p.f14868p;
                                int i11 = 0;
                                abstractC0881p = abstractC0881p;
                                r7 = r7;
                                while (abstractC4836q6 != null) {
                                    if ((abstractC4836q6.f55000c & 262144) != 0) {
                                        i11++;
                                        r7 = r7;
                                        if (i11 == 1) {
                                            abstractC0881p = abstractC4836q6;
                                        } else {
                                            if (r7 == 0) {
                                                r7 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC0881p != 0) {
                                                r7.b(abstractC0881p);
                                                abstractC0881p = 0;
                                            }
                                            r7.b(abstractC4836q6);
                                        }
                                    }
                                    abstractC4836q6 = abstractC4836q6.f55003f;
                                    abstractC0881p = abstractC0881p;
                                    r7 = r7;
                                }
                                if (i11 == 1) {
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r7);
                        }
                    }
                }
            }
            AbstractC0880o.a(eVar, abstractC4836q4);
        }
    }
}
