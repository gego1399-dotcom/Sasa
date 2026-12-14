package hd;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: hd.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C3569b0 extends AbstractList {

    /* renamed from: a, reason: collision with root package name */
    public final List f46268a;

    public C3569b0(List list) {
        list.getClass();
        this.f46268a = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        this.f46268a.add(n(i10), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f46268a.clear();
    }

    public final List f() {
        return this.f46268a;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        List list = this.f46268a;
        int size = list.size();
        P4.y.n(i10, size);
        return list.get((size - 1) - i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        return new C3567a0(this, this.f46268a.listIterator(n(i10)));
    }

    public final int n(int i10) {
        int size = this.f46268a.size();
        P4.y.u(i10, size);
        return size - i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        List list = this.f46268a;
        int size = list.size();
        P4.y.n(i10, size);
        return list.remove((size - 1) - i10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        subList(i10, i11).clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        List list = this.f46268a;
        int size = list.size();
        P4.y.n(i10, size);
        return list.set((size - 1) - i10, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46268a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i10, int i11) {
        List list = this.f46268a;
        P4.y.v(i10, i11, list.size());
        return A2.k.T(list.subList(n(i11), n(i10)));
    }
}
