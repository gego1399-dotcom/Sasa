package hd;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* loaded from: classes3.dex */
public final class y0 extends x0 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f46355a).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f46355a.iterator();
        it.getClass();
        gd.h hVar = this.f46356b;
        hVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (hVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new y0(((SortedSet) this.f46355a).headSet(obj), this.f46356b);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.f46355a;
        while (true) {
            Object last = sortedSet.last();
            if (this.f46356b.apply(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new y0(((SortedSet) this.f46355a).subSet(obj, obj2), this.f46356b);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new y0(((SortedSet) this.f46355a).tailSet(obj), this.f46356b);
    }
}
