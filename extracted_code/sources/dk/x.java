package dk;

import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.C0730k;
import Qk.C0732m;
import Qk.X;
import Qk.a0;
import Qk.c0;
import ak.AbstractC1177V;
import ak.C1195n;
import ak.C1202u;
import ak.C1207z;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1192k;
import ak.InterfaceC1193l;
import bk.InterfaceC1536h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class x extends y {

    /* renamed from: a, reason: collision with root package name */
    public final y f42916a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f42917b;

    /* renamed from: c, reason: collision with root package name */
    public a0 f42918c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f42919d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f42920e;

    /* renamed from: f, reason: collision with root package name */
    public C0732m f42921f;

    public x(y yVar, a0 a0Var) {
        this.f42916a = yVar;
        this.f42917b = a0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void r(int r15) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dk.x.r(int):void");
    }

    @Override // ak.InterfaceC1186e
    public final InterfaceC1186e A1() {
        return this.f42916a.A1();
    }

    @Override // ak.InterfaceC1186e
    public final Collection C() {
        Collection<C3013i> C9 = this.f42916a.C();
        ArrayList arrayList = new ArrayList(C9.size());
        for (C3013i c3013i : C9) {
            C3013i c3013i2 = c3013i;
            c3013i2.getClass();
            C3022s j32 = c3013i2.j3(a0.f13017b);
            j32.f42866e = c3013i.a();
            j32.u(c3013i2.p());
            j32.d(c3013i2.getVisibility());
            j32.j(c3013i2.l());
            j32.m = false;
            arrayList.add(((C3013i) j32.f42882x.g3(j32)).c(s()));
        }
        return arrayList;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.I(this, obj);
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o L0() {
        Jk.o L02 = this.f42916a.L0();
        if (L02 != null) {
            return L02;
        }
        r(28);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final AbstractC1177V M0() {
        int collectionSizeOrDefault;
        AbstractC1177V M02 = this.f42916a.M0();
        if (M02 == null) {
            return null;
        }
        boolean z5 = M02 instanceof C1202u;
        a0 a0Var = this.f42917b;
        if (z5) {
            C1202u c1202u = (C1202u) M02;
            C5435f c5435f = c1202u.f20054a;
            Qk.F f6 = (Qk.F) c1202u.f20055b;
            if (f6 != null && !a0Var.f13018a.e()) {
                f6 = (Qk.F) s().i(1, f6);
            }
            return new C1202u(c5435f, f6);
        }
        if (!(M02 instanceof C1207z)) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList<Pair> arrayList = ((C1207z) M02).f20057a;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        for (Pair pair : arrayList) {
            C5435f c5435f2 = (C5435f) pair.f50799a;
            Qk.F f10 = (Qk.F) ((Tk.d) pair.f50800b);
            if (f10 != null && !a0Var.f13018a.e()) {
                f10 = (Qk.F) s().i(1, f10);
            }
            arrayList2.add(new Pair(c5435f2, f10));
        }
        return new C1207z(arrayList2);
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o O0() {
        Gk.e.i(Ck.f.d(this.f42916a));
        return n(Rk.f.f14588a);
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return this.f42916a.P0();
    }

    @Override // ak.InterfaceC1186e
    public final int P1() {
        int P12 = this.f42916a.P1();
        if (P12 != 0) {
            return P12;
        }
        r(25);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final List S0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        r(17);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final Collection T() {
        Collection T7 = this.f42916a.T();
        if (T7 != null) {
            return T7;
        }
        r(31);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o V0(X x10) {
        Gk.e.i(Ck.f.d(this));
        return d(x10, Rk.f.f14588a);
    }

    @Override // dk.y, ak.InterfaceC1186e, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1186e c3() {
        InterfaceC1186e c32 = this.f42916a.c3();
        if (c32 != null) {
            return c32;
        }
        r(21);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final boolean a1() {
        return this.f42916a.a1();
    }

    @Override // ak.InterfaceC1192k
    public final InterfaceC1170N b() {
        return InterfaceC1170N.f20014i0;
    }

    @Override // ak.InterfaceC1172P
    public final InterfaceC1192k c(a0 a0Var) {
        if (a0Var != null) {
            return a0Var.f13018a.e() ? this : new x(this, a0.e(a0Var.f(), s().f()));
        }
        r(23);
        throw null;
    }

    @Override // dk.y
    public final Jk.o d(X x10, Rk.f fVar) {
        Jk.o d7 = this.f42916a.d(x10, fVar);
        if (!this.f42917b.f13018a.e()) {
            return new Jk.t(d7, s());
        }
        if (d7 != null) {
            return d7;
        }
        r(7);
        throw null;
    }

    @Override // ak.InterfaceC1189h
    public final boolean f() {
        return this.f42916a.f();
    }

    @Override // bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        InterfaceC1536h annotations = this.f42916a.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        r(19);
        throw null;
    }

    @Override // ak.InterfaceC1191j
    public final C5435f getName() {
        C5435f name = this.f42916a.getName();
        if (name != null) {
            return name;
        }
        r(20);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n visibility = this.f42916a.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        r(27);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final boolean h1() {
        return this.f42916a.h1();
    }

    @Override // ak.InterfaceC1186e
    public final C3013i i0() {
        return this.f42916a.i0();
    }

    @Override // ak.InterfaceC1205x
    public final boolean isExternal() {
        return this.f42916a.isExternal();
    }

    @Override // ak.InterfaceC1186e
    public final boolean isInline() {
        return this.f42916a.isInline();
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        InterfaceC1191j j10 = this.f42916a.j();
        if (j10 != null) {
            return j10;
        }
        r(22);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1188g
    public final Qk.F m() {
        Qk.M E10;
        List e10 = c0.e(v().getParameters());
        InterfaceC1536h annotations = getAnnotations();
        if (annotations.isEmpty()) {
            Qk.M.f12994b.getClass();
            E10 = Qk.M.f12995c;
        } else {
            io.sentry.internal.debugmeta.b bVar = Qk.M.f12994b;
            List h6 = kotlin.collections.o.h(new C0730k(annotations));
            bVar.getClass();
            E10 = io.sentry.internal.debugmeta.b.E(h6);
        }
        return Qk.C.d(O0(), E10, v(), e10, false);
    }

    @Override // dk.y
    public final Jk.o n(Rk.f fVar) {
        Jk.o n = this.f42916a.n(fVar);
        if (!this.f42917b.f13018a.e()) {
            return new Jk.t(n, s());
        }
        if (n != null) {
            return n;
        }
        r(14);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1189h
    public final List o() {
        s();
        ArrayList arrayList = this.f42920e;
        if (arrayList != null) {
            return arrayList;
        }
        r(30);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1205x
    public final int p() {
        int p10 = this.f42916a.p();
        if (p10 != 0) {
            return p10;
        }
        r(26);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final boolean q() {
        return this.f42916a.q();
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return this.f42916a.r1();
    }

    @Override // ak.InterfaceC1186e
    public final boolean r2() {
        return this.f42916a.r2();
    }

    public final a0 s() {
        if (this.f42918c == null) {
            a0 a0Var = this.f42917b;
            if (a0Var.f13018a.e()) {
                this.f42918c = a0Var;
            } else {
                List parameters = this.f42916a.v().getParameters();
                this.f42919d = new ArrayList(parameters.size());
                this.f42918c = AbstractC0722c.v(parameters, a0Var.f(), this, this.f42919d);
                ArrayList arrayList = this.f42919d;
                Intrinsics.d(arrayList, "<this>");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!((InterfaceC1173Q) obj).E0()) {
                        arrayList2.add(obj);
                    }
                }
                this.f42920e = arrayList2;
            }
        }
        return this.f42918c;
    }

    @Override // ak.InterfaceC1186e
    public final u s2() {
        throw new UnsupportedOperationException();
    }

    @Override // ak.InterfaceC1188g
    public final Qk.Q v() {
        Qk.Q v10 = this.f42916a.v();
        if (this.f42917b.f13018a.e()) {
            if (v10 != null) {
                return v10;
            }
            r(0);
            throw null;
        }
        if (this.f42921f == null) {
            a0 s6 = s();
            Collection k10 = v10.k();
            ArrayList arrayList = new ArrayList(k10.size());
            Iterator it = k10.iterator();
            while (it.hasNext()) {
                arrayList.add(s6.i(1, (AbstractC0744z) it.next()));
            }
            this.f42921f = new C0732m(this, this.f42919d, arrayList, Pk.l.f12504e);
        }
        C0732m c0732m = this.f42921f;
        if (c0732m != null) {
            return c0732m;
        }
        r(1);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o z1() {
        Jk.o z12 = this.f42916a.z1();
        if (z12 != null) {
            return z12;
        }
        r(15);
        throw null;
    }
}
