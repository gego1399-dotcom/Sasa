package O7;

import Bj.h;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import hl.AbstractC3613c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i[] f11179b;

    public /* synthetic */ d(InterfaceC3447i[] interfaceC3447iArr, int i10) {
        this.f11178a = i10;
        this.f11179b = interfaceC3447iArr;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        switch (this.f11178a) {
            case 0:
                InterfaceC3447i[] interfaceC3447iArr = this.f11179b;
                Object a2 = AbstractC3613c.a(new c(3, null, 0), interfaceC3448j, continuation, new b(interfaceC3447iArr, 0), interfaceC3447iArr);
                if (a2 != h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                InterfaceC3447i[] interfaceC3447iArr2 = this.f11179b;
                Object a10 = AbstractC3613c.a(new c(3, null, 1), interfaceC3448j, continuation, new b(interfaceC3447iArr2, 1), interfaceC3447iArr2);
                if (a10 != h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
