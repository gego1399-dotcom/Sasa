package Uj;

import ak.InterfaceC1173Q;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import g0.AbstractC3328c;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import sk.C4811g;

/* loaded from: classes4.dex */
public final class p0 implements Rj.z, B {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f16365d;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1173Q f16366a;

    /* renamed from: b, reason: collision with root package name */
    public final t0 f16367b = v0.a(null, new o0(0, this));

    /* renamed from: c, reason: collision with root package name */
    public final q0 f16368c;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f16365d = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(p0.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};
    }

    public p0(q0 q0Var, InterfaceC1173Q interfaceC1173Q) {
        Class cls;
        A a2;
        Object F02;
        this.f16366a = interfaceC1173Q;
        if (q0Var == null) {
            InterfaceC1191j j10 = interfaceC1173Q.j();
            Intrinsics.c(j10, "descriptor.containingDeclaration");
            if (j10 instanceof InterfaceC1186e) {
                F02 = a((InterfaceC1186e) j10);
            } else {
                if (!(j10 instanceof InterfaceC1184c)) {
                    throw new r0("Unknown type parameter container: " + j10);
                }
                InterfaceC1191j j11 = ((InterfaceC1184c) j10).j();
                Intrinsics.c(j11, "declaration.containingDeclaration");
                if (j11 instanceof InterfaceC1186e) {
                    a2 = a((InterfaceC1186e) j11);
                } else {
                    Ok.l lVar = j10 instanceof Ok.l ? (Ok.l) j10 : null;
                    if (lVar == null) {
                        throw new r0("Non-class callable descriptor must be deserialized: " + j10);
                    }
                    Ok.k t02 = lVar.t0();
                    C4811g c4811g = t02 instanceof C4811g ? (C4811g) t02 : null;
                    fk.c cVar = c4811g != null ? c4811g.f54924c : null;
                    fk.c cVar2 = cVar instanceof fk.c ? cVar : null;
                    if (cVar2 == null || (cls = cVar2.f44780a) == null) {
                        throw new r0("Container of deserialized member is not resolved: " + lVar);
                    }
                    a2 = (A) A2.k.D(cls);
                }
                F02 = j10.F0(new P2.u(22, a2), Unit.INSTANCE);
            }
            Intrinsics.c(F02, "when (val declaration = … $declaration\")\n        }");
            q0Var = (q0) F02;
        }
        this.f16368c = q0Var;
    }

    public static A a(InterfaceC1186e interfaceC1186e) {
        Class l10 = A0.l(interfaceC1186e);
        A a2 = (A) (l10 != null ? A2.k.D(l10) : null);
        if (a2 != null) {
            return a2;
        }
        throw new r0("Type parameter container is not resolved: " + interfaceC1186e.j());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.areEqual(this.f16368c, p0Var.f16368c) && Intrinsics.areEqual(getName(), p0Var.getName());
    }

    @Override // Uj.B
    public final InterfaceC1188g getDescriptor() {
        return this.f16366a;
    }

    @Override // Rj.z
    public final String getName() {
        String b7 = this.f16366a.getName().b();
        Intrinsics.c(b7, "descriptor.name.asString()");
        return b7;
    }

    @Override // Rj.z
    public final List getUpperBounds() {
        Rj.x xVar = f16365d[0];
        Object invoke = this.f16367b.invoke();
        Intrinsics.c(invoke, "<get-upperBounds>(...)");
        return (List) invoke;
    }

    public final int hashCode() {
        return getName().hashCode() + (this.f16368c.hashCode() * 31);
    }

    public final String toString() {
        Rj.C c2;
        StringBuilder sb2 = new StringBuilder();
        int d7 = AbstractC3328c.d(this.f16366a.X());
        if (d7 == 0) {
            c2 = Rj.C.f14558a;
        } else if (d7 == 1) {
            c2 = Rj.C.f14559b;
        } else {
            if (d7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            c2 = Rj.C.f14560c;
        }
        int ordinal = c2.ordinal();
        if (ordinal == 0) {
            Unit unit = Unit.INSTANCE;
        } else if (ordinal == 1) {
            sb2.append("in ");
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            sb2.append("out ");
        }
        sb2.append(getName());
        return sb2.toString();
    }
}
