package androidx.compose.ui.input.pointer;

import A.B;
import M0.C0582a;
import M0.H;
import P.W;
import S0.AbstractC0863d0;
import S0.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/StylusHoverIconModifierElement;", "LS0/d0;", "LM0/H;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StylusHoverIconModifierElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final r f20917a;

    public StylusHoverIconModifierElement(r rVar) {
        this.f20917a = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StylusHoverIconModifierElement)) {
            return false;
        }
        StylusHoverIconModifierElement stylusHoverIconModifierElement = (StylusHoverIconModifierElement) obj;
        C0582a c0582a = W.f11742b;
        return Intrinsics.areEqual(c0582a, c0582a) && Intrinsics.areEqual(this.f20917a, stylusHoverIconModifierElement.f20917a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new H(W.f11742b, this.f20917a);
    }

    public final int hashCode() {
        int h6 = B.h(1022 * 31, 31, false);
        r rVar = this.f20917a;
        return h6 + (rVar != null ? rVar.hashCode() : 0);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        H h6 = (H) abstractC4836q;
        C0582a c0582a = W.f11742b;
        if (!Intrinsics.areEqual(h6.f9993p, c0582a)) {
            h6.f9993p = c0582a;
            if (h6.f9994q) {
                h6.M0();
            }
        }
        h6.f9992o = this.f20917a;
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + W.f11742b + ", overrideDescendants=false, touchBoundsExpansion=" + this.f20917a + ')';
    }
}
