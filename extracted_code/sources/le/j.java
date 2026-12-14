package le;

import ae.AbstractC1148b;
import ae.C1147a;
import de.C2957h;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class j extends f {

    /* renamed from: e, reason: collision with root package name */
    public static final j f51404e = new j();

    @Override // le.f, le.r
    public final r B0(c cVar) {
        return this;
    }

    @Override // le.f, le.r
    public final Iterator G0() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // le.f, le.r
    public final c X(c cVar) {
        return null;
    }

    @Override // le.f, le.r
    public final Object e0(boolean z5) {
        return null;
    }

    @Override // le.f
    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return rVar.isEmpty() && equals(rVar.j0());
    }

    @Override // le.f, java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final int compareTo(r rVar) {
        return rVar.isEmpty() ? 0 : -1;
    }

    @Override // le.f, le.r
    public final String g0() {
        return "";
    }

    @Override // le.f, le.r
    public final Object getValue() {
        return null;
    }

    @Override // le.f
    public final int hashCode() {
        return 0;
    }

    @Override // le.f, le.r
    public final boolean isEmpty() {
        return true;
    }

    @Override // le.f, java.lang.Iterable
    public final Iterator iterator() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // le.f, le.r
    public final r j0() {
        return this;
    }

    @Override // le.f, le.r
    public final boolean n0(c cVar) {
        return false;
    }

    @Override // le.f, le.r
    public final r o(C2957h c2957h, r rVar) {
        return c2957h.isEmpty() ? rVar : v(c2957h.x(), o(c2957h.A(), rVar));
    }

    @Override // le.f, le.r
    public final r p0(C2957h c2957h) {
        return this;
    }

    @Override // le.f, le.r
    public final String q(int i10) {
        return "";
    }

    @Override // le.f
    public final String toString() {
        return "<Empty Node>";
    }

    @Override // le.f, le.r
    public final int u() {
        return 0;
    }

    @Override // le.f, le.r
    public final r v(c cVar, r rVar) {
        if (!rVar.isEmpty()) {
            c cVar2 = c.f51391d;
            if (!cVar.equals(cVar2)) {
                AbstractC1148b c1147a = new C1147a(f.f51397d);
                boolean equals = cVar.equals(cVar2);
                j jVar = f51404e;
                if (!equals) {
                    if (c1147a.f(cVar)) {
                        c1147a = c1147a.z(cVar);
                    }
                    if (!rVar.isEmpty()) {
                        c1147a = c1147a.y(rVar, cVar);
                    }
                    if (!c1147a.isEmpty()) {
                        return new f(c1147a, jVar);
                    }
                } else if (!c1147a.isEmpty()) {
                    return new f(c1147a, rVar);
                }
                return jVar;
            }
        }
        return this;
    }

    @Override // le.f, le.r
    public final r z0(r rVar) {
        return this;
    }
}
