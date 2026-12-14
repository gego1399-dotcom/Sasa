package hl;

import fl.EnumC3320a;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g extends f {
    public g(InterfaceC3447i interfaceC3447i, Aj.k kVar, int i10, EnumC3320a enumC3320a, int i11) {
        super(interfaceC3447i, (i11 & 2) != 0 ? Aj.l.f841a : kVar, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? EnumC3320a.f44789a : enumC3320a);
    }

    @Override // hl.e
    public final e e(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return new g(this.f46447d, kVar, i10, enumC3320a);
    }

    @Override // hl.e
    public final InterfaceC3447i f() {
        return this.f46447d;
    }

    @Override // hl.f
    public final Object h(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        Object collect = this.f46447d.collect(interfaceC3448j, continuation);
        return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }
}
