package d1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final v f41723a;

    /* renamed from: b, reason: collision with root package name */
    public final u f41724b;

    public w(v vVar, u uVar) {
        this.f41723a = vVar;
        this.f41724b = uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.areEqual(this.f41724b, wVar.f41724b) && Intrinsics.areEqual(this.f41723a, wVar.f41723a);
    }

    public final int hashCode() {
        v vVar = this.f41723a;
        int hashCode = (vVar != null ? vVar.hashCode() : 0) * 31;
        u uVar = this.f41724b;
        return hashCode + (uVar != null ? uVar.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f41723a + ", paragraphSyle=" + this.f41724b + ')';
    }
}
