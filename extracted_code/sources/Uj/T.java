package Uj;

import Ak.C0119p;
import Gl.C0418o;
import ak.InterfaceC1168L;
import gk.AbstractC3410e;
import java.util.Collection;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r2.AbstractC4687a;
import zk.C5435f;

/* loaded from: classes.dex */
public final class T extends F {

    /* renamed from: b, reason: collision with root package name */
    public final Class f16276b;

    /* renamed from: c, reason: collision with root package name */
    public final u0 f16277c;

    public T(Class jClass) {
        Intrinsics.d(jClass, "jClass");
        this.f16276b = jClass;
        this.f16277c = new u0(new C0418o(5, this));
    }

    @Override // kotlin.jvm.internal.d
    public final Class d() {
        return this.f16276b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof T) {
            return Intrinsics.areEqual(this.f16276b, ((T) obj).f16276b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16276b.hashCode();
    }

    @Override // Uj.F
    public final Collection k() {
        return CollectionsKt.emptyList();
    }

    @Override // Uj.F
    public final Collection l(C5435f c5435f) {
        return ((Q) this.f16277c.invoke()).c().d(c5435f, ik.b.f47204b);
    }

    @Override // Uj.F
    public final InterfaceC1168L m(int i10) {
        Triple a2 = ((Q) this.f16277c.invoke()).a();
        if (a2 == null) {
            return null;
        }
        yk.g gVar = (yk.g) a2.f50801a;
        uk.C c2 = (uk.C) a2.f50802b;
        yk.f fVar = (yk.f) a2.f50803c;
        C0119p packageLocalVariable = xk.k.n;
        Intrinsics.c(packageLocalVariable, "packageLocalVariable");
        uk.G g8 = (uk.G) AbstractC4687a.g(c2, packageLocalVariable, i10);
        if (g8 == null) {
            return null;
        }
        uk.X n = c2.n();
        Intrinsics.c(n, "packageProto.typeTable");
        return (InterfaceC1168L) A0.g(this.f16276b, g8, gVar, new I3.k(n), fVar, S.f16275a);
    }

    @Override // Uj.F
    public final Class o() {
        Class b7 = ((Q) this.f16277c.invoke()).b();
        return b7 == null ? this.f16276b : b7;
    }

    @Override // Uj.F
    public final Collection p(C5435f c5435f) {
        return ((Q) this.f16277c.invoke()).c().c(c5435f, ik.b.f47204b);
    }

    public final String toString() {
        return "file class " + AbstractC3410e.a(this.f16276b).b();
    }
}
