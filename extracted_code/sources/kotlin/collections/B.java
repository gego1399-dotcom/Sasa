package kotlin.collections;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes4.dex */
public final class B implements ListIterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50813a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f50814b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50815c;

    public B(D d7, int i10) {
        this.f50815c = d7;
        this.f50814b = ((List) d7.f50818b).listIterator(q.r(i10, d7));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f50813a) {
            case 0:
                ListIterator listIterator = (ListIterator) this.f50814b;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f50813a) {
            case 0:
                break;
            case 1:
                break;
            default:
                if (((kotlin.jvm.internal.u) this.f50814b).f50900a < ((r0.y) this.f50815c).f54502d - 1) {
                }
                break;
        }
        return ((ListIterator) this.f50814b).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f50813a) {
            case 0:
                break;
            case 1:
                break;
            default:
                if (((kotlin.jvm.internal.u) this.f50814b).f50900a >= 0) {
                }
                break;
        }
        return ((ListIterator) this.f50814b).hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f50813a) {
            case 0:
                return ((ListIterator) this.f50814b).previous();
            case 1:
                return ((ListIterator) this.f50814b).previous();
            default:
                kotlin.jvm.internal.u uVar = (kotlin.jvm.internal.u) this.f50814b;
                int i10 = uVar.f50900a + 1;
                r0.y yVar = (r0.y) this.f50815c;
                r0.q.a(i10, yVar.f54502d);
                uVar.f50900a = i10;
                return yVar.get(i10);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f50813a) {
            case 0:
                C c2 = (C) this.f50815c;
                return CollectionsKt.O(c2) - ((ListIterator) this.f50814b).previousIndex();
            case 1:
                D d7 = (D) this.f50815c;
                return CollectionsKt.O(d7) - ((ListIterator) this.f50814b).previousIndex();
            default:
                return ((kotlin.jvm.internal.u) this.f50814b).f50900a + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f50813a) {
            case 0:
                return ((ListIterator) this.f50814b).next();
            case 1:
                return ((ListIterator) this.f50814b).next();
            default:
                kotlin.jvm.internal.u uVar = (kotlin.jvm.internal.u) this.f50814b;
                int i10 = uVar.f50900a;
                r0.y yVar = (r0.y) this.f50815c;
                r0.q.a(i10, yVar.f54502d);
                uVar.f50900a = i10 - 1;
                return yVar.get(i10);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f50813a) {
            case 0:
                C c2 = (C) this.f50815c;
                return CollectionsKt.O(c2) - ((ListIterator) this.f50814b).nextIndex();
            case 1:
                D d7 = (D) this.f50815c;
                return CollectionsKt.O(d7) - ((ListIterator) this.f50814b).nextIndex();
            default:
                return ((kotlin.jvm.internal.u) this.f50814b).f50900a;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f50813a) {
            case 0:
                ((ListIterator) this.f50814b).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f50813a) {
            case 0:
                ((ListIterator) this.f50814b).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public B(C c2, int i10) {
        this.f50815c = c2;
        this.f50814b = c2.f50816a.listIterator(q.r(i10, c2));
    }

    public B(kotlin.jvm.internal.u uVar, r0.y yVar) {
        this.f50814b = uVar;
        this.f50815c = yVar;
    }
}
