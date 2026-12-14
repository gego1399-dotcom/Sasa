package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.collections.C4073c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f21653a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f21654b = new HashMap();

    public static void a(Constructor constructor, InterfaceC1348w interfaceC1348w) {
        try {
            Object newInstance = constructor.newInstance(interfaceC1348w);
            Intrinsics.checkNotNull(newInstance);
            A.B.u(newInstance);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    public static int b(Class cls) {
        Constructor<?> constructor;
        HashMap hashMap = f21653a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i10 = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r32 = cls.getPackage();
                String className = cls.getCanonicalName();
                String name = r32 != null ? r32.getName() : "";
                Intrinsics.checkNotNull(name);
                if (name.length() != 0) {
                    Intrinsics.checkNotNull(className);
                    className = className.substring(name.length() + 1);
                    Intrinsics.c(className, "substring(...)");
                }
                Intrinsics.checkNotNull(className);
                Intrinsics.d(className, "className");
                String concat = kotlin.text.p.k1(className, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    concat = name + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException(e10);
            }
            HashMap hashMap2 = f21654b;
            if (constructor != null) {
                hashMap2.put(cls, kotlin.collections.o.h(constructor));
            } else if (!C1331e.f21717c.b(cls)) {
                Class superclass = cls.getSuperclass();
                if (superclass != null && InterfaceC1348w.class.isAssignableFrom(superclass)) {
                    Intrinsics.checkNotNull(superclass);
                    if (b(superclass) != 1) {
                        Object obj = hashMap2.get(superclass);
                        Intrinsics.checkNotNull(obj);
                        arrayList = new ArrayList((Collection) obj);
                    }
                }
                C4073c g8 = kotlin.jvm.internal.A.g(cls.getInterfaces());
                while (true) {
                    if (g8.hasNext()) {
                        Class cls2 = (Class) g8.next();
                        if (cls2 != null && InterfaceC1348w.class.isAssignableFrom(cls2)) {
                            Intrinsics.checkNotNull(cls2);
                            if (b(cls2) == 1) {
                                break;
                            }
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            Object obj2 = hashMap2.get(cls2);
                            Intrinsics.checkNotNull(obj2);
                            arrayList.addAll((Collection) obj2);
                        }
                    } else if (arrayList != null) {
                        hashMap2.put(cls, arrayList);
                    }
                }
            }
            i10 = 2;
        }
        hashMap.put(cls, Integer.valueOf(i10));
        return i10;
    }
}
