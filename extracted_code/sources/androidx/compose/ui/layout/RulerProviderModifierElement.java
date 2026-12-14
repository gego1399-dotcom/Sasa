package androidx.compose.ui.layout;

import Q0.RunnableC0711q;
import Q0.f0;
import S0.AbstractC0863d0;
import S0.AbstractC0880o;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Metadata;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/RulerProviderModifierElement;", "LS0/d0;", "LQ0/f0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class RulerProviderModifierElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final RunnableC0711q f20926a;

    public RulerProviderModifierElement(RunnableC0711q runnableC0711q) {
        this.f20926a = runnableC0711q;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        RulerProviderModifierElement rulerProviderModifierElement = obj instanceof RulerProviderModifierElement ? (RulerProviderModifierElement) obj : null;
        return (rulerProviderModifierElement != null ? rulerProviderModifierElement.f20926a : null) == this.f20926a;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new f0(this.f20926a);
    }

    public final int hashCode() {
        return this.f20926a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        f0 f0Var = (f0) abstractC4836q;
        RunnableC0711q runnableC0711q = f0Var.f12613o;
        RunnableC0711q runnableC0711q2 = this.f20926a;
        if (runnableC0711q != runnableC0711q2) {
            f0Var.f12613o = runnableC0711q2;
            LayoutNode.a0(AbstractC0880o.g(f0Var), false, 7);
        }
    }
}
