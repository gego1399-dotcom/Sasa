package gi;

import V7.C1006k;
import f2.C3255e;
import gl.C3430Q;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import hl.AbstractC3613c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: gi.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3399o implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45421a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i f45422b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45423c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f45424d;

    public /* synthetic */ C3399o(InterfaceC3447i interfaceC3447i, Object obj, Object obj2, int i10) {
        this.f45421a = i10;
        this.f45422b = interfaceC3447i;
        this.f45423c = obj;
        this.f45424d = obj2;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        int i10 = this.f45421a;
        Object obj = this.f45424d;
        Object obj2 = this.f45423c;
        InterfaceC3447i interfaceC3447i = this.f45422b;
        switch (i10) {
            case 0:
                Object collect = interfaceC3447i.collect(new A.E(interfaceC3448j, (C3255e) obj2, (C3380C) obj, 2), continuation);
                if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object a2 = AbstractC3613c.a(new C1006k(obj, null, 3), interfaceC3448j, continuation, C3430Q.f45564a, new InterfaceC3447i[]{interfaceC3447i, (InterfaceC3447i) obj2});
                if (a2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
