package G0;

import A0.C0076u;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static final List f5315a = CollectionsKt.emptyList();

    static {
        int i10 = C0076u.f327i;
    }

    public static final List a(String str) {
        if (str == null) {
            return f5315a;
        }
        Y.i iVar = new Y.i(9);
        ArrayList arrayList = (ArrayList) iVar.f18534a;
        if (arrayList == null) {
            arrayList = new ArrayList();
            iVar.f18534a = arrayList;
        } else {
            arrayList.clear();
        }
        iVar.Q0(str, arrayList);
        ArrayList arrayList2 = (ArrayList) iVar.f18534a;
        return arrayList2 != null ? arrayList2 : CollectionsKt.emptyList();
    }
}
