package k1;

import h1.AbstractC3533l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;

/* loaded from: classes3.dex */
public final class b implements Collection, Lj.a {

    /* renamed from: c, reason: collision with root package name */
    public static final b f50307c = new b(CollectionsKt.emptyList());

    /* renamed from: a, reason: collision with root package name */
    public final List f50308a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50309b;

    public b(List list) {
        this.f50308a = list;
        this.f50309b = list.size();
    }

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
        if (!(obj instanceof C4000a)) {
            return false;
        }
        return this.f50308a.contains((C4000a) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f50308a.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return Intrinsics.areEqual(this.f50308a, ((b) obj).f50308a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f50308a.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f50308a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f50308a.iterator();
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
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f50309b;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return z.a(this);
    }

    public final String toString() {
        return AbstractC3533l.k(new StringBuilder("LocaleList(localeList="), this.f50308a, ')');
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return z.b(this, objArr);
    }
}
