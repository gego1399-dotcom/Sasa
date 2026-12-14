package y;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: y.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5261d implements Collection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5263f f57916a;

    public C5261d(C5263f c5263f) {
        this.f57916a = c5263f;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f57916a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f57916a.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f57916a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C5262e(this.f57916a);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C5263f c5263f = this.f57916a;
        int a2 = c5263f.a(obj);
        if (a2 < 0) {
            return false;
        }
        c5263f.h(a2);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C5263f c5263f = this.f57916a;
        int i10 = c5263f.f57902c;
        int i11 = 0;
        boolean z5 = false;
        while (i11 < i10) {
            if (collection.contains(c5263f.j(i11))) {
                c5263f.h(i11);
                i11--;
                i10--;
                z5 = true;
            }
            i11++;
        }
        return z5;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C5263f c5263f = this.f57916a;
        int i10 = c5263f.f57902c;
        int i11 = 0;
        boolean z5 = false;
        while (i11 < i10) {
            if (!collection.contains(c5263f.j(i11))) {
                c5263f.h(i11);
                i11--;
                i10--;
                z5 = true;
            }
            i11++;
        }
        return z5;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f57916a.f57902c;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C5263f c5263f = this.f57916a;
        int i10 = c5263f.f57902c;
        Object[] objArr = new Object[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = c5263f.j(i11);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C5263f c5263f = this.f57916a;
        int i10 = c5263f.f57902c;
        if (objArr.length < i10) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10);
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = c5263f.j(i11);
        }
        if (objArr.length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
