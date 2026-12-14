package Yg;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f18901a;

    /* renamed from: b, reason: collision with root package name */
    public final a f18902b;

    public p(String str, a aVar) {
        this.f18901a = str;
        this.f18902b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f18901a, pVar.f18901a) && Intrinsics.areEqual(this.f18902b, pVar.f18902b);
    }

    public final int hashCode() {
        int hashCode = this.f18901a.hashCode() * 31;
        a aVar = this.f18902b;
        return hashCode + (aVar == null ? 0 : aVar.f18837a.hashCode());
    }

    public final String toString() {
        return "StatusBannerConfig(text=" + this.f18901a + ", icon=" + this.f18902b + ")";
    }
}
