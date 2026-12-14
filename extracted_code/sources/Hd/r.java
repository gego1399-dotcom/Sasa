package hd;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class r extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46325a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3587t f46326b;

    public /* synthetic */ r(C3587t c3587t, int i10) {
        this.f46325a = i10;
        this.f46326b = c3587t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f46325a) {
            case 0:
                this.f46326b.clear();
                break;
            default:
                this.f46326b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f46325a) {
            case 0:
                C3587t c3587t = this.f46326b;
                Map c2 = c3587t.c();
                if (c2 != null) {
                    return c2.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int e10 = c3587t.e(entry.getKey());
                    if (e10 != -1 && Ol.l.w(c3587t.l()[e10], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f46326b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f46325a) {
            case 0:
                C3587t c3587t = this.f46326b;
                Map c2 = c3587t.c();
                return c2 != null ? c2.entrySet().iterator() : new C3585q(c3587t, 1);
            default:
                C3587t c3587t2 = this.f46326b;
                Map c4 = c3587t2.c();
                return c4 != null ? c4.keySet().iterator() : new C3585q(c3587t2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f46325a) {
            case 0:
                C3587t c3587t = this.f46326b;
                Map c2 = c3587t.c();
                if (c2 != null) {
                    return c2.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c3587t.h()) {
                        int d7 = c3587t.d();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c3587t.f46338a;
                        Objects.requireNonNull(obj2);
                        int o3 = AbstractC3588u.o(key, value, d7, obj2, c3587t.j(), c3587t.k(), c3587t.l());
                        if (o3 != -1) {
                            c3587t.g(o3, d7);
                            c3587t.f46343f--;
                            c3587t.f46342e += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C3587t c3587t2 = this.f46326b;
                Map c4 = c3587t2.c();
                return c4 != null ? c4.keySet().remove(obj) : c3587t2.i(obj) != C3587t.f46337j;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f46325a) {
        }
        return this.f46326b.size();
    }
}
