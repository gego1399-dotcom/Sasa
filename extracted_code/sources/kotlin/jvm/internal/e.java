package kotlin.jvm.internal;

import Rj.InterfaceC0848d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class e implements InterfaceC0848d, d {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f50894b;

    /* renamed from: a, reason: collision with root package name */
    public final Class f50895a;

    static {
        int collectionSizeOrDefault;
        List listOf = CollectionsKt.listOf(Function0.class, Function1.class, Function2.class, Kj.n.class, Kj.o.class, Kj.p.class, Kj.q.class, Kj.r.class, Kj.s.class, Kj.t.class, Kj.a.class, Kj.b.class, Kj.c.class, Kj.d.class, Kj.e.class, Kj.f.class, Kj.g.class, Kj.h.class, Kj.i.class, Kj.j.class, Kj.k.class, Kj.l.class, Kj.m.class);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        int i10 = 0;
        for (Object obj : listOf) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f50894b = kotlin.collections.y.x(arrayList);
    }

    public e(Class jClass) {
        Intrinsics.d(jClass, "jClass");
        this.f50895a = jClass;
    }

    public static void i() {
        throw new Jj.a();
    }

    @Override // kotlin.jvm.internal.d
    public final Class d() {
        return this.f50895a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && Intrinsics.areEqual(A2.k.B(this), A2.k.B((InterfaceC0848d) obj));
    }

    @Override // Rj.InterfaceC0848d
    public final boolean f() {
        i();
        throw null;
    }

    @Override // Rj.InterfaceC0846b
    public final List getAnnotations() {
        throw null;
    }

    @Override // Rj.InterfaceC0848d
    public final List getTypeParameters() {
        i();
        throw null;
    }

    @Override // Rj.InterfaceC0848d
    public final int hashCode() {
        return A2.k.B(this).hashCode();
    }

    @Override // Rj.InterfaceC0848d
    public final boolean isAbstract() {
        i();
        throw null;
    }

    @Override // Rj.InterfaceC0848d
    public final boolean q() {
        i();
        throw null;
    }

    @Override // Rj.InterfaceC0848d
    public final Object r() {
        i();
        throw null;
    }

    @Override // Rj.InterfaceC0848d
    public final boolean s() {
        i();
        throw null;
    }

    @Override // Rj.InterfaceC0848d
    public final boolean t(Object obj) {
        Class jClass = this.f50895a;
        Intrinsics.d(jClass, "jClass");
        Map map = f50894b;
        Intrinsics.b(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(jClass);
        if (num != null) {
            return A.f(num.intValue(), obj);
        }
        if (jClass.isPrimitive()) {
            jClass = A2.k.B(A2.k.D(jClass));
        }
        return jClass.isInstance(obj);
    }

    public final String toString() {
        return this.f50895a.toString() + " (Kotlin reflection is not available)";
    }

    @Override // Rj.InterfaceC0848d
    public final String u() {
        String u;
        Class jClass = this.f50895a;
        Intrinsics.d(jClass, "jClass");
        String str = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        if (!jClass.isArray()) {
            String u6 = Hf.c.u(jClass.getName());
            return u6 == null ? jClass.getCanonicalName() : u6;
        }
        Class<?> componentType = jClass.getComponentType();
        if (componentType.isPrimitive() && (u = Hf.c.u(componentType.getName())) != null) {
            str = u.concat("Array");
        }
        return str == null ? "kotlin.Array" : str;
    }

    @Override // Rj.InterfaceC0848d
    public final String v() {
        String U10;
        Class jClass = this.f50895a;
        Intrinsics.d(jClass, "jClass");
        String str = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            if (!jClass.isArray()) {
                String U11 = Hf.c.U(jClass.getName());
                return U11 == null ? jClass.getSimpleName() : U11;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (U10 = Hf.c.U(componentType.getName())) != null) {
                str = U10.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            Intrinsics.checkNotNull(simpleName);
            return StringsKt.X1(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            Intrinsics.checkNotNull(simpleName);
            return StringsKt.W1('$', simpleName, simpleName);
        }
        Intrinsics.checkNotNull(simpleName);
        return StringsKt.X1(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }
}
