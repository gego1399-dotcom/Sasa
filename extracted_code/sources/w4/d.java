package W4;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f17547a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f17548b;

    public d(String str, Long l10) {
        this.f17547a = str;
        this.f17548b = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f17547a, dVar.f17547a) && Intrinsics.areEqual(this.f17548b, dVar.f17548b);
    }

    public final int hashCode() {
        int hashCode = this.f17547a.hashCode() * 31;
        Long l10 = this.f17548b;
        return hashCode + (l10 == null ? 0 : l10.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.f17547a + ", value=" + this.f17548b + ')';
    }
}
