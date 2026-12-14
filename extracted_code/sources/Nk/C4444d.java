package nk;

import Uj.o0;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1189h;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import gk.C3402B;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import zk.C5435f;

/* renamed from: nk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4444d implements Jk.o {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f53220f;

    /* renamed from: b, reason: collision with root package name */
    public final Km.f f53221b;

    /* renamed from: c, reason: collision with root package name */
    public final q f53222c;

    /* renamed from: d, reason: collision with root package name */
    public final v f53223d;

    /* renamed from: e, reason: collision with root package name */
    public final Pk.i f53224e;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f53220f = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(C4444d.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
    }

    public C4444d(Km.f fVar, C3402B c3402b, q qVar) {
        this.f53221b = fVar;
        this.f53222c = qVar;
        this.f53223d = new v(fVar, c3402b, qVar);
        this.f53224e = ((Pk.l) ((C4327a) fVar.f9360b).f52081a).b(new o0(22, this));
    }

    @Override // Jk.o
    public final Set a() {
        Jk.o[] h6 = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Jk.o oVar : h6) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, oVar.a());
        }
        linkedHashSet.addAll(this.f53223d.a());
        return linkedHashSet;
    }

    @Override // Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        i(name, location);
        v vVar = this.f53223d;
        vVar.getClass();
        InterfaceC1188g interfaceC1188g = null;
        InterfaceC1186e v10 = vVar.v(name, null);
        if (v10 != null) {
            return v10;
        }
        for (Jk.o oVar : h()) {
            InterfaceC1188g b7 = oVar.b(name, location);
            if (b7 != null) {
                if (!(b7 instanceof InterfaceC1189h) || !((InterfaceC1189h) b7).r1()) {
                    return b7;
                }
                if (interfaceC1188g == null) {
                    interfaceC1188g = b7;
                }
            }
        }
        return interfaceC1188g;
    }

    @Override // Jk.o
    public final Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        i(name, bVar);
        Jk.o[] h6 = h();
        Collection c2 = this.f53223d.c(name, bVar);
        for (Jk.o oVar : h6) {
            c2 = AbstractC2205j0.n(c2, oVar.c(name, bVar));
        }
        return c2 == null ? kotlin.collections.u.f50854a : c2;
    }

    @Override // Jk.o
    public final Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        i(name, bVar);
        Jk.o[] h6 = h();
        Collection d7 = this.f53223d.d(name, bVar);
        for (Jk.o oVar : h6) {
            d7 = AbstractC2205j0.n(d7, oVar.d(name, bVar));
        }
        return d7 == null ? kotlin.collections.u.f50854a : d7;
    }

    @Override // Jk.q
    public final Collection e(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        Jk.o[] h6 = h();
        Collection e10 = this.f53223d.e(kindFilter, nameFilter);
        for (Jk.o oVar : h6) {
            e10 = AbstractC2205j0.n(e10, oVar.e(kindFilter, nameFilter));
        }
        return e10 == null ? kotlin.collections.u.f50854a : e10;
    }

    @Override // Jk.o
    public final Set f() {
        HashSet z5 = Hf.c.z(ArraysKt.n(h()));
        if (z5 == null) {
            return null;
        }
        z5.addAll(this.f53223d.f());
        return z5;
    }

    @Override // Jk.o
    public final Set g() {
        Jk.o[] h6 = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Jk.o oVar : h6) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, oVar.g());
        }
        linkedHashSet.addAll(this.f53223d.g());
        return linkedHashSet;
    }

    public final Jk.o[] h() {
        return (Jk.o[]) io.sentry.config.a.M(this.f53224e, f53220f[0]);
    }

    public final void i(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        Mj.a.N(((C4327a) this.f53221b.f9360b).n, location, this.f53222c, name);
    }

    public final String toString() {
        return "scope for " + this.f53222c;
    }
}
