package hd;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: hd.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C3580l extends AbstractCollection implements List {

    /* renamed from: a, reason: collision with root package name */
    public final Object f46296a;

    /* renamed from: b, reason: collision with root package name */
    public Collection f46297b;

    /* renamed from: c, reason: collision with root package name */
    public final C3580l f46298c;

    /* renamed from: d, reason: collision with root package name */
    public final Collection f46299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f46300e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f46301f;

    public C3580l(h0 h0Var, Object obj, List list, C3580l c3580l) {
        this.f46301f = h0Var;
        this.f46300e = h0Var;
        this.f46296a = obj;
        this.f46297b = list;
        this.f46298c = c3580l;
        this.f46299d = c3580l == null ? null : c3580l.f46297b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        n();
        boolean isEmpty = this.f46297b.isEmpty();
        boolean add = this.f46297b.add(obj);
        if (add) {
            this.f46300e.f46289e++;
            if (isEmpty) {
                f();
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f46297b.addAll(collection);
        if (addAll) {
            this.f46300e.f46289e += this.f46297b.size() - size;
            if (size == 0) {
                f();
            }
        }
        return addAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f46297b.clear();
        this.f46300e.f46289e -= size;
        r();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        n();
        return this.f46297b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        n();
        return this.f46297b.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        n();
        return this.f46297b.equals(obj);
    }

    public final void f() {
        C3580l c3580l = this.f46298c;
        if (c3580l != null) {
            c3580l.f();
        } else {
            this.f46300e.f46288d.put(this.f46296a, this.f46297b);
        }
    }

    @Override // java.util.List
    public final Object get(int i10) {
        n();
        return ((List) this.f46297b).get(i10);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        n();
        return this.f46297b.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        n();
        return ((List) this.f46297b).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        n();
        return new C3570c(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        n();
        return ((List) this.f46297b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        n();
        return new C3579k(this);
    }

    public final void n() {
        Collection collection;
        C3580l c3580l = this.f46298c;
        if (c3580l != null) {
            c3580l.n();
            if (c3580l.f46297b != this.f46299d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f46297b.isEmpty() || (collection = (Collection) this.f46300e.f46288d.get(this.f46296a)) == null) {
                return;
            }
            this.f46297b = collection;
        }
    }

    public final void r() {
        C3580l c3580l = this.f46298c;
        if (c3580l != null) {
            c3580l.r();
        } else if (this.f46297b.isEmpty()) {
            this.f46300e.f46288d.remove(this.f46296a);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        n();
        boolean remove = this.f46297b.remove(obj);
        if (remove) {
            h0 h0Var = this.f46300e;
            h0Var.f46289e--;
            r();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f46297b.removeAll(collection);
        if (removeAll) {
            this.f46300e.f46289e += this.f46297b.size() - size;
            r();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f46297b.retainAll(collection);
        if (retainAll) {
            this.f46300e.f46289e += this.f46297b.size() - size;
            r();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        n();
        return ((List) this.f46297b).set(i10, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        n();
        return this.f46297b.size();
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        n();
        List subList = ((List) this.f46297b).subList(i10, i11);
        C3580l c3580l = this.f46298c;
        if (c3580l == null) {
            c3580l = this;
        }
        boolean z5 = subList instanceof RandomAccess;
        h0 h0Var = this.f46301f;
        Object obj = this.f46296a;
        return z5 ? new C3576h(h0Var, obj, subList, c3580l) : new C3580l(h0Var, obj, subList, c3580l);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        n();
        return this.f46297b.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        n();
        return new C3579k(this, i10);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        n();
        Object remove = ((List) this.f46297b).remove(i10);
        h0 h0Var = this.f46301f;
        h0Var.f46289e--;
        r();
        return remove;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        n();
        boolean isEmpty = this.f46297b.isEmpty();
        ((List) this.f46297b).add(i10, obj);
        this.f46301f.f46289e++;
        if (isEmpty) {
            f();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f46297b).addAll(i10, collection);
        if (addAll) {
            this.f46301f.f46289e += this.f46297b.size() - size;
            if (size == 0) {
                f();
            }
        }
        return addAll;
    }
}
