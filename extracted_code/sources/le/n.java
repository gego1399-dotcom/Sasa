package le;

import de.C2957h;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class n implements r {

    /* renamed from: a, reason: collision with root package name */
    public final r f51410a;

    /* renamed from: b, reason: collision with root package name */
    public String f51411b;

    public n(r rVar) {
        this.f51410a = rVar;
    }

    @Override // le.r
    public final r B0(c cVar) {
        return cVar.equals(c.f51391d) ? this.f51410a : j.f51404e;
    }

    @Override // le.r
    public final boolean F0() {
        return true;
    }

    @Override // le.r
    public final Iterator G0() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // le.r
    public final c X(c cVar) {
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        r rVar = (r) obj;
        if (rVar.isEmpty()) {
            return 1;
        }
        if (rVar instanceof f) {
            return -1;
        }
        ge.k.b("Node is not leaf node!", rVar.F0());
        if ((this instanceof o) && (rVar instanceof i)) {
            return Double.valueOf(((o) this).f51412c).compareTo(((i) rVar).f51403c);
        }
        if ((this instanceof i) && (rVar instanceof o)) {
            return Double.valueOf(((o) rVar).f51412c).compareTo(((i) this).f51403c) * (-1);
        }
        n nVar = (n) rVar;
        int n = n();
        int n3 = nVar.n();
        return AbstractC3328c.c(n, n3) ? f(nVar) : AbstractC3328c.b(n, n3);
    }

    @Override // le.r
    public final Object e0(boolean z5) {
        if (z5) {
            r rVar = this.f51410a;
            if (!rVar.isEmpty()) {
                HashMap hashMap = new HashMap();
                hashMap.put(".value", getValue());
                hashMap.put(".priority", rVar.getValue());
                return hashMap;
            }
        }
        return getValue();
    }

    public abstract int f(n nVar);

    @Override // le.r
    public final String g0() {
        if (this.f51411b == null) {
            this.f51411b = ge.k.e(q(1));
        }
        return this.f51411b;
    }

    @Override // le.r
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // le.r
    public final r j0() {
        return this.f51410a;
    }

    public abstract int n();

    @Override // le.r
    public final boolean n0(c cVar) {
        return false;
    }

    @Override // le.r
    public final r o(C2957h c2957h, r rVar) {
        c x10 = c2957h.x();
        if (x10 == null) {
            return rVar;
        }
        boolean isEmpty = rVar.isEmpty();
        c cVar = c.f51391d;
        if (isEmpty && !x10.equals(cVar)) {
            return this;
        }
        boolean equals = c2957h.x().equals(cVar);
        boolean z5 = true;
        if (equals && c2957h.size() != 1) {
            z5 = false;
        }
        ge.k.c(z5);
        return v(x10, j.f51404e.o(c2957h.A(), rVar));
    }

    @Override // le.r
    public final r p0(C2957h c2957h) {
        return c2957h.isEmpty() ? this : c2957h.x().equals(c.f51391d) ? this.f51410a : j.f51404e;
    }

    public final String r(int i10) {
        int d7 = AbstractC3328c.d(i10);
        if (d7 != 0 && d7 != 1) {
            throw new IllegalArgumentException("Unknown hash version: ".concat(AbstractC3533l.D(i10)));
        }
        r rVar = this.f51410a;
        if (rVar.isEmpty()) {
            return "";
        }
        return "priority:" + rVar.q(i10) + ":";
    }

    public final String toString() {
        String obj = e0(true).toString();
        if (obj.length() <= 100) {
            return obj;
        }
        return obj.substring(0, 100) + "...";
    }

    @Override // le.r
    public final int u() {
        return 0;
    }

    @Override // le.r
    public final r v(c cVar, r rVar) {
        return cVar.equals(c.f51391d) ? z0(rVar) : rVar.isEmpty() ? this : j.f51404e.v(cVar, rVar).z0(this.f51410a);
    }
}
