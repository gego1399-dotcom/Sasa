package gl;

import V7.C1006k;
import fl.EnumC3320a;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: gl.E, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC3418E {
    static {
        il.h.i("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);
    }

    public static final hl.k a(InterfaceC3447i interfaceC3447i, Function2 function2) {
        return c(interfaceC3447i, new C1006k(function2, (Continuation) null));
    }

    public static final hl.l b(InterfaceC3447i... interfaceC3447iArr) {
        return new hl.l(ArraysKt.n(interfaceC3447iArr), Aj.l.f841a, -2, EnumC3320a.f44789a);
    }

    public static final hl.k c(InterfaceC3447i interfaceC3447i, Kj.n nVar) {
        return new hl.k(nVar, interfaceC3447i, Aj.l.f841a, -2, EnumC3320a.f44789a);
    }
}
