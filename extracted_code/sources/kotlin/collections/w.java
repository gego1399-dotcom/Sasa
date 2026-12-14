package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f50857a;

    /* renamed from: b, reason: collision with root package name */
    public int f50858b;

    public w(Iterator iterator) {
        Intrinsics.d(iterator, "iterator");
        this.f50857a = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f50857a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f50858b;
        this.f50858b = i10 + 1;
        if (i10 < 0) {
            CollectionsKt__CollectionsKt.throwIndexOverflow();
        }
        return new v(i10, this.f50857a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
