package hd;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: hd.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3567a0 implements ListIterator {

    /* renamed from: a, reason: collision with root package name */
    public boolean f46264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListIterator f46265b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3569b0 f46266c;

    public C3567a0(C3569b0 c3569b0, ListIterator listIterator) {
        this.f46265b = listIterator;
        this.f46266c = c3569b0;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f46265b;
        listIterator.add(obj);
        listIterator.previous();
        this.f46264a = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f46265b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f46265b.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ListIterator listIterator = this.f46265b;
        if (!listIterator.hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f46264a = true;
        return listIterator.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f46266c.n(this.f46265b.nextIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        ListIterator listIterator = this.f46265b;
        if (!listIterator.hasNext()) {
            throw new NoSuchElementException();
        }
        this.f46264a = true;
        return listIterator.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        P4.y.w("no calls to next() since the last call to remove()", this.f46264a);
        this.f46265b.remove();
        this.f46264a = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        P4.y.x(this.f46264a);
        this.f46265b.set(obj);
    }
}
