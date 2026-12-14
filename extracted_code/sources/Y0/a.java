package Y0;

import G0.C0397f;
import j0.f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final C0397f f18580a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18581b;

    public a(C0397f c0397f, int i10) {
        this.f18580a = c0397f;
        this.f18581b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f18580a, aVar.f18580a) && this.f18581b == aVar.f18581b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18581b) + (this.f18580a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImageVectorEntry(imageVector=");
        sb2.append(this.f18580a);
        sb2.append(", configFlags=");
        return f.j(sb2, this.f18581b, ')');
    }
}
