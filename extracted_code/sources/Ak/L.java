package Ak;

import java.util.ListIterator;

/* loaded from: classes4.dex */
public final class L implements ListIterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f877a;

    /* renamed from: b, reason: collision with root package name */
    public ListIterator f878b;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f877a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f877a) {
        }
        return this.f878b.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f877a) {
        }
        return this.f878b.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f877a) {
        }
        return (String) this.f878b.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f877a) {
        }
        return this.f878b.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f877a) {
        }
        return (String) this.f878b.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f877a) {
        }
        return this.f878b.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f877a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f877a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
