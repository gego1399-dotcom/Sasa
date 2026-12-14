package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1331e {

    /* renamed from: c, reason: collision with root package name */
    public static final C1331e f21717c = new C1331e();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f21718a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f21719b = new HashMap();

    public static void c(HashMap hashMap, C1330d c1330d, EnumC1342p enumC1342p, Class cls) {
        EnumC1342p enumC1342p2 = (EnumC1342p) hashMap.get(c1330d);
        if (enumC1342p2 == null || enumC1342p == enumC1342p2) {
            if (enumC1342p2 == null) {
                hashMap.put(c1330d, enumC1342p);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c1330d.f21714b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC1342p2 + ", new value " + enumC1342p);
    }

    public final C1329c a(Class cls, Method[] methodArr) {
        int i10;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f21718a;
        if (superclass != null) {
            C1329c c1329c = (C1329c) hashMap2.get(superclass);
            if (c1329c == null) {
                c1329c = a(superclass, null);
            }
            hashMap.putAll(c1329c.f21707b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C1329c c1329c2 = (C1329c) hashMap2.get(cls2);
            if (c1329c2 == null) {
                c1329c2 = a(cls2, null);
            }
            for (Map.Entry entry : c1329c2.f21707b.entrySet()) {
                c(hashMap, (C1330d) entry.getKey(), (EnumC1342p) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e10) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
            }
        }
        boolean z5 = false;
        for (Method method : methodArr) {
            L l10 = (L) method.getAnnotation(L.class);
            if (l10 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!InterfaceC1349x.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                EnumC1342p value = l10.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC1342p.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != EnumC1342p.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                c(hashMap, new C1330d(i10, method), value, cls);
                z5 = true;
            }
        }
        C1329c c1329c3 = new C1329c(hashMap);
        hashMap2.put(cls, c1329c3);
        this.f21719b.put(cls, Boolean.valueOf(z5));
        return c1329c3;
    }

    public final boolean b(Class cls) {
        HashMap hashMap = this.f21719b;
        Boolean bool = (Boolean) hashMap.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            for (Method method : declaredMethods) {
                if (((L) method.getAnnotation(L.class)) != null) {
                    a(cls, declaredMethods);
                    return true;
                }
            }
            hashMap.put(cls, Boolean.FALSE);
            return false;
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }
}
