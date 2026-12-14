package Mi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;

/* loaded from: classes4.dex */
public final class i implements Set, Lj.e {

    /* renamed from: a, reason: collision with root package name */
    public final Set f10335a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f10336b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f10337c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10338d;

    public i(Set delegate, Function1 function1, Function1 function12) {
        Intrinsics.d(delegate, "delegate");
        this.f10335a = delegate;
        this.f10336b = function1;
        this.f10337c = function12;
        this.f10338d = delegate.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f10335a.add(this.f10337c.invoke(obj));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        return this.f10335a.addAll(f(elements));
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f10335a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f10335a.contains(this.f10337c.invoke(obj));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        return this.f10335a.containsAll(f(elements));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Set)) {
            return false;
        }
        ArrayList n = n(this.f10335a);
        return ((Set) obj).containsAll(n) && n.containsAll((Collection) obj);
    }

    public final ArrayList f(Collection collection) {
        int collectionSizeOrDefault;
        Collection collection2 = collection;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f10337c.invoke(it.next()));
        }
        return arrayList;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f10335a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f10335a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new h(this);
    }

    public final ArrayList n(Collection collection) {
        int collectionSizeOrDefault;
        Intrinsics.d(collection, "<this>");
        Collection collection2 = collection;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f10336b.invoke(it.next()));
        }
        return arrayList;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f10335a.remove(this.f10337c.invoke(obj));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        return this.f10335a.removeAll(CollectionsKt.K0(f(elements)));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        return this.f10335a.retainAll(CollectionsKt.K0(f(elements)));
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f10338d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return z.a(this);
    }

    public final String toString() {
        return n(this.f10335a).toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] array) {
        Intrinsics.d(array, "array");
        return z.b(this, array);
    }
}
