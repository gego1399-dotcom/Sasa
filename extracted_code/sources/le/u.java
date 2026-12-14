package le;

import de.C2957h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final C2957h f51420a;

    /* renamed from: b, reason: collision with root package name */
    public final C2957h f51421b;

    /* renamed from: c, reason: collision with root package name */
    public final r f51422c;

    public u(be.t tVar) {
        List list = tVar.f23076a;
        this.f51420a = list != null ? new C2957h(list) : null;
        List list2 = tVar.f23077b;
        this.f51421b = list2 != null ? new C2957h(list2) : null;
        this.f51422c = kotlin.jvm.internal.k.f(tVar.f23078c, j.f51404e);
    }

    public final r a(C2957h c2957h, r rVar, r rVar2) {
        boolean z5 = true;
        C2957h c2957h2 = this.f51420a;
        int compareTo = c2957h2 == null ? 1 : c2957h.compareTo(c2957h2);
        C2957h c2957h3 = this.f51421b;
        int compareTo2 = c2957h3 == null ? -1 : c2957h.compareTo(c2957h3);
        boolean z6 = c2957h2 != null && c2957h.t(c2957h2);
        boolean z10 = c2957h3 != null && c2957h.t(c2957h3);
        if (compareTo > 0 && compareTo2 < 0 && !z10) {
            return rVar2;
        }
        if (compareTo > 0 && z10 && rVar2.F0()) {
            return rVar2;
        }
        if (compareTo > 0 && compareTo2 == 0) {
            ge.k.c(z10);
            ge.k.c(!rVar2.F0());
            return rVar.F0() ? j.f51404e : rVar;
        }
        if (!z6 && !z10) {
            if (compareTo2 <= 0 && compareTo > 0) {
                z5 = false;
            }
            ge.k.c(z5);
            return rVar;
        }
        HashSet hashSet = new HashSet();
        Iterator it = rVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((p) it.next()).f51415a);
        }
        Iterator it2 = rVar2.iterator();
        while (it2.hasNext()) {
            hashSet.add(((p) it2.next()).f51415a);
        }
        ArrayList arrayList = new ArrayList(hashSet.size() + 1);
        arrayList.addAll(hashSet);
        if (!rVar2.j0().isEmpty() || !rVar.j0().isEmpty()) {
            arrayList.add(c.f51391d);
        }
        Iterator it3 = arrayList.iterator();
        r rVar3 = rVar;
        while (it3.hasNext()) {
            c cVar = (c) it3.next();
            r B02 = rVar.B0(cVar);
            r a2 = a(c2957h.r(cVar), rVar.B0(cVar), rVar2.B0(cVar));
            if (a2 != B02) {
                rVar3 = rVar3.v(cVar, a2);
            }
        }
        return rVar3;
    }

    public final String toString() {
        return "RangeMerge{optExclusiveStart=" + this.f51420a + ", optInclusiveEnd=" + this.f51421b + ", snap=" + this.f51422c + '}';
    }
}
