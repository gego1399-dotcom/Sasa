package al;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class w implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f20102a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f20103b;

    public w(x xVar) {
        this.f20103b = xVar;
        this.f20102a = xVar.f20104a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20102a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f20103b.f20105b.invoke(this.f20102a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
