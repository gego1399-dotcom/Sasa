package Jk;

import Rj.x;
import ak.InterfaceC1168L;
import ak.InterfaceC1188g;
import dk.L;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class s extends p {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ x[] f8591e;

    /* renamed from: b, reason: collision with root package name */
    public final Ok.j f8592b;

    /* renamed from: c, reason: collision with root package name */
    public final Pk.i f8593c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.i f8594d;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f8591e = new x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(s.class), "functions", "getFunctions()Ljava/util/List;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(s.class), "properties", "getProperties()Ljava/util/List;"))};
    }

    public s(Pk.l storageManager, Ok.j jVar) {
        Intrinsics.d(storageManager, "storageManager");
        this.f8592b = jVar;
        this.f8593c = storageManager.b(new r(this, 0));
        this.f8594d = storageManager.b(new r(this, 1));
    }

    @Override // Jk.p, Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        return null;
    }

    @Override // Jk.p, Jk.o
    public final Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        List list = (List) io.sentry.config.a.M(this.f8594d, f8591e[1]);
        Zk.l lVar = new Zk.l();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((InterfaceC1168L) obj).getName(), name)) {
                lVar.add(obj);
            }
        }
        return lVar;
    }

    @Override // Jk.p, Jk.o
    public final Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        List list = (List) io.sentry.config.a.M(this.f8593c, f8591e[0]);
        Zk.l lVar = new Zk.l();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((L) obj).getName(), name)) {
                lVar.add(obj);
            }
        }
        return lVar;
    }

    @Override // Jk.p, Jk.q
    public final Collection e(f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        x[] xVarArr = f8591e;
        return CollectionsKt.h0((List) io.sentry.config.a.M(this.f8593c, xVarArr[0]), (List) io.sentry.config.a.M(this.f8594d, xVarArr[1]));
    }
}
