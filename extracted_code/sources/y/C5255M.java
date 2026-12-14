package y;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n0.C4335c;

/* renamed from: y.M, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5255M implements Lj.e, Set, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final C5253K f57890a;

    /* renamed from: b, reason: collision with root package name */
    public final C5253K f57891b;

    public C5255M(C5253K c5253k) {
        this.f57890a = c5253k;
        this.f57891b = c5253k;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f57891b.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        C5253K c5253k = this.f57891b;
        int i10 = c5253k.f57879d;
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            c5253k.j(it.next());
        }
        return i10 != c5253k.f57879d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f57891b.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f57890a.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!this.f57890a.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5255M.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.f57890a, ((C5255M) obj).f57890a);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f57890a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f57890a.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C4335c(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f57891b.l(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        C5253K c5253k = this.f57891b;
        c5253k.getClass();
        int i10 = c5253k.f57879d;
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            c5253k.i(it.next());
        }
        return i10 != c5253k.f57879d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection elements) {
        boolean z5;
        Intrinsics.d(elements, "elements");
        C5253K c5253k = this.f57891b;
        c5253k.getClass();
        Object[] objArr = c5253k.f57877b;
        int i10 = c5253k.f57879d;
        long[] jArr = c5253k.f57876a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            if (!CollectionsKt.D(elements, objArr[i14])) {
                                c5253k.m(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    z5 = false;
                    if (i12 != 8) {
                        break;
                    }
                } else {
                    z5 = false;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        } else {
            z5 = false;
        }
        if (i10 != c5253k.f57879d) {
            return true;
        }
        return z5;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f57890a.f57879d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.z.a(this);
    }

    public final String toString() {
        return this.f57890a.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] array) {
        Intrinsics.d(array, "array");
        return kotlin.jvm.internal.z.b(this, array);
    }
}
