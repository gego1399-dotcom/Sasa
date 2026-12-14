package y;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC5362a;

/* renamed from: y.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5264g implements Collection, Set, Lj.b, Lj.e {

    /* renamed from: a, reason: collision with root package name */
    public int[] f57921a = AbstractC5362a.f58651a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f57922b = AbstractC5362a.f58653c;

    /* renamed from: c, reason: collision with root package name */
    public int f57923c;

    public C5264g(int i10) {
        if (i10 > 0) {
            AbstractC5277u.b(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i10;
        int c2;
        int i11 = this.f57923c;
        if (obj == null) {
            c2 = AbstractC5277u.d(this);
            i10 = 0;
        } else {
            int hashCode = obj.hashCode();
            i10 = hashCode;
            c2 = AbstractC5277u.c(this, obj, hashCode);
        }
        if (c2 >= 0) {
            return false;
        }
        int i12 = ~c2;
        int[] iArr = this.f57921a;
        if (i11 >= iArr.length) {
            int i13 = 8;
            if (i11 >= 8) {
                i13 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f57922b;
            AbstractC5277u.b(this, i13);
            if (i11 != this.f57923c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f57921a;
            if (iArr2.length != 0) {
                ArraysKt.z(0, iArr.length, iArr, iArr2, 6);
                ArraysKt.y(0, objArr.length, 6, objArr, this.f57922b);
            }
        }
        if (i12 < i11) {
            int[] iArr3 = this.f57921a;
            int i14 = i12 + 1;
            ArraysKt.v(i14, i12, iArr3, iArr3, i11);
            Object[] objArr2 = this.f57922b;
            ArraysKt.u(i14, i12, i11, objArr2, objArr2);
        }
        int i15 = this.f57923c;
        if (i11 == i15) {
            int[] iArr4 = this.f57921a;
            if (i12 < iArr4.length) {
                iArr4[i12] = i10;
                this.f57922b[i12] = obj;
                this.f57923c = i15 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        int size = elements.size() + this.f57923c;
        int i10 = this.f57923c;
        int[] iArr = this.f57921a;
        boolean z5 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f57922b;
            AbstractC5277u.b(this, size);
            int i11 = this.f57923c;
            if (i11 > 0) {
                ArraysKt.z(0, i11, iArr, this.f57921a, 6);
                ArraysKt.y(0, this.f57923c, 6, objArr, this.f57922b);
            }
        }
        if (this.f57923c != i10) {
            throw new ConcurrentModificationException();
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            z5 |= add(it.next());
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f57923c != 0) {
            this.f57921a = AbstractC5362a.f58651a;
            this.f57922b = AbstractC5362a.f58653c;
            this.f57923c = 0;
        }
        if (this.f57923c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC5277u.d(this) : AbstractC5277u.c(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f57923c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i10 = this.f57923c;
            for (int i11 = 0; i11 < i10; i11++) {
                if (!((Set) obj).contains(this.f57922b[i11])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final Object f(int i10) {
        int i11 = this.f57923c;
        Object[] objArr = this.f57922b;
        Object obj = objArr[i10];
        if (i11 <= 1) {
            clear();
            return obj;
        }
        int i12 = i11 - 1;
        int[] iArr = this.f57921a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                ArraysKt.v(i10, i13, iArr, iArr, i11);
                Object[] objArr2 = this.f57922b;
                ArraysKt.u(i10, i13, i11, objArr2, objArr2);
            }
            this.f57922b[i12] = null;
        } else {
            AbstractC5277u.b(this, i11 > 8 ? i11 + (i11 >> 1) : 8);
            if (i10 > 0) {
                ArraysKt.z(0, i10, iArr, this.f57921a, 6);
                ArraysKt.y(0, i10, 6, objArr, this.f57922b);
            }
            if (i10 < i12) {
                int i14 = i10 + 1;
                ArraysKt.v(i10, i14, iArr, this.f57921a, i11);
                ArraysKt.u(i10, i14, i11, objArr, this.f57922b);
            }
        }
        if (i11 != this.f57923c) {
            throw new ConcurrentModificationException();
        }
        this.f57923c = i12;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f57921a;
        int i10 = this.f57923c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f57923c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C5258a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int d7 = obj == null ? AbstractC5277u.d(this) : AbstractC5277u.c(this, obj, obj.hashCode());
        if (d7 < 0) {
            return false;
        }
        f(d7);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        Iterator it = elements.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            z5 |= remove(it.next());
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        boolean z5 = false;
        for (int i10 = this.f57923c - 1; -1 < i10; i10--) {
            if (!CollectionsKt.D(elements, this.f57922b[i10])) {
                f(i10);
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f57923c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ArraysKt.A(0, this.f57923c, this.f57922b);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f57923c * 14);
        sb2.append('{');
        int i10 = this.f57923c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f57922b[i11];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        Intrinsics.d(array, "array");
        Object[] e10 = AbstractC5277u.e(this.f57923c, array);
        ArraysKt.u(0, 0, this.f57923c, this.f57922b, e10);
        Intrinsics.checkNotNull(e10);
        return e10;
    }
}
