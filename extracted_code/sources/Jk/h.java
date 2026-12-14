package Jk;

import A.D;
import Rj.x;
import ak.InterfaceC1168L;
import dk.AbstractC3006b;
import dk.L;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class h extends p {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ x[] f8576d;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3006b f8577b;

    /* renamed from: c, reason: collision with root package name */
    public final Pk.i f8578c;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f8576d = new x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(h.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};
    }

    public h(Pk.l lVar, AbstractC3006b abstractC3006b) {
        this.f8577b = abstractC3006b;
        this.f8578c = lVar.b(new D(5, this));
    }

    @Override // Jk.p, Jk.o
    public final Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        List list = (List) io.sentry.config.a.M(this.f8578c, f8576d[0]);
        Zk.l lVar = new Zk.l();
        for (Object obj : list) {
            if ((obj instanceof InterfaceC1168L) && Intrinsics.areEqual(((InterfaceC1168L) obj).getName(), name)) {
                lVar.add(obj);
            }
        }
        return lVar;
    }

    @Override // Jk.p, Jk.o
    public final Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        List list = (List) io.sentry.config.a.M(this.f8578c, f8576d[0]);
        Zk.l lVar = new Zk.l();
        for (Object obj : list) {
            if ((obj instanceof L) && Intrinsics.areEqual(((L) obj).getName(), name)) {
                lVar.add(obj);
            }
        }
        return lVar;
    }

    @Override // Jk.p, Jk.q
    public final Collection e(f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        if (!kindFilter.a(f.n.f8573b)) {
            return CollectionsKt.emptyList();
        }
        return (List) io.sentry.config.a.M(this.f8578c, f8576d[0]);
    }

    public abstract List h();
}
