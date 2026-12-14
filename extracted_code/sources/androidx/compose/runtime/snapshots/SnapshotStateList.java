package androidx.compose.runtime.snapshots;

import Lj.c;
import S0.C0885u;
import W4.s;
import android.os.Parcel;
import android.os.Parcelable;
import h0.AbstractC3491j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import l0.AbstractC4122c;
import l0.C4121b;
import l0.C4125f;
import l0.i;
import r0.AbstractC4681f;
import r0.C4676a;
import r0.n;
import r0.p;
import r0.q;
import r0.u;
import r0.v;
import r0.x;
import r0.y;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006B\t\b\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList;", "T", "Landroid/os/Parcelable;", "Lr0/v;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "<init>", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SnapshotStateList<T> implements Parcelable, v, List<T>, RandomAccess, c {
    public static final Parcelable.Creator<SnapshotStateList<Object>> CREATOR = new p(0);

    /* renamed from: a, reason: collision with root package name */
    public u f20868a;

    public SnapshotStateList(AbstractC4122c abstractC4122c) {
        AbstractC4681f k10 = n.k();
        u uVar = new u(k10.g(), abstractC4122c);
        if (!(k10 instanceof C4676a)) {
            uVar.f54498b = new u(1, abstractC4122c);
        }
        this.f20868a = uVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i10;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        do {
            synchronized (q.f54470a) {
                u uVar = this.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i10 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            AbstractC4122c r5 = abstractC4122c.r(obj);
            if (Intrinsics.areEqual(r5, abstractC4122c)) {
                return false;
            }
            u uVar3 = this.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, this, k10), i10, r5, true);
            }
            n.n(k10, this);
        } while (!b7);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        return q.e(this, new s(i10, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        AbstractC4681f k10;
        u uVar = this.f20868a;
        Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        synchronized (n.f54460c) {
            k10 = n.k();
            u uVar2 = (u) n.w(uVar, this, k10);
            synchronized (q.f54470a) {
                uVar2.f54493c = i.f51181b;
                uVar2.f54494d++;
                uVar2.f54495e++;
            }
        }
        n.n(k10, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return q.c(this).f54493c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return q.c(this).f54493c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return q.c(this).f54493c.get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return q.c(this).f54493c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return q.c(this).f54493c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return q.c(this).f54493c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0885u(this, 0);
    }

    @Override // r0.v
    public final x n() {
        return this.f20868a;
    }

    @Override // r0.v
    public final void r(x xVar) {
        xVar.f54498b = this.f20868a;
        this.f20868a = (u) xVar;
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        int i11;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        Object obj = get(i10);
        do {
            synchronized (q.f54470a) {
                u uVar = this.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i11 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            AbstractC4122c x10 = abstractC4122c.x(i10);
            if (Intrinsics.areEqual(x10, abstractC4122c)) {
                break;
            }
            u uVar3 = this.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, this, k10), i11, x10, true);
            }
            n.n(k10, this);
        } while (!b7);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i10;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        do {
            synchronized (q.f54470a) {
                u uVar = this.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i10 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            abstractC4122c.getClass();
            AbstractC4122c w6 = abstractC4122c.w(new C4121b(0, collection));
            if (Intrinsics.areEqual(w6, abstractC4122c)) {
                return false;
            }
            u uVar3 = this.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, this, k10), i10, w6, true);
            }
            n.n(k10, this);
        } while (!b7);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return q.e(this, new C4121b(2, collection));
    }

    public final void s(int i10, int i11) {
        int i12;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        do {
            synchronized (q.f54470a) {
                u uVar = this.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i12 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            C4125f t9 = abstractC4122c.t();
            t9.subList(i10, i11).clear();
            AbstractC4122c r5 = t9.r();
            if (Intrinsics.areEqual(r5, abstractC4122c)) {
                return;
            }
            u uVar3 = this.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, this, k10), i12, r5, true);
            }
            n.n(k10, this);
        } while (!b7);
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        int i11;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        Object obj2 = get(i10);
        do {
            synchronized (q.f54470a) {
                u uVar = this.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i11 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            AbstractC4122c y6 = abstractC4122c.y(i10, obj);
            if (Intrinsics.areEqual(y6, abstractC4122c)) {
                break;
            }
            u uVar3 = this.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, this, k10), i11, y6, false);
            }
            n.n(k10, this);
        } while (!b7);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return q.c(this).f54493c.size();
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            AbstractC3491j0.a("fromIndex or toIndex are out of bounds");
        }
        return new y(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return z.a(this);
    }

    public final String toString() {
        u uVar = this.f20868a;
        Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((u) n.i(uVar)).f54493c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        AbstractC4122c abstractC4122c = q.c(this).f54493c;
        int size = abstractC4122c.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeValue(abstractC4122c.get(i11));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i10;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        do {
            synchronized (q.f54470a) {
                u uVar = this.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i10 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            AbstractC4122c s6 = abstractC4122c.s(collection);
            if (Intrinsics.areEqual(s6, abstractC4122c)) {
                return false;
            }
            u uVar3 = this.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, this, k10), i10, s6, true);
            }
            n.n(k10, this);
        } while (!b7);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        return new C0885u(this, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return z.b(this, objArr);
    }

    public SnapshotStateList() {
        this(i.f51181b);
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        do {
            synchronized (q.f54470a) {
                u uVar = this.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i11 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            AbstractC4122c n = abstractC4122c.n(i10, obj);
            if (Intrinsics.areEqual(n, abstractC4122c)) {
                return;
            }
            u uVar3 = this.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, this, k10), i11, n, true);
            }
            n.n(k10, this);
        } while (!b7);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i10;
        AbstractC4122c abstractC4122c;
        AbstractC4681f k10;
        boolean b7;
        do {
            synchronized (q.f54470a) {
                u uVar = this.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i10 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            int indexOf = abstractC4122c.indexOf(obj);
            AbstractC4122c x10 = indexOf != -1 ? abstractC4122c.x(indexOf) : abstractC4122c;
            if (Intrinsics.areEqual(x10, abstractC4122c)) {
                return false;
            }
            u uVar3 = this.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = q.b((u) n.w(uVar3, this, k10), i10, x10, true);
            }
            n.n(k10, this);
        } while (!b7);
        return true;
    }
}
