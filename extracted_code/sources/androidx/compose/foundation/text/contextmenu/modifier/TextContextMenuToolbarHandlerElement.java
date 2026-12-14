package androidx.compose.foundation.text.contextmenu.modifier;

import P.D;
import P2.u;
import S0.AbstractC0863d0;
import V.f;
import a0.C1058L;
import a0.C1059M;
import kotlin.Metadata;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerElement;", "LS0/d0;", "LV/f;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class TextContextMenuToolbarHandlerElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final u f20797a;

    /* renamed from: b, reason: collision with root package name */
    public final C1058L f20798b;

    /* renamed from: c, reason: collision with root package name */
    public final C1059M f20799c;

    /* renamed from: d, reason: collision with root package name */
    public final D f20800d;

    public TextContextMenuToolbarHandlerElement(u uVar, C1058L c1058l, C1059M c1059m, D d7) {
        this.f20797a = uVar;
        this.f20798b = c1058l;
        this.f20799c = c1059m;
        this.f20800d = d7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextContextMenuToolbarHandlerElement)) {
            return false;
        }
        TextContextMenuToolbarHandlerElement textContextMenuToolbarHandlerElement = (TextContextMenuToolbarHandlerElement) obj;
        return this.f20797a == textContextMenuToolbarHandlerElement.f20797a && this.f20798b == textContextMenuToolbarHandlerElement.f20798b && this.f20799c == textContextMenuToolbarHandlerElement.f20799c && this.f20800d == textContextMenuToolbarHandlerElement.f20800d;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new f(this.f20797a, this.f20798b, this.f20799c, this.f20800d);
    }

    public final int hashCode() {
        return this.f20800d.hashCode() + ((this.f20799c.hashCode() + ((this.f20798b.hashCode() + (this.f20797a.hashCode() * 31)) * 31)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        f fVar = (f) abstractC4836q;
        fVar.f16421q.f12196b = null;
        u uVar = this.f20797a;
        fVar.f16421q = uVar;
        uVar.f12196b = fVar;
        fVar.f16422r = this.f20798b;
        fVar.f16423s = this.f20799c;
        fVar.f16424t = this.f20800d;
    }
}
