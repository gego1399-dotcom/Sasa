package Ig;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class B implements Iterator, Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final x f7944a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f7945b;

    /* renamed from: c, reason: collision with root package name */
    public int f7946c;

    public B(x xVar, Object[] objArr, int i10) {
        this.f7944a = xVar;
        this.f7945b = objArr;
        this.f7946c = i10;
    }

    public final Object clone() {
        return new B(this.f7944a, this.f7945b, this.f7946c);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7946c < this.f7945b.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f7946c;
        this.f7946c = i10 + 1;
        return this.f7945b[i10];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
