package Ek;

import Qk.AbstractC0744z;
import Qk.C;
import Qk.F;
import Qk.M;
import Qk.V;
import Qk.e0;
import ak.AbstractC1204w;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class s extends g {
    public s(C5431b c5431b, int i10) {
        super(new q(new f(c5431b, i10)));
    }

    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        AbstractC0744z abstractC0744z;
        Intrinsics.d(module, "module");
        M.f12994b.getClass();
        M m = M.f12995c;
        Xj.h i10 = module.i();
        i10.getClass();
        InterfaceC1186e i11 = i10.i(Xj.m.f18440P.g());
        Object obj = this.f4298a;
        r rVar = (r) obj;
        if (rVar instanceof p) {
            abstractC0744z = ((p) obj).f4305a;
        } else {
            if (!(rVar instanceof q)) {
                throw new NoWhenBranchMatchedException();
            }
            f fVar = ((q) obj).f4306a;
            C5431b c5431b = fVar.f4296a;
            int i12 = fVar.f4297b;
            InterfaceC1186e d7 = AbstractC1204w.d(module, c5431b);
            if (d7 == null) {
                String c5431b2 = c5431b.toString();
                Intrinsics.c(c5431b2, "classId.toString()");
                abstractC0744z = Sk.i.c(Sk.h.UNRESOLVED_KCLASS_CONSTANT_VALUE, c5431b2, String.valueOf(i12));
            } else {
                F m6 = d7.m();
                Intrinsics.c(m6, "descriptor.defaultType");
                e0 b0 = Ol.l.b0(m6);
                for (int i13 = 0; i13 < i12; i13++) {
                    b0 = module.i().h(b0);
                }
                abstractC0744z = b0;
            }
        }
        return C.b(m, i11, kotlin.collections.o.h(new V(abstractC0744z)));
    }
}
