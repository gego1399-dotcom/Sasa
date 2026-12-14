package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: kotlin.collections.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4072b implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public int f50834a;

    /* renamed from: b, reason: collision with root package name */
    public Object f50835b;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f50834a;
        if (i10 == 0) {
            this.f50834a = 3;
            a();
            return this.f50834a == 1;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f50834a;
        if (i10 == 1) {
            this.f50834a = 0;
            return this.f50835b;
        }
        if (i10 != 2) {
            this.f50834a = 3;
            a();
            if (this.f50834a == 1) {
                this.f50834a = 0;
                return this.f50835b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
