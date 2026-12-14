package de;

import com.google.android.gms.internal.identity.C2111q;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: de.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2951b implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final C2951b f42369b = new C2951b(new ge.d(null));

    /* renamed from: a, reason: collision with root package name */
    public final ge.d f42370a;

    public C2951b(ge.d dVar) {
        this.f42370a = dVar;
    }

    public static le.r s(C2957h c2957h, ge.d dVar, le.r rVar) {
        le.c cVar;
        Object obj = dVar.f45321a;
        if (obj != null) {
            return rVar.o(c2957h, (le.r) obj);
        }
        Iterator it = dVar.f45322b.iterator();
        le.r rVar2 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            cVar = le.c.f51391d;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            ge.d dVar2 = (ge.d) entry.getValue();
            le.c cVar2 = (le.c) entry.getKey();
            if (cVar2.equals(cVar)) {
                ge.k.b("Priority writes must always be leaf nodes", dVar2.f45321a != null);
                rVar2 = (le.r) dVar2.f45321a;
            } else {
                rVar = s(c2957h.r(cVar2), dVar2, rVar);
            }
        }
        return (rVar.p0(c2957h).isEmpty() || rVar2 == null) ? rVar : rVar.o(c2957h.r(cVar), rVar2);
    }

    public static C2951b w(AbstractMap abstractMap) {
        ge.d dVar = ge.d.f45320d;
        for (Map.Entry entry : abstractMap.entrySet()) {
            dVar = dVar.A((C2957h) entry.getKey(), new ge.d((le.r) entry.getValue()));
        }
        return new C2951b(dVar);
    }

    public static C2951b x(Map map) {
        ge.d dVar = ge.d.f45320d;
        for (Map.Entry entry : map.entrySet()) {
            dVar = dVar.A(new C2957h((String) entry.getKey()), new ge.d(kotlin.jvm.internal.k.f(entry.getValue(), le.j.f51404e)));
        }
        return new C2951b(dVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C2951b.class) {
            return false;
        }
        return ((C2951b) obj).z().equals(z());
    }

    public final C2951b f(C2957h c2957h, le.r rVar) {
        if (c2957h.isEmpty()) {
            return new C2951b(new ge.d(rVar));
        }
        C2960k c2960k = ge.g.f45327z0;
        ge.d dVar = this.f42370a;
        C2957h n = dVar.n(c2957h, c2960k);
        if (n == null) {
            return new C2951b(dVar.A(c2957h, new ge.d(rVar)));
        }
        C2957h z5 = C2957h.z(n, c2957h);
        le.r rVar2 = (le.r) dVar.s(n);
        le.c w6 = z5.w();
        return (w6 != null && w6.equals(le.c.f51391d) && rVar2.p0(z5.y()).isEmpty()) ? this : new C2951b(dVar.z(n, rVar2.o(z5, rVar)));
    }

    public final int hashCode() {
        return z().hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f42370a.iterator();
    }

    public final C2951b n(C2957h c2957h, C2951b c2951b) {
        ge.d dVar = c2951b.f42370a;
        C2111q c2111q = new C2111q(8, c2957h);
        dVar.getClass();
        return (C2951b) dVar.r(C2957h.f42393d, c2111q, this);
    }

    public final le.r r(le.r rVar) {
        return s(C2957h.f42393d, this.f42370a, rVar);
    }

    public final C2951b t(C2957h c2957h) {
        if (c2957h.isEmpty()) {
            return this;
        }
        le.r y6 = y(c2957h);
        return y6 != null ? new C2951b(new ge.d(y6)) : new C2951b(this.f42370a.B(c2957h));
    }

    public final String toString() {
        return "CompoundWrite{" + z().toString() + "}";
    }

    public final le.r y(C2957h c2957h) {
        C2960k c2960k = ge.g.f45327z0;
        ge.d dVar = this.f42370a;
        C2957h n = dVar.n(c2957h, c2960k);
        if (n != null) {
            return ((le.r) dVar.s(n)).p0(C2957h.z(n, c2957h));
        }
        return null;
    }

    public final HashMap z() {
        HashMap hashMap = new HashMap();
        Ih.g gVar = new Ih.g(hashMap);
        ge.d dVar = this.f42370a;
        dVar.getClass();
        dVar.r(C2957h.f42393d, gVar, null);
        return hashMap;
    }
}
