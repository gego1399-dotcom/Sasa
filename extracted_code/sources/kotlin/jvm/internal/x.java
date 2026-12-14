package kotlin.jvm.internal;

import Rj.InterfaceC0848d;
import Rj.InterfaceC0849e;
import Rj.InterfaceC0850f;
import Rj.InterfaceC0851g;
import Rj.InterfaceC0854j;
import java.util.List;

/* loaded from: classes.dex */
public class x {
    public InterfaceC0851g a(h hVar) {
        return hVar;
    }

    public InterfaceC0848d b(Class cls) {
        return new e(cls);
    }

    public InterfaceC0850f c(String str, Class cls) {
        return new o(str, cls);
    }

    public Rj.y d(Rj.y yVar) {
        C c2 = (C) yVar;
        return new C(yVar.b(), yVar.e(), c2.j(), c2.i() | 2);
    }

    public InterfaceC0854j e(f0.C c2) {
        return c2;
    }

    public Rj.l f(m mVar) {
        return mVar;
    }

    public Rj.s g(K.k kVar) {
        return kVar;
    }

    public Rj.u h(p pVar) {
        return pVar;
    }

    public Rj.w i(q qVar) {
        return qVar;
    }

    public String j(g gVar) {
        String obj = gVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String k(Lambda lambda) {
        return j(lambda);
    }

    public void l(Rj.z zVar, List list) {
        ((B) zVar).a(list);
    }

    public Rj.y m(InterfaceC0849e interfaceC0849e, List list, boolean z5) {
        return new C(interfaceC0849e, list, z5);
    }

    public Rj.z n(InterfaceC0848d interfaceC0848d) {
        Rj.C c2 = Rj.C.f14558a;
        return new B(interfaceC0848d);
    }
}
