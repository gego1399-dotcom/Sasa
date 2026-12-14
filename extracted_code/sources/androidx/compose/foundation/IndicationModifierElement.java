package androidx.compose.foundation;

import D.a0;
import D.b0;
import G.j;
import S0.AbstractC0863d0;
import S0.InterfaceC0879n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/IndicationModifierElement;", "LS0/d0;", "LD/a0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class IndicationModifierElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final j f20680a;

    /* renamed from: b, reason: collision with root package name */
    public final b0 f20681b;

    public IndicationModifierElement(j jVar, b0 b0Var) {
        this.f20680a = jVar;
        this.f20681b = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return Intrinsics.areEqual(this.f20680a, indicationModifierElement.f20680a) && Intrinsics.areEqual(this.f20681b, indicationModifierElement.f20681b);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        InterfaceC0879n b7 = this.f20681b.b(this.f20680a);
        a0 a0Var = new a0();
        a0Var.f2877q = b7;
        a0Var.K0(b7);
        return a0Var;
    }

    public final int hashCode() {
        return this.f20681b.hashCode() + (this.f20680a.hashCode() * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        a0 a0Var = (a0) abstractC4836q;
        InterfaceC0879n b7 = this.f20681b.b(this.f20680a);
        a0Var.L0(a0Var.f2877q);
        a0Var.f2877q = b7;
        a0Var.K0(b7);
    }
}
