package kotlin.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes4.dex */
public final class C extends AbstractC4078h {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f50816a;

    public C(ArrayList arrayList) {
        this.f50816a = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        this.f50816a.add(q.r(i10, this), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f50816a.clear();
    }

    @Override // kotlin.collections.AbstractC4078h
    public final int f() {
        return this.f50816a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return this.f50816a.get(q.q(i10, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new B(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new B(this, 0);
    }

    @Override // kotlin.collections.AbstractC4078h
    public final Object n(int i10) {
        return this.f50816a.remove(q.q(i10, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        return this.f50816a.set(q.q(i10, this), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        return new B(this, i10);
    }
}
