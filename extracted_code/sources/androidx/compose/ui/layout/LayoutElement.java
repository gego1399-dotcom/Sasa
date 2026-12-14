package androidx.compose.ui.layout;

import Kj.n;
import Q0.C0719z;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutElement;", "LS0/d0;", "LQ0/z;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class LayoutElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final n f20922a;

    public LayoutElement(n nVar) {
        this.f20922a = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LayoutElement) {
            return this.f20922a == ((LayoutElement) obj).f20922a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        C0719z c0719z = new C0719z();
        c0719z.f12701o = this.f20922a;
        return c0719z;
    }

    public final int hashCode() {
        return this.f20922a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((C0719z) abstractC4836q).f12701o = this.f20922a;
    }
}
