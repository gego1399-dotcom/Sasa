package androidx.compose.ui.draw;

import A0.C0070n;
import kotlin.jvm.functions.Function1;
import t0.C4822c;
import t0.C4829j;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class a {
    public static final InterfaceC4837r a(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new DrawBehindElement(function1));
    }

    public static final InterfaceC4837r b(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new DrawWithCacheElement(function1));
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new DrawWithContentElement(function1));
    }

    public static InterfaceC4837r d(InterfaceC4837r interfaceC4837r, F0.a aVar, float f6, C0070n c0070n, int i10) {
        C4829j c4829j = C4822c.f54975e;
        if ((i10 & 16) != 0) {
            f6 = 1.0f;
        }
        return interfaceC4837r.d(new PainterElement(aVar, c4829j, f6, c0070n));
    }
}
