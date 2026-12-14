package kotlin.collections;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class A implements Map, Lj.d, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f50811a;

    /* renamed from: b, reason: collision with root package name */
    public final C5.i f50812b;

    public A(LinkedHashMap linkedHashMap, C5.i iVar) {
        this.f50811a = linkedHashMap;
        this.f50812b = iVar;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f50811a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f50811a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f50811a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f50811a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return this.f50811a.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f50811a.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f50811a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f50811a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f50811a.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f50811a.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        Intrinsics.d(from, "from");
        this.f50811a.putAll(from);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f50811a.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f50811a.size();
    }

    public final String toString() {
        return this.f50811a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f50811a.values();
    }
}
