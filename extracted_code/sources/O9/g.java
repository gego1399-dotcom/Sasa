package O9;

import gl.C3434V;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import gl.l0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11231a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11232b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f11231a = i10;
        this.f11232b = obj;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        switch (this.f11231a) {
            case 0:
                Object collect = ((O7.f) this.f11232b).collect(new N7.b(interfaceC3448j, 2), continuation);
                if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Object emit = interfaceC3448j.emit(this.f11232b, continuation);
                if (emit != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                C3434V c3434v = (C3434V) this.f11232b;
                Object collect2 = c3434v.f45566a.collect(new N7.b(interfaceC3448j, 9), continuation);
                if (collect2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object collect3 = ((l0) this.f11232b).collect(new N7.b(interfaceC3448j, 10), continuation);
                if (collect3 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
