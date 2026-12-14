package gl;

import fl.EnumC3320a;
import kotlin.coroutines.Continuation;

/* renamed from: gl.U, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3433U implements InterfaceC3435W, InterfaceC3447i, hl.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3438Z f45565a;

    public C3433U(C3438Z c3438z) {
        this.f45565a = c3438z;
    }

    @Override // hl.t
    public final InterfaceC3447i a(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return a0.q(this, kVar, i10, enumC3320a);
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        return C3438Z.j(this.f45565a, interfaceC3448j, continuation);
    }
}
