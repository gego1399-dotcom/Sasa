package hd;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes.dex */
public abstract class N implements Map, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public transient n0 f46236a;

    /* renamed from: b, reason: collision with root package name */
    public transient o0 f46237b;

    /* renamed from: c, reason: collision with root package name */
    public transient p0 f46238c;

    public static Ll.g a() {
        return new Ll.g(4, 2);
    }

    public static N b(Map map) {
        if ((map instanceof N) && !(map instanceof SortedMap)) {
            return (N) map;
        }
        Set entrySet = map.entrySet();
        Ll.g gVar = new Ll.g(entrySet instanceof Collection ? entrySet.size() : 4, 2);
        gVar.h(entrySet);
        return gVar.d(true);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final S entrySet() {
        n0 n0Var = this.f46236a;
        if (n0Var != null) {
            return n0Var;
        }
        q0 q0Var = (q0) this;
        n0 n0Var2 = new n0(q0Var, q0Var.f46323e, q0Var.f46324f);
        this.f46236a = n0Var2;
        return n0Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final S keySet() {
        o0 o0Var = this.f46237b;
        if (o0Var != null) {
            return o0Var;
        }
        q0 q0Var = (q0) this;
        o0 o0Var2 = new o0(q0Var, new p0(0, q0Var.f46324f, q0Var.f46323e));
        this.f46237b = o0Var2;
        return o0Var2;
    }

    @Override // java.util.Map
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C values() {
        p0 p0Var = this.f46238c;
        if (p0Var != null) {
            return p0Var;
        }
        q0 q0Var = (q0) this;
        p0 p0Var2 = new p0(1, q0Var.f46324f, q0Var.f46323e);
        this.f46238c = p0Var2;
        return p0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC3588u.f(obj, this);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC3588u.k(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((q0) this).size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return AbstractC3588u.t(this);
    }

    public Object writeReplace() {
        return new M(this);
    }
}
