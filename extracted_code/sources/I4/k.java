package I4;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final List f7499a;

    public k(List displayFeatures) {
        Intrinsics.d(displayFeatures, "displayFeatures");
        this.f7499a = displayFeatures;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(k.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.f7499a, ((k) obj).f7499a);
    }

    public final int hashCode() {
        return this.f7499a.hashCode();
    }

    public final String toString() {
        return CollectionsKt.T(this.f7499a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
