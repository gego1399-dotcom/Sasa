package c3;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: c3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1568l extends AbstractC1557a {

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f23477h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public Handler f23478i;

    /* renamed from: j, reason: collision with root package name */
    public F2.F f23479j;

    public abstract void A(Object obj, AbstractC1557a abstractC1557a, z2.Q q5);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [c3.D, c3.i] */
    public final void B(final Object obj, AbstractC1557a abstractC1557a) {
        HashMap hashMap = this.f23477h;
        P4.y.k(!hashMap.containsKey(obj));
        ?? r12 = new InterfaceC1551D() { // from class: c3.i
            @Override // c3.InterfaceC1551D
            public final void a(AbstractC1557a abstractC1557a2, z2.Q q5) {
                AbstractC1568l.this.A(obj, abstractC1557a2, q5);
            }
        };
        C1566j c1566j = new C1566j(this, obj);
        hashMap.put(obj, new C1567k(abstractC1557a, r12, c1566j));
        Handler handler = this.f23478i;
        handler.getClass();
        abstractC1557a.getClass();
        O2.e eVar = abstractC1557a.f23383c;
        eVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = eVar.f11048c;
        C1555H c1555h = new C1555H();
        c1555h.f23273a = handler;
        c1555h.f23274b = c1566j;
        copyOnWriteArrayList.add(c1555h);
        this.f23478i.getClass();
        O2.e eVar2 = abstractC1557a.f23384d;
        eVar2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = eVar2.f11048c;
        O2.d dVar = new O2.d();
        dVar.f11045a = c1566j;
        copyOnWriteArrayList2.add(dVar);
        F2.F f6 = this.f23479j;
        J2.i iVar = this.f23387g;
        iVar.getClass();
        abstractC1557a.l(r12, f6, iVar);
        if (this.f23382b.isEmpty()) {
            abstractC1557a.c(r12);
        }
    }

    @Override // c3.AbstractC1557a
    public final void d() {
        for (C1567k c1567k : this.f23477h.values()) {
            c1567k.f23472a.c(c1567k.f23473b);
        }
    }

    @Override // c3.AbstractC1557a
    public final void g() {
        for (C1567k c1567k : this.f23477h.values()) {
            c1567k.f23472a.f(c1567k.f23473b);
        }
    }

    @Override // c3.AbstractC1557a
    public void k() {
        Iterator it = this.f23477h.values().iterator();
        while (it.hasNext()) {
            ((C1567k) it.next()).f23472a.k();
        }
    }

    @Override // c3.AbstractC1557a
    public void s() {
        HashMap hashMap = this.f23477h;
        for (C1567k c1567k : hashMap.values()) {
            AbstractC1557a abstractC1557a = c1567k.f23472a;
            C1566j c1566j = c1567k.f23474c;
            abstractC1557a.r(c1567k.f23473b);
            abstractC1557a.v(c1566j);
            abstractC1557a.u(c1566j);
        }
        hashMap.clear();
    }

    public abstract C1550C x(Object obj, C1550C c1550c);

    public long y(long j10, Object obj) {
        return j10;
    }

    public int z(int i10, Object obj) {
        return i10;
    }
}
