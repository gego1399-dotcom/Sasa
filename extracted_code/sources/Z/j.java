package Z;

import A.AbstractC0032a;
import A.B;
import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f19033a;

    /* renamed from: b, reason: collision with root package name */
    public String f19034b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f19035c = false;

    /* renamed from: d, reason: collision with root package name */
    public e f19036d = null;

    public j(String str, String str2) {
        this.f19033a = str;
        this.f19034b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.f19033a, jVar.f19033a) && Intrinsics.areEqual(this.f19034b, jVar.f19034b) && this.f19035c == jVar.f19035c && Intrinsics.areEqual(this.f19036d, jVar.f19036d);
    }

    public final int hashCode() {
        int h6 = B.h(C.e(this.f19033a.hashCode() * 31, 31, this.f19034b), 31, this.f19035c);
        e eVar = this.f19036d;
        return h6 + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextSubstitution(layoutCache=");
        sb2.append(this.f19036d);
        sb2.append(", isShowingSubstitution=");
        return AbstractC0032a.h(sb2, this.f19035c, ')');
    }
}
