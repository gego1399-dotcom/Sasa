package androidx.compose.ui.focus;

import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;
import y0.q;

/* loaded from: classes3.dex */
public abstract class a {
    public static final InterfaceC4837r a(InterfaceC4837r interfaceC4837r, q qVar) {
        return interfaceC4837r.d(new FocusRequesterElement(qVar));
    }

    public static final InterfaceC4837r b(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new FocusChangedElement(function1));
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new FocusEventElement(function1));
    }
}
