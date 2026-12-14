package gk;

import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.auth.AbstractC2093y;
import de.C2959j;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4669b;
import qk.InterfaceC4672e;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class r extends v implements InterfaceC4669b, InterfaceC4672e {

    /* renamed from: a, reason: collision with root package name */
    public final Class f45513a;

    public r(Class klass) {
        Intrinsics.d(klass, "klass");
        this.f45513a = klass;
    }

    @Override // qk.InterfaceC4669b
    public final C3411f a(C5432c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.d(fqName, "fqName");
        Class cls = this.f45513a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return AbstractC2093y.u(declaredAnnotations, fqName);
    }

    public final Class b() {
        return this.f45513a;
    }

    public final Collection c() {
        Field[] declaredFields = this.f45513a.getDeclaredFields();
        Intrinsics.c(declaredFields, "klass.declaredFields");
        return al.m.p2(al.m.n2(al.m.f2(ArraysKt.p(declaredFields), m.f45508a), n.f45509a));
    }

    public final C5432c d() {
        return AbstractC3410e.a(this.f45513a).b();
    }

    public final Collection e() {
        Method[] declaredMethods = this.f45513a.getDeclaredMethods();
        Intrinsics.c(declaredMethods, "klass.declaredMethods");
        return al.m.p2(al.m.n2(al.m.e2(ArraysKt.p(declaredMethods), new com.shakebugs.shake.internal.D(23, this)), q.f45512a));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return Intrinsics.areEqual(this.f45513a, ((r) obj).f45513a);
        }
        return false;
    }

    public final ArrayList f() {
        Class clazz = this.f45513a;
        Intrinsics.d(clazz, "clazz");
        C2959j c2959j = AbstractC2083t.f29451c;
        if (c2959j == null) {
            try {
                c2959j = new C2959j((Object) Class.class.getMethod("isSealed", null), (Object) Class.class.getMethod("getPermittedSubclasses", null), (Object) Class.class.getMethod("isRecord", null), (Object) Class.class.getMethod("getRecordComponents", null), 4, false);
            } catch (NoSuchMethodException unused) {
                c2959j = new C2959j((Object) r3, (Object) r3, (Object) r3, (Object) r3, 4, false);
            }
            AbstractC2083t.f29451c = c2959j;
        }
        Method method = (Method) c2959j.f42405d;
        r3 = method != null ? (Object[]) method.invoke(clazz, null) : null;
        if (r3 == null) {
            r3 = new Object[0];
        }
        ArrayList arrayList = new ArrayList(r3.length);
        for (Object obj : r3) {
            arrayList.add(new C3404D(obj));
        }
        return arrayList;
    }

    public final boolean g() {
        return this.f45513a.isAnnotation();
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.f45513a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? CollectionsKt.emptyList() : AbstractC2093y.y(declaredAnnotations);
    }

    @Override // qk.InterfaceC4672e
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f45513a.getTypeParameters();
        Intrinsics.c(typeParameters, "klass.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    public final boolean h() {
        Class clazz = this.f45513a;
        Intrinsics.d(clazz, "clazz");
        C2959j c2959j = AbstractC2083t.f29451c;
        Boolean bool = null;
        if (c2959j == null) {
            try {
                c2959j = new C2959j((Object) Class.class.getMethod("isSealed", null), (Object) Class.class.getMethod("getPermittedSubclasses", null), (Object) Class.class.getMethod("isRecord", null), (Object) Class.class.getMethod("getRecordComponents", null), 4, false);
            } catch (NoSuchMethodException unused) {
                c2959j = new C2959j((Object) bool, (Object) bool, (Object) bool, (Object) bool, 4, false);
            }
            AbstractC2083t.f29451c = c2959j;
        }
        Method method = (Method) c2959j.f42404c;
        if (method != null) {
            Object invoke = method.invoke(clazz, null);
            Intrinsics.b(invoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) invoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int hashCode() {
        return this.f45513a.hashCode();
    }

    public final boolean i() {
        Class clazz = this.f45513a;
        Intrinsics.d(clazz, "clazz");
        C2959j c2959j = AbstractC2083t.f29451c;
        Boolean bool = null;
        if (c2959j == null) {
            try {
                c2959j = new C2959j((Object) Class.class.getMethod("isSealed", null), (Object) Class.class.getMethod("getPermittedSubclasses", null), (Object) Class.class.getMethod("isRecord", null), (Object) Class.class.getMethod("getRecordComponents", null), 4, false);
            } catch (NoSuchMethodException unused) {
                c2959j = new C2959j((Object) bool, (Object) bool, (Object) bool, (Object) bool, 4, false);
            }
            AbstractC2083t.f29451c = c2959j;
        }
        Method method = (Method) c2959j.f42403b;
        if (method != null) {
            Object invoke = method.invoke(clazz, null);
            Intrinsics.b(invoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) invoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String toString() {
        return r.class.getName() + ": " + this.f45513a;
    }
}
