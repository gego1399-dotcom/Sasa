package n0;

import Rh.C;
import al.l;
import androidx.room.I;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import y.C5250H;
import y.C5251I;
import y.C5254L;
import y.C5255M;

/* renamed from: n0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4335c implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52131a;

    /* renamed from: b, reason: collision with root package name */
    public int f52132b;

    /* renamed from: c, reason: collision with root package name */
    public Object f52133c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f52134d;

    public C4335c(Object obj, Map map) {
        this.f52131a = 0;
        this.f52133c = obj;
        this.f52134d = map;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f52131a) {
            case 0:
                if (this.f52132b < ((Map) this.f52134d).size()) {
                }
                break;
        }
        return ((l) this.f52133c).hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f52131a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f52133c;
                this.f52132b++;
                Object obj2 = ((Map) this.f52134d).get(obj);
                if (obj2 == null) {
                    throw new ConcurrentModificationException(C.q("Hash code of an element (", ") has changed after it was added to the persistent set.", obj));
                }
                this.f52133c = ((C4333a) obj2).f52126b;
                return obj;
            case 1:
                return ((l) this.f52133c).next();
            default:
                return ((l) this.f52133c).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f52131a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i10 = this.f52132b;
                if (i10 != -1) {
                    ((C5251I) this.f52134d).f57869b.h(i10);
                    this.f52132b = -1;
                    return;
                }
                return;
            default:
                int i11 = this.f52132b;
                if (i11 != -1) {
                    ((C5255M) this.f52134d).f57891b.m(i11);
                    this.f52132b = -1;
                    return;
                }
                return;
        }
    }

    public C4335c(C5255M c5255m) {
        this.f52131a = 2;
        this.f52134d = c5255m;
        this.f52132b = -1;
        this.f52133c = I.p1(new C5254L(c5255m, this, null));
    }

    public C4335c(C5251I c5251i) {
        this.f52131a = 1;
        this.f52134d = c5251i;
        this.f52132b = -1;
        this.f52133c = I.p1(new C5250H(c5251i, this, null));
    }
}
