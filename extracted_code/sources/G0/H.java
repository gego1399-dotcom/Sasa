package G0;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.C4073c;
import kotlin.jvm.internal.Intrinsics;
import m0.AbstractC4190k;
import m0.C4183d;
import m0.C4192m;

/* loaded from: classes3.dex */
public final class H implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5303a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5304b;

    public H(Enumeration enumeration) {
        this.f5304b = enumeration;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5303a) {
            case 0:
                return ((Iterator) this.f5304b).hasNext();
            case 1:
                return ((C4073c) this.f5304b).hasNext();
            case 2:
                return ((Enumeration) this.f5304b).hasMoreElements();
            default:
                return ((C4183d) this.f5304b).f51574c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5303a) {
            case 0:
                return (K) ((Iterator) this.f5304b).next();
            case 1:
                return ((C4073c) this.f5304b).next();
            case 2:
                return ((Enumeration) this.f5304b).nextElement();
            default:
                return (Map.Entry) ((C4183d) this.f5304b).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f5303a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ((C4183d) this.f5304b).remove();
                return;
        }
    }

    public H(Object[] array) {
        Intrinsics.d(array, "array");
        this.f5304b = kotlin.jvm.internal.A.g(array);
    }

    public H(p0.e eVar) {
        AbstractC4190k[] abstractC4190kArr = new AbstractC4190k[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC4190kArr[i10] = new C4192m(this);
        }
        this.f5304b = new C4183d(eVar, abstractC4190kArr);
    }

    public H(I i10) {
        this.f5304b = i10.f5314j.iterator();
    }
}
