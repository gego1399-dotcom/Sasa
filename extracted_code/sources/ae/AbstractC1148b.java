package ae;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* renamed from: ae.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1148b implements Iterable {
    public abstract Iterator G0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC1148b)) {
            return false;
        }
        AbstractC1148b abstractC1148b = (AbstractC1148b) obj;
        if (!r().equals(abstractC1148b.r()) || size() != abstractC1148b.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = abstractC1148b.iterator();
        while (it.hasNext()) {
            if (!((Map.Entry) it.next()).equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract boolean f(Object obj);

    public final int hashCode() {
        int hashCode = r().hashCode();
        Iterator it = iterator();
        while (it.hasNext()) {
            hashCode = (hashCode * 31) + ((Map.Entry) it.next()).hashCode();
        }
        return hashCode;
    }

    public abstract boolean isEmpty();

    public abstract Object n(le.c cVar);

    public abstract Comparator r();

    public abstract Object s();

    public abstract int size();

    public abstract Object t();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        Iterator it = iterator();
        boolean z5 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (z5) {
                z5 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append("(");
            sb2.append(entry.getKey());
            sb2.append("=>");
            sb2.append(entry.getValue());
            sb2.append(")");
        }
        sb2.append("};");
        return sb2.toString();
    }

    public abstract Object w(Object obj);

    public abstract void x(com.bumptech.glide.d dVar);

    public abstract AbstractC1148b y(Iterable iterable, Object obj);

    public abstract AbstractC1148b z(Object obj);
}
