package Zk;

import ae.C1147a;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public final class k implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19402a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f19403b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f19404c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Iterable f19405d;

    public k(C1147a c1147a, int i10, boolean z5) {
        this.f19405d = c1147a;
        this.f19404c = z5;
        this.f19403b = i10;
    }

    public void a() {
        int i10;
        int i11;
        l lVar = (l) this.f19405d;
        i10 = ((AbstractList) lVar).modCount;
        int i12 = this.f19403b;
        if (i10 == i12) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("ModCount: ");
        i11 = ((AbstractList) lVar).modCount;
        sb2.append(i11);
        sb2.append("; expected: ");
        sb2.append(i12);
        throw new ConcurrentModificationException(sb2.toString());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f19402a) {
            case 0:
                return !this.f19404c;
            default:
                return !this.f19404c ? this.f19403b >= ((C1147a) this.f19405d).f19914a.length : this.f19403b < 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f19402a) {
            case 0:
                if (this.f19404c) {
                    throw new NoSuchElementException();
                }
                this.f19404c = true;
                a();
                return ((l) this.f19405d).f19407b;
            default:
                C1147a c1147a = (C1147a) this.f19405d;
                Object[] objArr = c1147a.f19914a;
                int i10 = this.f19403b;
                Object obj = objArr[i10];
                Object obj2 = c1147a.f19915b[i10];
                this.f19403b = this.f19404c ? i10 - 1 : i10 + 1;
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f19402a) {
            case 0:
                a();
                ((l) this.f19405d).clear();
                return;
            default:
                throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
        }
    }

    public k(l lVar) {
        int i10;
        this.f19405d = lVar;
        i10 = ((AbstractList) lVar).modCount;
        this.f19403b = i10;
    }
}
