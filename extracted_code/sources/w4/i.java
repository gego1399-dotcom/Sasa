package W4;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f17570a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17571b;

    public i(String workSpecId, int i10) {
        Intrinsics.d(workSpecId, "workSpecId");
        this.f17570a = workSpecId;
        this.f17571b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f17570a, iVar.f17570a) && this.f17571b == iVar.f17571b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f17571b) + (this.f17570a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb2.append(this.f17570a);
        sb2.append(", generation=");
        return j0.f.j(sb2, this.f17571b, ')');
    }
}
