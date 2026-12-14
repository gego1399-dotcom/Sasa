package wl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class X implements Map.Entry, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f57182a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f57183b;

    public X(Object obj, Object obj2) {
        this.f57182a = obj;
        this.f57183b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x10 = (X) obj;
        return Intrinsics.areEqual(this.f57182a, x10.f57182a) && Intrinsics.areEqual(this.f57183b, x10.f57183b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f57182a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f57183b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f57182a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f57183b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.f57182a + ", value=" + this.f57183b + ')';
    }
}
