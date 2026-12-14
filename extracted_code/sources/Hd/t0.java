package hd;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes3.dex */
public final class t0 extends V {

    /* renamed from: h, reason: collision with root package name */
    public static final t0 f46347h;

    /* renamed from: g, reason: collision with root package name */
    public final transient J f46348g;

    static {
        F f6 = J.f46228b;
        f46347h = new t0(l0.f46302e, j0.f46294a);
    }

    public t0(J j10, Comparator comparator) {
        super(comparator);
        this.f46348g = j10;
    }

    public final t0 G(int i10, int i11) {
        J j10 = this.f46348g;
        if (i10 == 0 && i11 == j10.size()) {
            return this;
        }
        Comparator comparator = this.f46248d;
        return i10 < i11 ? new t0(j10.subList(i10, i11), comparator) : V.E(comparator);
    }

    public final int H(Object obj, boolean z5) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.f46348g, obj, this.f46248d);
        return binarySearch >= 0 ? z5 ? binarySearch + 1 : binarySearch : ~binarySearch;
    }

    public final int I(Object obj, boolean z5) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.f46348g, obj, this.f46248d);
        return binarySearch >= 0 ? z5 ? binarySearch : binarySearch + 1 : ~binarySearch;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int I10 = I(obj, true);
        J j10 = this.f46348g;
        if (I10 == j10.size()) {
            return null;
        }
        return j10.get(I10);
    }

    @Override // hd.C, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f46348g, obj, this.f46248d) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof i0) {
            collection = ((r0) ((i0) collection)).y();
        }
        Comparator comparator = this.f46248d;
        if (!AbstractC3588u.j(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        cc.i it = iterator();
        Iterator it2 = collection.iterator();
        F f6 = (F) it;
        if (!f6.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = f6.next();
        while (true) {
            try {
                int compare = comparator.compare(next2, next);
                if (compare < 0) {
                    if (!f6.hasNext()) {
                        return false;
                    }
                    next2 = f6.next();
                } else if (compare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (compare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f46348g.K().listIterator(0);
    }

    @Override // hd.S, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f46348g.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f46248d;
        if (!AbstractC3588u.j(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            cc.i it2 = iterator();
            do {
                F f6 = (F) it2;
                if (!f6.hasNext()) {
                    return true;
                }
                next = f6.next();
                next2 = it.next();
                if (next2 == null) {
                    return false;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // hd.S, hd.C
    public final J f() {
        return this.f46348g;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f46348g.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int H4 = H(obj, true) - 1;
        if (H4 == -1) {
            return null;
        }
        return this.f46348g.get(H4);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int I10 = I(obj, false);
        J j10 = this.f46348g;
        if (I10 == j10.size()) {
            return null;
        }
        return j10.get(I10);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f46348g.get(r0.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int H4 = H(obj, false) - 1;
        if (H4 == -1) {
            return null;
        }
        return this.f46348g.get(H4);
    }

    @Override // hd.C
    public final int n(int i10, Object[] objArr) {
        return this.f46348g.n(i10, objArr);
    }

    @Override // hd.C
    public final Object[] r() {
        return this.f46348g.r();
    }

    @Override // hd.C
    public final int s() {
        return this.f46348g.s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f46348g.size();
    }

    @Override // hd.C
    public final int t() {
        return this.f46348g.t();
    }

    @Override // hd.C
    public final boolean w() {
        return this.f46348g.w();
    }

    @Override // hd.V, hd.S, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // hd.C
    /* renamed from: x */
    public final cc.i iterator() {
        return this.f46348g.listIterator(0);
    }
}
