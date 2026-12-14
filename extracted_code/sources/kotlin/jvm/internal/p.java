package kotlin.jvm.internal;

import Rj.InterfaceC0847c;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0850f;
import Uj.AbstractC0961s;

/* loaded from: classes.dex */
public class p extends r implements Rj.u {
    public p(InterfaceC0850f interfaceC0850f, String str, String str2) {
        super(AbstractC4081c.NO_RECEIVER, ((d) interfaceC0850f).d(), str, str2, !(interfaceC0850f instanceof InterfaceC0848d) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0847c computeReflected() {
        return w.f50902a.h(this);
    }

    public Object get(Object obj) {
        return ((AbstractC0961s) g()).call(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    @Override // Rj.x
    public final Rj.t g() {
        return ((Rj.u) getReflected()).g();
    }

    public p(Class cls, String str, String str2, int i10) {
        super(AbstractC4081c.NO_RECEIVER, cls, str, str2, i10);
    }
}
