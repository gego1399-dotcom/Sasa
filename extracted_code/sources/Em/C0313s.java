package Em;

import A.s0;
import Gl.InterfaceC0407d;
import dl.C3056n;
import kotlin.coroutines.Continuation;

/* renamed from: Em.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0313s extends AbstractC0315u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4459d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0303h f4460e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0313s(U u, InterfaceC0407d interfaceC0407d, InterfaceC0310o interfaceC0310o, InterfaceC0303h interfaceC0303h, int i10) {
        super(u, interfaceC0407d, interfaceC0310o);
        this.f4459d = i10;
        this.f4460e = interfaceC0303h;
    }

    @Override // Em.AbstractC0315u
    public final Object a(C c2, Object[] objArr) {
        switch (this.f4459d) {
            case 0:
                return this.f4460e.e(c2);
            default:
                InterfaceC0301f interfaceC0301f = (InterfaceC0301f) this.f4460e.e(c2);
                Continuation continuation = (Continuation) objArr[objArr.length - 1];
                try {
                    C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
                    c3056n.s();
                    c3056n.u(new A.P(6, interfaceC0301f));
                    interfaceC0301f.R(new s0(27, c3056n));
                    Object r5 = c3056n.r();
                    if (r5 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        return r5;
                    }
                    A2.k.Q(continuation);
                    return r5;
                } catch (Exception e10) {
                    return e0.p(e10, continuation);
                }
        }
    }
}
