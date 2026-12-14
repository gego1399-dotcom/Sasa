package androidx.compose.ui.input.pointer;

import M0.C0582a;
import M0.r;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "LS0/d0;", "LM0/r;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PointerHoverIconModifierElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0582a f20916a;

    public PointerHoverIconModifierElement(C0582a c0582a) {
        this.f20916a = c0582a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PointerHoverIconModifierElement) && Intrinsics.areEqual(this.f20916a, ((PointerHoverIconModifierElement) obj).f20916a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new r(this.f20916a, null);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f20916a.f9973b * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        r rVar = (r) abstractC4836q;
        C0582a c0582a = rVar.f9993p;
        C0582a c0582a2 = this.f20916a;
        if (Intrinsics.areEqual(c0582a, c0582a2)) {
            return;
        }
        rVar.f9993p = c0582a2;
        if (rVar.f9994q) {
            rVar.M0();
        }
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f20916a + ", overrideDescendants=false)";
    }
}
