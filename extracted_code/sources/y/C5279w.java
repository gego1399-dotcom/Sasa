package y;

import Q0.p0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5279w implements Map, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final C5252J f57958a;

    /* renamed from: b, reason: collision with root package name */
    public C5265h f57959b;

    /* renamed from: c, reason: collision with root package name */
    public C5265h f57960c;

    /* renamed from: d, reason: collision with root package name */
    public p0 f57961d;

    public C5279w(C5252J parent) {
        Intrinsics.d(parent, "parent");
        this.f57958a = parent;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f57958a.c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f57958a.d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C5265h c5265h = this.f57959b;
        if (c5265h != null) {
            return c5265h;
        }
        C5265h c5265h2 = new C5265h(this.f57958a, 0);
        this.f57959b = c5265h2;
        return c5265h2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5279w.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.f57958a, ((C5279w) obj).f57958a);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f57958a.g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f57958a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f57958a.i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        C5265h c5265h = this.f57960c;
        if (c5265h != null) {
            return c5265h;
        }
        C5265h c5265h2 = new C5265h(this.f57958a, 1);
        this.f57960c = c5265h2;
        return c5265h2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f57958a.f57874e;
    }

    public final String toString() {
        return this.f57958a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        p0 p0Var = this.f57961d;
        if (p0Var != null) {
            return p0Var;
        }
        p0 p0Var2 = new p0(this.f57958a);
        this.f57961d = p0Var2;
        return p0Var2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
