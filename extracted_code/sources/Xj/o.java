package Xj;

import Qk.C0732m;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1201t;
import dk.C3002B;
import dk.C3013i;
import dk.P;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final C3002B f18488a;

    static {
        Sk.i iVar = Sk.i.f15153a;
        Zj.k kVar = new Zj.k(Sk.i.f15154b, n.f18479e, 1);
        C5435f f6 = n.f18480f.f();
        Pk.b bVar = Pk.l.f12504e;
        C3002B c3002b = new C3002B(kVar, f6, bVar);
        c3002b.f42754h = 4;
        C1195n c1195n = AbstractC1196o.f20042e;
        if (c1195n == null) {
            C3002B.r(9);
            throw null;
        }
        c3002b.f42755i = c1195n;
        List h6 = kotlin.collections.o.h(P.h3(c3002b, 2, C5435f.e("T"), 0, bVar));
        if (c3002b.f42757k != null) {
            throw new IllegalStateException("Type parameters are already set for " + c3002b.getName());
        }
        ArrayList arrayList = new ArrayList(h6);
        c3002b.f42757k = arrayList;
        c3002b.f42756j = new C0732m(c3002b, arrayList, c3002b.f42758l, c3002b.m);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            C3002B.r(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C3013i) ((InterfaceC1201t) it.next())).f42888g = c3002b.m();
        }
        f18488a = c3002b;
    }
}
