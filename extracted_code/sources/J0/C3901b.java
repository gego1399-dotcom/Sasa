package j0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import y.C5248F;
import y.P;

/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3901b implements List, Lj.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49726a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f49727b;

    public /* synthetic */ C3901b(int i10, Object obj) {
        this.f49726a = i10;
        this.f49727b = obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f49726a) {
            case 0:
                ((e) this.f49727b).b(obj);
                break;
            default:
                ((C5248F) this.f49727b).g(obj);
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection elements) {
        switch (this.f49726a) {
            case 0:
                return ((e) this.f49727b).e(i10, elements);
            default:
                Intrinsics.d(elements, "elements");
                C5248F c5248f = (C5248F) this.f49727b;
                if (i10 < 0 || i10 > c5248f.f57894b) {
                    StringBuilder l10 = f.l(i10, "Index ", " must be in 0..");
                    l10.append(c5248f.f57894b);
                    pj.c.h(l10.toString());
                    throw null;
                }
                int i11 = 0;
                if (elements.isEmpty()) {
                    return false;
                }
                int size = elements.size() + c5248f.f57894b;
                Object[] objArr = c5248f.f57893a;
                if (objArr.length < size) {
                    c5248f.m(size, objArr);
                }
                Object[] objArr2 = c5248f.f57893a;
                if (i10 != c5248f.f57894b) {
                    ArraysKt.u(elements.size() + i10, i10, c5248f.f57894b, objArr2, objArr2);
                }
                for (Object obj : elements) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    objArr2[i11 + i10] = obj;
                    i11 = i12;
                }
                c5248f.f57894b = elements.size() + c5248f.f57894b;
                return true;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        switch (this.f49726a) {
            case 0:
                ((e) this.f49727b).g();
                break;
            default:
                ((C5248F) this.f49727b).i();
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f49726a) {
            case 0:
                return ((e) this.f49727b).j(obj);
            default:
                return ((C5248F) this.f49727b).c(obj) >= 0;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection elements) {
        switch (this.f49726a) {
            case 0:
                e eVar = (e) this.f49727b;
                eVar.getClass();
                Iterator it = elements.iterator();
                while (it.hasNext()) {
                    if (!eVar.j(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                C5248F c5248f = (C5248F) this.f49727b;
                Iterator it2 = elements.iterator();
                while (it2.hasNext()) {
                    if (c5248f.c(it2.next()) < 0) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        switch (this.f49726a) {
            case 0:
                g.a(i10, this);
                return ((e) this.f49727b).f49735a[i10];
            default:
                P.a(i10, this);
                return ((C5248F) this.f49727b).b(i10);
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.f49726a) {
            case 0:
                return ((e) this.f49727b).k(obj);
            default:
                return ((C5248F) this.f49727b).c(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f49726a) {
            case 0:
                return ((e) this.f49727b).f49737c == 0;
            default:
                return ((C5248F) this.f49727b).d();
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f49726a) {
            case 0:
                return new d(0, 0, this);
            default:
                return new d(0, 1, this);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i10;
        switch (this.f49726a) {
            case 0:
                e eVar = (e) this.f49727b;
                Object[] objArr = eVar.f49735a;
                for (int i11 = eVar.f49737c - 1; i11 >= 0; i11--) {
                    if (Intrinsics.areEqual(obj, objArr[i11])) {
                        return i11;
                    }
                }
                return -1;
            default:
                C5248F c5248f = (C5248F) this.f49727b;
                if (obj == null) {
                    Object[] objArr2 = c5248f.f57893a;
                    i10 = c5248f.f57894b - 1;
                    while (-1 < i10) {
                        if (objArr2[i10] != null) {
                            i10--;
                        }
                    }
                    return -1;
                }
                Object[] objArr3 = c5248f.f57893a;
                i10 = c5248f.f57894b - 1;
                while (-1 < i10) {
                    if (!obj.equals(objArr3[i10])) {
                        i10--;
                    }
                }
                return -1;
                return i10;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f49726a) {
            case 0:
                return new d(0, 0, this);
            default:
                return new d(0, 1, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f49726a) {
            case 0:
                return ((e) this.f49727b).m(obj);
            default:
                return ((C5248F) this.f49727b).j(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection elements) {
        switch (this.f49726a) {
            case 0:
                e eVar = (e) this.f49727b;
                eVar.getClass();
                if (!elements.isEmpty()) {
                    int i10 = eVar.f49737c;
                    Iterator it = elements.iterator();
                    while (it.hasNext()) {
                        eVar.m(it.next());
                    }
                    if (i10 != eVar.f49737c) {
                    }
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                C5248F c5248f = (C5248F) this.f49727b;
                c5248f.getClass();
                int i11 = c5248f.f57894b;
                Iterator it2 = elements.iterator();
                while (it2.hasNext()) {
                    c5248f.j(it2.next());
                }
                if (i11 != c5248f.f57894b) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection elements) {
        switch (this.f49726a) {
            case 0:
                e eVar = (e) this.f49727b;
                int i10 = eVar.f49737c;
                for (int i11 = i10 - 1; -1 < i11; i11--) {
                    if (!elements.contains(eVar.f49735a[i11])) {
                        eVar.n(i11);
                    }
                }
                if (i10 != eVar.f49737c) {
                }
                break;
            default:
                Intrinsics.d(elements, "elements");
                C5248F c5248f = (C5248F) this.f49727b;
                c5248f.getClass();
                int i12 = c5248f.f57894b;
                Object[] objArr = c5248f.f57893a;
                for (int i13 = i12 - 1; -1 < i13; i13--) {
                    if (!elements.contains(objArr[i13])) {
                        c5248f.k(i13);
                    }
                }
                if (i12 != c5248f.f57894b) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        switch (this.f49726a) {
            case 0:
                g.a(i10, this);
                Object[] objArr = ((e) this.f49727b).f49735a;
                Object obj2 = objArr[i10];
                objArr[i10] = obj;
                return obj2;
            default:
                P.a(i10, this);
                C5248F c5248f = (C5248F) this.f49727b;
                if (i10 < 0 || i10 >= c5248f.f57894b) {
                    c5248f.f(i10);
                    throw null;
                }
                Object[] objArr2 = c5248f.f57893a;
                Object obj3 = objArr2[i10];
                objArr2[i10] = obj;
                return obj3;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        switch (this.f49726a) {
            case 0:
                return ((e) this.f49727b).f49737c;
            default:
                return ((C5248F) this.f49727b).f57894b;
        }
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        switch (this.f49726a) {
            case 0:
                g.b(i10, i11, this);
                return new C3902c(this, i10, i11, 0);
            default:
                P.b(i10, i11, this);
                return new C3902c(this, i10, i11, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.f49726a) {
        }
        return z.a(this);
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        switch (this.f49726a) {
            case 0:
                ((e) this.f49727b).a(i10, obj);
                return;
            default:
                C5248F c5248f = (C5248F) this.f49727b;
                if (i10 >= 0 && i10 <= (i11 = c5248f.f57894b)) {
                    int i12 = i11 + 1;
                    Object[] objArr = c5248f.f57893a;
                    if (objArr.length < i12) {
                        c5248f.m(i12, objArr);
                    }
                    Object[] objArr2 = c5248f.f57893a;
                    int i13 = c5248f.f57894b;
                    if (i10 != i13) {
                        ArraysKt.u(i10 + 1, i10, i13, objArr2, objArr2);
                    }
                    objArr2[i10] = obj;
                    c5248f.f57894b++;
                    return;
                }
                StringBuilder l10 = f.l(i10, "Index ", " must be in 0..");
                l10.append(c5248f.f57894b);
                pj.c.h(l10.toString());
                throw null;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        switch (this.f49726a) {
            case 0:
                return new d(i10, 0, this);
            default:
                return new d(i10, 1, this);
        }
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        switch (this.f49726a) {
            case 0:
                g.a(i10, this);
                return ((e) this.f49727b).n(i10);
            default:
                P.a(i10, this);
                return ((C5248F) this.f49727b).k(i10);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] array) {
        switch (this.f49726a) {
            case 0:
                break;
            default:
                Intrinsics.d(array, "array");
                break;
        }
        return z.b(this, array);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection elements) {
        switch (this.f49726a) {
            case 0:
                e eVar = (e) this.f49727b;
                return eVar.e(eVar.f49737c, elements);
            default:
                Intrinsics.d(elements, "elements");
                C5248F c5248f = (C5248F) this.f49727b;
                int i10 = c5248f.f57894b;
                Iterator it = elements.iterator();
                while (it.hasNext()) {
                    c5248f.g(it.next());
                }
                return i10 != c5248f.f57894b;
        }
    }
}
