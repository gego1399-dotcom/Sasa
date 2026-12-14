package ae;

import Ak.M;
import B.V0;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: ae.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1150d implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1148b f19919a;

    public C1150d(Comparator comparator, List list) {
        Map map = Collections.EMPTY_MAP;
        this.f19919a = list.size() < 25 ? C1147a.A(list, map, comparator) : V0.m(list, map, comparator);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1150d) {
            return this.f19919a.equals(((C1150d) obj).f19919a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19919a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new M(1, this.f19919a.iterator());
    }

    public C1150d(AbstractC1148b abstractC1148b) {
        this.f19919a = abstractC1148b;
    }
}
