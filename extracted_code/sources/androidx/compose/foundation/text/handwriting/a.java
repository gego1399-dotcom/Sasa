package androidx.compose.foundation.text.handwriting;

import S0.r;
import X.c;
import androidx.compose.ui.input.pointer.StylusHoverIconModifierElement;
import kotlin.jvm.functions.Function0;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final r f20802a;

    static {
        float f6 = 40;
        float f10 = 10;
        f20802a = new r(f10, f6, f10, f6);
    }

    public static final InterfaceC4837r a(boolean z5, boolean z6, Function0 function0) {
        InterfaceC4837r interfaceC4837r = C4834o.f54997a;
        if (!z5 || !c.f18150a) {
            return interfaceC4837r;
        }
        if (z6) {
            interfaceC4837r = new StylusHoverIconModifierElement(f20802a);
        }
        return interfaceC4837r.d(new StylusHandwritingElement(function0));
    }
}
