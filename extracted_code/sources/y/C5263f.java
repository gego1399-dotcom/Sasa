package y;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: y.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5263f extends U implements Map {

    /* renamed from: d, reason: collision with root package name */
    public Ak.J f57918d;

    /* renamed from: e, reason: collision with root package name */
    public C5259b f57919e;

    /* renamed from: f, reason: collision with root package name */
    public C5261d f57920f;

    public C5263f() {
        super(0);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        Ak.J j10 = this.f57918d;
        if (j10 != null) {
            return j10;
        }
        Ak.J j11 = new Ak.J(5, this);
        this.f57918d = j11;
        return j11;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C5259b c5259b = this.f57919e;
        if (c5259b != null) {
            return c5259b;
        }
        C5259b c5259b2 = new C5259b(this);
        this.f57919e = c5259b2;
        return c5259b2;
    }

    public final boolean l(Collection collection) {
        int i10 = this.f57902c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i10 != this.f57902c;
    }

    public final boolean m(Collection collection) {
        int i10 = this.f57902c;
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (!collection.contains(f(i11))) {
                h(i11);
            }
        }
        return i10 != this.f57902c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f57902c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C5261d c5261d = this.f57920f;
        if (c5261d != null) {
            return c5261d;
        }
        C5261d c5261d2 = new C5261d(this);
        this.f57920f = c5261d2;
        return c5261d2;
    }

    public C5263f(C5263f c5263f) {
        super(0);
        g(c5263f);
    }
}
