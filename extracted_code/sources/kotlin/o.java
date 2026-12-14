package kotlin;

import R1.Y;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;

/* loaded from: classes4.dex */
public final class o implements Collection, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f50911a;

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof UInt)) {
            return false;
        }
        return ArraysKt.r(this.f50911a, ((UInt) obj).f50805a);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        Collection collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof UInt)) {
                return false;
            }
            if (!ArraysKt.r(this.f50911a, ((UInt) obj).f50805a)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return Intrinsics.areEqual(this.f50911a, ((o) obj).f50911a);
        }
        return false;
    }

    public final /* synthetic */ int[] f() {
        return this.f50911a;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f50911a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f50911a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new Y(3, this.f50911a);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f50911a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return z.a(this);
    }

    public final String toString() {
        return "UIntArray(storage=" + Arrays.toString(this.f50911a) + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] array) {
        Intrinsics.d(array, "array");
        return z.b(this, array);
    }
}
