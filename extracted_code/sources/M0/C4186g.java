package m0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import xj.C5219c;
import xj.C5222f;

/* renamed from: m0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4186g extends AbstractCollection implements Collection, Lj.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51581a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f51582b;

    public /* synthetic */ C4186g(int i10, Object obj) {
        this.f51581a = i10;
        this.f51582b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f51581a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection elements) {
        switch (this.f51581a) {
            case 1:
                Intrinsics.d(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                return super.addAll(elements);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f51581a) {
            case 0:
                ((p0.e) this.f51582b).clear();
                break;
            default:
                ((C5222f) this.f51582b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f51581a) {
            case 0:
                return ((p0.e) this.f51582b).containsValue(obj);
            default:
                return ((C5222f) this.f51582b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f51581a) {
            case 1:
                return ((C5222f) this.f51582b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f51581a) {
            case 0:
                p0.e eVar = (p0.e) this.f51582b;
                AbstractC4190k[] abstractC4190kArr = new AbstractC4190k[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    abstractC4190kArr[i10] = new C4191l(2);
                }
                return new C4185f(eVar, abstractC4190kArr);
            default:
                C5222f c5222f = (C5222f) this.f51582b;
                c5222f.getClass();
                return new C5219c(c5222f, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f51581a) {
            case 1:
                C5222f c5222f = (C5222f) this.f51582b;
                c5222f.c();
                int i10 = c5222f.i(obj);
                if (i10 < 0) {
                    return false;
                }
                c5222f.l(i10);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection elements) {
        switch (this.f51581a) {
            case 1:
                Intrinsics.d(elements, "elements");
                ((C5222f) this.f51582b).c();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection elements) {
        switch (this.f51581a) {
            case 1:
                Intrinsics.d(elements, "elements");
                ((C5222f) this.f51582b).c();
                break;
        }
        return super.retainAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f51581a) {
            case 0:
                return ((p0.e) this.f51582b).c();
            default:
                return ((C5222f) this.f51582b).f57676i;
        }
    }
}
