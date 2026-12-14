package A;

import h0.H0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class A implements Q0.M {

    /* renamed from: a, reason: collision with root package name */
    public final N f1a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2b;

    public A(N n) {
        this.f1a = n;
    }

    @Override // Q0.M
    public final int c(Q0.r rVar, List list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int x10 = ((Q0.L) list.get(0)).x(i10);
        int O6 = CollectionsKt.O(list);
        int i11 = 1;
        if (1 <= O6) {
            while (true) {
                int x11 = ((Q0.L) list.get(i11)).x(i10);
                if (x11 > x10) {
                    x10 = x11;
                }
                if (i11 == O6) {
                    break;
                }
                i11++;
            }
        }
        return x10;
    }

    @Override // Q0.M
    public final int d(Q0.r rVar, List list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int E10 = ((Q0.L) list.get(0)).E(i10);
        int O6 = CollectionsKt.O(list);
        int i11 = 1;
        if (1 <= O6) {
            while (true) {
                int E11 = ((Q0.L) list.get(i11)).E(i10);
                if (E11 > E10) {
                    E10 = E11;
                }
                if (i11 == O6) {
                    break;
                }
                i11++;
            }
        }
        return E10;
    }

    @Override // Q0.M
    public final int e(Q0.r rVar, List list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int b7 = ((Q0.L) list.get(0)).b(i10);
        int O6 = CollectionsKt.O(list);
        int i11 = 1;
        if (1 <= O6) {
            while (true) {
                int b8 = ((Q0.L) list.get(i11)).b(i10);
                if (b8 > b7) {
                    b7 = b8;
                }
                if (i11 == O6) {
                    break;
                }
                i11++;
            }
        }
        return b7;
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Q0.b0 L10 = ((Q0.L) list.get(i12)).L(j10);
            i10 = Math.max(i10, L10.f12597a);
            i11 = Math.max(i11, L10.f12598b);
            arrayList.add(L10);
        }
        boolean B10 = o3.B();
        N n = this.f1a;
        if (B10) {
            this.f2b = true;
            ((H0) n.f59a).setValue(new q1.r((4294967295L & i11) | (i10 << 32)));
        } else if (!this.f2b) {
            ((H0) n.f59a).setValue(new q1.r((4294967295L & i11) | (i10 << 32)));
        }
        return o3.Q(i10, i11, kotlin.collections.t.f50853a, new C0056z(0, arrayList));
    }

    @Override // Q0.M
    public final int j(Q0.r rVar, List list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int I10 = ((Q0.L) list.get(0)).I(i10);
        int O6 = CollectionsKt.O(list);
        int i11 = 1;
        if (1 <= O6) {
            while (true) {
                int I11 = ((Q0.L) list.get(i11)).I(i10);
                if (I11 > I10) {
                    I10 = I11;
                }
                if (i11 == O6) {
                    break;
                }
                i11++;
            }
        }
        return I10;
    }
}
