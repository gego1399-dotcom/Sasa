package Q0;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;
import n0.C4335c;
import y.C5249G;
import y.C5251I;
import y.C5252J;

/* loaded from: classes3.dex */
public final class p0 implements Collection, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12652a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12653b;

    public p0() {
        int i10 = y.Q.f57897a;
        this.f12653b = new C5249G(6);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f12652a) {
            case 0:
                return ((C5249G) this.f12653b).a(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f12652a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.f12652a) {
            case 0:
                ((C5249G) this.f12653b).b();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f12652a) {
            case 0:
                return ((C5249G) this.f12653b).c(obj);
            default:
                return ((C5252J) this.f12653b).d(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection elements) {
        switch (this.f12652a) {
            case 0:
                Iterator it = elements.iterator();
                while (it.hasNext()) {
                    if (!((C5249G) this.f12653b).c(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                Collection collection = elements;
                if (!collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        if (!((C5252J) this.f12653b).d(it2.next())) {
                            break;
                        }
                    }
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        switch (this.f12652a) {
            case 0:
                return ((C5249G) this.f12653b).f57860g == 0;
            default:
                return ((C5252J) this.f12653b).i();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f12652a) {
            case 0:
                C5249G c5249g = (C5249G) this.f12653b;
                c5249g.getClass();
                return new C4335c(new C5251I(c5249g));
            default:
                return androidx.room.I.p1(new j0.h(this, null, 3));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f12652a) {
            case 0:
                return ((C5249G) this.f12653b).g(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f12652a) {
            case 0:
                return ((C5249G) this.f12653b).g(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.f12652a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f12652a) {
            case 0:
                return ((C5249G) this.f12653b).i(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final int size() {
        switch (this.f12652a) {
            case 0:
                return ((C5249G) this.f12653b).f57860g;
            default:
                return ((C5252J) this.f12653b).f57874e;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.f12652a) {
        }
        return kotlin.jvm.internal.z.a(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] array) {
        switch (this.f12652a) {
            case 0:
                break;
            default:
                Intrinsics.d(array, "array");
                break;
        }
        return kotlin.jvm.internal.z.b(this, array);
    }

    public p0(C5252J parent) {
        Intrinsics.d(parent, "parent");
        this.f12653b = parent;
    }
}
