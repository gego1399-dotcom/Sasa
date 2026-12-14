package Ba;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final n f1835a;

    /* renamed from: b, reason: collision with root package name */
    public final l f1836b;

    public e(n nVar, l field) {
        Intrinsics.d(field, "field");
        this.f1835a = nVar;
        this.f1836b = field;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1835a == eVar.f1835a && this.f1836b == eVar.f1836b;
    }

    public final int hashCode() {
        n nVar = this.f1835a;
        return this.f1836b.hashCode() + ((nVar == null ? 0 : nVar.hashCode()) * 31);
    }

    public final String toString() {
        return "SectionCustomEventFieldMapping(section=" + this.f1835a + ", field=" + this.f1836b + ')';
    }
}
