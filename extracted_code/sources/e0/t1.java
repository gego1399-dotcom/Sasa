package e0;

import f0.C3245m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f43755a;

    /* renamed from: b, reason: collision with root package name */
    public final C3245m f43756b;

    public t1(boolean z5, InterfaceC4633e interfaceC4633e, u1 u1Var, Function1 function1) {
        this.f43755a = z5;
        if (z5 && u1Var == u1.f43766c) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        this.f43756b = new C3245m(u1Var, new com.shakebugs.shake.internal.D(21, interfaceC4633e), new Uj.o0(11, interfaceC4633e), s1.f43748b, function1);
    }

    public static Object a(t1 t1Var, u1 u1Var, Cj.i iVar) {
        C3245m c3245m = t1Var.f43756b;
        Object b7 = androidx.compose.material3.internal.d.b(c3245m, u1Var, c3245m.f44368k.e(), iVar);
        return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
    }

    public final Object b(Cj.i iVar) {
        Object a2 = a(this, u1.f43764a, iVar);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }

    public final boolean c() {
        return ((h0.H0) this.f43756b.f44364g).getValue() != u1.f43764a;
    }

    public final Object d(Cj.i iVar) {
        if (this.f43755a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object a2 = a(this, u1.f43766c, iVar);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }
}
