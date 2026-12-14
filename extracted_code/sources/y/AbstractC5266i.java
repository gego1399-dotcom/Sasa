package y;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: y.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5266i implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public int f57926a;

    /* renamed from: b, reason: collision with root package name */
    public int f57927b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f57928c;

    public AbstractC5266i(int i10) {
        this.f57926a = i10;
    }

    public abstract Object a(int i10);

    public abstract void b(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f57927b < this.f57926a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object a2 = a(this.f57927b);
        this.f57927b++;
        this.f57928c = true;
        return a2;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f57928c) {
            pj.c.g("Call next() before removing an element.");
            throw null;
        }
        int i10 = this.f57927b - 1;
        this.f57927b = i10;
        b(i10);
        this.f57926a--;
        this.f57928c = false;
    }
}
