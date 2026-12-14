package Z4;

import D.U;
import O4.y;
import Rh.C;
import Vb.c;
import W4.g;
import W4.h;
import W4.i;
import W4.k;
import W4.o;
import W4.w;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f19148a = 0;

    static {
        Intrinsics.c(y.d("DiagnosticsWrkr"), "tagWithPrefix(...)");
    }

    public static final void a(k kVar, w wVar, h hVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            i v10 = c.v(oVar);
            String workSpecId = oVar.f17583a;
            g a2 = hVar.a(v10);
            Integer valueOf = a2 != null ? Integer.valueOf(a2.f17567c) : null;
            kVar.getClass();
            Intrinsics.d(workSpecId, "workSpecId");
            String T7 = CollectionsKt.T((List) A2.k.O(kVar.f17574a, true, false, new U(workSpecId, 2)), ",", null, null, null, 62);
            wVar.getClass();
            String T10 = CollectionsKt.T((List) A2.k.O(wVar.f17619a, true, false, new C5.g(workSpecId, 23)), ",", null, null, null, 62);
            StringBuilder v11 = C.v("\n", workSpecId, "\t ");
            v11.append(oVar.f17585c);
            v11.append("\t ");
            v11.append(valueOf);
            v11.append("\t ");
            v11.append(oVar.f17584b.name());
            v11.append("\t ");
            v11.append(T7);
            v11.append("\t ");
            v11.append(T10);
            v11.append('\t');
        }
    }
}
