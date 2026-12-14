package kotlin.collections;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f50855a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f50856b;

    public v(int i10, Object obj) {
        this.f50855a = i10;
        this.f50856b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f50855a == vVar.f50855a && Intrinsics.areEqual(this.f50856b, vVar.f50856b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f50855a) * 31;
        Object obj = this.f50856b;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f50855a + ", value=" + this.f50856b + ')';
    }
}
