package androidx.compose.foundation.layout;

import F.Z;
import I.b0;
import I.d0;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesElement;", "LS0/d0;", "LI/d0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class PaddingValuesElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final b0 f20727a;

    public PaddingValuesElement(b0 b0Var, Z z5) {
        this.f20727a = b0Var;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return Intrinsics.areEqual(this.f20727a, paddingValuesElement.f20727a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        d0 d0Var = new d0();
        d0Var.f6806o = this.f20727a;
        return d0Var;
    }

    public final int hashCode() {
        return this.f20727a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((d0) abstractC4836q).f6806o = this.f20727a;
    }
}
