package I;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4630b;
import q1.AbstractC4632d;
import q1.C4631c;
import t0.C4828i;

/* loaded from: classes3.dex */
public final class i0 implements Q0.M, e0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0464g f6823a;

    /* renamed from: b, reason: collision with root package name */
    public final C4828i f6824b;

    public i0(InterfaceC0464g interfaceC0464g, C4828i c4828i) {
        this.f6823a = interfaceC0464g;
        this.f6824b = c4828i;
    }

    @Override // I.e0
    public final void a(int i10, Q0.O o3, int[] iArr, int[] iArr2) {
        this.f6823a.c(o3, i10, iArr, o3.getLayoutDirection(), iArr2);
    }

    @Override // I.e0
    public final int b(Q0.b0 b0Var) {
        return b0Var.f12598b;
    }

    @Override // Q0.M
    public final int c(Q0.r rVar, List list, int i10) {
        int F5 = rVar.F(this.f6823a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * F5, i10);
        List list2 = list;
        int size = list2.size();
        int i11 = 0;
        float f6 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            Q0.L l10 = (Q0.L) list.get(i12);
            float f10 = AbstractC0461d.f(AbstractC0461d.e(l10));
            if (f10 == BitmapDescriptorFactory.HUE_RED) {
                int min2 = Math.min(l10.I(Integer.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - min);
                min += min2;
                i11 = Math.max(i11, l10.x(min2));
            } else if (f10 > BitmapDescriptorFactory.HUE_RED) {
                f6 += f10;
            }
        }
        int round = f6 == BitmapDescriptorFactory.HUE_RED ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - min, 0) / f6);
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Q0.L l11 = (Q0.L) list.get(i13);
            float f11 = AbstractC0461d.f(AbstractC0461d.e(l11));
            if (f11 > BitmapDescriptorFactory.HUE_RED) {
                i11 = Math.max(i11, l11.x(round != Integer.MAX_VALUE ? Math.round(round * f11) : Integer.MAX_VALUE));
            }
        }
        return i11;
    }

    @Override // Q0.M
    public final int d(Q0.r rVar, List list, int i10) {
        int F5 = rVar.F(this.f6823a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        float f6 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            Q0.L l10 = (Q0.L) list.get(i13);
            float f10 = AbstractC0461d.f(AbstractC0461d.e(l10));
            int E10 = l10.E(i10);
            if (f10 == BitmapDescriptorFactory.HUE_RED) {
                i12 += E10;
            } else if (f10 > BitmapDescriptorFactory.HUE_RED) {
                f6 += f10;
                i11 = Math.max(i11, Math.round(E10 / f10));
            }
        }
        return ((list.size() - 1) * F5) + Math.round(i11 * f6) + i12;
    }

    @Override // Q0.M
    public final int e(Q0.r rVar, List list, int i10) {
        int F5 = rVar.F(this.f6823a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * F5, i10);
        List list2 = list;
        int size = list2.size();
        int i11 = 0;
        float f6 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            Q0.L l10 = (Q0.L) list.get(i12);
            float f10 = AbstractC0461d.f(AbstractC0461d.e(l10));
            if (f10 == BitmapDescriptorFactory.HUE_RED) {
                int min2 = Math.min(l10.I(Integer.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - min);
                min += min2;
                i11 = Math.max(i11, l10.b(min2));
            } else if (f10 > BitmapDescriptorFactory.HUE_RED) {
                f6 += f10;
            }
        }
        int round = f6 == BitmapDescriptorFactory.HUE_RED ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - min, 0) / f6);
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Q0.L l11 = (Q0.L) list.get(i13);
            float f11 = AbstractC0461d.f(AbstractC0461d.e(l11));
            if (f11 > BitmapDescriptorFactory.HUE_RED) {
                i11 = Math.max(i11, l11.b(round != Integer.MAX_VALUE ? Math.round(round * f11) : Integer.MAX_VALUE));
            }
        }
        return i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.areEqual(this.f6823a, i0Var.f6823a) && Intrinsics.areEqual(this.f6824b, i0Var.f6824b);
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        return AbstractC0461d.g(this, C4631c.j(j10), C4631c.i(j10), C4631c.h(j10), C4631c.g(j10), o3.F(this.f6823a.a()), o3, list, new Q0.b0[list.size()], 0, list.size(), null, 0);
    }

    @Override // I.e0
    public final long g(int i10, int i11, int i12, boolean z5) {
        return !z5 ? AbstractC4632d.a(i10, i11, 0, i12) : AbstractC4630b.i(i10, i11, 0, i12);
    }

    @Override // I.e0
    public final int h(Q0.b0 b0Var) {
        return b0Var.f12597a;
    }

    public final int hashCode() {
        return this.f6824b.hashCode() + (this.f6823a.hashCode() * 31);
    }

    @Override // I.e0
    public final Q0.N i(Q0.b0[] b0VarArr, Q0.O o3, int[] iArr, int i10, int i11, int[] iArr2, int i12, int i13, int i14) {
        return o3.Q(i10, i11, kotlin.collections.t.f50853a, new h0(b0VarArr, this, i11, iArr, 0));
    }

    @Override // Q0.M
    public final int j(Q0.r rVar, List list, int i10) {
        int F5 = rVar.F(this.f6823a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        float f6 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            Q0.L l10 = (Q0.L) list.get(i13);
            float f10 = AbstractC0461d.f(AbstractC0461d.e(l10));
            int I10 = l10.I(i10);
            if (f10 == BitmapDescriptorFactory.HUE_RED) {
                i12 += I10;
            } else if (f10 > BitmapDescriptorFactory.HUE_RED) {
                f6 += f10;
                i11 = Math.max(i11, Math.round(I10 / f10));
            }
        }
        return ((list.size() - 1) * F5) + Math.round(i11 * f6) + i12;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f6823a + ", verticalAlignment=" + this.f6824b + ')';
    }
}
