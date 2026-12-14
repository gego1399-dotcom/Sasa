package r0;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.room.I;
import h0.AbstractC3491j0;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.B;
import kotlin.jvm.internal.Intrinsics;
import l0.AbstractC4122c;
import l0.C4125f;

/* loaded from: classes3.dex */
public final class y implements List, Lj.c {

    /* renamed from: a, reason: collision with root package name */
    public final SnapshotStateList f54499a;

    /* renamed from: b, reason: collision with root package name */
    public final int f54500b;

    /* renamed from: c, reason: collision with root package name */
    public int f54501c;

    /* renamed from: d, reason: collision with root package name */
    public int f54502d;

    public y(SnapshotStateList snapshotStateList, int i10, int i11) {
        this.f54499a = snapshotStateList;
        this.f54500b = i10;
        this.f54501c = q.d(snapshotStateList);
        this.f54502d = i11 - i10;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        f();
        int i10 = this.f54500b + this.f54502d;
        SnapshotStateList snapshotStateList = this.f54499a;
        snapshotStateList.add(i10, obj);
        this.f54502d++;
        this.f54501c = q.d(snapshotStateList);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f54502d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f54502d > 0) {
            f();
            int i10 = this.f54502d;
            int i11 = this.f54500b;
            SnapshotStateList snapshotStateList = this.f54499a;
            snapshotStateList.s(i11, i10 + i11);
            this.f54502d = 0;
            this.f54501c = q.d(snapshotStateList);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        if (q.d(this.f54499a) != this.f54501c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public final Object get(int i10) {
        f();
        q.a(i10, this.f54502d);
        return this.f54499a.get(this.f54500b + i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        f();
        int i10 = this.f54502d;
        int i11 = this.f54500b;
        Iterator it = I.U1(i11, i10 + i11).iterator();
        while (it.hasNext()) {
            int nextInt = ((kotlin.collections.x) it).nextInt();
            if (Intrinsics.areEqual(obj, this.f54499a.get(nextInt))) {
                return nextInt - i11;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f54502d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        int i10 = this.f54502d;
        int i11 = this.f54500b;
        for (int i12 = (i10 + i11) - 1; i12 >= i11; i12--) {
            if (Intrinsics.areEqual(obj, this.f54499a.get(i12))) {
                return i12 - i11;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z5 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z5) {
                    z5 = true;
                }
            }
            return z5;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i10;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        f();
        SnapshotStateList snapshotStateList = this.f54499a;
        int i11 = this.f54500b;
        int i12 = this.f54502d + i11;
        int size = snapshotStateList.size();
        do {
            synchronized (q.f54470a) {
                u uVar = snapshotStateList.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i10 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            C4125f t9 = abstractC4122c.t();
            t9.subList(i11, i12).retainAll(collection);
            AbstractC4122c r5 = t9.r();
            if (Intrinsics.areEqual(r5, abstractC4122c)) {
                break;
            }
            u uVar3 = snapshotStateList.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, snapshotStateList, k10), i10, r5, true);
            }
            n.n(k10, snapshotStateList);
        } while (!b7);
        int size2 = size - snapshotStateList.size();
        if (size2 > 0) {
            this.f54501c = q.d(this.f54499a);
            this.f54502d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        q.a(i10, this.f54502d);
        f();
        int i11 = i10 + this.f54500b;
        SnapshotStateList snapshotStateList = this.f54499a;
        Object obj2 = snapshotStateList.set(i11, obj);
        this.f54501c = q.d(snapshotStateList);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f54502d;
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.f54502d)) {
            AbstractC3491j0.a("fromIndex or toIndex are out of bounds");
        }
        f();
        int i12 = this.f54500b;
        return new y(this.f54499a, i10 + i12, i11 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.z.a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        f();
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.f50900a = i10 - 1;
        return new B(uVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.z.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        f();
        int i11 = i10 + this.f54500b;
        SnapshotStateList snapshotStateList = this.f54499a;
        boolean addAll = snapshotStateList.addAll(i11, collection);
        if (addAll) {
            this.f54502d = collection.size() + this.f54502d;
            this.f54501c = q.d(snapshotStateList);
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        f();
        int i11 = this.f54500b + i10;
        SnapshotStateList snapshotStateList = this.f54499a;
        Object remove = snapshotStateList.remove(i11);
        this.f54502d--;
        this.f54501c = q.d(snapshotStateList);
        return remove;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        f();
        int i11 = this.f54500b + i10;
        SnapshotStateList snapshotStateList = this.f54499a;
        snapshotStateList.add(i11, obj);
        this.f54502d++;
        this.f54501c = q.d(snapshotStateList);
    }
}
