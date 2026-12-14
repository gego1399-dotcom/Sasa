package xj;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xj.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5223g extends kotlin.collections.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57680a;

    /* renamed from: b, reason: collision with root package name */
    public final C5222f f57681b;

    public /* synthetic */ C5223g(C5222f c5222f, int i10) {
        this.f57680a = i10;
        this.f57681b = c5222f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f57680a) {
            case 0:
                Map.Entry element = (Map.Entry) obj;
                Intrinsics.d(element, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        switch (this.f57680a) {
            case 0:
                Intrinsics.d(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                Intrinsics.d(elements, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f57680a) {
            case 0:
                this.f57681b.clear();
                break;
            default:
                this.f57681b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f57680a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.f57681b.f((Map.Entry) obj);
            default:
                return this.f57681b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        switch (this.f57680a) {
            case 0:
                Intrinsics.d(elements, "elements");
                return this.f57681b.e(elements);
            default:
                return super.containsAll(elements);
        }
    }

    @Override // kotlin.collections.j
    public final int f() {
        switch (this.f57680a) {
        }
        return this.f57681b.f57676i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f57680a) {
        }
        return this.f57681b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f57680a) {
            case 0:
                C5222f c5222f = this.f57681b;
                c5222f.getClass();
                return new C5219c(c5222f, 0);
            default:
                C5222f c5222f2 = this.f57681b;
                c5222f2.getClass();
                return new C5221e(c5222f2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f57680a) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    C5222f c5222f = this.f57681b;
                    c5222f.getClass();
                    c5222f.c();
                    int h6 = c5222f.h(entry.getKey());
                    if (h6 >= 0) {
                        Object[] objArr = c5222f.f57669b;
                        Intrinsics.checkNotNull(objArr);
                        if (Intrinsics.areEqual(objArr[h6], entry.getValue())) {
                            c5222f.l(h6);
                            break;
                        }
                    }
                }
                break;
            default:
                C5222f c5222f2 = this.f57681b;
                c5222f2.c();
                int h10 = c5222f2.h(obj);
                if (h10 >= 0) {
                    c5222f2.l(h10);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        switch (this.f57680a) {
            case 0:
                Intrinsics.d(elements, "elements");
                this.f57681b.c();
                break;
            default:
                Intrinsics.d(elements, "elements");
                this.f57681b.c();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        switch (this.f57680a) {
            case 0:
                Intrinsics.d(elements, "elements");
                this.f57681b.c();
                break;
            default:
                Intrinsics.d(elements, "elements");
                this.f57681b.c();
                break;
        }
        return super.retainAll(elements);
    }
}
