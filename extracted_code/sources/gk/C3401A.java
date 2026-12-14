package gk;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4672e;

/* renamed from: gk.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3401A extends z implements InterfaceC4672e {

    /* renamed from: a, reason: collision with root package name */
    public final Method f45477a;

    public C3401A(Method member) {
        Intrinsics.d(member, "member");
        this.f45477a = member;
    }

    @Override // gk.z
    public final Member b() {
        return this.f45477a;
    }

    public final Method f() {
        return this.f45477a;
    }

    public final AbstractC3405E g() {
        Type genericReturnType = this.f45477a.getGenericReturnType();
        Intrinsics.c(genericReturnType, "member.genericReturnType");
        boolean z5 = genericReturnType instanceof Class;
        if (z5) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new C3403C(cls);
            }
        }
        return ((genericReturnType instanceof GenericArrayType) || (z5 && ((Class) genericReturnType).isArray())) ? new j(genericReturnType) : genericReturnType instanceof WildcardType ? new H((WildcardType) genericReturnType) : new t(genericReturnType);
    }

    @Override // qk.InterfaceC4672e
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f45477a.getTypeParameters();
        Intrinsics.c(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    public final List h() {
        Method method = this.f45477a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Intrinsics.c(genericParameterTypes, "member.genericParameterTypes");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Intrinsics.c(parameterAnnotations, "member.parameterAnnotations");
        return d(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }
}
