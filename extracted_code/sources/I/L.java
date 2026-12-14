package I;

import A.AbstractC0032a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4630b;
import q1.AbstractC4632d;
import y.C5268k;

/* loaded from: classes3.dex */
public final class L implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0464g f6745a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0466i f6746b;

    /* renamed from: c, reason: collision with root package name */
    public final float f6747c;

    /* renamed from: d, reason: collision with root package name */
    public final C0479w f6748d;

    /* renamed from: e, reason: collision with root package name */
    public final float f6749e;

    /* renamed from: f, reason: collision with root package name */
    public final J f6750f;

    public L(InterfaceC0464g interfaceC0464g, InterfaceC0466i interfaceC0466i, float f6, C0479w c0479w, float f10, J j10) {
        this.f6745a = interfaceC0464g;
        this.f6746b = interfaceC0466i;
        this.f6747c = f6;
        this.f6748d = c0479w;
        this.f6749e = f10;
        this.f6750f = j10;
    }

    public static int c(List list, int i10, int i11, int i12, J j10) {
        boolean z5;
        boolean z6;
        long a2 = C5268k.a(0, 0);
        if (!list.isEmpty()) {
            int i13 = Integer.MAX_VALUE;
            com.google.android.gms.internal.measurement.P p10 = new com.google.android.gms.internal.measurement.P(j10, AbstractC4632d.a(0, i10, 0, Integer.MAX_VALUE), i11, i12);
            Q0.L l10 = (Q0.L) CollectionsKt.P(0, list);
            int x10 = l10 != null ? l10.x(i10) : 0;
            int E10 = l10 != null ? l10.E(x10) : 0;
            boolean z10 = true;
            if (list.size() > 1) {
                z5 = true;
            } else {
                z5 = true;
                z10 = false;
            }
            int i14 = 0;
            if (p10.b(z10, 0, C5268k.a(i10, Integer.MAX_VALUE), l10 == null ? null : new C5268k(C5268k.a(E10, x10)), 0, 0, 0, false, false).f6713b) {
                j10.getClass();
                H h6 = H.f6731a;
                a2 = a2;
            } else {
                int size = list.size();
                int i15 = i10;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                while (true) {
                    if (i18 >= size) {
                        break;
                    }
                    int i21 = i15 - E10;
                    int i22 = i18 + 1;
                    int max = Math.max(i17, x10);
                    Q0.L l11 = (Q0.L) CollectionsKt.P(i22, list);
                    x10 = l11 != null ? l11.x(i10) : 0;
                    int E11 = l11 != null ? l11.E(x10) + i11 : 0;
                    if (i18 + 2 < list.size()) {
                        i18 = i22;
                        z6 = z5;
                    } else {
                        i18 = i22;
                        z6 = false;
                    }
                    int i23 = i18 - i20;
                    int i24 = i16;
                    int i25 = E11;
                    C b7 = p10.b(z6, i23, C5268k.a(i21, i13), l11 == null ? null : new C5268k(C5268k.a(E11, x10)), i24, i14, max, false, false);
                    if (b7.f6712a) {
                        int i26 = max + i12 + i14;
                        p10.a(b7, l11 != null, i24, i26, i21, i23);
                        int i27 = i25 - i11;
                        i16 = i24 + 1;
                        if (b7.f6713b) {
                            i19 = i18;
                            i14 = i26;
                            break;
                        }
                        i15 = i10;
                        i20 = i18;
                        E10 = i27;
                        i14 = i26;
                        i17 = 0;
                    } else {
                        E10 = i25;
                        i15 = i21;
                        i16 = i24;
                        i17 = max;
                    }
                    i19 = i18;
                    i13 = Integer.MAX_VALUE;
                    z5 = true;
                }
                a2 = C5268k.a(i14 - i12, i19);
            }
        }
        return (int) (a2 >> 32);
    }

    @Override // I.e0
    public final void a(int i10, Q0.O o3, int[] iArr, int[] iArr2) {
        this.f6745a.c(o3, i10, iArr, o3.getLayoutDirection(), iArr2);
    }

    @Override // I.e0
    public final int b(Q0.b0 b0Var) {
        return b0Var.W();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l10 = (L) obj;
        return Intrinsics.areEqual(this.f6745a, l10.f6745a) && Intrinsics.areEqual(this.f6746b, l10.f6746b) && q1.i.a(this.f6747c, l10.f6747c) && Intrinsics.areEqual(this.f6748d, l10.f6748d) && q1.i.a(this.f6749e, l10.f6749e) && Intrinsics.areEqual(this.f6750f, l10.f6750f);
    }

    @Override // I.e0
    public final long g(int i10, int i11, int i12, boolean z5) {
        i0 i0Var = g0.f6813a;
        return !z5 ? AbstractC4632d.a(i10, i11, 0, i12) : AbstractC4630b.i(i10, i11, 0, i12);
    }

    @Override // I.e0
    public final int h(Q0.b0 b0Var) {
        return b0Var.X();
    }

    public final int hashCode() {
        return this.f6750f.hashCode() + A.B.e(Integer.MAX_VALUE, A.B.e(Integer.MAX_VALUE, AbstractC0032a.c(this.f6749e, AbstractC0032a.c(-1.0f, AbstractC0032a.c(this.f6747c, (this.f6746b.hashCode() + ((this.f6745a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    @Override // I.e0
    public final Q0.N i(final Q0.b0[] b0VarArr, Q0.O o3, final int[] iArr, int i10, final int i11, final int[] iArr2, final int i12, final int i13, final int i14) {
        final q1.t tVar = q1.t.f54259a;
        return o3.Q(i10, i11, kotlin.collections.t.f50853a, new Function1() { // from class: I.K
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AbstractC0461d abstractC0461d;
                Q0.a0 a0Var = (Q0.a0) obj;
                int[] iArr3 = iArr2;
                int i15 = iArr3 != null ? iArr3[i12] : 0;
                int i16 = i13;
                for (int i17 = i16; i17 < i14; i17++) {
                    Q0.b0 b0Var = b0VarArr[i17];
                    Intrinsics.checkNotNull(b0Var);
                    Object j10 = b0Var.j();
                    f0 f0Var = j10 instanceof f0 ? (f0) j10 : null;
                    if (f0Var == null || (abstractC0461d = f0Var.f6812c) == null) {
                        abstractC0461d = this.f6748d;
                    }
                    Q0.a0.f(a0Var, b0Var, iArr[i17 - i16], abstractC0461d.b(i11 - b0Var.W(), tVar) + i15);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f6745a + ", verticalArrangement=" + this.f6746b + ", mainAxisSpacing=" + ((Object) q1.i.b(this.f6747c)) + ", crossAxisAlignment=" + this.f6748d + ", crossAxisArrangementSpacing=" + ((Object) q1.i.b(this.f6749e)) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f6750f + ')';
    }
}
