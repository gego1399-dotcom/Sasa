package A;

import h0.H0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class r implements Q0.M {

    /* renamed from: a, reason: collision with root package name */
    public final C0055y f197a;

    public r(C0055y c0055y) {
        this.f197a = c0055y;
    }

    @Override // Q0.M
    public final int c(Q0.r rVar, List list, int i10) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((Q0.L) list.get(0)).x(i10));
            int O6 = CollectionsKt.O(list);
            int i11 = 1;
            if (1 <= O6) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((Q0.L) list.get(i11)).x(i10));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i11 == O6) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // Q0.M
    public final int d(Q0.r rVar, List list, int i10) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((Q0.L) list.get(0)).E(i10));
            int O6 = CollectionsKt.O(list);
            int i11 = 1;
            if (1 <= O6) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((Q0.L) list.get(i11)).E(i10));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i11 == O6) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // Q0.M
    public final int e(Q0.r rVar, List list, int i10) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((Q0.L) list.get(0)).b(i10));
            int O6 = CollectionsKt.O(list);
            int i11 = 1;
            if (1 <= O6) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((Q0.L) list.get(i11)).b(i10));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i11 == O6) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        Q0.b0 b0Var;
        int i10;
        Q0.b0 b0Var2;
        int i11;
        int i12;
        int size = list.size();
        Q0.b0[] b0VarArr = new Q0.b0[size];
        List list2 = list;
        int size2 = list2.size();
        long j11 = 0;
        int i13 = 0;
        while (true) {
            b0Var = null;
            i10 = 1;
            if (i13 >= size2) {
                break;
            }
            Q0.L l10 = (Q0.L) list.get(i13);
            Object j12 = l10.j();
            C0051u c0051u = j12 instanceof C0051u ? (C0051u) j12 : null;
            if (c0051u != null && ((Boolean) ((H0) c0051u.f202a).getValue()).booleanValue()) {
                Q0.b0 L10 = l10.L(j10);
                Unit unit = Unit.INSTANCE;
                b0VarArr[i13] = L10;
                j11 = (L10.f12598b & 4294967295L) | (L10.f12597a << 32);
            }
            i13++;
        }
        int size3 = list2.size();
        for (int i14 = 0; i14 < size3; i14++) {
            Q0.L l11 = (Q0.L) list.get(i14);
            if (b0VarArr[i14] == null) {
                b0VarArr[i14] = l11.L(j10);
            }
        }
        if (o3.B()) {
            i11 = (int) (j11 >> 32);
        } else {
            if (size == 0) {
                b0Var2 = null;
            } else {
                b0Var2 = b0VarArr[0];
                int i15 = size - 1;
                if (i15 != 0) {
                    int i16 = b0Var2 != null ? b0Var2.f12597a : 0;
                    if (1 <= i15) {
                        int i17 = 1;
                        while (true) {
                            Q0.b0 b0Var3 = b0VarArr[i17];
                            int i18 = b0Var3 != null ? b0Var3.f12597a : 0;
                            if (i16 < i18) {
                                b0Var2 = b0Var3;
                                i16 = i18;
                            }
                            if (i17 == i15) {
                                break;
                            }
                            i17++;
                        }
                    }
                }
            }
            i11 = b0Var2 != null ? b0Var2.f12597a : 0;
        }
        if (o3.B()) {
            i12 = (int) (j11 & 4294967295L);
        } else {
            if (size != 0) {
                b0Var = b0VarArr[0];
                int i19 = size - 1;
                if (i19 != 0) {
                    int i20 = b0Var != null ? b0Var.f12598b : 0;
                    if (1 <= i19) {
                        while (true) {
                            Q0.b0 b0Var4 = b0VarArr[i10];
                            int i21 = b0Var4 != null ? b0Var4.f12598b : 0;
                            if (i20 < i21) {
                                b0Var = b0Var4;
                                i20 = i21;
                            }
                            if (i10 == i19) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
            i12 = b0Var != null ? b0Var.f12598b : 0;
        }
        if (!o3.B()) {
            ((H0) this.f197a.f221c).setValue(new q1.r((i11 << 32) | (i12 & 4294967295L)));
        }
        return o3.Q(i11, i12, kotlin.collections.t.f50853a, new C0048q(b0VarArr, this, i11, i12));
    }

    @Override // Q0.M
    public final int j(Q0.r rVar, List list, int i10) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((Q0.L) list.get(0)).I(i10));
            int O6 = CollectionsKt.O(list);
            int i11 = 1;
            if (1 <= O6) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((Q0.L) list.get(i11)).I(i10));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i11 == O6) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }
}
