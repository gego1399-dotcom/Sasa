package am;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i implements k {

    /* renamed from: a, reason: collision with root package name */
    public final String f20140a;

    public i(String language) {
        Intrinsics.d(language, "language");
        this.f20140a = language;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.f20140a, ((i) obj).f20140a);
    }

    public final int hashCode() {
        return this.f20140a.hashCode();
    }

    public final String toString() {
        return A.B.m("LanguageQualifier(language='", this.f20140a, "')");
    }
}
