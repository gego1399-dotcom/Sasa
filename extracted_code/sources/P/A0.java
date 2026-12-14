package P;

import B.C0132e;
import B.C0133e0;
import G0.C0398g;
import I.AbstractC0471n;
import T0.AbstractC0931u0;
import T0.C0892a0;
import a1.AbstractC1115o;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.recyclerview.widget.LinearLayoutManager;
import d1.AbstractC2842m;
import d1.C2832c;
import d1.C2833d;
import d1.C2834e;
import d1.C2836g;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class A0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3475b0 f11593a = androidx.compose.runtime.d.j(null);

    /* renamed from: b, reason: collision with root package name */
    public C2836g f11594b;

    /* renamed from: c, reason: collision with root package name */
    public final SnapshotStateList f11595c;

    public A0(C2836g c2836g) {
        Mi.c cVar = new Mi.c(15);
        c2836g.getClass();
        C2833d c2833d = new C2833d(c2836g);
        ArrayList arrayList = c2833d.f41666c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            List list = (List) cVar.invoke(((C2832c) arrayList.get(i10)).a(LinearLayoutManager.INVALID_OFFSET));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                C2834e c2834e = (C2834e) list.get(i11);
                arrayList3.add(new C2832c(c2834e.f41667a, c2834e.f41668b, c2834e.f41669c, c2834e.f41670d));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayList3);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.f11594b = c2833d.g();
        this.f11595c = new SnapshotStateList();
    }

    public static C2834e c(C2834e c2834e, d1.J j10) {
        int c2 = j10.f41636b.c(r3.f41694f - 1, false);
        if (c2834e.f41668b < c2) {
            return C2834e.a(c2834e, null, Math.min(c2834e.f41669c, c2), 11);
        }
        return null;
    }

    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        char c2;
        boolean z5;
        boolean z6;
        Object obj;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1154651354);
        char c4 = 2;
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        boolean z10 = false;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            C0892a0 c0892a0 = (C0892a0) c3507s.j(AbstractC0931u0.f15477r);
            C2836g c2836g = this.f11594b;
            List a2 = c2836g.a(c2836g.f41673b.length());
            int size = a2.size();
            int i12 = 0;
            while (i12 < size) {
                C2834e c2834e = (C2834e) a2.get(i12);
                int i13 = c2834e.f41668b;
                Object obj2 = c2834e.f41667a;
                if (i13 != c2834e.f41669c) {
                    c3507s.W(725478935);
                    Object K5 = c3507s.K();
                    h0.W w6 = C3498n.f45850a;
                    Object obj3 = K5;
                    if (K5 == w6) {
                        G.j jVar = new G.j();
                        c3507s.g0(jVar);
                        obj3 = jVar;
                    }
                    G.j jVar2 = (G.j) obj3;
                    c2 = c4;
                    InterfaceC4837r a10 = androidx.compose.ui.graphics.a.a(C4834o.f54997a, new B.M(24, this, c2834e));
                    Object K9 = c3507s.K();
                    if (K9 == w6) {
                        z6 = true;
                        Mi.c cVar = new Mi.c(16);
                        c3507s.g0(cVar);
                        obj = cVar;
                    } else {
                        z6 = true;
                        obj = K9;
                    }
                    InterfaceC4837r h6 = androidx.compose.foundation.a.h(AbstractC1115o.a(a10, z10, (Function1) obj).d(new C0(new Ag.b(4, this, c2834e))), jVar2);
                    M0.t.f10021a.getClass();
                    InterfaceC4837r f6 = M0.v.f(h6, M0.v.f10024c);
                    boolean h10 = c3507s.h(this) | c3507s.f(c2834e) | c3507s.h(c0892a0);
                    Object K10 = c3507s.K();
                    Object obj4 = K10;
                    if (h10 || K10 == w6) {
                        C0132e c0132e = new C0132e(this, c2834e, c0892a0);
                        c3507s.g0(c0132e);
                        obj4 = c0132e;
                    }
                    AbstractC0471n.a(androidx.compose.foundation.a.f(f6, jVar2, (Function0) obj4), c3507s, 0);
                    AbstractC2842m abstractC2842m = (AbstractC2842m) obj2;
                    d1.K a11 = abstractC2842m.a();
                    if (a11 == null || (a11.f41641a == null && a11.f41642b == null && a11.f41643c == null && a11.f41644d == null)) {
                        z5 = false;
                        c3507s.W(728331710);
                        c3507s.p(false);
                    } else {
                        c3507s.W(726303039);
                        Object K11 = c3507s.K();
                        Object obj5 = K11;
                        if (K11 == w6) {
                            C0652a0 c0652a0 = new C0652a0(jVar2);
                            c3507s.g0(c0652a0);
                            obj5 = c0652a0;
                        }
                        C0652a0 c0652a02 = (C0652a0) obj5;
                        Unit unit = Unit.INSTANCE;
                        Object K12 = c3507s.K();
                        boolean z11 = false;
                        Object obj6 = K12;
                        if (K12 == w6) {
                            C0133e0 c0133e0 = new C0133e0(c0652a02, z11 ? 1 : 0, 9);
                            c3507s.g0(c0133e0);
                            obj6 = c0133e0;
                        }
                        C3474b.f(c3507s, unit, (Function2) obj6);
                        h0.E0 e02 = c0652a02.f11778b;
                        h0.E0 e03 = c0652a02.f11778b;
                        Boolean valueOf = Boolean.valueOf((e02.e() & 2) != 0 ? z6 : false);
                        Boolean valueOf2 = Boolean.valueOf((e03.e() & 1) != 0 ? z6 : false);
                        Boolean valueOf3 = Boolean.valueOf((e03.e() & 4) != 0 ? z6 : false);
                        d1.K a12 = abstractC2842m.a();
                        d1.E e10 = a12 != null ? a12.f41641a : null;
                        d1.K a13 = abstractC2842m.a();
                        d1.E e11 = a13 != null ? a13.f41642b : null;
                        d1.K a14 = abstractC2842m.a();
                        d1.E e12 = a14 != null ? a14.f41643c : null;
                        d1.K a15 = abstractC2842m.a();
                        Object[] objArr = {valueOf, valueOf2, valueOf3, e10, e11, e12, a15 != null ? a15.f41644d : null};
                        boolean h11 = c3507s.h(this) | c3507s.f(c2834e);
                        Object K13 = c3507s.K();
                        Object obj7 = K13;
                        if (h11 || K13 == w6) {
                            B.M m = new B.M(this, c2834e, c0652a02);
                            c3507s.g0(m);
                            obj7 = m;
                        }
                        b(objArr, (Function1) obj7, c3507s, (i11 << 6) & 896);
                        z5 = false;
                        c3507s.p(false);
                    }
                    c3507s.p(z5);
                } else {
                    c2 = c4;
                    z5 = z10;
                    c3507s.W(728345598);
                    c3507s.p(z5);
                }
                i12++;
                z10 = z5;
                c4 = c2;
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new B.F(i10, 11, this);
        }
    }

    public final void b(Object[] objArr, Function1 function1, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-2083052099);
        int i11 = (i10 & 48) == 0 ? (c3507s.h(function1) ? 32 : 16) | i10 : i10;
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(this) ? 256 : 128;
        }
        c3507s.U(-358305778, Integer.valueOf(objArr.length));
        int i12 = i11 | (c3507s.d(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i12 |= c3507s.h(obj) ? 4 : 0;
        }
        c3507s.p(false);
        if ((i12 & 14) == 0) {
            i12 |= 2;
        }
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            C0398g c0398g = new C0398g(2);
            ArrayList arrayList = c0398g.f5385b;
            c0398g.i(function1);
            c0398g.j(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean h6 = c3507s.h(this) | ((i12 & 112) == 32);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new r(this, function1, 1);
                c3507s.g0(K5);
            }
            C3474b.e(array, (Function1) K5, c3507s);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(this, objArr, function1, i10, 7);
        }
    }
}
