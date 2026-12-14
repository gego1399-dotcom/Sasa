package gk;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: gk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3411f extends v {

    /* renamed from: a, reason: collision with root package name */
    public final Annotation f45499a;

    public C3411f(Annotation annotation) {
        Intrinsics.d(annotation, "annotation");
        this.f45499a = annotation;
    }

    public final ArrayList b() {
        Annotation annotation = this.f45499a;
        Method[] declaredMethods = A2.k.A(A2.k.r(annotation)).getDeclaredMethods();
        Intrinsics.c(declaredMethods, "annotation.annotationClass.java.declaredMethods");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object invoke = method.invoke(annotation, null);
            Intrinsics.c(invoke, "method.invoke(annotation)");
            C5435f e10 = C5435f.e(method.getName());
            Class<?> cls = invoke.getClass();
            List list = AbstractC3410e.f45495a;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new w(e10, (Enum) invoke) : invoke instanceof Annotation ? new C3413h(e10, (Annotation) invoke) : invoke instanceof Object[] ? new i(e10, (Object[]) invoke) : invoke instanceof Class ? new s(e10, (Class) invoke) : new y(e10, invoke));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3411f) {
            return this.f45499a == ((C3411f) obj).f45499a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f45499a);
    }

    public final String toString() {
        return C3411f.class.getName() + ": " + this.f45499a;
    }
}
