package kotlin.jvm.internal;

import Rj.InterfaceC0847c;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0855k;
import Uj.AbstractC0961s;
import java.util.Objects;

/* loaded from: classes.dex */
public final class m extends n implements Rj.l {
    public m(InterfaceC0848d interfaceC0848d, String str, String str2) {
        super(AbstractC4081c.NO_RECEIVER, ((d) interfaceC0848d).d(), str, str2, !Objects.nonNull(interfaceC0848d) ? 1 : 0);
    }

    @Override // Rj.l
    public final void c(Object obj, Object obj2) {
        ((AbstractC0961s) h()).call(obj, obj2);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0847c computeReflected() {
        return w.f50902a.f(this);
    }

    @Override // Rj.u
    public final Object get(Object obj) {
        return ((AbstractC0961s) g()).call(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    @Override // Rj.x
    public final Rj.t g() {
        return ((Rj.l) getReflected()).g();
    }

    @Override // Rj.m
    public final InterfaceC0855k h() {
        return ((Rj.l) getReflected()).h();
    }

    public m(Class cls, String str, String str2, int i10) {
        super(AbstractC4081c.NO_RECEIVER, cls, str, str2, i10);
    }
}
