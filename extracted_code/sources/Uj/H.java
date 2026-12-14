package Uj;

import M0.C0585d;
import Qk.AbstractC0744z;
import Rj.InterfaceC0851g;
import ak.AbstractC1196o;
import ak.InterfaceC1186e;
import ak.InterfaceC1201t;
import dk.AbstractC3017m;
import dk.C3013i;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC4081c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class H extends AbstractC0961s implements kotlin.jvm.internal.g, InterfaceC0851g, Function0, Function1, Kj.a, Kj.b, Kj.c, Kj.d, Kj.e, Kj.f, Kj.g, Kj.h, Kj.i, Kj.j, Function2, Kj.k, Kj.l, Kj.m, Kj.n, Kj.o, Kj.p, Kj.q, Kj.r, Kj.s, Kj.t {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f16252l;

    /* renamed from: f, reason: collision with root package name */
    public final F f16253f;

    /* renamed from: g, reason: collision with root package name */
    public final String f16254g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f16255h;

    /* renamed from: i, reason: collision with root package name */
    public final t0 f16256i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f16257j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f16258k;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f16252l = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(H.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};
    }

    public H(F f6, String str, String str2, InterfaceC1201t interfaceC1201t, Object obj) {
        this.f16253f = f6;
        this.f16254g = str2;
        this.f16255h = obj;
        this.f16256i = v0.a(interfaceC1201t, new C0585d(10, this, str));
        kotlin.j jVar = kotlin.j.f50883a;
        this.f16257j = LazyKt.a(jVar, new G(this, 0));
        this.f16258k = LazyKt.a(jVar, new G(this, 1));
    }

    public static final Vj.t w(H h6, Constructor constructor, InterfaceC1201t interfaceC1201t, boolean z5) {
        Object obj = h6.f16255h;
        Class cls = null;
        if (!z5) {
            C3013i c3013i = interfaceC1201t instanceof C3013i ? (C3013i) interfaceC1201t : null;
            if (c3013i != null) {
                C3013i c3013i2 = c3013i;
                if (!AbstractC1196o.e(c3013i2.getVisibility())) {
                    InterfaceC1186e g12 = c3013i.g1();
                    Intrinsics.c(g12, "constructorDescriptor.constructedClass");
                    if (!Ck.h.b(g12) && !Ck.f.q(c3013i.g1())) {
                        List o02 = c3013i2.o0();
                        Intrinsics.c(o02, "constructorDescriptor.valueParameters");
                        List list = o02;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                AbstractC0744z type = ((dk.S) it.next()).getType();
                                Intrinsics.c(type, "it.type");
                                if (jc.g.L(type)) {
                                    if (h6.p()) {
                                        return new Vj.f(constructor, kotlin.jvm.internal.j.q(obj, h6.n()), 0);
                                    }
                                    Class declaringClass = constructor.getDeclaringClass();
                                    Intrinsics.c(declaringClass, "constructor.declaringClass");
                                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                    Intrinsics.c(genericParameterTypes, "constructor.genericParameterTypes");
                                    return new Vj.g(constructor, declaringClass, cls, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : ArraysKt.A(0, genericParameterTypes.length - 1, genericParameterTypes)), 0);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (h6.p()) {
            return new Vj.f(constructor, kotlin.jvm.internal.j.q(obj, h6.n()), 1);
        }
        Class declaringClass2 = constructor.getDeclaringClass();
        Intrinsics.c(declaringClass2, "constructor.declaringClass");
        Class declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        Class<?> cls2 = (declaringClass4 == null || Modifier.isStatic(declaringClass3.getModifiers())) ? null : declaringClass4;
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        Intrinsics.c(genericParameterTypes2, "constructor.genericParameterTypes");
        return new Vj.g(constructor, declaringClass2, cls2, genericParameterTypes2, 1);
    }

    public final boolean equals(Object obj) {
        H b7 = A0.b(obj);
        return b7 != null && Intrinsics.areEqual(this.f16253f, b7.f16253f) && Intrinsics.areEqual(getName(), b7.getName()) && Intrinsics.areEqual(this.f16254g, b7.f16254g) && Intrinsics.areEqual(this.f16255h, b7.f16255h);
    }

    @Override // kotlin.jvm.internal.g
    public final int getArity() {
        return kc.d.z(j());
    }

    @Override // Rj.InterfaceC0847c
    public final String getName() {
        String b7 = ((AbstractC3017m) n()).getName().b();
        Intrinsics.c(b7, "descriptor.name.asString()");
        return b7;
    }

    public final int hashCode() {
        return this.f16254g.hashCode() + ((getName().hashCode() + (this.f16253f.hashCode() * 31)) * 31);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // Rj.InterfaceC0851g
    public final boolean isExternal() {
        return n().isExternal();
    }

    @Override // Rj.InterfaceC0851g
    public final boolean isInfix() {
        return n().isInfix();
    }

    @Override // Rj.InterfaceC0851g
    public final boolean isInline() {
        return n().isInline();
    }

    @Override // Rj.InterfaceC0851g
    public final boolean isOperator() {
        return n().isOperator();
    }

    @Override // Rj.InterfaceC0847c
    public final boolean isSuspend() {
        return n().isSuspend();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Uj.AbstractC0961s
    public final Vj.e j() {
        return (Vj.e) this.f16257j.getValue();
    }

    @Override // Kj.p
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return call(obj, obj2, obj3, obj4, obj5);
    }

    @Override // Uj.AbstractC0961s
    public final F l() {
        return this.f16253f;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // Uj.AbstractC0961s
    public final Vj.e m() {
        return (Vj.e) this.f16258k.getValue();
    }

    @Override // Uj.AbstractC0961s
    public final boolean p() {
        return !Intrinsics.areEqual(this.f16255h, AbstractC4081c.NO_RECEIVER);
    }

    public final String toString() {
        Bk.t tVar = x0.f16403a;
        return x0.b(n());
    }

    @Override // Uj.AbstractC0961s
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1201t n() {
        Rj.x xVar = f16252l[0];
        Object invoke = this.f16256i.invoke();
        Intrinsics.c(invoke, "<get-descriptor>(...)");
        return (InterfaceC1201t) invoke;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public H(F f6, String name, String signature, Object obj) {
        this(f6, name, signature, null, obj);
        Intrinsics.d(name, "name");
        Intrinsics.d(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public H(Uj.F r8, ak.InterfaceC1201t r9) {
        /*
            r7 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            r0 = r9
            dk.m r0 = (dk.AbstractC3017m) r0
            zk.f r0 = r0.getName()
            java.lang.String r3 = r0.b()
            java.lang.String r0 = "descriptor.name.asString()"
            kotlin.jvm.internal.Intrinsics.c(r3, r0)
            Cm.l r0 = Uj.y0.c(r9)
            java.lang.String r4 = r0.k()
            java.lang.Object r6 = kotlin.jvm.internal.AbstractC4081c.NO_RECEIVER
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Uj.H.<init>(Uj.F, ak.t):void");
    }
}
