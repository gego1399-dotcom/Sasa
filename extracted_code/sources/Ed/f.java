package ed;

import com.google.android.gms.internal.identity.N;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class f extends N implements ListIterator {

    /* renamed from: b, reason: collision with root package name */
    public final int f44038b;

    /* renamed from: c, reason: collision with root package name */
    public int f44039c;

    /* renamed from: d, reason: collision with root package name */
    public final h f44040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, int i10) {
        super(1);
        int size = hVar.size();
        if (i10 < 0 || i10 > size) {
            throw new IndexOutOfBoundsException(K0.c.x(i10, size, "index"));
        }
        this.f44038b = size;
        this.f44039c = i10;
        this.f44040d = hVar;
    }

    public final Object a(int i10) {
        return this.f44040d.get(i10);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f44039c < this.f44038b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f44039c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f44039c;
        this.f44039c = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f44039c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f44039c - 1;
        this.f44039c = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f44039c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
