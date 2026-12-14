package I2;

import android.os.Handler;
import c3.AbstractC1557a;
import c3.C1555H;
import c3.C1576u;
import c3.C1579x;
import c3.InterfaceC1548A;
import c3.InterfaceC1551D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final J2.i f7268a;

    /* renamed from: e, reason: collision with root package name */
    public final Q f7272e;

    /* renamed from: h, reason: collision with root package name */
    public final J2.d f7275h;

    /* renamed from: i, reason: collision with root package name */
    public final C2.K f7276i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f7278k;

    /* renamed from: l, reason: collision with root package name */
    public F2.F f7279l;

    /* renamed from: j, reason: collision with root package name */
    public c3.h0 f7277j = new c3.h0();

    /* renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f7270c = new IdentityHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f7271d = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7269b = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f7273f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f7274g = new HashSet();

    public l0(Q q5, J2.d dVar, C2.K k10, J2.i iVar) {
        this.f7268a = iVar;
        this.f7272e = q5;
        this.f7275h = dVar;
        this.f7276i = k10;
    }

    public final z2.Q a(int i10, ArrayList arrayList, c3.h0 h0Var) {
        if (!arrayList.isEmpty()) {
            this.f7277j = h0Var;
            for (int i11 = i10; i11 < arrayList.size() + i10; i11++) {
                k0 k0Var = (k0) arrayList.get(i11 - i10);
                ArrayList arrayList2 = this.f7269b;
                if (i11 > 0) {
                    k0 k0Var2 = (k0) arrayList2.get(i11 - 1);
                    k0Var.f7265d = k0Var2.f7262a.f23526o.f23506b.o() + k0Var2.f7265d;
                    k0Var.f7266e = false;
                    k0Var.f7264c.clear();
                } else {
                    k0Var.f7265d = 0;
                    k0Var.f7266e = false;
                    k0Var.f7264c.clear();
                }
                int o3 = k0Var.f7262a.f23526o.f23506b.o();
                for (int i12 = i11; i12 < arrayList2.size(); i12++) {
                    ((k0) arrayList2.get(i12)).f7265d += o3;
                }
                arrayList2.add(i11, k0Var);
                this.f7271d.put(k0Var.f7263b, k0Var);
                if (this.f7278k) {
                    e(k0Var);
                    if (this.f7270c.isEmpty()) {
                        this.f7274g.add(k0Var);
                    } else {
                        j0 j0Var = (j0) this.f7273f.get(k0Var);
                        if (j0Var != null) {
                            j0Var.f7252a.c(j0Var.f7253b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final z2.Q b() {
        ArrayList arrayList = this.f7269b;
        if (arrayList.isEmpty()) {
            return z2.Q.f58806a;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            k0 k0Var = (k0) arrayList.get(i11);
            k0Var.f7265d = i10;
            i10 += k0Var.f7262a.f23526o.f23506b.o();
        }
        return new r0(arrayList, this.f7277j);
    }

    public final void c() {
        Iterator it = this.f7274g.iterator();
        while (it.hasNext()) {
            k0 k0Var = (k0) it.next();
            if (k0Var.f7264c.isEmpty()) {
                j0 j0Var = (j0) this.f7273f.get(k0Var);
                if (j0Var != null) {
                    j0Var.f7252a.c(j0Var.f7253b);
                }
                it.remove();
            }
        }
    }

    public final void d(k0 k0Var) {
        if (k0Var.f7266e && k0Var.f7264c.isEmpty()) {
            j0 j0Var = (j0) this.f7273f.remove(k0Var);
            j0Var.getClass();
            i0 i0Var = j0Var.f7254c;
            AbstractC1557a abstractC1557a = j0Var.f7252a;
            abstractC1557a.r(j0Var.f7253b);
            abstractC1557a.v(i0Var);
            abstractC1557a.u(i0Var);
            this.f7274g.remove(k0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [I2.d0, c3.D] */
    public final void e(k0 k0Var) {
        C1579x c1579x = k0Var.f7262a;
        ?? r12 = new InterfaceC1551D() { // from class: I2.d0
            @Override // c3.InterfaceC1551D
            public final void a(AbstractC1557a abstractC1557a, z2.Q q5) {
                C2.K k10 = l0.this.f7272e.f7084h;
                k10.d(2);
                k10.e(22);
            }
        };
        i0 i0Var = new i0(this, k0Var);
        this.f7273f.put(k0Var, new j0(c1579x, r12, i0Var));
        Handler r5 = C2.P.r(null);
        c1579x.getClass();
        O2.e eVar = c1579x.f23383c;
        eVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = eVar.f11048c;
        C1555H c1555h = new C1555H();
        c1555h.f23273a = r5;
        c1555h.f23274b = i0Var;
        copyOnWriteArrayList.add(c1555h);
        C2.P.r(null);
        O2.e eVar2 = c1579x.f23384d;
        eVar2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = eVar2.f11048c;
        O2.d dVar = new O2.d();
        dVar.f11045a = i0Var;
        copyOnWriteArrayList2.add(dVar);
        c1579x.l(r12, this.f7279l, this.f7268a);
    }

    public final void f(InterfaceC1548A interfaceC1548A) {
        IdentityHashMap identityHashMap = this.f7270c;
        k0 k0Var = (k0) identityHashMap.remove(interfaceC1548A);
        k0Var.getClass();
        k0Var.f7262a.q(interfaceC1548A);
        k0Var.f7264c.remove(((C1576u) interfaceC1548A).f23514a);
        if (!identityHashMap.isEmpty()) {
            c();
        }
        d(k0Var);
    }

    public final void g(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            ArrayList arrayList = this.f7269b;
            k0 k0Var = (k0) arrayList.remove(i12);
            this.f7271d.remove(k0Var.f7263b);
            int i13 = -k0Var.f7262a.f23526o.f23506b.o();
            for (int i14 = i12; i14 < arrayList.size(); i14++) {
                ((k0) arrayList.get(i14)).f7265d += i13;
            }
            k0Var.f7266e = true;
            if (this.f7278k) {
                d(k0Var);
            }
        }
    }
}
