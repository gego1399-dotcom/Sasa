package hd;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class F extends cc.i implements ListIterator {

    /* renamed from: b, reason: collision with root package name */
    public final int f46220b;

    /* renamed from: c, reason: collision with root package name */
    public int f46221c;

    /* renamed from: d, reason: collision with root package name */
    public final J f46222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(J j10, int i10) {
        super(1);
        int size = j10.size();
        P4.y.u(i10, size);
        this.f46220b = size;
        this.f46221c = i10;
        this.f46222d = j10;
    }

    public final Object a(int i10) {
        return this.f46222d.get(i10);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f46221c < this.f46220b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f46221c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f46221c;
        this.f46221c = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f46221c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f46221c - 1;
        this.f46221c = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f46221c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
