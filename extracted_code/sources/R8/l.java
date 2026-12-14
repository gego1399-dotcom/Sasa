package R8;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes3.dex */
public final class l {
    public static final k Companion = new k();

    /* renamed from: c, reason: collision with root package name */
    public static final Lazy[] f13800c = {null, LazyKt.a(kotlin.j.f50883a, new Q5.a(8))};

    /* renamed from: a, reason: collision with root package name */
    public final String f13801a;

    /* renamed from: b, reason: collision with root package name */
    public final List f13802b;

    public /* synthetic */ l(String str, int i10, List list) {
        if (3 != (i10 & 3)) {
            AbstractC5155i0.j(i10, 3, j.f13799a.getDescriptor());
            throw null;
        }
        this.f13801a = str;
        this.f13802b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f13801a, lVar.f13801a) && Intrinsics.areEqual(this.f13802b, lVar.f13802b);
    }

    public final int hashCode() {
        return this.f13802b.hashCode() + (this.f13801a.hashCode() * 31);
    }

    public final String toString() {
        return "CreateHintResponse(id=" + this.f13801a + ", items=" + this.f13802b + ")";
    }
}
