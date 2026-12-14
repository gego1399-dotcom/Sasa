package Zj;

import A.P;
import Rd.A0;
import ak.InterfaceC1160D;
import ak.InterfaceC1164H;
import dk.C3001A;
import fk.C3318b;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class p implements InterfaceC1164H {

    /* renamed from: a, reason: collision with root package name */
    public final Pk.l f19381a;

    /* renamed from: b, reason: collision with root package name */
    public final C3001A f19382b;

    /* renamed from: c, reason: collision with root package name */
    public Mk.i f19383c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.j f19384d;

    public p(Pk.l lVar, C3318b c3318b, C3001A c3001a) {
        this.f19381a = lVar;
        this.f19382b = c3001a;
        this.f19384d = lVar.d(new P(10, this));
    }

    @Override // ak.InterfaceC1164H
    public final void a(C5432c fqName, ArrayList arrayList) {
        Intrinsics.d(fqName, "fqName");
        A0.c(arrayList, this.f19384d.invoke(fqName));
    }

    @Override // ak.InterfaceC1164H
    public final boolean b(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        Pk.j jVar = this.f19384d;
        Object obj = jVar.f12497b.get(fqName);
        return ((obj == null || obj == Pk.k.f12500b) ? c(fqName) : (InterfaceC1160D) jVar.invoke(fqName)) == null;
    }

    public final Nk.d c(C5432c fqName) {
        InputStream a2;
        Intrinsics.d(fqName, "fqName");
        if (fqName.h(Xj.n.f18483i)) {
            Nk.a.m.getClass();
            a2 = Nk.e.a(Nk.a.a(fqName));
        } else {
            a2 = null;
        }
        if (a2 != null) {
            return K0.c.v(fqName, this.f19381a, this.f19382b, a2);
        }
        return null;
    }

    @Override // ak.InterfaceC1164H
    public final Collection e(C5432c fqName, Function1 nameFilter) {
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(nameFilter, "nameFilter");
        return u.f50854a;
    }
}
