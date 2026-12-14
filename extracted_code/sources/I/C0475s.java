package I;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4630b;
import q1.AbstractC4632d;
import q1.C4631c;
import t0.C4827h;

/* renamed from: I.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0475s implements Q0.M, e0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0466i f6890a;

    /* renamed from: b, reason: collision with root package name */
    public final C4827h f6891b;

    public C0475s(InterfaceC0466i interfaceC0466i, C4827h c4827h) {
        this.f6890a = interfaceC0466i;
        this.f6891b = c4827h;
    }

    @Override // I.e0
    public final void a(int i10, Q0.O o3, int[] iArr, int[] iArr2) {
        this.f6890a.b(i10, o3, iArr, iArr2);
    }

    @Override // I.e0
    public final int b(Q0.b0 b0Var) {
        return b0Var.f12597a;
    }

    @Override // Q0.M
    public final int c(Q0.r rVar, List list, int i10) {
        int F5 = rVar.F(this.f6890a.a());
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
            int x10 = l10.x(i10);
            if (f10 == BitmapDescriptorFactory.HUE_RED) {
                i12 += x10;
            } else if (f10 > BitmapDescriptorFactory.HUE_RED) {
                f6 += f10;
                i11 = Math.max(i11, Math.round(x10 / f10));
            }
        }
        return ((list.size() - 1) * F5) + Math.round(i11 * f6) + i12;
    }

    @Override // Q0.M
    public final int d(Q0.r rVar, List list, int i10) {
        int F5 = rVar.F(this.f6890a.a());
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
                int min2 = Math.min(l10.b(Integer.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - min);
                min += min2;
                i11 = Math.max(i11, l10.E(min2));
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
                i11 = Math.max(i11, l11.E(round != Integer.MAX_VALUE ? Math.round(round * f11) : Integer.MAX_VALUE));
            }
        }
        return i11;
    }

    @Override // Q0.M
    public final int e(Q0.r rVar, List list, int i10) {
        int F5 = rVar.F(this.f6890a.a());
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
            int b7 = l10.b(i10);
            if (f10 == BitmapDescriptorFactory.HUE_RED) {
                i12 += b7;
            } else if (f10 > BitmapDescriptorFactory.HUE_RED) {
                f6 += f10;
                i11 = Math.max(i11, Math.round(b7 / f10));
            }
        }
        return ((list.size() - 1) * F5) + Math.round(i11 * f6) + i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0475s)) {
            return false;
        }
        C0475s c0475s = (C0475s) obj;
        return Intrinsics.areEqual(this.f6890a, c0475s.f6890a) && Intrinsics.areEqual(this.f6891b, c0475s.f6891b);
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        return AbstractC0461d.g(this, C4631c.i(j10), C4631c.j(j10), C4631c.g(j10), C4631c.h(j10), o3.F(this.f6890a.a()), o3, list, new Q0.b0[list.size()], 0, list.size(), null, 0);
    }

    @Override // I.e0
    public final long g(int i10, int i11, int i12, boolean z5) {
        return !z5 ? AbstractC4632d.a(0, i12, i10, i11) : AbstractC4630b.h(0, i12, i10, i11);
    }

    @Override // I.e0
    public final int h(Q0.b0 b0Var) {
        return b0Var.f12598b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6891b.f54987a) + (this.f6890a.hashCode() * 31);
    }

    @Override // I.e0
    public final Q0.N i(Q0.b0[] b0VarArr, Q0.O o3, int[] iArr, int i10, int i11, int[] iArr2, int i12, int i13, int i14) {
        return o3.Q(i11, i10, kotlin.collections.t.f50853a, new H9.d(b0VarArr, this, i11, o3, iArr));
    }

    @Override // Q0.M
    public final int j(Q0.r rVar, List list, int i10) {
        int F5 = rVar.F(this.f6890a.a());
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
                int min2 = Math.min(l10.b(Integer.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - min);
                min += min2;
                i11 = Math.max(i11, l10.I(min2));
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
                i11 = Math.max(i11, l11.I(round != Integer.MAX_VALUE ? Math.round(round * f11) : Integer.MAX_VALUE));
            }
        }
        return i11;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f6890a + ", horizontalAlignment=" + this.f6891b + ')';
    }
}
