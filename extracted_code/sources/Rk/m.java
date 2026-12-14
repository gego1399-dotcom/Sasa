package Rk;

import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.C;
import Qk.C0735p;
import Qk.F;
import Qk.Q;
import Qk.U;
import Qk.V;
import Qk.e0;
import ak.InterfaceC1173Q;
import com.google.android.gms.internal.auth.AbstractC2093y;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import rk.C4734f;

/* loaded from: classes4.dex */
public final class m implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final m f14606a = new m();

    @Override // Rk.b
    public final boolean A(Tk.d dVar) {
        Intrinsics.d(dVar, "<this>");
        return g.D(g.W(dVar));
    }

    @Override // Rk.b
    public final boolean A0(Tk.b bVar) {
        return bVar instanceof Dk.a;
    }

    @Override // Rk.b
    public final void B(Tk.c cVar) {
        Intrinsics.d(cVar, "<this>");
        g.g(cVar);
    }

    @Override // Rk.b
    public final boolean E(Tk.d dVar) {
        Intrinsics.d(dVar, "<this>");
        return g.G(g(dVar)) && !g.H(dVar);
    }

    @Override // Rk.b
    public final boolean F(Tk.f fVar) {
        return g.y(fVar);
    }

    @Override // Rk.b
    public final void G(Tk.d dVar) {
        g.L(dVar);
    }

    @Override // Rk.b
    public final F H(Tk.c cVar) {
        F Y10;
        Intrinsics.d(cVar, "<this>");
        AbstractC0738t g8 = g.g(cVar);
        if (g8 != null && (Y10 = g.Y(g8)) != null) {
            return Y10;
        }
        F h6 = g.h(cVar);
        Intrinsics.checkNotNull(h6);
        return h6;
    }

    @Override // Rk.b
    public final boolean I(Tk.d dVar) {
        Intrinsics.d(dVar, "<this>");
        return g.y(g.W(dVar));
    }

    @Override // Rk.b
    public final V J(Tk.c cVar) {
        return g.i(cVar);
    }

    @Override // Rk.b
    public final C0735p K(Tk.d dVar) {
        return g.f(dVar);
    }

    @Override // Rk.b
    public final boolean M(Tk.f fVar) {
        return g.x(fVar);
    }

    @Override // Rk.b
    public final i O(Tk.b bVar) {
        return g.X(bVar);
    }

    @Override // Rk.b
    public final void P(Tk.d dVar) {
        g.M(dVar);
    }

    @Override // Rk.b
    public final boolean Q(Tk.f fVar) {
        return g.A(fVar);
    }

    @Override // Rk.b
    public final F R(Tk.c cVar) {
        F N4;
        Intrinsics.d(cVar, "<this>");
        AbstractC0738t g8 = g.g(cVar);
        if (g8 != null && (N4 = g.N(g8)) != null) {
            return N4;
        }
        F h6 = g.h(cVar);
        Intrinsics.checkNotNull(h6);
        return h6;
    }

    @Override // Rk.b
    public final boolean S(InterfaceC1173Q interfaceC1173Q, Tk.f fVar) {
        return g.v(interfaceC1173Q, fVar);
    }

    @Override // Rk.b
    public final void U(Tk.d dVar, Tk.f fVar) {
    }

    @Override // Rk.b
    public final boolean V(Tk.f fVar) {
        return g.G(fVar);
    }

    @Override // Rk.b
    public final boolean W(Tk.f fVar) {
        return g.z(fVar);
    }

    @Override // Rk.b
    public final U X(Dk.b bVar) {
        return g.T(bVar);
    }

    @Override // Rk.b
    public final boolean Y(Tk.b bVar) {
        return g.J(bVar);
    }

    @Override // Rk.b
    public final int Z(Tk.c cVar) {
        return g.c(cVar);
    }

    public final Tk.c a(Tk.c cVar) {
        F Z10;
        Intrinsics.d(cVar, "<this>");
        F h6 = g.h(cVar);
        return (h6 == null || (Z10 = g.Z(h6, true)) == null) ? cVar : Z10;
    }

    @Override // Rk.b
    public final Q a0(Tk.d dVar) {
        return g.W(dVar);
    }

    @Override // Rk.b
    public final F b(Tk.d dVar, boolean z5) {
        return g.Z(dVar, z5);
    }

    @Override // Rk.b
    public final F b0(Tk.d dVar) {
        return g.j(dVar);
    }

    @Override // Rk.b
    public final a c(Tk.d dVar) {
        return g.U(this, dVar);
    }

    @Override // Rk.b
    public final int c0(Tk.f fVar) {
        return g.R(fVar);
    }

    @Override // Rk.b
    public final Tk.e d0(Tk.d dVar) {
        return g.d(dVar);
    }

    @Override // Rk.b
    public final boolean e(Tk.f fVar) {
        return g.E(fVar);
    }

    @Override // Rk.b
    public final boolean e0(Tk.d dVar, Tk.d dVar2) {
        return g.w(dVar, dVar2);
    }

    @Override // Rk.b
    public final U f(Tk.c cVar, int i10) {
        return g.p(cVar, i10);
    }

    @Override // Rk.b
    public final Collection f0(Tk.f fVar) {
        return g.V(fVar);
    }

    @Override // Rk.b
    public final Q g(Tk.c cVar) {
        Intrinsics.d(cVar, "<this>");
        F h6 = g.h(cVar);
        if (h6 == null) {
            h6 = R(cVar);
        }
        return g.W(h6);
    }

    @Override // Rk.b
    public final boolean g0(Tk.c receiver) {
        Intrinsics.d(receiver, "$receiver");
        return receiver instanceof C4734f;
    }

    @Override // Rk.b
    public final U h(Tk.d dVar, int i10) {
        Intrinsics.d(dVar, "<this>");
        if (i10 < 0 || i10 >= g.c(dVar)) {
            return null;
        }
        return g.p(dVar, i10);
    }

    @Override // Rk.b
    public final e0 h0(U u) {
        return g.r(u);
    }

    @Override // Rk.b
    public final Tk.c i(Tk.c cVar) {
        return g.a0(this, cVar);
    }

    @Override // Rk.b
    public final int j(Tk.b bVar) {
        return g.k(bVar);
    }

    @Override // Rk.b
    public final boolean k(Tk.f fVar) {
        return g.D(fVar);
    }

    @Override // Rk.b
    public final boolean k0(Tk.d dVar) {
        return g.F(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Rk.b
    public final U l(Tk.e eVar, int i10) {
        Intrinsics.d(eVar, "<this>");
        if (eVar instanceof Tk.d) {
            return g.p((Tk.c) eVar, i10);
        }
        if (eVar instanceof Tk.a) {
            E e10 = ((Tk.a) eVar).get(i10);
            Intrinsics.c(e10, "get(index)");
            return (U) e10;
        }
        throw new IllegalStateException(("unknown type argument list type: " + eVar + ", " + w.f50902a.b(eVar.getClass())).toString());
    }

    @Override // Rk.b
    public final AbstractC0738t l0(Tk.c cVar) {
        return g.g(cVar);
    }

    @Override // Rk.b
    public final boolean m(U u) {
        return g.K(u);
    }

    @Override // Rk.b
    public final F n(AbstractC0738t abstractC0738t) {
        return g.N(abstractC0738t);
    }

    @Override // Rk.b
    public final Collection n0(Tk.d dVar) {
        return g.S(this, dVar);
    }

    @Override // Rk.b
    public final Tk.d o(Tk.d dVar) {
        F Q7;
        Intrinsics.d(dVar, "<this>");
        C0735p f6 = g.f(dVar);
        return (f6 == null || (Q7 = g.Q(f6)) == null) ? dVar : Q7;
    }

    @Override // Rk.b
    public final boolean o0(e0 e0Var) {
        Intrinsics.d(e0Var, "<this>");
        return g.F(R(e0Var)) != g.F(H(e0Var));
    }

    @Override // Rk.b
    public final e0 p(Tk.b bVar) {
        return g.O(bVar);
    }

    @Override // Rk.b
    public final int q(U u) {
        return g.t(u);
    }

    @Override // Rk.b
    public final boolean q0(Tk.f fVar, Tk.f fVar2) {
        return g.b(fVar, fVar2);
    }

    @Override // Rk.b
    public final F r0(AbstractC0738t abstractC0738t) {
        return g.Y(abstractC0738t);
    }

    @Override // Rk.b
    public final int s(Tk.e eVar) {
        Intrinsics.d(eVar, "<this>");
        if (eVar instanceof Tk.d) {
            return g.c((Tk.c) eVar);
        }
        if (eVar instanceof Tk.a) {
            return ((Tk.a) eVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + eVar + ", " + w.f50902a.b(eVar.getClass())).toString());
    }

    @Override // Rk.b
    public final e0 s0(Tk.c cVar) {
        return g.P(cVar);
    }

    @Override // Rk.b
    public final boolean t(Tk.d dVar) {
        return g.B(dVar);
    }

    @Override // Rk.b
    public final boolean t0(Tk.d dVar) {
        Intrinsics.d(dVar, "<this>");
        F h6 = g.h(dVar);
        return (h6 != null ? g.e(this, h6) : null) != null;
    }

    @Override // Rk.b
    public final F u(Tk.c cVar) {
        return g.h(cVar);
    }

    @Override // Rk.b
    public final InterfaceC1173Q v(Tk.f fVar, int i10) {
        return g.q(fVar, i10);
    }

    @Override // Rk.b
    public final e0 v0(Tk.d dVar, Tk.d dVar2) {
        return g.m(this, dVar, dVar2);
    }

    @Override // Rk.b
    public final boolean w(Tk.c cVar) {
        Intrinsics.d(cVar, "<this>");
        F h6 = g.h(cVar);
        return (h6 != null ? g.f(h6) : null) != null;
    }

    @Override // Rk.b
    public final F x(C0735p c0735p) {
        return g.Q(c0735p);
    }

    @Override // Rk.b
    public final int y(InterfaceC1173Q receiver) {
        Intrinsics.d(receiver, "$receiver");
        int X10 = receiver.X();
        AbstractC3533l.z(X10, "this.variance");
        return AbstractC2093y.l(X10);
    }

    @Override // Rk.b
    public final e0 z(ArrayList arrayList) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        F f6;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (e0) CollectionsKt.r0(arrayList);
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        boolean z5 = false;
        boolean z6 = false;
        while (it.hasNext()) {
            e0 e0Var = (e0) it.next();
            z5 = z5 || AbstractC0722c.j(e0Var);
            if (e0Var instanceof F) {
                f6 = (F) e0Var;
            } else {
                if (!(e0Var instanceof AbstractC0738t)) {
                    throw new NoWhenBranchMatchedException();
                }
                f6 = ((AbstractC0738t) e0Var).f13054b;
                z6 = true;
            }
            arrayList2.add(f6);
        }
        if (z5) {
            return Sk.i.c(Sk.h.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        u uVar = u.f14615a;
        if (!z6) {
            return uVar.b(arrayList2);
        }
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC0722c.z((e0) it2.next()));
        }
        return C.a(uVar.b(arrayList2), uVar.b(arrayList3));
    }

    @Override // Rk.b
    public final Tk.b z0(Tk.d dVar) {
        return g.e(this, dVar);
    }
}
