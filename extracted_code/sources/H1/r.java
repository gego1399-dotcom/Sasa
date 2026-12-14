package h1;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f46061a;

    public r(q... qVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (qVarArr.length > 0) {
            q qVar = qVarArr[0];
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(Rh.C.s(Rh.C.v("'", str, "' must be unique. Actual [ ["), CollectionsKt.T(list, null, null, null, null, 63), ']').toString());
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, list);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.f46061a = arrayList2;
        if (arrayList2.size() <= 0) {
            return;
        }
        arrayList2.get(0).getClass();
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return Intrinsics.areEqual(this.f46061a, ((r) obj).f46061a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f46061a.hashCode();
    }
}
