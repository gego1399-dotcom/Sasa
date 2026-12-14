package kotlin.collections;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: kotlin.collections.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4074d extends C4073c implements ListIterator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC4076f f50839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4074d(AbstractC4076f abstractC4076f, int i10) {
        super(abstractC4076f);
        this.f50839d = abstractC4076f;
        int f6 = abstractC4076f.f();
        if (i10 < 0 || i10 > f6) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", f6, ", size: "));
        }
        this.f50837b = i10;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f50837b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f50837b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f50837b - 1;
        this.f50837b = i10;
        return this.f50839d.get(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f50837b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
