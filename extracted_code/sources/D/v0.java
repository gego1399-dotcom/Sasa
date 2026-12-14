package D;

import F.EnumC0338i0;
import S0.D0;
import a1.C1109i;
import a1.InterfaceC1098A;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import nf.C4430a;
import q1.C4631c;
import r0.AbstractC4681f;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class v0 extends AbstractC4836q implements S0.C, D0 {

    /* renamed from: o, reason: collision with root package name */
    public x0 f3016o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f3017p;

    @Override // S0.C
    public final int C(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        if (this.f3017p) {
            i10 = Integer.MAX_VALUE;
        }
        return l10.E(i10);
    }

    @Override // S0.C
    public final int W(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        if (!this.f3017p) {
            i10 = Integer.MAX_VALUE;
        }
        return l10.b(i10);
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        Cm.l.r(j10, this.f3017p ? EnumC0338i0.f4684a : EnumC0338i0.f4685b);
        Q0.b0 L10 = l10.L(C4631c.a(j10, 0, this.f3017p ? C4631c.h(j10) : Integer.MAX_VALUE, 0, this.f3017p ? Integer.MAX_VALUE : C4631c.g(j10), 5));
        int i10 = L10.f12597a;
        int h6 = C4631c.h(j10);
        if (i10 > h6) {
            i10 = h6;
        }
        int i11 = L10.f12598b;
        int g8 = C4631c.g(j10);
        if (i11 > g8) {
            i11 = g8;
        }
        int i12 = L10.f12598b - i11;
        int i13 = L10.f12597a - i10;
        if (!this.f3017p) {
            i12 = i13;
        }
        x0 x0Var = this.f3016o;
        x0Var.f3028d.g(i12);
        AbstractC4681f j11 = C4430a.j();
        Function1 e10 = j11 != null ? j11.e() : null;
        AbstractC4681f n = C4430a.n(j11);
        try {
            if (x0Var.f() > i12) {
                x0Var.f3025a.g(i12);
            }
            Unit unit = Unit.INSTANCE;
            C4430a.r(j11, n, e10);
            this.f3016o.f3026b.g(this.f3017p ? i11 : i10);
            return o3.Q(i10, i11, kotlin.collections.t.f50853a, new t0(this, i12, L10, 0));
        } catch (Throwable th2) {
            C4430a.r(j11, n, e10);
            throw th2;
        }
    }

    @Override // S0.C
    public final int e0(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        if (!this.f3017p) {
            i10 = Integer.MAX_VALUE;
        }
        return l10.x(i10);
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        a1.x.d(interfaceC1098A);
        final int i10 = 0;
        final int i11 = 1;
        C1109i c1109i = new C1109i(new Function0(this) { // from class: D.u0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ v0 f3013b;

            {
                this.f3013b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int f6;
                switch (i10) {
                    case 0:
                        f6 = this.f3013b.f3016o.f();
                        break;
                    default:
                        f6 = this.f3013b.f3016o.f3028d.e();
                        break;
                }
                return Float.valueOf(f6);
            }
        }, new Function0(this) { // from class: D.u0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ v0 f3013b;

            {
                this.f3013b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int f6;
                switch (i11) {
                    case 0:
                        f6 = this.f3013b.f3016o.f();
                        break;
                    default:
                        f6 = this.f3013b.f3016o.f3028d.e();
                        break;
                }
                return Float.valueOf(f6);
            }
        });
        if (this.f3017p) {
            a1.z zVar = a1.v.u;
            Rj.x xVar = a1.x.f19737a[12];
            zVar.a(interfaceC1098A, c1109i);
        } else {
            a1.z zVar2 = a1.v.f19729t;
            Rj.x xVar2 = a1.x.f19737a[11];
            zVar2.a(interfaceC1098A, c1109i);
        }
    }

    @Override // S0.C
    public final int r(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        if (this.f3017p) {
            i10 = Integer.MAX_VALUE;
        }
        return l10.I(i10);
    }
}
