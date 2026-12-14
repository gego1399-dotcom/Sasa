package androidx.compose.foundation.selection;

import D.X;
import D.b0;
import T0.G0;
import a1.C1108h;
import c1.EnumC1547a;
import kotlin.jvm.functions.Function0;
import t0.AbstractC4820a;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class b {
    public static final InterfaceC4837r a(X x10, C1108h c1108h, Function0 function0, boolean z5, boolean z6) {
        if (x10 instanceof b0) {
            return new SelectableElement(z5, null, (b0) x10, z6, c1108h, function0);
        }
        if (x10 == null) {
            return new SelectableElement(z5, null, null, z6, c1108h, function0);
        }
        a aVar = new a(x10, c1108h, function0, z5, z6);
        return AbstractC4820a.a(C4834o.f54997a, G0.f15252a, aVar);
    }

    public static final InterfaceC4837r b(X x10, C1108h c1108h, EnumC1547a enumC1547a, Function0 function0, boolean z5) {
        if (x10 instanceof b0) {
            return new TriStateToggleableElement(enumC1547a, null, (b0) x10, z5, c1108h, function0);
        }
        if (x10 == null) {
            return new TriStateToggleableElement(enumC1547a, null, null, z5, c1108h, function0);
        }
        c cVar = new c(x10, c1108h, enumC1547a, function0, z5);
        return AbstractC4820a.a(C4834o.f54997a, G0.f15252a, cVar);
    }
}
