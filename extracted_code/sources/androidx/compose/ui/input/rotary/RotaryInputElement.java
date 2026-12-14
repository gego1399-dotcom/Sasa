package androidx.compose.ui.input.rotary;

import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputElement;", "LS0/d0;", "LO0/a;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class RotaryInputElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f20921a;

    public RotaryInputElement(Function1 function1) {
        this.f20921a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RotaryInputElement) {
            return this.f20921a == ((RotaryInputElement) obj).f20921a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        O0.a aVar = new O0.a();
        aVar.f11001o = this.f20921a;
        return aVar;
    }

    public final int hashCode() {
        Function1 function1 = this.f20921a;
        return (function1 != null ? function1.hashCode() : 0) * 31;
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((O0.a) abstractC4836q).f11001o = this.f20921a;
    }
}
