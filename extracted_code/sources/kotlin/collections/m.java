package kotlin.collections;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class m extends AbstractC4078h {

    /* renamed from: d, reason: collision with root package name */
    public static final Object[] f50846d = new Object[0];

    /* renamed from: a, reason: collision with root package name */
    public int f50847a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f50848b;

    /* renamed from: c, reason: collision with root package name */
    public int f50849c;

    public m() {
        this.f50848b = f50846d;
    }

    public final int A(int i10) {
        Object[] objArr = this.f50848b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    public final void B() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int i12 = this.f50849c;
        if (i10 < 0 || i10 > i12) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i12, ", size: "));
        }
        if (i10 == i12) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        B();
        s(this.f50849c + 1);
        int A9 = A(this.f50847a + i10);
        int i13 = this.f50849c;
        if (i10 < ((i13 + 1) >> 1)) {
            if (A9 == 0) {
                Object[] objArr = this.f50848b;
                Intrinsics.d(objArr, "<this>");
                A9 = objArr.length;
            }
            int i14 = A9 - 1;
            int i15 = this.f50847a;
            if (i15 == 0) {
                Object[] objArr2 = this.f50848b;
                Intrinsics.d(objArr2, "<this>");
                i11 = objArr2.length - 1;
            } else {
                i11 = i15 - 1;
            }
            int i16 = this.f50847a;
            if (i14 >= i16) {
                Object[] objArr3 = this.f50848b;
                objArr3[i11] = objArr3[i16];
                ArraysKt.u(i16, i16 + 1, i14 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f50848b;
                ArraysKt.u(i16 - 1, i16, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f50848b;
                objArr5[objArr5.length - 1] = objArr5[0];
                ArraysKt.u(0, 1, i14 + 1, objArr5, objArr5);
            }
            this.f50848b[i14] = obj;
            this.f50847a = i11;
        } else {
            int A10 = A(i13 + this.f50847a);
            if (A9 < A10) {
                Object[] objArr6 = this.f50848b;
                ArraysKt.u(A9 + 1, A9, A10, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f50848b;
                ArraysKt.u(1, 0, A10, objArr7, objArr7);
                Object[] objArr8 = this.f50848b;
                objArr8[0] = objArr8[objArr8.length - 1];
                ArraysKt.u(A9 + 1, A9, objArr8.length - 1, objArr8, objArr8);
            }
            this.f50848b[A9] = obj;
        }
        this.f50849c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection elements) {
        Intrinsics.d(elements, "elements");
        int i11 = this.f50849c;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == this.f50849c) {
            return addAll(elements);
        }
        B();
        s(elements.size() + this.f50849c);
        int A9 = A(this.f50849c + this.f50847a);
        int A10 = A(this.f50847a + i10);
        int size = elements.size();
        if (i10 >= ((this.f50849c + 1) >> 1)) {
            int i12 = A10 + size;
            if (A10 < A9) {
                int i13 = size + A9;
                Object[] objArr = this.f50848b;
                if (i13 <= objArr.length) {
                    ArraysKt.u(i12, A10, A9, objArr, objArr);
                } else if (i12 >= objArr.length) {
                    ArraysKt.u(i12 - objArr.length, A10, A9, objArr, objArr);
                } else {
                    int length = A9 - (i13 - objArr.length);
                    ArraysKt.u(0, length, A9, objArr, objArr);
                    Object[] objArr2 = this.f50848b;
                    ArraysKt.u(i12, A10, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f50848b;
                ArraysKt.u(size, 0, A9, objArr3, objArr3);
                Object[] objArr4 = this.f50848b;
                if (i12 >= objArr4.length) {
                    ArraysKt.u(i12 - objArr4.length, A10, objArr4.length, objArr4, objArr4);
                } else {
                    ArraysKt.u(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f50848b;
                    ArraysKt.u(i12, A10, objArr5.length - size, objArr5, objArr5);
                }
            }
            r(A10, elements);
            return true;
        }
        int i14 = this.f50847a;
        int i15 = i14 - size;
        if (A10 < i14) {
            Object[] objArr6 = this.f50848b;
            ArraysKt.u(i15, i14, objArr6.length, objArr6, objArr6);
            if (size >= A10) {
                Object[] objArr7 = this.f50848b;
                ArraysKt.u(objArr7.length - size, 0, A10, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f50848b;
                ArraysKt.u(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f50848b;
                ArraysKt.u(0, size, A10, objArr9, objArr9);
            }
        } else if (i15 >= 0) {
            Object[] objArr10 = this.f50848b;
            ArraysKt.u(i15, i14, A10, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f50848b;
            i15 += objArr11.length;
            int i16 = A10 - i14;
            int length2 = objArr11.length - i15;
            if (length2 >= i16) {
                ArraysKt.u(i15, i14, A10, objArr11, objArr11);
            } else {
                ArraysKt.u(i15, i14, i14 + length2, objArr11, objArr11);
                Object[] objArr12 = this.f50848b;
                ArraysKt.u(0, this.f50847a + length2, A10, objArr12, objArr12);
            }
        }
        this.f50847a = i15;
        r(y(A10 - size), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        B();
        s(this.f50849c + 1);
        int i10 = this.f50847a;
        if (i10 == 0) {
            Object[] objArr = this.f50848b;
            Intrinsics.d(objArr, "<this>");
            i10 = objArr.length;
        }
        int i11 = i10 - 1;
        this.f50847a = i11;
        this.f50848b[i11] = obj;
        this.f50849c++;
    }

    public final void addLast(Object obj) {
        B();
        s(f() + 1);
        this.f50848b[A(f() + this.f50847a)] = obj;
        this.f50849c = f() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            B();
            z(this.f50847a, A(f() + this.f50847a));
        }
        this.f50847a = 0;
        this.f50849c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // kotlin.collections.AbstractC4078h
    public final int f() {
        return this.f50849c;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f50848b[this.f50847a];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        int f6 = f();
        if (i10 < 0 || i10 >= f6) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", f6, ", size: "));
        }
        return this.f50848b[A(this.f50847a + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i10;
        int A9 = A(f() + this.f50847a);
        int i11 = this.f50847a;
        if (i11 < A9) {
            while (i11 < A9) {
                if (Intrinsics.areEqual(obj, this.f50848b[i11])) {
                    i10 = this.f50847a;
                } else {
                    i11++;
                }
            }
            return -1;
        }
        if (isEmpty() || (i11 = this.f50847a) < A9) {
            return -1;
        }
        int length = this.f50848b.length;
        while (true) {
            if (i11 >= length) {
                for (int i12 = 0; i12 < A9; i12++) {
                    if (Intrinsics.areEqual(obj, this.f50848b[i12])) {
                        i11 = i12 + this.f50848b.length;
                        i10 = this.f50847a;
                    }
                }
                return -1;
            }
            if (Intrinsics.areEqual(obj, this.f50848b[i11])) {
                i10 = this.f50847a;
                break;
            }
            i11++;
        }
        return i11 - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return f() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f50848b[A(CollectionsKt.O(this) + this.f50847a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i10;
        int A9 = A(this.f50849c + this.f50847a);
        int i11 = this.f50847a;
        if (i11 < A9) {
            length = A9 - 1;
            if (i11 <= length) {
                while (!Intrinsics.areEqual(obj, this.f50848b[length])) {
                    if (length != i11) {
                        length--;
                    }
                }
                i10 = this.f50847a;
                return length - i10;
            }
            return -1;
        }
        if (!isEmpty() && this.f50847a >= A9) {
            int i12 = A9 - 1;
            while (true) {
                if (-1 >= i12) {
                    Object[] objArr = this.f50848b;
                    Intrinsics.d(objArr, "<this>");
                    length = objArr.length - 1;
                    int i13 = this.f50847a;
                    if (i13 <= length) {
                        while (!Intrinsics.areEqual(obj, this.f50848b[length])) {
                            if (length != i13) {
                                length--;
                            }
                        }
                        i10 = this.f50847a;
                    }
                } else {
                    if (Intrinsics.areEqual(obj, this.f50848b[i12])) {
                        length = i12 + this.f50848b.length;
                        i10 = this.f50847a;
                        break;
                    }
                    i12--;
                }
            }
            return length - i10;
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC4078h
    public final Object n(int i10) {
        int i11 = this.f50849c;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
        if (i10 == CollectionsKt.O(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        B();
        int A9 = A(this.f50847a + i10);
        Object[] objArr = this.f50848b;
        Object obj = objArr[A9];
        if (i10 < (this.f50849c >> 1)) {
            int i12 = this.f50847a;
            if (A9 >= i12) {
                ArraysKt.u(i12 + 1, i12, A9, objArr, objArr);
            } else {
                ArraysKt.u(1, 0, A9, objArr, objArr);
                Object[] objArr2 = this.f50848b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i13 = this.f50847a;
                ArraysKt.u(i13 + 1, i13, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f50848b;
            int i14 = this.f50847a;
            objArr3[i14] = null;
            this.f50847a = w(i14);
        } else {
            int A10 = A(CollectionsKt.O(this) + this.f50847a);
            if (A9 <= A10) {
                Object[] objArr4 = this.f50848b;
                ArraysKt.u(A9, A9 + 1, A10 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f50848b;
                ArraysKt.u(A9, A9 + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f50848b;
                objArr6[objArr6.length - 1] = objArr6[0];
                ArraysKt.u(0, 1, A10 + 1, objArr6, objArr6);
            }
            this.f50848b[A10] = null;
        }
        this.f50849c--;
        return obj;
    }

    public final void r(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f50848b.length;
        while (i10 < length && it.hasNext()) {
            this.f50848b[i10] = it.next();
            i10++;
        }
        int i11 = this.f50847a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f50848b[i12] = it.next();
        }
        this.f50849c = collection.size() + this.f50849c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        n(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int A9;
        Intrinsics.d(elements, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty() && this.f50848b.length != 0) {
            int A10 = A(f() + this.f50847a);
            int i10 = this.f50847a;
            if (i10 < A10) {
                A9 = i10;
                while (i10 < A10) {
                    Object obj = this.f50848b[i10];
                    if (elements.contains(obj)) {
                        z5 = true;
                    } else {
                        this.f50848b[A9] = obj;
                        A9++;
                    }
                    i10++;
                }
                ArraysKt.E(A9, A10, null, this.f50848b);
            } else {
                int length = this.f50848b.length;
                boolean z6 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f50848b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z6 = true;
                    } else {
                        this.f50848b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                A9 = A(i11);
                for (int i12 = 0; i12 < A10; i12++) {
                    Object[] objArr2 = this.f50848b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z6 = true;
                    } else {
                        this.f50848b[A9] = obj3;
                        A9 = w(A9);
                    }
                }
                z5 = z6;
            }
            if (z5) {
                B();
                this.f50849c = y(A9 - this.f50847a);
            }
        }
        return z5;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        B();
        Object[] objArr = this.f50848b;
        int i10 = this.f50847a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f50847a = w(i10);
        this.f50849c = f() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        B();
        int A9 = A(CollectionsKt.O(this) + this.f50847a);
        Object[] objArr = this.f50848b;
        Object obj = objArr[A9];
        objArr[A9] = null;
        this.f50849c = f() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        o.d(i10, i11, this.f50849c);
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == this.f50849c) {
            clear();
            return;
        }
        if (i12 == 1) {
            n(i10);
            return;
        }
        B();
        if (i10 < this.f50849c - i11) {
            int A9 = A(this.f50847a + (i10 - 1));
            int A10 = A(this.f50847a + (i11 - 1));
            while (i10 > 0) {
                int i13 = A9 + 1;
                int min = Math.min(i10, Math.min(i13, A10 + 1));
                Object[] objArr = this.f50848b;
                int i14 = A10 - min;
                int i15 = A9 - min;
                ArraysKt.u(i14 + 1, i15 + 1, i13, objArr, objArr);
                A9 = y(i15);
                A10 = y(i14);
                i10 -= min;
            }
            int A11 = A(this.f50847a + i12);
            z(this.f50847a, A11);
            this.f50847a = A11;
        } else {
            int A12 = A(this.f50847a + i11);
            int A13 = A(this.f50847a + i10);
            int i16 = this.f50849c;
            while (true) {
                i16 -= i11;
                if (i16 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f50848b;
                i11 = Math.min(i16, Math.min(objArr2.length - A12, objArr2.length - A13));
                Object[] objArr3 = this.f50848b;
                int i17 = A12 + i11;
                ArraysKt.u(A13, A12, i17, objArr3, objArr3);
                A12 = A(i17);
                A13 = A(A13 + i11);
            }
            int A14 = A(this.f50849c + this.f50847a);
            z(y(A14 - i12), A14);
        }
        this.f50849c -= i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int A9;
        Intrinsics.d(elements, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty() && this.f50848b.length != 0) {
            int A10 = A(f() + this.f50847a);
            int i10 = this.f50847a;
            if (i10 < A10) {
                A9 = i10;
                while (i10 < A10) {
                    Object obj = this.f50848b[i10];
                    if (elements.contains(obj)) {
                        this.f50848b[A9] = obj;
                        A9++;
                    } else {
                        z5 = true;
                    }
                    i10++;
                }
                ArraysKt.E(A9, A10, null, this.f50848b);
            } else {
                int length = this.f50848b.length;
                boolean z6 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f50848b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.f50848b[i11] = obj2;
                        i11++;
                    } else {
                        z6 = true;
                    }
                    i10++;
                }
                A9 = A(i11);
                for (int i12 = 0; i12 < A10; i12++) {
                    Object[] objArr2 = this.f50848b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.f50848b[A9] = obj3;
                        A9 = w(A9);
                    } else {
                        z6 = true;
                    }
                }
                z5 = z6;
            }
            if (z5) {
                B();
                this.f50849c = y(A9 - this.f50847a);
            }
        }
        return z5;
    }

    public final void s(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f50848b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f50846d) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f50848b = new Object[i10];
            return;
        }
        int length = objArr.length;
        int i11 = length + (length >> 1);
        if (i11 - i10 < 0) {
            i11 = i10;
        }
        if (i11 - 2147483639 > 0) {
            i11 = i10 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i11];
        ArraysKt.u(0, this.f50847a, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f50848b;
        int length2 = objArr3.length;
        int i12 = this.f50847a;
        ArraysKt.u(length2 - i12, 0, i12, objArr3, objArr2);
        this.f50847a = 0;
        this.f50848b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int f6 = f();
        if (i10 < 0 || i10 >= f6) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", f6, ", size: "));
        }
        int A9 = A(this.f50847a + i10);
        Object[] objArr = this.f50848b;
        Object obj2 = objArr[A9];
        objArr[A9] = obj;
        return obj2;
    }

    public final Object t() {
        if (isEmpty()) {
            return null;
        }
        return this.f50848b[this.f50847a];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[f()]);
    }

    public final int w(int i10) {
        Intrinsics.d(this.f50848b, "<this>");
        if (i10 == r0.length - 1) {
            return 0;
        }
        return i10 + 1;
    }

    public final Object x() {
        if (isEmpty()) {
            return null;
        }
        return this.f50848b[A(CollectionsKt.O(this) + this.f50847a)];
    }

    public final int y(int i10) {
        return i10 < 0 ? i10 + this.f50848b.length : i10;
    }

    public final void z(int i10, int i11) {
        if (i10 < i11) {
            ArraysKt.E(i10, i11, null, this.f50848b);
            return;
        }
        Object[] objArr = this.f50848b;
        ArraysKt.E(i10, objArr.length, null, objArr);
        ArraysKt.E(0, i11, null, this.f50848b);
    }

    public m(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f50846d;
        } else if (i10 > 0) {
            objArr = new Object[i10];
        } else {
            throw new IllegalArgumentException(j0.f.f(i10, "Illegal Capacity: "));
        }
        this.f50848b = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Intrinsics.d(array, "array");
        int length = array.length;
        int i10 = this.f50849c;
        if (length < i10) {
            Object newInstance = Array.newInstance(array.getClass().getComponentType(), i10);
            Intrinsics.b(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) newInstance;
        }
        int A9 = A(this.f50849c + this.f50847a);
        int i11 = this.f50847a;
        if (i11 < A9) {
            ArraysKt.y(i11, A9, 2, this.f50848b, array);
        } else if (!isEmpty()) {
            Object[] objArr = this.f50848b;
            ArraysKt.u(0, this.f50847a, objArr.length, objArr, array);
            Object[] objArr2 = this.f50848b;
            ArraysKt.u(objArr2.length - this.f50847a, 0, A9, objArr2, array);
        }
        int i12 = this.f50849c;
        if (i12 < array.length) {
            array[i12] = null;
        }
        return array;
    }

    public m(D d7) {
        Object[] b7 = kotlin.jvm.internal.z.b(d7, new Object[0]);
        this.f50848b = b7;
        this.f50849c = b7.length;
        if (b7.length == 0) {
            this.f50848b = f50846d;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        B();
        s(elements.size() + f());
        r(A(f() + this.f50847a), elements);
        return true;
    }
}
