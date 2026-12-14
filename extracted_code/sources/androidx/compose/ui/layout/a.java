package androidx.compose.ui.layout;

import Kj.n;
import Q0.C0717x;
import Q0.L;
import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class a {
    public static final Object a(L l10) {
        Object j10 = l10.j();
        C0717x c0717x = j10 instanceof C0717x ? (C0717x) j10 : null;
        if (c0717x != null) {
            return c0717x.f12700o;
        }
        return null;
    }

    public static final InterfaceC4837r b(n nVar) {
        return new LayoutElement(nVar);
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r, String str) {
        return interfaceC4837r.d(new LayoutIdElement(str));
    }

    public static final InterfaceC4837r d(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new OnGloballyPositionedElement(function1));
    }

    public static final InterfaceC4837r e(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new OnSizeChangedModifier(function1));
    }
}
