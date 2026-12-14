package V3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import y.AbstractC5277u;

/* loaded from: classes3.dex */
public final class G implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public int f16588a = -1;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16589b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H f16590c;

    public G(H h6) {
        this.f16590c = h6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f16588a + 1 < this.f16590c.f16591j.f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f16589b = true;
        y.V v10 = this.f16590c.f16591j;
        int i10 = this.f16588a + 1;
        this.f16588a = i10;
        return (E) v10.g(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f16589b) {
            throw new IllegalStateException("You must call next() before you can remove an element");
        }
        y.V v10 = this.f16590c.f16591j;
        ((E) v10.g(this.f16588a)).f16575b = null;
        int i10 = this.f16588a;
        Object[] objArr = v10.f57905c;
        Object obj = objArr[i10];
        Object obj2 = AbstractC5277u.f57951c;
        if (obj != obj2) {
            objArr[i10] = obj2;
            v10.f57903a = true;
        }
        this.f16588a = i10 - 1;
        this.f16589b = false;
    }
}
