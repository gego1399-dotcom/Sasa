package kotlin.jvm.internal;

import Rj.InterfaceC0847c;
import Uj.AbstractC0961s;

/* loaded from: classes.dex */
public final class q extends r implements Rj.w {
    public q(Class cls, String str, String str2) {
        super(AbstractC4081c.NO_RECEIVER, cls, str, str2, 0);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0847c computeReflected() {
        return w.f50902a.i(this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AbstractC0961s) g()).call(obj, obj2);
    }

    @Override // Rj.x
    public final Rj.v g() {
        return ((Rj.w) getReflected()).g();
    }
}
