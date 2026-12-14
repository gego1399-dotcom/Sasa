package am;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Set f20151a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20152b;

    /* renamed from: c, reason: collision with root package name */
    public final long f20153c;

    /* renamed from: d, reason: collision with root package name */
    public final long f20154d;

    public r(Set set, String str, long j10, long j11) {
        this.f20151a = set;
        this.f20152b = str;
        this.f20153c = j10;
        this.f20154d = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.areEqual(this.f20151a, rVar.f20151a) && Intrinsics.areEqual(this.f20152b, rVar.f20152b) && this.f20153c == rVar.f20153c && this.f20154d == rVar.f20154d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f20154d) + A.B.f(Rh.C.e(this.f20151a.hashCode() * 31, 31, this.f20152b), 31, this.f20153c);
    }

    public final String toString() {
        return "ResourceItem(qualifiers=" + this.f20151a + ", path=" + this.f20152b + ", offset=" + this.f20153c + ", size=" + this.f20154d + ")";
    }
}
