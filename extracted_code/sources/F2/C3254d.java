package f2;

import b2.InterfaceC1445h;
import gl.InterfaceC3447i;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: f2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3254d implements InterfaceC1445h {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1445h f44412a;

    public C3254d(InterfaceC1445h interfaceC1445h) {
        this.f44412a = interfaceC1445h;
    }

    @Override // b2.InterfaceC1445h
    public final Object a(Function2 function2, Continuation continuation) {
        return this.f44412a.a(new C3253c(function2, null, 0), continuation);
    }

    @Override // b2.InterfaceC1445h
    public final InterfaceC3447i getData() {
        return this.f44412a.getData();
    }
}
