package le;

import Ak.M;
import Rh.C;
import ae.AbstractC1148b;
import ae.C1147a;
import com.huawei.hms.framework.common.ContainerUtils;
import de.C2957h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public class f implements r {

    /* renamed from: d, reason: collision with root package name */
    public static final C1.g f51397d = new C1.g(20);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1148b f51398a;

    /* renamed from: b, reason: collision with root package name */
    public final r f51399b;

    /* renamed from: c, reason: collision with root package name */
    public String f51400c;

    public f() {
        this.f51400c = null;
        this.f51398a = new C1147a(f51397d);
        this.f51399b = j.f51404e;
    }

    @Override // le.r
    public r B0(c cVar) {
        if (cVar.equals(c.f51391d)) {
            r rVar = this.f51399b;
            if (!rVar.isEmpty()) {
                return rVar;
            }
        }
        AbstractC1148b abstractC1148b = this.f51398a;
        return abstractC1148b.f(cVar) ? (r) abstractC1148b.n(cVar) : j.f51404e;
    }

    @Override // le.r
    public boolean F0() {
        return false;
    }

    @Override // le.r
    public Iterator G0() {
        return new M(5, this.f51398a.G0());
    }

    @Override // le.r
    public c X(c cVar) {
        return (c) this.f51398a.w(cVar);
    }

    @Override // le.r
    public Object e0(boolean z5) {
        Integer g8;
        if (isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        boolean z6 = true;
        int i10 = 0;
        int i11 = 0;
        for (Map.Entry entry : this.f51398a) {
            String str = ((c) entry.getKey()).f51393a;
            hashMap.put(str, ((r) entry.getValue()).e0(z5));
            i10++;
            if (z6) {
                if ((str.length() > 1 && str.charAt(0) == '0') || (g8 = ge.k.g(str)) == null || g8.intValue() < 0) {
                    z6 = false;
                } else if (g8.intValue() > i11) {
                    i11 = g8.intValue();
                }
            }
        }
        if (z5 || !z6 || i11 >= i10 * 2) {
            if (z5) {
                r rVar = this.f51399b;
                if (!rVar.isEmpty()) {
                    hashMap.put(".priority", rVar.getValue());
                }
            }
            return hashMap;
        }
        ArrayList arrayList = new ArrayList(i11 + 1);
        for (int i12 = 0; i12 <= i11; i12++) {
            arrayList.add(hashMap.get("" + i12));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        AbstractC1148b abstractC1148b = fVar.f51398a;
        if (!j0().equals(fVar.j0())) {
            return false;
        }
        AbstractC1148b abstractC1148b2 = this.f51398a;
        if (abstractC1148b2.size() != abstractC1148b.size()) {
            return false;
        }
        Iterator it = abstractC1148b2.iterator();
        Iterator it2 = abstractC1148b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            if (!((c) entry.getKey()).equals(entry2.getKey()) || !((r) entry.getValue()).equals(entry2.getValue())) {
                return false;
            }
        }
        if (it.hasNext() || it2.hasNext()) {
            throw new IllegalStateException("Something went wrong internally.");
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: f */
    public int compareTo(r rVar) {
        if (isEmpty()) {
            return rVar.isEmpty() ? 0 : -1;
        }
        if (rVar.F0() || rVar.isEmpty()) {
            return 1;
        }
        return rVar == r.f51417G0 ? -1 : 0;
    }

    @Override // le.r
    public String g0() {
        if (this.f51400c == null) {
            String q5 = q(1);
            this.f51400c = q5.isEmpty() ? "" : ge.k.e(q5);
        }
        return this.f51400c;
    }

    @Override // le.r
    public Object getValue() {
        return e0(false);
    }

    public int hashCode() {
        Iterator it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            p pVar = (p) it.next();
            i10 = C.e(i10 * 31, 17, pVar.f51415a.f51393a) + pVar.f51416b.hashCode();
        }
        return i10;
    }

    @Override // le.r
    public boolean isEmpty() {
        return this.f51398a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new M(5, this.f51398a.iterator());
    }

    @Override // le.r
    public r j0() {
        return this.f51399b;
    }

    public final void n(e eVar, boolean z5) {
        AbstractC1148b abstractC1148b = this.f51398a;
        if (!z5 || j0().isEmpty()) {
            abstractC1148b.x(eVar);
        } else {
            abstractC1148b.x(new d(this, eVar));
        }
    }

    @Override // le.r
    public boolean n0(c cVar) {
        return !B0(cVar).isEmpty();
    }

    @Override // le.r
    public r o(C2957h c2957h, r rVar) {
        c x10 = c2957h.x();
        if (x10 == null) {
            return rVar;
        }
        if (!x10.equals(c.f51391d)) {
            return v(x10, B0(x10).o(c2957h.A(), rVar));
        }
        ge.k.c(AbstractC5192a.H(rVar));
        return z0(rVar);
    }

    @Override // le.r
    public r p0(C2957h c2957h) {
        c x10 = c2957h.x();
        return x10 == null ? this : B0(x10).p0(c2957h.A());
    }

    @Override // le.r
    public String q(int i10) {
        boolean z5;
        if (i10 != 1) {
            throw new IllegalArgumentException("Hashes on children nodes only supported for V1");
        }
        StringBuilder sb2 = new StringBuilder();
        r rVar = this.f51399b;
        if (!rVar.isEmpty()) {
            sb2.append("priority:");
            sb2.append(rVar.q(1));
            sb2.append(":");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterator();
        loop0: while (true) {
            z5 = false;
            while (it.hasNext()) {
                p pVar = (p) it.next();
                arrayList.add(pVar);
                if (z5 || !pVar.f51416b.j0().isEmpty()) {
                    z5 = true;
                }
            }
        }
        if (z5) {
            Collections.sort(arrayList, t.f51419a);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            p pVar2 = (p) it2.next();
            String g02 = pVar2.f51416b.g0();
            if (!g02.equals("")) {
                sb2.append(":");
                sb2.append(pVar2.f51415a.f51393a);
                sb2.append(":");
                sb2.append(g02);
            }
        }
        return sb2.toString();
    }

    public final void r(int i10, StringBuilder sb2) {
        int i11;
        AbstractC1148b abstractC1148b = this.f51398a;
        boolean isEmpty = abstractC1148b.isEmpty();
        r rVar = this.f51399b;
        if (isEmpty && rVar.isEmpty()) {
            sb2.append("{ }");
            return;
        }
        sb2.append("{\n");
        Iterator it = abstractC1148b.iterator();
        while (true) {
            i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i12 = i10 + 2;
            while (i11 < i12) {
                sb2.append(" ");
                i11++;
            }
            sb2.append(((c) entry.getKey()).f51393a);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            if (entry.getValue() instanceof f) {
                ((f) entry.getValue()).r(i12, sb2);
            } else {
                sb2.append(((r) entry.getValue()).toString());
            }
            sb2.append("\n");
        }
        if (!rVar.isEmpty()) {
            int i13 = i10 + 2;
            for (int i14 = 0; i14 < i13; i14++) {
                sb2.append(" ");
            }
            sb2.append(".priority=");
            sb2.append(rVar.toString());
            sb2.append("\n");
        }
        while (i11 < i10) {
            sb2.append(" ");
            i11++;
        }
        sb2.append("}");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        r(0, sb2);
        return sb2.toString();
    }

    @Override // le.r
    public int u() {
        return this.f51398a.size();
    }

    @Override // le.r
    public r v(c cVar, r rVar) {
        if (cVar.equals(c.f51391d)) {
            return z0(rVar);
        }
        AbstractC1148b abstractC1148b = this.f51398a;
        if (abstractC1148b.f(cVar)) {
            abstractC1148b = abstractC1148b.z(cVar);
        }
        if (!rVar.isEmpty()) {
            abstractC1148b = abstractC1148b.y(rVar, cVar);
        }
        return abstractC1148b.isEmpty() ? j.f51404e : new f(abstractC1148b, this.f51399b);
    }

    @Override // le.r
    public r z0(r rVar) {
        AbstractC1148b abstractC1148b = this.f51398a;
        return abstractC1148b.isEmpty() ? j.f51404e : new f(abstractC1148b, rVar);
    }

    public f(AbstractC1148b abstractC1148b, r rVar) {
        this.f51400c = null;
        if (abstractC1148b.isEmpty() && !rVar.isEmpty()) {
            throw new IllegalArgumentException("Can't create empty ChildrenNode with priority!");
        }
        this.f51399b = rVar;
        this.f51398a = abstractC1148b;
    }
}
