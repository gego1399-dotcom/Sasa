package S0;

import B.V0;
import I.AbstractC0461d;
import L.C0562e;
import Q0.C0705k;
import Q0.C0715v;
import Q0.InterfaceC0716w;
import Q0.InterfaceC0718y;
import a1.C1101a;
import a1.C1111k;
import a1.InterfaceC1098A;
import a1.InterfaceC1114n;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4632d;
import q1.InterfaceC4633e;
import t0.AbstractC4836q;
import t0.InterfaceC4835p;
import x0.InterfaceC5178a;
import x8.AbstractC5192a;
import y.C5248F;
import y.C5252J;
import y0.InterfaceC5287e;

/* renamed from: S0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0862d extends AbstractC4836q implements C, InterfaceC0883s, D0, z0, R0.e, R0.f, x0, B, InterfaceC0884t, InterfaceC5287e, y0.p, y0.r, v0, InterfaceC5178a {

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC4835p f14782o;

    /* renamed from: p, reason: collision with root package name */
    public R0.a f14783p;

    /* renamed from: q, reason: collision with root package name */
    public HashSet f14784q;

    @Override // S0.C
    public final int C(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0718y) interfaceC4835p).c(new C0715v(cVar, cVar.getLayoutDirection()), new C0705k(l10, Q0.P.f12578a, Q0.Q.f12581a, 1), AbstractC4632d.b(0, i10, 7)).getWidth();
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        K0(true);
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        L0();
    }

    @Override // S0.InterfaceC0883s
    public final void I(M m) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((D.Z) interfaceC4835p).f2874a.b(m);
    }

    public final void K0(boolean z5) {
        R0.g gVar = AbstractC0461d.f6800c;
        if (!this.n) {
            P0.a.b("initializeModifier called on unattached node");
        }
        InterfaceC4835p interfaceC4835p = this.f14782o;
        if ((this.f55000c & 32) != 0) {
            if (interfaceC4835p instanceof R0.c) {
                C0860c c0860c = new C0860c(this, 0);
                C5248F c5248f = ((AndroidComposeView) AbstractC0880o.h(this)).f21074k1;
                if (c5248f.c(c0860c) < 0) {
                    c5248f.g(c0860c);
                }
            }
            if (interfaceC4835p instanceof I.S) {
                I.S s6 = (I.S) interfaceC4835p;
                R0.a aVar = this.f14783p;
                if (aVar == null || !aVar.l(gVar)) {
                    R0.a aVar2 = new R0.a();
                    aVar2.f13069a = s6;
                    this.f14783p = aVar2;
                    if (AbstractC0868g.a(this)) {
                        R0.d modifierLocalManager = AbstractC0880o.h(this).getModifierLocalManager();
                        modifierLocalManager.f13072b.b(this);
                        modifierLocalManager.f13073c.b(gVar);
                        modifierLocalManager.a();
                    }
                } else {
                    aVar.f13069a = s6;
                    R0.d modifierLocalManager2 = AbstractC0880o.h(this).getModifierLocalManager();
                    modifierLocalManager2.f13072b.b(this);
                    modifierLocalManager2.f13073c.b(gVar);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.f55000c & 4) != 0 && !z5) {
            AbstractC0880o.e(this, 2).W0();
        }
        if ((this.f55000c & 2) != 0) {
            if (AbstractC0868g.a(this)) {
                NodeCoordinator nodeCoordinator = this.f55005h;
                Intrinsics.checkNotNull(nodeCoordinator);
                ((androidx.compose.ui.node.b) nodeCoordinator).r1(this);
                s0 s0Var = nodeCoordinator.f20989J;
                if (s0Var != null) {
                    ((T0.D0) s0Var).invalidate();
                }
            }
            if (!z5) {
                AbstractC0880o.e(this, 2).W0();
                AbstractC0880o.g(this).F();
            }
        }
        if (interfaceC4835p instanceof K.q) {
            ((K.q) interfaceC4835p).f8742a.f8757k = AbstractC0880o.g(this);
        }
        if ((this.f55000c & 256) != 0 && (interfaceC4835p instanceof Q0.V) && AbstractC0868g.a(this)) {
            AbstractC0880o.g(this).F();
        }
        int i10 = this.f55000c;
        if ((i10 & 16) != 0 && (interfaceC4835p instanceof M0.D)) {
            ((M0.D) interfaceC4835p).f9941d.f1080e = this.f55005h;
        }
        if ((i10 & 8) != 0) {
            ((AndroidComposeView) AbstractC0880o.h(this)).y();
        }
    }

    public final void L0() {
        if (!this.n) {
            P0.a.b("unInitializeModifier called on unattached node");
        }
        InterfaceC4835p interfaceC4835p = this.f14782o;
        if ((this.f55000c & 32) != 0) {
            if (interfaceC4835p instanceof I.S) {
                R0.d modifierLocalManager = AbstractC0880o.h(this).getModifierLocalManager();
                R0.g gVar = AbstractC0461d.f6800c;
                modifierLocalManager.f13074d.b(AbstractC0880o.g(this));
                modifierLocalManager.f13075e.b(gVar);
                modifierLocalManager.a();
            }
            if (interfaceC4835p instanceof R0.c) {
                ((R0.c) interfaceC4835p).e(AbstractC0868g.f14810a);
            }
        }
        if ((this.f55000c & 8) != 0) {
            ((AndroidComposeView) AbstractC0880o.h(this)).y();
        }
    }

    @Override // S0.x0
    public final Object M(InterfaceC4633e interfaceC4633e, Object obj) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((Q0.Y) interfaceC4835p).f();
    }

    public final void M0() {
        if (this.n) {
            this.f14784q.clear();
            AbstractC0880o.h(this).getSnapshotObserver().a(this, AbstractC0868g.f14811b, new C0860c(this, 1));
        }
    }

    @Override // S0.v0
    public final boolean P() {
        return this.n;
    }

    @Override // y0.InterfaceC5287e
    public final void U(y0.u uVar) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        P0.a.b("onFocusEvent called on wrong node");
        interfaceC4835p.getClass();
        throw new ClassCastException();
    }

    @Override // S0.C
    public final int W(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0718y) interfaceC4835p).c(new C0715v(cVar, cVar.getLayoutDirection()), new C0705k(l10, Q0.P.f12579b, Q0.Q.f12582b, 1), AbstractC4632d.b(i10, 0, 13)).getHeight();
    }

    @Override // S0.z0
    public final void X() {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        V0 v02 = ((M0.D) interfaceC4835p).f9941d;
        M0.B b7 = (M0.B) v02.f1077b;
        M0.D d7 = (M0.D) v02.f1079d;
        if (b7 == M0.B.f9933b) {
            long uptimeMillis = SystemClock.uptimeMillis();
            M0.C c2 = new M0.C(d7, 0);
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0);
            obtain.setSource(0);
            c2.invoke(obtain);
            obtain.recycle();
            v02.f1077b = M0.B.f9932a;
            d7.f9940c = false;
            v02.f1078c = null;
        }
    }

    @Override // S0.InterfaceC0883s
    public final void Z() {
        AbstractC0882q.i(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [t0.q] */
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
    @Override // R0.e, R0.f
    public final Object a(R0.g gVar) {
        C0871h0 c0871h0;
        this.f14784q.add(gVar);
        if (!this.f54998a.n) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q = this.f54998a.f55002e;
        LayoutNode g8 = AbstractC0880o.g(this);
        while (g8 != null) {
            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 32) != 0) {
                while (abstractC4836q != null) {
                    if ((abstractC4836q.f55000c & 32) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q;
                        ?? r42 = 0;
                        while (abstractC0881p != 0) {
                            if (abstractC0881p instanceof R0.e) {
                                R0.e eVar = (R0.e) abstractC0881p;
                                if (eVar.z().l(gVar)) {
                                    return eVar.z().w(gVar);
                                }
                            } else if ((abstractC0881p.f55000c & 32) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                                int i10 = 0;
                                abstractC0881p = abstractC0881p;
                                r42 = r42;
                                while (abstractC4836q2 != null) {
                                    if ((abstractC4836q2.f55000c & 32) != 0) {
                                        i10++;
                                        r42 = r42;
                                        if (i10 == 1) {
                                            abstractC0881p = abstractC4836q2;
                                        } else {
                                            if (r42 == 0) {
                                                r42 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC0881p != 0) {
                                                r42.b(abstractC0881p);
                                                abstractC0881p = 0;
                                            }
                                            r42.b(abstractC4836q2);
                                        }
                                    }
                                    abstractC4836q2 = abstractC4836q2.f55003f;
                                    abstractC0881p = abstractC0881p;
                                    r42 = r42;
                                }
                                if (i10 == 1) {
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r42);
                        }
                    }
                    abstractC4836q = abstractC4836q.f55002e;
                }
            }
            g8 = g8.v();
            abstractC4836q = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
        }
        return gVar.f13077a.invoke();
    }

    @Override // S0.InterfaceC0879n, S0.z0
    public final void b() {
        if (this.f14782o instanceof M0.D) {
            X();
        }
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0718y) interfaceC4835p).c(o3, l10, j10);
    }

    @Override // S0.B
    public final void c0(InterfaceC0716w interfaceC0716w) {
    }

    @Override // x0.InterfaceC5178a
    public final long d() {
        return q1.s.k(AbstractC0880o.e(this, 128).f12599c);
    }

    @Override // S0.C
    public final int e0(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0718y) interfaceC4835p).c(new C0715v(cVar, cVar.getLayoutDirection()), new C0705k(l10, Q0.P.f12578a, Q0.Q.f12582b, 1), AbstractC4632d.b(i10, 0, 13)).getHeight();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0133 A[ORIG_RETURN, RETURN] */
    @Override // S0.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(M0.C0596o r11, M0.p r12, long r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.C0862d.f(M0.o, M0.p, long):void");
    }

    @Override // x0.InterfaceC5178a
    public final InterfaceC4633e getDensity() {
        return AbstractC0880o.g(this).f20970x;
    }

    @Override // x0.InterfaceC5178a
    public final q1.t getLayoutDirection() {
        return AbstractC0880o.g(this).f20971y;
    }

    @Override // y0.p
    public final void h0(y0.m mVar) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        P0.a.b("applyFocusProperties called on wrong node");
        interfaceC4835p.getClass();
        throw new ClassCastException();
    }

    @Override // S0.B
    public final void i(long j10) {
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        int i10;
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        C1111k g8 = ((InterfaceC1114n) interfaceC4835p).g();
        Intrinsics.b(interfaceC1098A, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        C1111k c1111k = (C1111k) interfaceC1098A;
        C5252J c5252j = c1111k.f19655a;
        if (g8.f19657c) {
            c1111k.f19657c = true;
        }
        if (g8.f19658d) {
            c1111k.f19658d = true;
        }
        C5252J c5252j2 = g8.f19655a;
        Object[] objArr = c5252j2.f57871b;
        Object[] objArr2 = c5252j2.f57872c;
        long[] jArr = c5252j2.f57870a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j10 = jArr[i11];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8;
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                int i14 = 0;
                while (i14 < i13) {
                    if ((255 & j10) < 128) {
                        int i15 = (i11 << 3) + i14;
                        Object obj = objArr[i15];
                        Object obj2 = objArr2[i15];
                        a1.z zVar = (a1.z) obj;
                        if (!c5252j.b(zVar)) {
                            c5252j.m(zVar, obj2);
                        } else if (obj2 instanceof C1101a) {
                            Object g9 = c5252j.g(zVar);
                            Intrinsics.b(g9, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            C1101a c1101a = (C1101a) g9;
                            i10 = i12;
                            String str = c1101a.f19614a;
                            if (str == null) {
                                str = ((C1101a) obj2).f19614a;
                            }
                            kotlin.e eVar = c1101a.f19615b;
                            if (eVar == null) {
                                eVar = ((C1101a) obj2).f19615b;
                            }
                            c5252j.m(zVar, new C1101a(str, eVar));
                            j10 >>= i10;
                            i14++;
                            i12 = i10;
                        }
                    }
                    i10 = i12;
                    j10 >>= i10;
                    i14++;
                    i12 = i10;
                }
                if (i13 != i12) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // S0.z0
    public final boolean p0() {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((M0.D) interfaceC4835p).f9941d.getClass();
        return true;
    }

    @Override // S0.C
    public final int r(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0718y) interfaceC4835p).c(new C0715v(cVar, cVar.getLayoutDirection()), new C0705k(l10, Q0.P.f12579b, Q0.Q.f12581a, 1), AbstractC4632d.b(0, i10, 7)).getWidth();
    }

    public final String toString() {
        return this.f14782o.toString();
    }

    @Override // S0.z0
    public final void u() {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((M0.D) interfaceC4835p).f9941d.getClass();
    }

    @Override // S0.InterfaceC0884t
    public final void v0(NodeCoordinator nodeCoordinator) {
        InterfaceC4835p interfaceC4835p = this.f14782o;
        Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        C0562e c0562e = (C0562e) ((Q0.V) interfaceC4835p);
        ArrayList arrayList = c0562e.f9462b;
        if (c0562e.f9461a) {
            return;
        }
        c0562e.f9461a = true;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Continuation continuation = (Continuation) arrayList.get(i10);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
        }
        arrayList.clear();
    }

    @Override // R0.e
    public final AbstractC5192a z() {
        R0.a aVar = this.f14783p;
        return aVar != null ? aVar : R0.b.f13070a;
    }
}
