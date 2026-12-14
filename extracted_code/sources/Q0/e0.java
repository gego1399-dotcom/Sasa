package Q0;

import A.C0056z;
import java.util.ArrayList;
import java.util.List;
import q1.AbstractC4632d;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class e0 extends S0.H {

    /* renamed from: b, reason: collision with root package name */
    public static final e0 f12609b = new e0("Undefined intrinsics block and it is required");

    @Override // Q0.M
    public final N f(O o3, List list, long j10) {
        int size = list.size();
        kotlin.collections.t tVar = kotlin.collections.t.f50853a;
        if (size == 0) {
            return o3.Q(C4631c.j(j10), C4631c.i(j10), tVar, c0.f12605e);
        }
        if (size == 1) {
            b0 L10 = ((L) list.get(0)).L(j10);
            return o3.Q(AbstractC4632d.g(L10.f12597a, j10), AbstractC4632d.f(L10.f12598b, j10), tVar, new A.J(L10, 3));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size2; i12++) {
            b0 L11 = ((L) list.get(i12)).L(j10);
            i10 = Math.max(L11.f12597a, i10);
            i11 = Math.max(L11.f12598b, i11);
            arrayList.add(L11);
        }
        return o3.Q(AbstractC4632d.g(i10, j10), AbstractC4632d.f(i11, j10), tVar, new C0056z(1, arrayList));
    }
}
