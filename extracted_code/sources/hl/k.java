package hl;

import dl.J;
import fl.EnumC3320a;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k extends f {

    /* renamed from: e, reason: collision with root package name */
    public final Cj.i f46458e;

    /* JADX WARN: Multi-variable type inference failed */
    public k(Kj.n nVar, InterfaceC3447i interfaceC3447i, Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        super(interfaceC3447i, kVar, i10, enumC3320a);
        this.f46458e = (Cj.i) nVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Cj.i, Kj.n] */
    @Override // hl.e
    public final e e(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return new k(this.f46458e, this.f46447d, kVar, i10, enumC3320a);
    }

    @Override // hl.f
    public final Object h(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        Object k10 = J.k(new j(this, interfaceC3448j, null), continuation);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }
}
