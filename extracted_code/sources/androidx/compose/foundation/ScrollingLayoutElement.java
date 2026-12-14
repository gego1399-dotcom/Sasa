package androidx.compose.foundation;

import A.B;
import D.v0;
import D.x0;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ScrollingLayoutElement;", "LS0/d0;", "LD/v0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ScrollingLayoutElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f20692a;

    public ScrollingLayoutElement(x0 x0Var) {
        this.f20692a = x0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ScrollingLayoutElement) {
            return Intrinsics.areEqual(this.f20692a, ((ScrollingLayoutElement) obj).f20692a);
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        v0 v0Var = new v0();
        v0Var.f3016o = this.f20692a;
        v0Var.f3017p = true;
        return v0Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + B.h(this.f20692a.hashCode() * 31, 31, false);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        v0 v0Var = (v0) abstractC4836q;
        v0Var.f3016o = this.f20692a;
        v0Var.f3017p = true;
    }
}
