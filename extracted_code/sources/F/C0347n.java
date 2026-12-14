package F;

import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: F.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0347n implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f4707a;

    /* renamed from: b, reason: collision with root package name */
    public final C0345m f4708b = new C0345m(this);

    /* renamed from: c, reason: collision with root package name */
    public final D.j0 f4709c = new D.j0();

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3475b0 f4710d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3475b0 f4711e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3475b0 f4712f;

    public C0347n(Function1 function1) {
        this.f4707a = function1;
        Boolean bool = Boolean.FALSE;
        this.f4710d = androidx.compose.runtime.d.j(bool);
        this.f4711e = androidx.compose.runtime.d.j(bool);
        this.f4712f = androidx.compose.runtime.d.j(bool);
    }

    @Override // F.z0
    public final Object a(D.f0 f0Var, Function2 function2, Cj.c cVar) {
        Object k10 = dl.J.k(new A.F(this, f0Var, function2, null, 5), cVar);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    @Override // F.z0
    public final boolean b() {
        return ((Boolean) ((h0.H0) this.f4710d).getValue()).booleanValue();
    }

    @Override // F.z0
    public final float e(float f6) {
        return ((Number) this.f4707a.invoke(Float.valueOf(f6))).floatValue();
    }
}
