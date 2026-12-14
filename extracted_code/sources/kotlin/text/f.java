package kotlin.text;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f50940a;

    /* renamed from: b, reason: collision with root package name */
    public final Qj.g f50941b;

    public f(Qj.g gVar, String str) {
        this.f50940a = str;
        this.f50941b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f50940a, fVar.f50940a) && Intrinsics.areEqual(this.f50941b, fVar.f50941b);
    }

    public final int hashCode() {
        return this.f50941b.hashCode() + (this.f50940a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f50940a + ", range=" + this.f50941b + ')';
    }
}
