package d1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final l1.d f41706a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41707b;

    /* renamed from: c, reason: collision with root package name */
    public final int f41708c;

    public q(l1.d dVar, int i10, int i11) {
        this.f41706a = dVar;
        this.f41707b = i10;
        this.f41708c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(this.f41706a, qVar.f41706a) && this.f41707b == qVar.f41707b && this.f41708c == qVar.f41708c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f41708c) + A.B.e(this.f41707b, this.f41706a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb2.append(this.f41706a);
        sb2.append(", startIndex=");
        sb2.append(this.f41707b);
        sb2.append(", endIndex=");
        return j0.f.j(sb2, this.f41708c, ')');
    }
}
