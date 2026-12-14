package Uj;

import Qk.AbstractC0744z;
import ak.InterfaceC1166J;
import ak.InterfaceC1168L;
import ak.InterfaceC1184c;
import ak.InterfaceC1201t;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class V implements Rj.o {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f16280f;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0961s f16281a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16282b;

    /* renamed from: c, reason: collision with root package name */
    public final Rj.n f16283c;

    /* renamed from: d, reason: collision with root package name */
    public final t0 f16284d;

    /* renamed from: e, reason: collision with root package name */
    public final t0 f16285e = v0.a(null, new U(this, 0));

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f16280f = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(V.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(V.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public V(AbstractC0961s abstractC0961s, int i10, Rj.n nVar, Function0 function0) {
        this.f16281a = abstractC0961s;
        this.f16282b = i10;
        this.f16283c = nVar;
        this.f16284d = v0.a(null, function0);
    }

    public final InterfaceC1166J d() {
        Rj.x xVar = f16280f[0];
        Object invoke = this.f16284d.invoke();
        Intrinsics.c(invoke, "<get-descriptor>(...)");
        return (InterfaceC1166J) invoke;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof V)) {
            return false;
        }
        V v10 = (V) obj;
        return Intrinsics.areEqual(this.f16281a, v10.f16281a) && this.f16282b == v10.f16282b;
    }

    @Override // Rj.InterfaceC0846b
    public final List getAnnotations() {
        Rj.x xVar = f16280f[1];
        Object invoke = this.f16285e.invoke();
        Intrinsics.c(invoke, "<get-annotations>(...)");
        return (List) invoke;
    }

    public final String getName() {
        InterfaceC1166J d7 = d();
        dk.S s6 = d7 instanceof dk.S ? (dk.S) d7 : null;
        if (s6 != null && !s6.j().l1()) {
            C5435f name = s6.getName();
            Intrinsics.c(name, "valueParameter.name");
            if (!name.f59216b) {
                return name.b();
            }
        }
        return null;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16282b) + (this.f16281a.hashCode() * 31);
    }

    public final int i() {
        return this.f16282b;
    }

    public final Rj.n j() {
        return this.f16283c;
    }

    public final n0 k() {
        AbstractC0744z type = d().getType();
        Intrinsics.c(type, "descriptor.type");
        return new n0(type, new U(this, 1));
    }

    public final boolean l() {
        InterfaceC1166J d7 = d();
        dk.S s6 = d7 instanceof dk.S ? (dk.S) d7 : null;
        if (s6 != null) {
            return Gk.e.a(s6);
        }
        return false;
    }

    public final boolean m() {
        InterfaceC1166J d7 = d();
        return (d7 instanceof dk.S) && ((dk.S) d7).f42815j != null;
    }

    public final String toString() {
        String b7;
        Bk.t tVar = x0.f16403a;
        StringBuilder sb2 = new StringBuilder();
        int ordinal = this.f16283c.ordinal();
        if (ordinal == 0) {
            sb2.append("instance parameter");
        } else if (ordinal == 2) {
            sb2.append("extension receiver parameter");
        } else if (ordinal == 3) {
            sb2.append("parameter #" + this.f16282b + ' ' + getName());
        }
        sb2.append(" of ");
        InterfaceC1184c n = this.f16281a.n();
        if (n instanceof InterfaceC1168L) {
            b7 = x0.d((InterfaceC1168L) n);
        } else {
            if (!(n instanceof InterfaceC1201t)) {
                throw new IllegalStateException(("Illegal callable: " + n).toString());
            }
            b7 = x0.b((InterfaceC1201t) n);
        }
        sb2.append(b7);
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
