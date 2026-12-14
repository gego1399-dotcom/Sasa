package W3;

import V3.C0983m;
import V3.O;
import V3.X;
import V3.Y;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@X("dialog")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LW3/o;", "LV3/Y;", "LW3/n;", "<init>", "()V", "navigation-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class o extends Y {
    @Override // V3.Y
    public final V3.E a() {
        return new n(this, new u1.o(), AbstractC1039e.f17477a);
    }

    @Override // V3.Y
    public final void d(List list, O o3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((C0983m) it.next());
        }
    }

    @Override // V3.Y
    public final void e(C0983m c0983m, boolean z5) {
        b().e(c0983m, z5);
        int Q7 = CollectionsKt.Q((Iterable) b().f16687f.f45566a.getValue(), c0983m);
        int i10 = 0;
        for (Object obj : (Iterable) b().f16687f.f45566a.getValue()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            C0983m c0983m2 = (C0983m) obj;
            if (i10 > Q7) {
                b().b(c0983m2);
            }
            i10 = i11;
        }
    }
}
