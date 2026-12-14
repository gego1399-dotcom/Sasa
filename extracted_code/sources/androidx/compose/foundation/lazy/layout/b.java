package androidx.compose.foundation.lazy.layout;

import F.C0321a;
import F.EnumC0338i0;
import K.f;
import K.h;
import L.C0564g;
import Rj.s;
import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class b {
    public static final InterfaceC4837r b(f fVar, C0321a c0321a, EnumC0338i0 enumC0338i0) {
        return new LazyLayoutBeyondBoundsModifierElement(fVar, c0321a, enumC0338i0);
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r, s sVar, K.e eVar, EnumC0338i0 enumC0338i0, boolean z5) {
        return interfaceC4837r.d(new LazyLayoutSemanticsModifier(sVar, eVar, enumC0338i0, z5));
    }

    public Object a(int i10) {
        Object invoke;
        C0564g h6 = ((h) this).f8679a.h(i10);
        int i11 = i10 - h6.f9464a;
        Function1 function1 = (Function1) h6.f9466c.f56857c;
        return (function1 == null || (invoke = function1.invoke(Integer.valueOf(i11))) == null) ? new DefaultLazyKey(i10) : invoke;
    }
}
