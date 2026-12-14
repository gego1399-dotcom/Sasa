package hd;

import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class C0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f46217a;

    public C0(Iterator it) {
        it.getClass();
        this.f46217a = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46217a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f46217a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f46217a.remove();
    }
}
