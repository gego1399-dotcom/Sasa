package y;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: y.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5259b implements Set {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5263f f57911a;

    public C5259b(C5263f c5263f) {
        this.f57911a = c5263f;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f57911a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f57911a.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f57911a.k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        C5263f c5263f = this.f57911a;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            if (c5263f.f57902c == set.size()) {
                return c5263f.k(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C5263f c5263f = this.f57911a;
        int i10 = 0;
        for (int i11 = c5263f.f57902c - 1; i11 >= 0; i11--) {
            Object f6 = c5263f.f(i11);
            i10 += f6 == null ? 0 : f6.hashCode();
        }
        return i10;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f57911a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C5258a(this.f57911a);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C5263f c5263f = this.f57911a;
        int d7 = c5263f.d(obj);
        if (d7 < 0) {
            return false;
        }
        c5263f.h(d7);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f57911a.l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f57911a.m(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f57911a.f57902c;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C5263f c5263f = this.f57911a;
        int i10 = c5263f.f57902c;
        Object[] objArr = new Object[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = c5263f.f(i11);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C5263f c5263f = this.f57911a;
        int i10 = c5263f.f57902c;
        if (objArr.length < i10) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10);
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = c5263f.f(i11);
        }
        if (objArr.length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
