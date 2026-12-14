package ak;

import h1.AbstractC3533l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;

/* renamed from: ak.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1157A {

    /* renamed from: a, reason: collision with root package name */
    public final C5431b f19998a;

    /* renamed from: b, reason: collision with root package name */
    public final List f19999b;

    public C1157A(C5431b classId, List typeParametersCount) {
        Intrinsics.d(classId, "classId");
        Intrinsics.d(typeParametersCount, "typeParametersCount");
        this.f19998a = classId;
        this.f19999b = typeParametersCount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1157A)) {
            return false;
        }
        C1157A c1157a = (C1157A) obj;
        return Intrinsics.areEqual(this.f19998a, c1157a.f19998a) && Intrinsics.areEqual(this.f19999b, c1157a.f19999b);
    }

    public final int hashCode() {
        return this.f19999b.hashCode() + (this.f19998a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassRequest(classId=");
        sb2.append(this.f19998a);
        sb2.append(", typeParametersCount=");
        return AbstractC3533l.k(sb2, this.f19999b, ')');
    }
}
