package Mi;

import F.Z;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d implements Map, Lj.d {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f10327a = new LinkedHashMap();

    @Override // java.util.Map
    public final void clear() {
        this.f10327a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f10327a.containsKey(new e((String) obj));
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f10327a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new i(this.f10327a.entrySet(), new Z(27), new Z(28));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        return Intrinsics.areEqual(((d) obj).f10327a, this.f10327a);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof String) {
            return this.f10327a.get(io.sentry.config.a.v((String) obj));
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f10327a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f10327a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new i(this.f10327a.keySet(), new Z(29), new c(0));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object value) {
        String key = (String) obj;
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        return this.f10327a.put(io.sentry.config.a.v(key), value);
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        Intrinsics.d(from, "from");
        for (Map.Entry entry : from.entrySet()) {
            String key = (String) entry.getKey();
            Object value = entry.getValue();
            Intrinsics.d(key, "key");
            Intrinsics.d(value, "value");
            this.f10327a.put(io.sentry.config.a.v(key), value);
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        if (obj instanceof String) {
            return this.f10327a.remove(io.sentry.config.a.v((String) obj));
        }
        return null;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f10327a.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f10327a.values();
    }
}
