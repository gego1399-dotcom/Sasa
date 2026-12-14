package Vj;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class x implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Method f17091a;

    /* renamed from: b, reason: collision with root package name */
    public final List f17092b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f17093c;

    public x(Method method, List list) {
        this.f17091a = method;
        this.f17092b = list;
        Class<?> returnType = method.getReturnType();
        Intrinsics.c(returnType, "unboxMethod.returnType");
        this.f17093c = returnType;
    }

    @Override // Vj.e
    public final List a() {
        return this.f17092b;
    }

    @Override // Vj.e
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // Vj.e
    public final Type getReturnType() {
        return this.f17093c;
    }
}
