package xj;

import Rd.A0;
import S0.C0885u;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.collections.AbstractC4078h;
import kotlin.collections.ArraysKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xj.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5218b extends AbstractC4078h implements RandomAccess, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final C5218b f57660d;

    /* renamed from: a, reason: collision with root package name */
    public Object[] f57661a;

    /* renamed from: b, reason: collision with root package name */
    public int f57662b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f57663c;

    static {
        C5218b c5218b = new C5218b(0);
        c5218b.f57663c = true;
        f57660d = c5218b;
    }

    public C5218b(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f57661a = new Object[i10];
    }

    private final Object writeReplace() {
        if (this.f57663c) {
            return new C5224h(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    public final int A(int i10, int i11, Collection collection, boolean z5) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f57661a[i14]) == z5) {
                Object[] objArr = this.f57661a;
                i12++;
                objArr[i13 + i10] = objArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        Object[] objArr2 = this.f57661a;
        ArraysKt.u(i10 + i13, i11 + i10, this.f57662b, objArr2, objArr2);
        Object[] objArr3 = this.f57661a;
        int i16 = this.f57662b;
        A0.P(i16 - i15, i16, objArr3);
        if (i15 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f57662b -= i15;
        return i15;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        w();
        int i10 = this.f57662b;
        ((AbstractList) this).modCount++;
        x(i10, 1);
        this.f57661a[i10] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        w();
        int size = elements.size();
        s(this.f57662b, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        w();
        z(0, this.f57662b);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f57661a;
            int i10 = this.f57662b;
            if (i10 == list.size()) {
                for (int i11 = 0; i11 < i10; i11++) {
                    if (Intrinsics.areEqual(objArr[i11], list.get(i11))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC4078h
    public final int f() {
        return this.f57662b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        int i11 = this.f57662b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        return this.f57661a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f57661a;
        int i10 = this.f57662b;
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            i11 = (i11 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f57662b; i10++) {
            if (Intrinsics.areEqual(this.f57661a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f57662b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i10 = this.f57662b - 1; i10 >= 0; i10--) {
            if (Intrinsics.areEqual(this.f57661a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractC4078h
    public final Object n(int i10) {
        w();
        int i11 = this.f57662b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        return y(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        w();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            n(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        w();
        return A(0, this.f57662b, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        w();
        return A(0, this.f57662b, elements, true) > 0;
    }

    public final void s(int i10, Collection collection, int i11) {
        ((AbstractList) this).modCount++;
        x(i10, i11);
        Iterator it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f57661a[i10 + i12] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        w();
        int i11 = this.f57662b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        Object[] objArr = this.f57661a;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i10, int i11) {
        o.d(i10, i11, this.f57662b);
        return new C5217a(this.f57661a, i10, i11 - i10, null, this);
    }

    public final void t(int i10, Object obj) {
        ((AbstractList) this).modCount++;
        x(i10, 1);
        this.f57661a[i10] = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Intrinsics.d(array, "array");
        int length = array.length;
        int i10 = this.f57662b;
        if (length < i10) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f57661a, 0, i10, array.getClass());
            Intrinsics.c(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        ArraysKt.u(0, 0, i10, this.f57661a, array);
        int i11 = this.f57662b;
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return A0.b(this.f57661a, 0, this.f57662b, this);
    }

    public final void w() {
        if (this.f57663c) {
            throw new UnsupportedOperationException();
        }
    }

    public final void x(int i10, int i11) {
        int i12 = this.f57662b + i11;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f57661a;
        if (i12 > objArr.length) {
            int length = objArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 < 0) {
                i13 = i12;
            }
            if (i13 - 2147483639 > 0) {
                i13 = i12 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr, i13);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57661a = copyOf;
        }
        Object[] objArr2 = this.f57661a;
        ArraysKt.u(i10 + i11, i10, this.f57662b, objArr2, objArr2);
        this.f57662b += i11;
    }

    public final Object y(int i10) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f57661a;
        Object obj = objArr[i10];
        ArraysKt.u(i10, i10 + 1, this.f57662b, objArr, objArr);
        Object[] objArr2 = this.f57661a;
        int i11 = this.f57662b - 1;
        Intrinsics.d(objArr2, "<this>");
        objArr2[i11] = null;
        this.f57662b--;
        return obj;
    }

    public final void z(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f57661a;
        ArraysKt.u(i10, i10 + i11, this.f57662b, objArr, objArr);
        Object[] objArr2 = this.f57661a;
        int i12 = this.f57662b;
        A0.P(i12 - i11, i12, objArr2);
        this.f57662b -= i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        int i11 = this.f57662b;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        return new C0885u(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection elements) {
        Intrinsics.d(elements, "elements");
        w();
        int i11 = this.f57662b;
        if (i10 >= 0 && i10 <= i11) {
            int size = elements.size();
            s(i10, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        w();
        int i11 = this.f57662b;
        if (i10 >= 0 && i10 <= i11) {
            ((AbstractList) this).modCount++;
            x(i10, 1);
            this.f57661a[i10] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return ArraysKt.A(0, this.f57662b, this.f57661a);
    }
}
