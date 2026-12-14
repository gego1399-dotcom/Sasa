package c3;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import z2.C5398y;

/* renamed from: c3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1557a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f23381a = new ArrayList(1);

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f23382b = new HashSet(1);

    /* renamed from: c, reason: collision with root package name */
    public final O2.e f23383c;

    /* renamed from: d, reason: collision with root package name */
    public final O2.e f23384d;

    /* renamed from: e, reason: collision with root package name */
    public Looper f23385e;

    /* renamed from: f, reason: collision with root package name */
    public z2.Q f23386f;

    /* renamed from: g, reason: collision with root package name */
    public J2.i f23387g;

    public AbstractC1557a() {
        int i10 = 0;
        C1550C c1550c = null;
        this.f23383c = new O2.e(new CopyOnWriteArrayList(), i10, c1550c);
        this.f23384d = new O2.e(new CopyOnWriteArrayList(), i10, c1550c);
    }

    public final O2.e a(C1550C c1550c) {
        return new O2.e(this.f23383c.f11048c, 0, c1550c);
    }

    public abstract InterfaceC1548A b(C1550C c1550c, g3.b bVar, long j10);

    public final void c(InterfaceC1551D interfaceC1551D) {
        HashSet hashSet = this.f23382b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(interfaceC1551D);
        if (isEmpty || !hashSet.isEmpty()) {
            return;
        }
        d();
    }

    public void d() {
    }

    public final void f(InterfaceC1551D interfaceC1551D) {
        this.f23385e.getClass();
        HashSet hashSet = this.f23382b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(interfaceC1551D);
        if (isEmpty) {
            g();
        }
    }

    public void g() {
    }

    public z2.Q h() {
        return null;
    }

    public abstract C5398y i();

    public boolean j() {
        return true;
    }

    public abstract void k();

    public final void l(InterfaceC1551D interfaceC1551D, F2.F f6, J2.i iVar) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f23385e;
        P4.y.k(looper == null || looper == myLooper);
        this.f23387g = iVar;
        z2.Q q5 = this.f23386f;
        this.f23381a.add(interfaceC1551D);
        if (this.f23385e == null) {
            this.f23385e = myLooper;
            this.f23382b.add(interfaceC1551D);
            m(f6);
        } else if (q5 != null) {
            f(interfaceC1551D);
            interfaceC1551D.a(this, q5);
        }
    }

    public abstract void m(F2.F f6);

    public final void n(z2.Q q5) {
        this.f23386f = q5;
        Iterator it = this.f23381a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1551D) it.next()).a(this, q5);
        }
    }

    public abstract void q(InterfaceC1548A interfaceC1548A);

    public final void r(InterfaceC1551D interfaceC1551D) {
        ArrayList arrayList = this.f23381a;
        arrayList.remove(interfaceC1551D);
        if (!arrayList.isEmpty()) {
            c(interfaceC1551D);
            return;
        }
        this.f23385e = null;
        this.f23386f = null;
        this.f23387g = null;
        this.f23382b.clear();
        s();
    }

    public abstract void s();

    public final void u(O2.f fVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f23384d.f11048c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            O2.d dVar = (O2.d) it.next();
            if (dVar.f11045a == fVar) {
                copyOnWriteArrayList.remove(dVar);
            }
        }
    }

    public final void v(InterfaceC1556I interfaceC1556I) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f23383c.f11048c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1555H c1555h = (C1555H) it.next();
            if (c1555h.f23274b == interfaceC1556I) {
                copyOnWriteArrayList.remove(c1555h);
            }
        }
    }

    public abstract void w(C5398y c5398y);
}
