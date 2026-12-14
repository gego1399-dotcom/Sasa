package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C4073c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public abstract class A {
    public static Collection a(Object obj) {
        if ((obj instanceof Lj.a) && !(obj instanceof Lj.b)) {
            h(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            Intrinsics.i(e10, A.class.getName());
            throw e10;
        }
    }

    public static List b(List list) {
        if ((list instanceof Lj.a) && !(list instanceof Lj.c)) {
            h(list, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return list;
        } catch (ClassCastException e10) {
            Intrinsics.i(e10, A.class.getName());
            throw e10;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof Lj.a) && !(obj instanceof Lj.d)) {
            h(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            Intrinsics.i(e10, A.class.getName());
            throw e10;
        }
    }

    public static Set d(Object obj) {
        if ((obj instanceof Lj.a) && !(obj instanceof Lj.e)) {
            h(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            Intrinsics.i(e10, A.class.getName());
            throw e10;
        }
    }

    public static void e(int i10, Object obj) {
        if (obj == null || f(i10, obj)) {
            return;
        }
        h(obj, "kotlin.jvm.functions.Function" + i10);
        throw null;
    }

    public static boolean f(int i10, Object obj) {
        if (obj instanceof kotlin.e) {
            if ((obj instanceof g ? ((g) obj).getArity() : obj instanceof Function0 ? 0 : obj instanceof Function1 ? 1 : obj instanceof Function2 ? 2 : obj instanceof Kj.n ? 3 : obj instanceof Kj.o ? 4 : obj instanceof Kj.p ? 5 : obj instanceof Kj.q ? 6 : obj instanceof Kj.r ? 7 : obj instanceof Kj.s ? 8 : obj instanceof Kj.t ? 9 : obj instanceof Kj.a ? 10 : obj instanceof Kj.b ? 11 : obj instanceof Kj.c ? 12 : obj instanceof Kj.d ? 13 : obj instanceof Kj.e ? 14 : obj instanceof Kj.f ? 15 : obj instanceof Kj.g ? 16 : obj instanceof Kj.h ? 17 : obj instanceof Kj.i ? 18 : obj instanceof Kj.j ? 19 : obj instanceof Kj.k ? 20 : obj instanceof Kj.l ? 21 : obj instanceof Kj.m ? 22 : -1) == i10) {
                return true;
            }
        }
        return false;
    }

    public static final C4073c g(Object[] array) {
        Intrinsics.d(array, "array");
        return new C4073c(array);
    }

    public static void h(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(j0.f.i(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        Intrinsics.i(classCastException, A.class.getName());
        throw classCastException;
    }
}
