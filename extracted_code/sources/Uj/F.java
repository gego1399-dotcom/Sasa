package Uj;

import ak.InterfaceC1168L;
import gk.AbstractC3410e;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import zk.C5435f;

/* loaded from: classes.dex */
public abstract class F implements kotlin.jvm.internal.d {

    /* renamed from: a, reason: collision with root package name */
    public static final Regex f16249a = new Regex("<v#(\\d+)>");

    public static Method A(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.areEqual(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.c(declaredMethods, "declaredMethods");
            for (Method method : declaredMethods) {
                if (Intrinsics.areEqual(method.getName(), str) && Intrinsics.areEqual(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static Method x(Class cls, String str, Class[] clsArr, Class cls2, boolean z5) {
        Method x10;
        if (z5) {
            clsArr[0] = cls;
        }
        Method A9 = A(cls, str, clsArr, cls2);
        if (A9 != null) {
            return A9;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (x10 = x(superclass, str, clsArr, cls2, z5)) != null) {
            return x10;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.c(interfaces, "interfaces");
        for (Class<?> superInterface : interfaces) {
            Intrinsics.c(superInterface, "superInterface");
            Method x11 = x(superInterface, str, clsArr, cls2, z5);
            if (x11 != null) {
                return x11;
            }
            if (z5) {
                Class P5 = com.bumptech.glide.c.P(superInterface.getName().concat("$DefaultImpls"), AbstractC3410e.d(superInterface));
                if (P5 != null) {
                    clsArr[0] = superInterface;
                    Method A10 = A(P5, str, clsArr, cls2);
                    if (A10 != null) {
                        return A10;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public static Constructor z(Class cls, ArrayList arrayList) {
        try {
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final void i(ArrayList arrayList, String str, boolean z5) {
        ArrayList w6 = w(str);
        arrayList.addAll(w6);
        int size = (w6.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class TYPE = Integer.TYPE;
            Intrinsics.c(TYPE, "TYPE");
            arrayList.add(TYPE);
        }
        if (!z5) {
            arrayList.add(Object.class);
        } else {
            arrayList.remove(DefaultConstructorMarker.class);
            arrayList.add(DefaultConstructorMarker.class);
        }
    }

    public final Method j(String name, String desc) {
        Method x10;
        Intrinsics.d(name, "name");
        Intrinsics.d(desc, "desc");
        if (Intrinsics.areEqual(name, "<init>")) {
            return null;
        }
        Class[] clsArr = (Class[]) w(desc).toArray(new Class[0]);
        Class y6 = y(StringsKt.D1(desc, ')', 0, 6) + 1, desc.length(), desc);
        Method x11 = x(o(), name, clsArr, y6, false);
        if (x11 != null) {
            return x11;
        }
        if (!o().isInterface() || (x10 = x(Object.class, name, clsArr, y6, false)) == null) {
            return null;
        }
        return x10;
    }

    public abstract Collection k();

    public abstract Collection l(C5435f c5435f);

    public abstract InterfaceC1168L m(int i10);

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0020 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection n(Jk.o r8, int r9) {
        /*
            r7 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            java.lang.String r0 = "belonginess"
            h1.AbstractC3533l.p(r9, r0)
            Uj.E r0 = new Uj.E
            r0.<init>(r7)
            r1 = 3
            r2 = 0
            java.util.Collection r8 = K0.c.D(r8, r2, r1)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r8 = r8.iterator()
        L20:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L55
            java.lang.Object r3 = r8.next()
            ak.j r3 = (ak.InterfaceC1191j) r3
            boolean r4 = r3 instanceof ak.InterfaceC1184c
            if (r4 == 0) goto L4e
            r4 = r3
            ak.c r4 = (ak.InterfaceC1184c) r4
            ak.n r5 = r4.getVisibility()
            ak.n r6 = ak.AbstractC1196o.f20045h
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto L4e
            boolean r4 = Re.j.a(r9, r4)
            if (r4 == 0) goto L4e
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            java.lang.Object r3 = r3.F0(r0, r4)
            Uj.s r3 = (Uj.AbstractC0961s) r3
            goto L4f
        L4e:
            r3 = r2
        L4f:
            if (r3 == 0) goto L20
            r1.add(r3)
            goto L20
        L55:
            java.util.List r8 = kotlin.collections.CollectionsKt.G0(r1)
            java.util.Collection r8 = (java.util.Collection) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Uj.F.n(Jk.o, int):java.util.Collection");
    }

    public Class o() {
        Class d7 = d();
        List list = AbstractC3410e.f45495a;
        Intrinsics.d(d7, "<this>");
        Class cls = (Class) AbstractC3410e.f45497c.get(d7);
        return cls == null ? d() : cls;
    }

    public abstract Collection p(C5435f c5435f);

    public final ArrayList w(String str) {
        int D12;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (str.charAt(i10) != ')') {
            int i11 = i10;
            while (str.charAt(i11) == '[') {
                i11++;
            }
            char charAt = str.charAt(i11);
            if (StringsKt.x1("VZCBSIFJD", charAt)) {
                D12 = i11 + 1;
            } else {
                if (charAt != 'L') {
                    throw new r0("Unknown type prefix in the method signature: ".concat(str));
                }
                D12 = StringsKt.D1(str, ';', i10, 4) + 1;
            }
            arrayList.add(y(i10, D12, str));
            i10 = D12;
        }
        return arrayList;
    }

    public final Class y(int i10, int i11, String str) {
        char charAt = str.charAt(i10);
        if (charAt == 'L') {
            ClassLoader d7 = AbstractC3410e.d(d());
            String substring = str.substring(i10 + 1, i11 - 1);
            Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            Class<?> loadClass = d7.loadClass(kotlin.text.p.j1(substring, '/', '.'));
            Intrinsics.c(loadClass, "jClass.safeClassLoader.l…d - 1).replace('/', '.'))");
            return loadClass;
        }
        if (charAt == '[') {
            return A0.e(y(i10 + 1, i11, str));
        }
        if (charAt == 'V') {
            Class TYPE = Void.TYPE;
            Intrinsics.c(TYPE, "TYPE");
            return TYPE;
        }
        if (charAt == 'Z') {
            return Boolean.TYPE;
        }
        if (charAt == 'C') {
            return Character.TYPE;
        }
        if (charAt == 'B') {
            return Byte.TYPE;
        }
        if (charAt == 'S') {
            return Short.TYPE;
        }
        if (charAt == 'I') {
            return Integer.TYPE;
        }
        if (charAt == 'F') {
            return Float.TYPE;
        }
        if (charAt == 'J') {
            return Long.TYPE;
        }
        if (charAt == 'D') {
            return Double.TYPE;
        }
        throw new r0("Unknown type prefix in the method signature: ".concat(str));
    }
}
