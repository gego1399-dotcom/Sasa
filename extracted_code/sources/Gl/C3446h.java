package gl;

import hl.AbstractC3613c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;

/* renamed from: gl.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3446h implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3447i f45615a;

    public C3446h(InterfaceC3447i interfaceC3447i) {
        this.f45615a = interfaceC3447i;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = AbstractC3613c.f46441b;
        Object collect = this.f45615a.collect(new C3445g(this, objectRef, interfaceC3448j), continuation);
        return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }
}
