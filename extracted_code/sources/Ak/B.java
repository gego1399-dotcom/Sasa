package Ak;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class B implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final A f847a;

    /* renamed from: b, reason: collision with root package name */
    public w f848b;

    /* renamed from: c, reason: collision with root package name */
    public int f849c;

    public B(C c2) {
        A a2 = new A(c2);
        this.f847a = a2;
        this.f848b = new w(a2.a());
        this.f849c = c2.f851b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f849c > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f848b.hasNext()) {
            this.f848b = new w(this.f847a.a());
        }
        this.f849c--;
        return Byte.valueOf(this.f848b.a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
