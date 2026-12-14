package S0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import y.C5244B;
import y.C5248F;

/* renamed from: S0.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0887w implements List, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final C5248F f14886a = new C5248F(16);

    /* renamed from: b, reason: collision with root package name */
    public final C5244B f14887b = new C5244B(16);

    /* renamed from: c, reason: collision with root package name */
    public int f14888c = -1;

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f14888c = -1;
        this.f14886a.i();
        this.f14887b.f57942b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC4836q) && indexOf((AbstractC4836q) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC4836q) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long f() {
        /*
            r7 = this;
            r0 = 2139095040(0x7f800000, float:Infinity)
            r1 = 0
            long r0 = S0.AbstractC0882q.a(r0, r1, r1)
            int r2 = r7.f14888c
            int r2 = r2 + 1
            int r3 = kotlin.collections.CollectionsKt.O(r7)
            if (r2 > r3) goto L44
        L11:
            y.B r4 = r7.f14887b
            if (r2 < 0) goto L3a
            int r5 = r4.f57942b
            if (r2 >= r5) goto L3d
            long[] r4 = r4.f57941a
            r5 = r4[r2]
            int r4 = S0.AbstractC0882q.d(r5, r0)
            if (r4 >= 0) goto L24
            r0 = r5
        L24:
            float r4 = S0.AbstractC0882q.h(r0)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L34
            boolean r4 = S0.AbstractC0882q.m(r0)
            if (r4 == 0) goto L34
            goto L39
        L34:
            if (r2 == r3) goto L39
            int r2 = r2 + 1
            goto L11
        L39:
            return r0
        L3a:
            r4.getClass()
        L3d:
            java.lang.String r0 = "Index must be between 0 and size"
            pj.c.h(r0)
            r0 = 0
            throw r0
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.C0887w.f():long");
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Object b7 = this.f14886a.b(i10);
        Intrinsics.b(b7, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC4836q) b7;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC4836q)) {
            return -1;
        }
        AbstractC4836q abstractC4836q = (AbstractC4836q) obj;
        int O6 = CollectionsKt.O(this);
        if (O6 >= 0) {
            int i10 = 0;
            while (!Intrinsics.areEqual(this.f14886a.b(i10), abstractC4836q)) {
                if (i10 != O6) {
                    i10++;
                }
            }
            return i10;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f14886a.d();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0885u(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC4836q)) {
            return -1;
        }
        AbstractC4836q abstractC4836q = (AbstractC4836q) obj;
        for (int O6 = CollectionsKt.O(this); -1 < O6; O6--) {
            if (Intrinsics.areEqual(this.f14886a.b(O6), abstractC4836q)) {
                return O6;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0885u(this, 0, 7);
    }

    public final void n(int i10, int i11) {
        if (i10 >= i11) {
            return;
        }
        this.f14886a.l(i10, i11);
        C5244B c5244b = this.f14887b;
        if (i10 >= 0) {
            int i12 = c5244b.f57942b;
            if (i10 <= i12 && i11 >= 0 && i11 <= i12) {
                if (i11 < i10) {
                    pj.c.f("The end index must be < start index");
                    throw null;
                }
                if (i11 != i10) {
                    if (i11 < i12) {
                        long[] jArr = c5244b.f57941a;
                        ArraysKt.x(jArr, jArr, i10, i11, i12);
                    }
                    c5244b.f57942b -= i11 - i10;
                    return;
                }
                return;
            }
        } else {
            c5244b.getClass();
        }
        pj.c.h("Index must be between 0 and size");
        throw null;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f14886a.f57894b;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        return new C0886v(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.z.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        return new C0885u(this, i10, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.z.b(this, objArr);
    }
}
