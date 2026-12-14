package y;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5265h implements Set, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57924a;

    /* renamed from: b, reason: collision with root package name */
    public final C5252J f57925b;

    public C5265h(C5252J parent, int i10) {
        this.f57924a = i10;
        switch (i10) {
            case 1:
                Intrinsics.d(parent, "parent");
                this.f57925b = parent;
                break;
            default:
                Intrinsics.d(parent, "parent");
                this.f57925b = parent;
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f57924a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f57924a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.f57924a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f57924a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return Intrinsics.areEqual(this.f57925b.g(entry.getKey()), entry.getValue());
            default:
                return this.f57925b.c(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection elements) {
        switch (this.f57924a) {
            case 0:
                Intrinsics.d(elements, "elements");
                Collection<Map.Entry> collection = elements;
                if (!collection.isEmpty()) {
                    for (Map.Entry entry : collection) {
                        if (!Intrinsics.areEqual(this.f57925b.g(entry.getKey()), entry.getValue())) {
                            break;
                        }
                    }
                    break;
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                Collection collection2 = elements;
                if (!collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!this.f57925b.c(it.next())) {
                            break;
                        }
                    }
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f57924a) {
        }
        return this.f57925b.i();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f57924a) {
            case 0:
                return androidx.room.I.p1(new j0.h(this, null, 1));
            default:
                return androidx.room.I.p1(new j0.h(this, null, 2));
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f57924a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f57924a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f57924a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.f57924a) {
        }
        return this.f57925b.f57874e;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f57924a) {
        }
        return kotlin.jvm.internal.z.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] array) {
        switch (this.f57924a) {
            case 0:
                Intrinsics.d(array, "array");
                break;
            default:
                Intrinsics.d(array, "array");
                break;
        }
        return kotlin.jvm.internal.z.b(this, array);
    }
}
