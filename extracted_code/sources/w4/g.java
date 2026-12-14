package W4;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f17565a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17566b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17567c;

    public g(String workSpecId, int i10, int i11) {
        Intrinsics.d(workSpecId, "workSpecId");
        this.f17565a = workSpecId;
        this.f17566b = i10;
        this.f17567c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f17565a, gVar.f17565a) && this.f17566b == gVar.f17566b && this.f17567c == gVar.f17567c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f17567c) + B.e(this.f17566b, this.f17565a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SystemIdInfo(workSpecId=");
        sb2.append(this.f17565a);
        sb2.append(", generation=");
        sb2.append(this.f17566b);
        sb2.append(", systemId=");
        return j0.f.j(sb2, this.f17567c, ')');
    }
}
