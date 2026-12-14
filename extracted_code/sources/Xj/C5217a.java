package xj;

import Rd.A0;
import S0.C0885u;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.collections.AbstractC4078h;
import kotlin.collections.ArraysKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5217a extends AbstractC4078h implements RandomAccess, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f57655a;

    /* renamed from: b, reason: collision with root package name */
    public final int f57656b;

    /* renamed from: c, reason: collision with root package name */
    public int f57657c;

    /* renamed from: d, reason: collision with root package name */
    public final C5217a f57658d;

    /* renamed from: e, reason: collision with root package name */
    public final C5218b f57659e;

    public C5217a(Object[] backing, int i10, int i11, C5217a c5217a, C5218b root) {
        int i12;
        Intrinsics.d(backing, "backing");
        Intrinsics.d(root, "root");
        this.f57655a = backing;
        this.f57656b = i10;
        this.f57657c = i11;
        this.f57658d = c5217a;
        this.f57659e = root;
        i12 = ((AbstractList) root).modCount;
        ((AbstractList) this).modCount = i12;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        if (this.f57659e.f57663c) {
            return new C5224h(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    public final int A(int i10, int i11, Collection collection, boolean z5) {
        int A9;
        C5217a c5217a = this.f57658d;
        if (c5217a != null) {
            A9 = c5217a.A(i10, i11, collection, z5);
        } else {
            C5218b c5218b = C5218b.f57660d;
            A9 = this.f57659e.A(i10, i11, collection, z5);
        }
        if (A9 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f57657c -= A9;
        return A9;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        x();
        w();
        t(this.f57656b + this.f57657c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        x();
        w();
        int size = elements.size();
        s(this.f57656b + this.f57657c, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        x();
        w();
        z(this.f57656b, this.f57657c);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        w();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f57655a;
            int i10 = this.f57657c;
            if (i10 == list.size()) {
                for (int i11 = 0; i11 < i10; i11++) {
                    if (Intrinsics.areEqual(objArr[this.f57656b + i11], list.get(i11))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC4078h
    public final int f() {
        w();
        return this.f57657c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        w();
        int i11 = this.f57657c;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        return this.f57655a[this.f57656b + i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        w();
        Object[] objArr = this.f57655a;
        int i10 = this.f57657c;
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[this.f57656b + i12];
            i11 = (i11 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        w();
        for (int i10 = 0; i10 < this.f57657c; i10++) {
            if (Intrinsics.areEqual(this.f57655a[this.f57656b + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        w();
        return this.f57657c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        w();
        for (int i10 = this.f57657c - 1; i10 >= 0; i10--) {
            if (Intrinsics.areEqual(this.f57655a[this.f57656b + i10], obj)) {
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
        x();
        w();
        int i11 = this.f57657c;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        return y(this.f57656b + i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        x();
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
        x();
        w();
        return A(this.f57656b, this.f57657c, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        x();
        w();
        return A(this.f57656b, this.f57657c, elements, true) > 0;
    }

    public final void s(int i10, Collection collection, int i11) {
        ((AbstractList) this).modCount++;
        C5218b c5218b = this.f57659e;
        C5217a c5217a = this.f57658d;
        if (c5217a != null) {
            c5217a.s(i10, collection, i11);
        } else {
            C5218b c5218b2 = C5218b.f57660d;
            c5218b.s(i10, collection, i11);
        }
        this.f57655a = c5218b.f57661a;
        this.f57657c += i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        x();
        w();
        int i11 = this.f57657c;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        Object[] objArr = this.f57655a;
        int i12 = this.f57656b;
        Object obj2 = objArr[i12 + i10];
        objArr[i12 + i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i10, int i11) {
        o.d(i10, i11, this.f57657c);
        return new C5217a(this.f57655a, this.f57656b + i10, i11 - i10, this, this.f57659e);
    }

    public final void t(int i10, Object obj) {
        ((AbstractList) this).modCount++;
        C5218b c5218b = this.f57659e;
        C5217a c5217a = this.f57658d;
        if (c5217a != null) {
            c5217a.t(i10, obj);
        } else {
            C5218b c5218b2 = C5218b.f57660d;
            c5218b.t(i10, obj);
        }
        this.f57655a = c5218b.f57661a;
        this.f57657c++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Intrinsics.d(array, "array");
        w();
        int length = array.length;
        int i10 = this.f57657c;
        int i11 = this.f57656b;
        if (length < i10) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f57655a, i11, i10 + i11, array.getClass());
            Intrinsics.c(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        ArraysKt.u(0, i11, i10 + i11, this.f57655a, array);
        int i12 = this.f57657c;
        if (i12 < array.length) {
            array[i12] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        w();
        return A0.b(this.f57655a, this.f57656b, this.f57657c, this);
    }

    public final void w() {
        int i10;
        i10 = ((AbstractList) this.f57659e).modCount;
        if (i10 != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void x() {
        if (this.f57659e.f57663c) {
            throw new UnsupportedOperationException();
        }
    }

    public final Object y(int i10) {
        Object y6;
        ((AbstractList) this).modCount++;
        C5217a c5217a = this.f57658d;
        if (c5217a != null) {
            y6 = c5217a.y(i10);
        } else {
            C5218b c5218b = C5218b.f57660d;
            y6 = this.f57659e.y(i10);
        }
        this.f57657c--;
        return y6;
    }

    public final void z(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        C5217a c5217a = this.f57658d;
        if (c5217a != null) {
            c5217a.z(i10, i11);
        } else {
            C5218b c5218b = C5218b.f57660d;
            this.f57659e.z(i10, i11);
        }
        this.f57657c -= i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        w();
        int i11 = this.f57657c;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        return new C0885u(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        x();
        w();
        int i11 = this.f57657c;
        if (i10 >= 0 && i10 <= i11) {
            t(this.f57656b + i10, obj);
            return;
        }
        throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection elements) {
        Intrinsics.d(elements, "elements");
        x();
        w();
        int i11 = this.f57657c;
        if (i10 >= 0 && i10 <= i11) {
            int size = elements.size();
            s(this.f57656b + i10, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        w();
        Object[] objArr = this.f57655a;
        int i10 = this.f57657c;
        int i11 = this.f57656b;
        return ArraysKt.A(i11, i10 + i11, objArr);
    }
}
