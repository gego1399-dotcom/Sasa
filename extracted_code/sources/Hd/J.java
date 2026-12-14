package hd;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class J extends C implements List, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public static final F f46228b = new F(l0.f46302e, 0);

    public static E A(int i10) {
        Vb.c.i(i10, "expectedSize");
        return new E(i10);
    }

    public static J B(Iterable iterable) {
        if (iterable instanceof Collection) {
            return D((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return l0.f46302e;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return H(next);
        }
        E e10 = new E(4);
        e10.b(next);
        while (it.hasNext()) {
            e10.b(it.next());
        }
        return e10.g();
    }

    public static J D(Collection collection) {
        if (!(collection instanceof C)) {
            Object[] array = collection.toArray();
            P4.y.o(array.length, array);
            return y(array.length, array);
        }
        J f6 = ((C) collection).f();
        if (!f6.w()) {
            return f6;
        }
        Object[] array2 = f6.toArray(C.f46216a);
        return y(array2.length, array2);
    }

    public static l0 E(Object[] objArr) {
        if (objArr.length == 0) {
            return l0.f46302e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        P4.y.o(objArr2.length, objArr2);
        return y(objArr2.length, objArr2);
    }

    public static l0 G(Long l10, Long l11, Long l12, Long l13, Long l14) {
        Object[] objArr = {l10, l11, l12, l13, l14};
        P4.y.o(5, objArr);
        return y(5, objArr);
    }

    public static l0 H(Object obj) {
        Object[] objArr = {obj};
        P4.y.o(1, objArr);
        return y(1, objArr);
    }

    public static l0 I(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        P4.y.o(2, objArr);
        return y(2, objArr);
    }

    public static l0 J(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Object... objArr) {
        P4.y.j("the total number of elements must fit in an int", objArr.length <= 2147483635);
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        objArr2[6] = str7;
        objArr2[7] = str8;
        objArr2[8] = str9;
        objArr2[9] = str10;
        objArr2[10] = str11;
        objArr2[11] = str12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        P4.y.o(length, objArr2);
        return y(length, objArr2);
    }

    public static l0 L(Comparator comparator, List list) {
        List list2;
        comparator.getClass();
        if (list instanceof Collection) {
            list2 = list;
        } else {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            AbstractC3588u.a(arrayList, it);
            list2 = arrayList;
        }
        Object[] array = list2.toArray();
        P4.y.o(array.length, array);
        Arrays.sort(array, comparator);
        return y(array.length, array);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static l0 y(int i10, Object[] objArr) {
        return i10 == 0 ? l0.f46302e : new l0(i10, objArr);
    }

    public static E z() {
        return new E(4);
    }

    @Override // java.util.List
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final F listIterator(int i10) {
        P4.y.u(i10, size());
        return isEmpty() ? f46228b : new F(this, i10);
    }

    public J K() {
        return size() <= 1 ? this : new G(this);
    }

    @Override // java.util.List
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public J subList(int i10, int i11) {
        P4.y.v(i10, i11, size());
        int i12 = i11 - i10;
        return i12 == size() ? this : i12 == 0 ? l0.f46302e : new I(this, i10, i12);
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // hd.C, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (!(list instanceof RandomAccess)) {
                    return AbstractC3588u.e(iterator(), list.iterator());
                }
                for (int i10 = 0; i10 < size; i10++) {
                    if (Ol.l.w(get(i10), list.get(i10))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // hd.C
    public final J f() {
        return this;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~(get(i11).hashCode() + (i10 * 31)));
        }
        return i10;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // hd.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // hd.C
    public int n(int i10, Object[] objArr) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // hd.C
    public Object writeReplace() {
        return new H(toArray(C.f46216a));
    }

    @Override // hd.C
    /* renamed from: x */
    public final cc.i iterator() {
        return listIterator(0);
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
