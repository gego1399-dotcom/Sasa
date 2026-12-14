package gi;

import f2.C3255e;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: gi.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3396l implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45412a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i f45413b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3255e f45414c;

    public /* synthetic */ C3396l(InterfaceC3447i interfaceC3447i, C3255e c3255e, int i10) {
        this.f45412a = i10;
        this.f45413b = interfaceC3447i;
        this.f45414c = c3255e;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        switch (this.f45412a) {
            case 0:
                Object collect = this.f45413b.collect(new C3395k(interfaceC3448j, this.f45414c, 0), continuation);
                if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Object collect2 = this.f45413b.collect(new C3395k(interfaceC3448j, this.f45414c, 1), continuation);
                if (collect2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object collect3 = this.f45413b.collect(new C3395k(interfaceC3448j, this.f45414c, 2), continuation);
                if (collect3 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
