package ge;

import G0.C0398g;
import ae.AbstractC1148b;
import ae.C1147a;
import ae.m;
import com.huawei.hms.framework.common.ContainerUtils;
import de.C2957h;
import de.C2960k;
import fe.C3306c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class d implements Iterable {

    /* renamed from: c, reason: collision with root package name */
    public static final C1147a f45319c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f45320d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f45321a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1148b f45322b;

    static {
        C1147a c1147a = new C1147a(m.f19933a);
        f45319c = c1147a;
        f45320d = new d(null, c1147a);
    }

    public d(Object obj, AbstractC1148b abstractC1148b) {
        this.f45321a = obj;
        this.f45322b = abstractC1148b;
    }

    public final d A(C2957h c2957h, d dVar) {
        if (c2957h.isEmpty()) {
            return dVar;
        }
        le.c x10 = c2957h.x();
        AbstractC1148b abstractC1148b = this.f45322b;
        d dVar2 = (d) abstractC1148b.n(x10);
        if (dVar2 == null) {
            dVar2 = f45320d;
        }
        d A9 = dVar2.A(c2957h.A(), dVar);
        return new d(this.f45321a, A9.isEmpty() ? abstractC1148b.z(x10) : abstractC1148b.y(A9, x10));
    }

    public final d B(C2957h c2957h) {
        if (c2957h.isEmpty()) {
            return this;
        }
        d dVar = (d) this.f45322b.n(c2957h.x());
        return dVar != null ? dVar.B(c2957h.A()) : f45320d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        Object obj2 = dVar.f45321a;
        AbstractC1148b abstractC1148b = dVar.f45322b;
        AbstractC1148b abstractC1148b2 = this.f45322b;
        if (abstractC1148b2 == null ? abstractC1148b != null : !abstractC1148b2.equals(abstractC1148b)) {
            return false;
        }
        Object obj3 = this.f45321a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final boolean f() {
        C2960k c2960k = C3306c.f44677b;
        Object obj = this.f45321a;
        if (obj != null && ((Boolean) obj).booleanValue()) {
            return true;
        }
        Iterator it = this.f45322b.iterator();
        while (it.hasNext()) {
            if (((d) ((Map.Entry) it.next()).getValue()).f()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f45321a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        AbstractC1148b abstractC1148b = this.f45322b;
        return hashCode + (abstractC1148b != null ? abstractC1148b.hashCode() : 0);
    }

    public final boolean isEmpty() {
        return this.f45321a == null && this.f45322b.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        r(C2957h.f42393d, new C0398g(9, arrayList), null);
        return arrayList.iterator();
    }

    public final C2957h n(C2957h c2957h, g gVar) {
        C2957h n;
        Object obj = this.f45321a;
        if (obj != null && gVar.h(obj)) {
            return C2957h.f42393d;
        }
        if (c2957h.isEmpty()) {
            return null;
        }
        le.c x10 = c2957h.x();
        d dVar = (d) this.f45322b.n(x10);
        if (dVar == null || (n = dVar.n(c2957h.A(), gVar)) == null) {
            return null;
        }
        return new C2957h(x10).n(n);
    }

    public final Object r(C2957h c2957h, c cVar, Object obj) {
        for (Map.Entry entry : this.f45322b) {
            obj = ((d) entry.getValue()).r(c2957h.r((le.c) entry.getKey()), cVar, obj);
        }
        Object obj2 = this.f45321a;
        return obj2 != null ? cVar.f(c2957h, obj2, obj) : obj;
    }

    public final Object s(C2957h c2957h) {
        if (c2957h.isEmpty()) {
            return this.f45321a;
        }
        d dVar = (d) this.f45322b.n(c2957h.x());
        if (dVar != null) {
            return dVar.s(c2957h.A());
        }
        return null;
    }

    public final d t(le.c cVar) {
        d dVar = (d) this.f45322b.n(cVar);
        return dVar != null ? dVar : f45320d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImmutableTree { value=");
        sb2.append(this.f45321a);
        sb2.append(", children={");
        for (Map.Entry entry : this.f45322b) {
            sb2.append(((le.c) entry.getKey()).f51393a);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb2.append(entry.getValue());
        }
        sb2.append("} }");
        return sb2.toString();
    }

    public final Object w(C2957h c2957h) {
        Object obj = this.f45321a;
        if (obj == null) {
            obj = null;
        }
        c2957h.getClass();
        ae.j jVar = new ae.j(c2957h);
        d dVar = this;
        while (jVar.hasNext()) {
            dVar = (d) dVar.f45322b.n((le.c) jVar.next());
            if (dVar == null) {
                break;
            }
            Object obj2 = dVar.f45321a;
            if (obj2 != null) {
                obj = obj2;
            }
        }
        return obj;
    }

    public final d x(C2957h c2957h) {
        boolean isEmpty = c2957h.isEmpty();
        AbstractC1148b abstractC1148b = this.f45322b;
        if (!isEmpty) {
            le.c x10 = c2957h.x();
            d dVar = (d) abstractC1148b.n(x10);
            if (dVar == null) {
                return this;
            }
            d x11 = dVar.x(c2957h.A());
            AbstractC1148b z5 = x11.isEmpty() ? abstractC1148b.z(x10) : abstractC1148b.y(x11, x10);
            Object obj = this.f45321a;
            if (obj != null || !z5.isEmpty()) {
                return new d(obj, z5);
            }
        } else if (!abstractC1148b.isEmpty()) {
            return new d(null, abstractC1148b);
        }
        return f45320d;
    }

    public final Object y(C2957h c2957h, g gVar) {
        Object obj = this.f45321a;
        if (obj != null && gVar.h(obj)) {
            return obj;
        }
        c2957h.getClass();
        ae.j jVar = new ae.j(c2957h);
        d dVar = this;
        while (jVar.hasNext()) {
            dVar = (d) dVar.f45322b.n((le.c) jVar.next());
            if (dVar == null) {
                return null;
            }
            Object obj2 = dVar.f45321a;
            if (obj2 != null && gVar.h(obj2)) {
                return obj2;
            }
        }
        return null;
    }

    public final d z(C2957h c2957h, Object obj) {
        boolean isEmpty = c2957h.isEmpty();
        AbstractC1148b abstractC1148b = this.f45322b;
        if (isEmpty) {
            return new d(obj, abstractC1148b);
        }
        le.c x10 = c2957h.x();
        d dVar = (d) abstractC1148b.n(x10);
        if (dVar == null) {
            dVar = f45320d;
        }
        return new d(this.f45321a, abstractC1148b.y(dVar.z(c2957h.A(), obj), x10));
    }

    public d(Comparable comparable) {
        this(comparable, f45319c);
    }
}
