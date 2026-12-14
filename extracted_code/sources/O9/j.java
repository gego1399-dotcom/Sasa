package O9;

import V7.C1006k;
import gl.C3430Q;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import hl.AbstractC3613c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11240b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11241c;

    public /* synthetic */ j(int i10, Object obj, Object obj2) {
        this.f11239a = i10;
        this.f11241c = obj;
        this.f11240b = obj2;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        switch (this.f11239a) {
            case 0:
                Object collect = ((InterfaceC3447i) this.f11241c).collect(new i(interfaceC3448j, (n) this.f11240b, 0), continuation);
                if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Object collect2 = ((j) this.f11241c).collect(new i(interfaceC3448j, (n) this.f11240b, 1), continuation);
                if (collect2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Object collect3 = ((j) this.f11241c).collect(new i(interfaceC3448j, (n) this.f11240b, 2), continuation);
                if (collect3 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Object collect4 = ((InterfaceC3447i) this.f11241c).collect(new G.f(3, interfaceC3448j, (String[]) this.f11240b), continuation);
                if (collect4 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                Object a2 = AbstractC3613c.a(new C1006k((Continuation) null, (m7.j) this.f11240b), interfaceC3448j, continuation, C3430Q.f45564a, (InterfaceC3447i[]) this.f11241c);
                if (a2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object collect5 = ((InterfaceC3447i) this.f11241c).collect(new G.f(7, interfaceC3448j, (k9.j) this.f11240b), continuation);
                if (collect5 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
