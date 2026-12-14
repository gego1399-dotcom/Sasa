package Uj;

import Ak.C0119p;
import Rj.InterfaceC0848d;
import ak.InterfaceC1168L;
import ak.InterfaceC1186e;
import gk.AbstractC3410e;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r2.AbstractC4687a;
import uk.C4991j;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes.dex */
public final class A extends F implements InterfaceC0848d, B, q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f16240d = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Class f16241b;

    /* renamed from: c, reason: collision with root package name */
    public final u0 f16242c;

    public A(Class jClass) {
        Intrinsics.d(jClass, "jClass");
        this.f16241b = jClass;
        this.f16242c = new u0(new C0963u(this, 8));
    }

    public final C5431b B() {
        Xj.j d7;
        C5431b c5431b = y0.f16405a;
        Class klass = this.f16241b;
        Intrinsics.d(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            Intrinsics.c(componentType, "klass.componentType");
            d7 = componentType.isPrimitive() ? Hk.c.b(componentType.getSimpleName()).d() : null;
            return d7 != null ? new C5431b(Xj.n.f18484j, d7.f18415b) : C5431b.j(Xj.m.f18458g.g());
        }
        if (Intrinsics.areEqual(klass, Void.TYPE)) {
            return y0.f16405a;
        }
        d7 = klass.isPrimitive() ? Hk.c.b(klass.getSimpleName()).d() : null;
        if (d7 != null) {
            return new C5431b(Xj.n.f18484j, d7.f18414a);
        }
        C5431b a2 = AbstractC3410e.a(klass);
        if (!a2.f59204c) {
            String str = Zj.d.f19336a;
            C5431b c5431b2 = (C5431b) Zj.d.f19343h.get(a2.b().i());
            if (c5431b2 != null) {
                return c5431b2;
            }
        }
        return a2;
    }

    @Override // Uj.B
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1186e getDescriptor() {
        return ((C0966x) this.f16242c.invoke()).a();
    }

    @Override // kotlin.jvm.internal.d
    public final Class d() {
        return this.f16241b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof A) && Intrinsics.areEqual(A2.k.B(this), A2.k.B((InterfaceC0848d) obj));
    }

    @Override // Rj.InterfaceC0848d
    public final boolean f() {
        return getDescriptor().f();
    }

    @Override // Rj.InterfaceC0846b
    public final List getAnnotations() {
        throw null;
    }

    @Override // Rj.InterfaceC0848d
    public final List getTypeParameters() {
        t0 t0Var = ((C0966x) this.f16242c.invoke()).f16398h;
        Rj.x xVar = C0966x.f16392o[7];
        Object invoke = t0Var.invoke();
        Intrinsics.c(invoke, "<get-typeParameters>(...)");
        return (List) invoke;
    }

    @Override // Rj.InterfaceC0848d
    public final int hashCode() {
        return A2.k.B(this).hashCode();
    }

    @Override // Rj.InterfaceC0848d
    public final boolean isAbstract() {
        return getDescriptor().p() == 4;
    }

    @Override // Uj.F
    public final Collection k() {
        InterfaceC1186e descriptor = getDescriptor();
        if (descriptor.P1() == 2 || descriptor.P1() == 6) {
            return CollectionsKt.emptyList();
        }
        Collection C9 = descriptor.C();
        Intrinsics.c(C9, "descriptor.constructors");
        return C9;
    }

    @Override // Uj.F
    public final Collection l(C5435f c5435f) {
        Jk.o n02 = getDescriptor().m().n0();
        ik.b bVar = ik.b.f47204b;
        Collection d7 = n02.d(c5435f, bVar);
        Jk.o z12 = getDescriptor().z1();
        Intrinsics.c(z12, "descriptor.staticScope");
        return CollectionsKt.h0(d7, z12.d(c5435f, bVar));
    }

    @Override // Uj.F
    public final InterfaceC1168L m(int i10) {
        Class<?> declaringClass;
        Class cls = this.f16241b;
        if (Intrinsics.areEqual(cls.getSimpleName(), "DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            return ((A) A2.k.D(declaringClass)).m(i10);
        }
        InterfaceC1186e descriptor = getDescriptor();
        Ok.j jVar = descriptor instanceof Ok.j ? (Ok.j) descriptor : null;
        if (jVar != null) {
            C4991j w6 = jVar.w();
            C0119p classLocalVariable = xk.k.f57768j;
            Intrinsics.c(classLocalVariable, "classLocalVariable");
            uk.G g8 = (uk.G) AbstractC4687a.g(w6, classLocalVariable, i10);
            if (g8 != null) {
                return (InterfaceC1168L) A0.g(this.f16241b, g8, jVar.t().d(), jVar.t().e(), jVar.y(), C0968z.f16406a);
            }
        }
        return null;
    }

    @Override // Uj.F
    public final Collection p(C5435f c5435f) {
        Jk.o n02 = getDescriptor().m().n0();
        ik.b bVar = ik.b.f47204b;
        Collection c2 = n02.c(c5435f, bVar);
        Jk.o z12 = getDescriptor().z1();
        Intrinsics.c(z12, "descriptor.staticScope");
        return CollectionsKt.h0(c2, z12.c(c5435f, bVar));
    }

    @Override // Rj.InterfaceC0848d
    public final boolean q() {
        return getDescriptor().q();
    }

    @Override // Rj.InterfaceC0848d
    public final Object r() {
        u0 u0Var = ((C0966x) this.f16242c.invoke()).f16397g;
        Rj.x xVar = C0966x.f16392o[6];
        return u0Var.invoke();
    }

    @Override // Rj.InterfaceC0848d
    public final boolean s() {
        return getDescriptor().p() == 2;
    }

    @Override // Rj.InterfaceC0848d
    public final boolean t(Object obj) {
        List list = AbstractC3410e.f45495a;
        Class cls = this.f16241b;
        Intrinsics.d(cls, "<this>");
        Integer num = (Integer) AbstractC3410e.f45498d.get(cls);
        if (num != null) {
            return kotlin.jvm.internal.A.f(num.intValue(), obj);
        }
        Class cls2 = (Class) AbstractC3410e.f45497c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("class ");
        C5431b B10 = B();
        C5432c g8 = B10.g();
        Intrinsics.c(g8, "classId.packageFqName");
        String concat = g8.d() ? "" : g8.b().concat(".");
        sb2.append(concat + kotlin.text.p.j1(B10.h().b(), '.', '$'));
        return sb2.toString();
    }

    @Override // Rj.InterfaceC0848d
    public final String u() {
        t0 t0Var = ((C0966x) this.f16242c.invoke()).f16395e;
        Rj.x xVar = C0966x.f16392o[3];
        return (String) t0Var.invoke();
    }

    @Override // Rj.InterfaceC0848d
    public final String v() {
        t0 t0Var = ((C0966x) this.f16242c.invoke()).f16394d;
        Rj.x xVar = C0966x.f16392o[2];
        return (String) t0Var.invoke();
    }
}
