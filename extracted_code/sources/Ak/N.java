package Ak;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes4.dex */
public final class N extends AbstractList implements RandomAccess, v {

    /* renamed from: a, reason: collision with root package name */
    public final C0123u f881a;

    public N(C0123u c0123u) {
        this.f881a = c0123u;
    }

    @Override // Ak.v
    public final AbstractC0108e T(int i10) {
        return this.f881a.T(i10);
    }

    @Override // Ak.v
    public final List e() {
        return Collections.unmodifiableList(this.f881a.f946a);
    }

    @Override // Ak.v
    public final N g() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f881a.get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        M m = new M(0);
        m.f880b = this.f881a.iterator();
        return m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        L l10 = new L(0);
        l10.f878b = this.f881a.listIterator(i10);
        return l10;
    }

    @Override // Ak.v
    public final void m(x xVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f881a.size();
    }
}
