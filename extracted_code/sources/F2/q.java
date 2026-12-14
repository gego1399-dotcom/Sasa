package F2;

import androidx.room.I;
import hd.AbstractC3588u;
import hd.x0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class q extends I implements Map {

    /* renamed from: b, reason: collision with root package name */
    public final Map f4870b;

    public q(Map map) {
        super(18);
        this.f4870b = map;
    }

    @Override // androidx.room.I
    public final Object R0() {
        return this.f4870b;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f4870b.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.f4870b.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = ((x0) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return AbstractC3588u.h(this.f4870b.entrySet(), new p(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && AbstractC3588u.f(obj, this);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f4870b.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC3588u.k(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.f4870b;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // java.util.Map
    public final Set keySet() {
        return AbstractC3588u.h(this.f4870b.keySet(), new p(1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f4870b.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f4870b.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f4870b.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.f4870b;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f4870b.values();
    }
}
