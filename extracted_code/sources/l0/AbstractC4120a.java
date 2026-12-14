package l0;

import java.util.ListIterator;

/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4120a implements ListIterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public int f51157a;

    /* renamed from: b, reason: collision with root package name */
    public int f51158b;

    public AbstractC4120a(int i10, int i11) {
        this.f51157a = i10;
        this.f51158b = i11;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f51157a < this.f51158b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f51157a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f51157a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f51157a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
