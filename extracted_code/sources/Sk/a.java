package Sk;

import Pk.l;
import Qk.X;
import Qk.a0;
import ak.AbstractC1196o;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1192k;
import bk.C1535g;
import dk.C3013i;
import dk.C3015k;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class a extends C3015k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(C5435f c5435f) {
        super(i.f15154b, c5435f, 3, 1, CollectionsKt.emptyList(), l.f12504e);
        i iVar = i.f15153a;
        C3013i c3013i = new C3013i(this, null, C1535g.f23178a, true, 1, InterfaceC1170N.f20014i0);
        c3013i.r3(CollectionsKt.emptyList(), AbstractC1196o.f20041d);
        String str = c3013i.getName().f59215a;
        Intrinsics.c(str, "errorConstructor.name.toString()");
        e a2 = i.a(9, str, "");
        h hVar = h.ERROR_CLASS;
        c3013i.f42888g = new f(i.d(hVar, new String[0]), a2, hVar, CollectionsKt.emptyList(), false, new String[0]);
        t(a2, o.i(c3013i), c3013i);
    }

    @Override // dk.AbstractC3006b, ak.InterfaceC1172P
    public final InterfaceC1192k c(a0 substitutor) {
        Intrinsics.d(substitutor, "substitutor");
        return this;
    }

    @Override // dk.AbstractC3006b, dk.y
    public final Jk.o d(X x10, Rk.f fVar) {
        String str = getName().f59215a;
        Intrinsics.c(str, "name.toString()");
        return i.a(9, str, x10.toString());
    }

    @Override // dk.AbstractC3006b
    /* renamed from: s */
    public final InterfaceC1186e c(a0 substitutor) {
        Intrinsics.d(substitutor, "substitutor");
        return this;
    }

    @Override // dk.C3015k
    public final String toString() {
        String b7 = getName().b();
        Intrinsics.c(b7, "name.asString()");
        return b7;
    }
}
