package kotlin.collections;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class q extends CollectionsKt__MutableCollectionsKt {
    public static final int q(int i10, List list) {
        if (i10 >= 0 && i10 <= CollectionsKt.O(list)) {
            return CollectionsKt.O(list) - i10;
        }
        StringBuilder l10 = j0.f.l(i10, "Element index ", " must be in range [");
        l10.append(new Qj.g(0, CollectionsKt.O(list), 1));
        l10.append("].");
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public static final int r(int i10, List list) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        StringBuilder l10 = j0.f.l(i10, "Position index ", " must be in range [");
        l10.append(new Qj.g(0, list.size(), 1));
        l10.append("].");
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public static D s(List list) {
        Intrinsics.d(list, "<this>");
        return new D(list);
    }

    public static ArrayList t(Class cls, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (cls.isInstance(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
