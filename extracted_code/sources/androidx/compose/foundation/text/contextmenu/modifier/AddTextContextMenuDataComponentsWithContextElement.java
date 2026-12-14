package androidx.compose.foundation.text.contextmenu.modifier;

import Aj.b;
import B9.e;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/AddTextContextMenuDataComponentsWithContextElement;", "LS0/d0;", "LV/b;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class AddTextContextMenuDataComponentsWithContextElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final b f20795a;

    public AddTextContextMenuDataComponentsWithContextElement(b bVar) {
        this.f20795a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AddTextContextMenuDataComponentsWithContextElement) {
            return this.f20795a == ((AddTextContextMenuDataComponentsWithContextElement) obj).f20795a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        V.b bVar = new V.b();
        bVar.f16415q = this.f20795a;
        e eVar = new e(23, bVar);
        V.a aVar = new V.a();
        aVar.f16414o = eVar;
        bVar.K0(aVar);
        return bVar;
    }

    public final int hashCode() {
        return this.f20795a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((V.b) abstractC4836q).f16415q = this.f20795a;
    }
}
