package al;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class e implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f20062a;

    /* renamed from: b, reason: collision with root package name */
    public int f20063b = -1;

    /* renamed from: c, reason: collision with root package name */
    public Object f20064c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f20065d;

    public e(f fVar) {
        this.f20065d = fVar;
        this.f20062a = fVar.f20066a.iterator();
    }

    public final void a() {
        Object next;
        f fVar;
        do {
            Iterator it = this.f20062a;
            if (!it.hasNext()) {
                this.f20063b = 0;
                return;
            } else {
                next = it.next();
                fVar = this.f20065d;
            }
        } while (((Boolean) fVar.f20068c.invoke(next)).booleanValue() != fVar.f20067b);
        this.f20064c = next;
        this.f20063b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f20063b == -1) {
            a();
        }
        return this.f20063b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f20063b == -1) {
            a();
        }
        if (this.f20063b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f20064c;
        this.f20064c = null;
        this.f20063b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
