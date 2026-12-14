package gl;

import fl.EnumC3320a;
import kotlin.coroutines.Continuation;

/* renamed from: gl.V, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3434V implements j0, InterfaceC3447i, hl.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f45566a;

    public C3434V(InterfaceC3432T interfaceC3432T) {
        this.f45566a = interfaceC3432T;
    }

    @Override // hl.t
    public final InterfaceC3447i a(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || enumC3320a != EnumC3320a.f44790b) ? a0.q(this, kVar, i10, enumC3320a) : this;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        return this.f45566a.collect(interfaceC3448j, continuation);
    }

    @Override // gl.j0
    public final Object getValue() {
        return this.f45566a.getValue();
    }
}
