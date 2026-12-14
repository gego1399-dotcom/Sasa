package androidx.compose.ui.input.key;

import K0.e;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/key/KeyInputElement;", "LS0/d0;", "LK0/e;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class KeyInputElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f20912a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f20913b;

    public KeyInputElement(Function1 function1, Function1 function12) {
        this.f20912a = function1;
        this.f20913b = function12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return this.f20912a == keyInputElement.f20912a && this.f20913b == keyInputElement.f20913b;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        e eVar = new e();
        eVar.f8788o = this.f20912a;
        eVar.f8789p = this.f20913b;
        return eVar;
    }

    public final int hashCode() {
        Function1 function1 = this.f20912a;
        int hashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function12 = this.f20913b;
        return hashCode + (function12 != null ? function12.hashCode() : 0);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        e eVar = (e) abstractC4836q;
        eVar.f8788o = this.f20912a;
        eVar.f8789p = this.f20913b;
    }
}
