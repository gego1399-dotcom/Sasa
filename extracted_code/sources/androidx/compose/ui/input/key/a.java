package androidx.compose.ui.input.key;

import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class a {
    public static final InterfaceC4837r a(Function1 function1) {
        return new KeyInputElement(function1, null);
    }

    public static final InterfaceC4837r b(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new KeyInputElement(null, function1));
    }
}
