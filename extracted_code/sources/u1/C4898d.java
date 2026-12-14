package u1;

import A.C0056z;
import A.J;
import Q0.L;
import Q0.M;
import Q0.N;
import Q0.O;
import Q0.b0;
import java.util.ArrayList;
import java.util.List;
import q1.C4631c;

/* renamed from: u1.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4898d implements M {

    /* renamed from: b, reason: collision with root package name */
    public static final C4898d f55315b = new C4898d(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C4898d f55316c = new C4898d(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55317a;

    public /* synthetic */ C4898d(int i10) {
        this.f55317a = i10;
    }

    @Override // Q0.M
    public final N f(O o3, List list, long j10) {
        switch (this.f55317a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    b0 L10 = ((L) list.get(i12)).L(j10);
                    i10 = Math.max(i10, L10.f12597a);
                    i11 = Math.max(i11, L10.f12598b);
                    arrayList.add(L10);
                }
                if (list.isEmpty()) {
                    i10 = C4631c.j(j10);
                    i11 = C4631c.i(j10);
                }
                return o3.Q(i10, i11, kotlin.collections.t.f50853a, new C0056z(2, arrayList));
            default:
                int size2 = list.size();
                kotlin.collections.t tVar = kotlin.collections.t.f50853a;
                if (size2 == 0) {
                    return o3.Q(0, 0, tVar, C4896b.f55308h);
                }
                if (size2 == 1) {
                    b0 L11 = ((L) list.get(0)).L(j10);
                    return o3.Q(L11.f12597a, L11.f12598b, tVar, new J(L11, 5));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int i13 = 0;
                int i14 = 0;
                for (int i15 = 0; i15 < size3; i15++) {
                    b0 L12 = ((L) list.get(i15)).L(j10);
                    i13 = Math.max(i13, L12.f12597a);
                    i14 = Math.max(i14, L12.f12598b);
                    arrayList2.add(L12);
                }
                return o3.Q(i13, i14, tVar, new C0056z(3, arrayList2));
        }
    }
}
