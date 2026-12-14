package Y3;

import h1.AbstractC3533l;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final List f18608a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18609b;

    public f(int i10, List list) {
        this.f18608a = list;
        this.f18609b = i10;
        if (list.isEmpty() && i10 == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i10 >= 0 && i10 < size) {
                return;
            }
        }
        StringBuilder l10 = j0.f.l(i10, "Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '", "', bounds = '");
        l10.append(CollectionsKt.N(list));
        l10.append("'.");
        throw new IllegalArgumentException(l10.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f18609b == fVar.f18609b && Intrinsics.areEqual(this.f18608a, fVar.f18608a);
    }

    public final int hashCode() {
        return this.f18608a.hashCode() + (this.f18609b * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NavigationEventHistory(currentIndex=");
        sb2.append(this.f18609b);
        sb2.append(", mergedHistory=");
        return AbstractC3533l.k(sb2, this.f18608a, ')');
    }

    public f() {
        this(-1, CollectionsKt.emptyList());
    }
}
