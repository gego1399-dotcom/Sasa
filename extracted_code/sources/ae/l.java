package ae;

import Rh.C;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class l extends AbstractC1148b {

    /* renamed from: a, reason: collision with root package name */
    public final g f19931a;

    /* renamed from: b, reason: collision with root package name */
    public final Comparator f19932b;

    public l(g gVar, Comparator comparator) {
        this.f19931a = gVar;
        this.f19932b = comparator;
    }

    public final g A(Object obj) {
        g gVar = this.f19931a;
        while (!gVar.isEmpty()) {
            int compare = this.f19932b.compare(obj, gVar.getKey());
            if (compare < 0) {
                gVar = gVar.a();
            } else {
                if (compare == 0) {
                    return gVar;
                }
                gVar = gVar.g();
            }
        }
        return null;
    }

    @Override // ae.AbstractC1148b
    public final Iterator G0() {
        return new C1149c(this.f19931a, this.f19932b, true);
    }

    @Override // ae.AbstractC1148b
    public final boolean f(Object obj) {
        return A(obj) != null;
    }

    @Override // ae.AbstractC1148b
    public final boolean isEmpty() {
        return this.f19931a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1149c(this.f19931a, this.f19932b, false);
    }

    @Override // ae.AbstractC1148b
    public final Object n(le.c cVar) {
        g A9 = A(cVar);
        if (A9 != null) {
            return A9.getValue();
        }
        return null;
    }

    @Override // ae.AbstractC1148b
    public final Comparator r() {
        return this.f19932b;
    }

    @Override // ae.AbstractC1148b
    public final Object s() {
        return this.f19931a.i().getKey();
    }

    @Override // ae.AbstractC1148b
    public final int size() {
        return this.f19931a.size();
    }

    @Override // ae.AbstractC1148b
    public final Object t() {
        return this.f19931a.h().getKey();
    }

    @Override // ae.AbstractC1148b
    public final Object w(Object obj) {
        g gVar = this.f19931a;
        g gVar2 = null;
        while (!gVar.isEmpty()) {
            int compare = this.f19932b.compare(obj, gVar.getKey());
            if (compare == 0) {
                if (gVar.a().isEmpty()) {
                    if (gVar2 != null) {
                        return gVar2.getKey();
                    }
                    return null;
                }
                g a2 = gVar.a();
                while (!a2.g().isEmpty()) {
                    a2 = a2.g();
                }
                return a2.getKey();
            }
            if (compare < 0) {
                gVar = gVar.a();
            } else {
                gVar2 = gVar;
                gVar = gVar.g();
            }
        }
        throw new IllegalArgumentException(C.m(obj, "Couldn't find predecessor key of non-present key: "));
    }

    @Override // ae.AbstractC1148b
    public final void x(com.bumptech.glide.d dVar) {
        this.f19931a.c(dVar);
    }

    @Override // ae.AbstractC1148b
    public final AbstractC1148b y(Iterable iterable, Object obj) {
        g gVar = this.f19931a;
        Comparator comparator = this.f19932b;
        return new l(((i) gVar.e(obj, iterable, comparator)).b(2, null, null), comparator);
    }

    @Override // ae.AbstractC1148b
    public final AbstractC1148b z(Object obj) {
        if (!f(obj)) {
            return this;
        }
        g gVar = this.f19931a;
        Comparator comparator = this.f19932b;
        return new l(gVar.f(obj, comparator).b(2, null, null), comparator);
    }
}
