package Cj;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import vi.C5066c;

/* loaded from: classes4.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final C5066c f2762a;

    /* renamed from: b, reason: collision with root package name */
    public static C5066c f2763b;

    static {
        Object obj = null;
        f2762a = new C5066c(obj, obj, obj, 2);
    }

    public static final StackTraceElement a(a aVar) {
        int i10;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        e eVar = (e) aVar.getClass().getAnnotation(e.class);
        String str2 = null;
        if (eVar == null || eVar.v() < 1) {
            return null;
        }
        try {
            Field declaredField = aVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(aVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i10 = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i10 = -1;
        }
        int i11 = i10 >= 0 ? eVar.l()[i10] : -1;
        C5066c c5066c = f2763b;
        C5066c c5066c2 = f2762a;
        if (c5066c == null) {
            try {
                C5066c c5066c3 = new C5066c(Class.class.getDeclaredMethod("getModule", null), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), 2);
                f2763b = c5066c3;
                c5066c = c5066c3;
            } catch (Exception unused2) {
                f2763b = c5066c2;
                c5066c = c5066c2;
            }
        }
        if (c5066c != c5066c2 && (method = (Method) c5066c.f56856b) != null && (invoke = method.invoke(aVar.getClass(), null)) != null && (method2 = (Method) c5066c.f56857c) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = (Method) c5066c.f56858d;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = eVar.c();
        } else {
            str = str2 + '/' + eVar.c();
        }
        return new StackTraceElement(str, eVar.m(), eVar.f(), i11);
    }
}
