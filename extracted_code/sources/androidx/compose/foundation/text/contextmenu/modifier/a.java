package androidx.compose.foundation.text.contextmenu.modifier;

import Aj.b;
import P.D;
import P2.u;
import a0.C1058L;
import a0.C1059M;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class a {
    public static final InterfaceC4837r a(InterfaceC4837r interfaceC4837r, b bVar) {
        return interfaceC4837r.d(new AddTextContextMenuDataComponentsWithContextElement(bVar));
    }

    public static final InterfaceC4837r b(C1058L c1058l) {
        return new TextContextMenuGestureElement(c1058l);
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r, u uVar, C1058L c1058l, C1059M c1059m, D d7) {
        return interfaceC4837r.d(new TextContextMenuToolbarHandlerElement(uVar, c1058l, c1059m, d7));
    }
}
