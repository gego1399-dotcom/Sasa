package Ig;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Set;

/* renamed from: Ig.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0518d {

    /* renamed from: a, reason: collision with root package name */
    public final Type f8028a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f8029b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8030c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f8031d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8032e;

    /* renamed from: f, reason: collision with root package name */
    public final r[] f8033f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8034g;

    public AbstractC0518d(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z5) {
        this.f8028a = Kg.f.a(type);
        this.f8029b = set;
        this.f8030c = obj;
        this.f8031d = method;
        this.f8032e = i11;
        this.f8033f = new r[i10 - i11];
        this.f8034g = z5;
    }

    public void a(M m, C0519e c0519e) {
        r[] rVarArr = this.f8033f;
        if (rVarArr.length > 0) {
            Method method = this.f8031d;
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            int length = genericParameterTypes.length;
            int i10 = this.f8032e;
            for (int i11 = i10; i11 < length; i11++) {
                Type type = ((ParameterizedType) genericParameterTypes[i11]).getActualTypeArguments()[0];
                Set f6 = Kg.f.f(parameterAnnotations[i11]);
                rVarArr[i11 - i10] = (S.b(this.f8028a, type) && this.f8029b.equals(f6)) ? m.c(c0519e, type, f6) : m.b(type, f6, null);
            }
        }
    }

    public Object b(y yVar) {
        throw new AssertionError();
    }

    public final Object c(Object obj) {
        r[] rVarArr = this.f8033f;
        Object[] objArr = new Object[rVarArr.length + 1];
        objArr[0] = obj;
        System.arraycopy(rVarArr, 0, objArr, 1, rVarArr.length);
        try {
            return this.f8031d.invoke(this.f8030c, objArr);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }

    public void d(E e10, Object obj) {
        throw new AssertionError();
    }
}
