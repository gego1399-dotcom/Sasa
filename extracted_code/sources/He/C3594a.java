package he;

import Rh.C;
import Yd.d;
import Yd.g;
import Yd.j;
import Yd.l;
import Yd.n;
import ge.k;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: he.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3594a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f46361a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f46362b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f46363c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f46364d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f46365e;

    public C3594a(Class cls) {
        this.f46361a = cls;
        cls.isAnnotationPresent(n.class);
        cls.isAnnotationPresent(j.class);
        this.f46362b = new HashMap();
        this.f46364d = new HashMap();
        this.f46363c = new HashMap();
        this.f46365e = new HashMap();
        try {
            cls.getDeclaredConstructor(null).setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        Method[] methods = cls.getMethods();
        int length = methods.length;
        int i10 = 0;
        while (true) {
            Class cls2 = Void.TYPE;
            if (i10 >= length) {
                for (Field field : cls.getFields()) {
                    if (!field.getDeclaringClass().equals(Object.class) && Modifier.isPublic(field.getModifiers()) && !Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers()) && !field.isAnnotationPresent(g.class)) {
                        String b7 = b(field);
                        a(b7 == null ? field.getName() : b7);
                    }
                }
                HashMap hashMap = new HashMap();
                Class cls3 = cls;
                do {
                    for (Method method : cls3.getDeclaredMethods()) {
                        if (method.getName().startsWith("set") && !method.getDeclaringClass().equals(Object.class) && !Modifier.isStatic(method.getModifiers()) && method.getReturnType().equals(cls2) && method.getParameterTypes().length == 1 && !method.isAnnotationPresent(g.class)) {
                            String d7 = d(method);
                            String str = (String) this.f46362b.get(d7.toLowerCase(Locale.US));
                            if (str == null) {
                                continue;
                            } else {
                                if (!str.equals(d7)) {
                                    throw new d("Found setter with invalid case-sensitive name: " + method.getName());
                                }
                                if (method.isBridge()) {
                                    hashMap.put(d7, method);
                                } else {
                                    Method method2 = (Method) this.f46364d.get(d7);
                                    Method method3 = (Method) hashMap.get(d7);
                                    if (method2 == null) {
                                        method.setAccessible(true);
                                        this.f46364d.put(d7, method);
                                    } else if (!c(method, method2) && (method3 == null || !c(method, method3))) {
                                        throw new d("Found a conflicting setters with name: " + method.getName() + " (conflicts with " + method2.getName() + " defined on " + method2.getDeclaringClass().getName() + ")");
                                    }
                                }
                            }
                        }
                    }
                    for (Field field2 : cls3.getDeclaredFields()) {
                        String b8 = b(field2);
                        b8 = b8 == null ? field2.getName() : b8;
                        if (this.f46362b.containsKey(b8.toLowerCase(Locale.US)) && !this.f46365e.containsKey(b8)) {
                            field2.setAccessible(true);
                            this.f46365e.put(b8, field2);
                        }
                    }
                    cls3 = cls3.getSuperclass();
                    if (cls3 == null) {
                        break;
                    }
                } while (!cls3.equals(Object.class));
                if (this.f46362b.isEmpty()) {
                    throw new d("No properties to serialize found on class ".concat(cls.getName()));
                }
                return;
            }
            Method method4 = methods[i10];
            if ((method4.getName().startsWith("get") || method4.getName().startsWith("is")) && !method4.getDeclaringClass().equals(Object.class) && Modifier.isPublic(method4.getModifiers()) && !Modifier.isStatic(method4.getModifiers()) && !method4.getReturnType().equals(cls2) && method4.getParameterTypes().length == 0 && !method4.isBridge() && !method4.isAnnotationPresent(g.class)) {
                String d8 = d(method4);
                a(d8);
                method4.setAccessible(true);
                if (this.f46363c.containsKey(d8)) {
                    throw new d("Found conflicting getters for name: " + method4.getName());
                }
                this.f46363c.put(d8, method4);
            }
            i10++;
        }
    }

    public static String b(AccessibleObject accessibleObject) {
        if (accessibleObject.isAnnotationPresent(l.class)) {
            return ((l) accessibleObject.getAnnotation(l.class)).value();
        }
        return null;
    }

    public static boolean c(Method method, Method method2) {
        k.b("Expected override from a base class", method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()));
        Class<?> returnType = method.getReturnType();
        Class cls = Void.TYPE;
        k.b("Expected void return type", returnType.equals(cls));
        k.b("Expected void return type", method2.getReturnType().equals(cls));
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] parameterTypes2 = method2.getParameterTypes();
        k.b("Expected exactly one parameter", parameterTypes.length == 1);
        k.b("Expected exactly one parameter", parameterTypes2.length == 1);
        return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
    }

    public static String d(Method method) {
        String b7 = b(method);
        if (b7 != null) {
            return b7;
        }
        String name = method.getName();
        String[] strArr = {"get", "set", "is"};
        String str = null;
        for (int i10 = 0; i10 < 3; i10++) {
            String str2 = strArr[i10];
            if (name.startsWith(str2)) {
                str = str2;
            }
        }
        if (str == null) {
            throw new IllegalArgumentException(C.p("Unknown Bean prefix for method: ", name));
        }
        char[] charArray = name.substring(str.length()).toCharArray();
        for (int i11 = 0; i11 < charArray.length && Character.isUpperCase(charArray[i11]); i11++) {
            charArray[i11] = Character.toLowerCase(charArray[i11]);
        }
        return new String(charArray);
    }

    public final void a(String str) {
        Locale locale = Locale.US;
        String str2 = (String) this.f46362b.put(str.toLowerCase(locale), str);
        if (str2 == null || str.equals(str2)) {
            return;
        }
        throw new d("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
    }
}
