package Qk;

import ak.InterfaceC1173Q;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0739u extends AbstractC0738t implements InterfaceC0733n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0739u(F lowerBound, F upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.d(lowerBound, "lowerBound");
        Intrinsics.d(upperBound, "upperBound");
    }

    @Override // Qk.e0
    public final e0 B(boolean z5) {
        return C.a(this.f13054b.B(z5), this.f13055c.B(z5));
    }

    @Override // Qk.e0
    public final e0 D(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F type = this.f13054b;
        Intrinsics.d(type, "type");
        F type2 = this.f13055c;
        Intrinsics.d(type2, "type");
        return new C0739u(type, type2);
    }

    @Override // Qk.e0
    public final e0 E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return C.a(this.f13054b.E(newAttributes), this.f13055c.E(newAttributes));
    }

    @Override // Qk.AbstractC0738t
    public final F F() {
        return this.f13054b;
    }

    @Override // Qk.AbstractC0738t
    public final String G(Bk.t tVar, Bk.t tVar2) {
        boolean n = tVar2.f2121d.n();
        F f6 = this.f13055c;
        F f10 = this.f13054b;
        if (!n) {
            return tVar.F(tVar.Y(f10), tVar.Y(f6), Ol.l.D(this));
        }
        return "(" + tVar.Y(f10) + ".." + tVar.Y(f6) + ')';
    }

    @Override // Qk.InterfaceC0733n
    public final e0 n(AbstractC0744z replacement) {
        e0 a2;
        Intrinsics.d(replacement, "replacement");
        e0 A9 = replacement.A();
        if (A9 instanceof AbstractC0738t) {
            a2 = A9;
        } else {
            if (!(A9 instanceof F)) {
                throw new NoWhenBranchMatchedException();
            }
            F f6 = (F) A9;
            a2 = C.a(f6, f6.B(true));
        }
        return AbstractC0722c.h(a2, A9);
    }

    @Override // Qk.InterfaceC0733n
    public final boolean r() {
        F f6 = this.f13054b;
        return (f6.x().j() instanceof InterfaceC1173Q) && Intrinsics.areEqual(f6.x(), this.f13055c.x());
    }

    @Override // Qk.AbstractC0738t
    public final String toString() {
        return "(" + this.f13054b + ".." + this.f13055c + ')';
    }

    @Override // Qk.AbstractC0744z
    /* renamed from: z */
    public final AbstractC0744z D(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F type = this.f13054b;
        Intrinsics.d(type, "type");
        F type2 = this.f13055c;
        Intrinsics.d(type2, "type");
        return new C0739u(type, type2);
    }
}
