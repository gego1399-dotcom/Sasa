package androidx.compose.foundation.text.contextmenu.modifier;

import S0.AbstractC0863d0;
import V.e;
import a0.C1058L;
import kotlin.Metadata;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureElement;", "LS0/d0;", "LV/e;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class TextContextMenuGestureElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1058L f20796a;

    public TextContextMenuGestureElement(C1058L c1058l) {
        this.f20796a = c1058l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextContextMenuGestureElement) {
            return this.f20796a == ((TextContextMenuGestureElement) obj).f20796a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new e(this.f20796a);
    }

    public final int hashCode() {
        return this.f20796a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((e) abstractC4836q).f16419q = this.f20796a;
    }
}
