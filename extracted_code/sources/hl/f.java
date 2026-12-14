package hl;

import com.shakebugs.shake.internal.V;
import dl.AbstractC3024A;
import fl.EnumC3320a;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class f extends e {

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3447i f46447d;

    public f(InterfaceC3447i interfaceC3447i, Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        super(kVar, i10, enumC3320a);
        this.f46447d = interfaceC3447i;
    }

    @Override // hl.e, gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        Object O6;
        if (this.f46445b == -3) {
            Aj.k context = continuation.getContext();
            Boolean bool = Boolean.FALSE;
            Aj.h hVar = new Aj.h(1);
            Aj.k kVar = this.f46444a;
            Aj.k plus = !((Boolean) kVar.fold(bool, hVar)).booleanValue() ? context.plus(kVar) : AbstractC3024A.a(context, kVar, false);
            if (Intrinsics.areEqual(plus, context)) {
                Object h6 = h(interfaceC3448j, continuation);
                return h6 == Bj.h.getCOROUTINE_SUSPENDED() ? h6 : Unit.INSTANCE;
            }
            Aj.f fVar = Aj.f.f839a;
            if (Intrinsics.areEqual(plus.get(fVar), context.get(fVar))) {
                O6 = Ol.d.O(plus, Ol.d.j(interfaceC3448j, continuation.getContext()), il.h.k(plus), new V(this, (Continuation) null, 11), continuation);
                return O6 == Bj.h.getCOROUTINE_SUSPENDED() ? O6 : Unit.INSTANCE;
            }
        }
        Object collect = super.collect(interfaceC3448j, continuation);
        return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }

    @Override // hl.e
    public final Object d(fl.w wVar, Continuation continuation) {
        Object h6 = h(new C3609A(wVar), continuation);
        return h6 == Bj.h.getCOROUTINE_SUSPENDED() ? h6 : Unit.INSTANCE;
    }

    public abstract Object h(InterfaceC3448j interfaceC3448j, Continuation continuation);

    @Override // hl.e
    public final String toString() {
        return this.f46447d + " -> " + super.toString();
    }
}
