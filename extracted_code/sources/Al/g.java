package al;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20069a;

    /* renamed from: b, reason: collision with root package name */
    public final Iterator f20070b;

    /* renamed from: c, reason: collision with root package name */
    public int f20071c;

    /* renamed from: d, reason: collision with root package name */
    public Object f20072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f20073e;

    public g(h hVar) {
        this.f20069a = 0;
        this.f20073e = hVar;
        this.f20070b = hVar.f20074a.iterator();
    }

    public void a() {
        Iterator it = this.f20070b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((Function1) ((v) this.f20073e).f20101c).invoke(next)).booleanValue()) {
                this.f20071c = 1;
                this.f20072d = next;
                return;
            }
        }
        this.f20071c = 0;
    }

    public boolean b() {
        Iterator it;
        Iterator it2 = (Iterator) this.f20072d;
        if (it2 != null && it2.hasNext()) {
            this.f20071c = 1;
            return true;
        }
        do {
            Iterator it3 = this.f20070b;
            if (!it3.hasNext()) {
                this.f20071c = 2;
                this.f20072d = null;
                return false;
            }
            Object next = it3.next();
            h hVar = (h) this.f20073e;
            it = (Iterator) hVar.f20076c.invoke(hVar.f20075b.invoke(next));
        } while (!it.hasNext());
        this.f20072d = it;
        this.f20071c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f20069a) {
            case 0:
                int i10 = this.f20071c;
                if (i10 == 1) {
                    return true;
                }
                if (i10 == 2) {
                    return false;
                }
                return b();
            default:
                if (this.f20071c == -1) {
                    a();
                }
                return this.f20071c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f20069a) {
            case 0:
                int i10 = this.f20071c;
                if (i10 == 2) {
                    throw new NoSuchElementException();
                }
                if (i10 == 0 && !b()) {
                    throw new NoSuchElementException();
                }
                this.f20071c = 0;
                Iterator it = (Iterator) this.f20072d;
                Intrinsics.checkNotNull(it);
                return it.next();
            default:
                if (this.f20071c == -1) {
                    a();
                }
                if (this.f20071c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f20072d;
                this.f20072d = null;
                this.f20071c = -1;
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f20069a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(v vVar) {
        this.f20069a = 1;
        this.f20073e = vVar;
        this.f20070b = ((k) vVar.f20100b).iterator();
        this.f20071c = -1;
    }
}
