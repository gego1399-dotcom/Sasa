package O7;

import Bj.h;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11183a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i f11184b;

    public /* synthetic */ f(InterfaceC3447i interfaceC3447i, int i10) {
        this.f11183a = i10;
        this.f11184b = interfaceC3447i;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        switch (this.f11183a) {
            case 0:
                Object collect = this.f11184b.collect(new N7.b(interfaceC3448j, 1), continuation);
                if (collect != h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Object collect2 = this.f11184b.collect(new N7.b(interfaceC3448j, 3), continuation);
                if (collect2 != h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Object collect3 = this.f11184b.collect(new N7.b(interfaceC3448j, 7), continuation);
                if (collect3 != h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object collect4 = this.f11184b.collect(new N7.b(interfaceC3448j, 8), continuation);
                if (collect4 != h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
