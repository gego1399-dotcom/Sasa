package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f21254a;

    /* renamed from: b, reason: collision with root package name */
    public static final f0 f21255b;

    /* renamed from: c, reason: collision with root package name */
    public static final h0 f21256c;

    static {
        Class<?> cls;
        Class<?> cls2;
        X x10 = X.f21243c;
        f0 f0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f21254a = cls;
        try {
            X x11 = X.f21243c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                f0Var = (f0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f21255b = f0Var;
        f21256c = new h0();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1291z) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += C1279m.g1(((Integer) list.get(i11)).intValue());
        }
        return i10;
    }

    public static int b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1279m.e1(i10) + 4) * size;
    }

    public static int c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1279m.e1(i10) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1291z) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += C1279m.g1(((Integer) list.get(i11)).intValue());
        }
        return i10;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += C1279m.g1(((Long) list.get(i11)).longValue());
        }
        return i10;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof AbstractC1291z)) {
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    i10 += C1279m.f1((intValue >> 31) ^ (intValue << 1));
                }
                return i10;
            }
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof H)) {
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    long longValue = ((Long) list.get(i11)).longValue();
                    i10 += C1279m.g1((longValue >> 63) ^ (longValue << 1));
                }
                return i10;
            }
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1291z) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += C1279m.f1(((Integer) list.get(i11)).intValue());
        }
        return i10;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += C1279m.g1(((Long) list.get(i11)).longValue());
        }
        return i10;
    }

    public static Object j(Object obj, int i10, A a2, Object obj2, f0 f0Var) {
        return obj2;
    }

    public static void k(f0 f0Var, Object obj, Object obj2) {
        ((h0) f0Var).getClass();
        AbstractC1290y abstractC1290y = (AbstractC1290y) obj;
        g0 g0Var = abstractC1290y.unknownFields;
        g0 g0Var2 = ((AbstractC1290y) obj2).unknownFields;
        g0 g0Var3 = g0.f21274f;
        if (!g0Var3.equals(g0Var2)) {
            if (g0Var3.equals(g0Var)) {
                int i10 = g0Var.f21275a + g0Var2.f21275a;
                int[] copyOf = Arrays.copyOf(g0Var.f21276b, i10);
                System.arraycopy(g0Var2.f21276b, 0, copyOf, g0Var.f21275a, g0Var2.f21275a);
                Object[] copyOf2 = Arrays.copyOf(g0Var.f21277c, i10);
                System.arraycopy(g0Var2.f21277c, 0, copyOf2, g0Var.f21275a, g0Var2.f21275a);
                g0Var = new g0(i10, copyOf, copyOf2, true);
            } else {
                g0Var.getClass();
                if (!g0Var2.equals(g0Var3)) {
                    if (!g0Var.f21279e) {
                        throw new UnsupportedOperationException();
                    }
                    int i11 = g0Var.f21275a + g0Var2.f21275a;
                    g0Var.a(i11);
                    System.arraycopy(g0Var2.f21276b, 0, g0Var.f21276b, g0Var.f21275a, g0Var2.f21275a);
                    System.arraycopy(g0Var2.f21277c, 0, g0Var.f21277c, g0Var.f21275a, g0Var2.f21275a);
                    g0Var.f21275a = i11;
                }
            }
        }
        abstractC1290y.unknownFields = g0Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1270d) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.l1(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            Logger logger = C1279m.f21299h;
            i12++;
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.j1(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void n(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1280n) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                double doubleValue = ((Double) list.get(i11)).doubleValue();
                c1279m.getClass();
                c1279m.q1(i10, Double.doubleToRawLongBits(doubleValue));
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            Logger logger = C1279m.f21299h;
            i12 += 8;
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.r1(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    public static void o(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1291z) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.s1(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C1279m.g1(((Integer) list.get(i13)).intValue());
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.t1(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public static void p(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1291z) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.o1(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).getClass();
            Logger logger = C1279m.f21299h;
            i12 += 4;
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.p1(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public static void q(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof H) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.q1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            Logger logger = C1279m.f21299h;
            i12 += 8;
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.r1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public static void r(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1286u) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                float floatValue = ((Float) list.get(i11)).floatValue();
                c1279m.getClass();
                c1279m.o1(i10, Float.floatToRawIntBits(floatValue));
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).getClass();
            Logger logger = C1279m.f21299h;
            i12 += 4;
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.p1(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    public static void s(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1291z) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.s1(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C1279m.g1(((Integer) list.get(i13)).intValue());
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.t1(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public static void t(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof H) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.A1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C1279m.g1(((Long) list.get(i13)).longValue());
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.B1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public static void u(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1291z) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.o1(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).getClass();
            Logger logger = C1279m.f21299h;
            i12 += 4;
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.p1(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public static void v(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof H) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.q1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            Logger logger = C1279m.f21299h;
            i12 += 8;
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.r1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public static void w(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1291z) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                int intValue = ((Integer) list.get(i11)).intValue();
                c1279m.y1(i10, (intValue >> 31) ^ (intValue << 1));
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            int intValue2 = ((Integer) list.get(i13)).intValue();
            i12 += C1279m.f1((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            int intValue3 = ((Integer) list.get(i11)).intValue();
            c1279m.z1((intValue3 >> 31) ^ (intValue3 << 1));
            i11++;
        }
    }

    public static void x(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof H) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                long longValue = ((Long) list.get(i11)).longValue();
                c1279m.A1(i10, (longValue >> 63) ^ (longValue << 1));
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            long longValue2 = ((Long) list.get(i13)).longValue();
            i12 += C1279m.g1((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            long longValue3 = ((Long) list.get(i11)).longValue();
            c1279m.B1((longValue3 >> 63) ^ (longValue3 << 1));
            i11++;
        }
    }

    public static void y(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof AbstractC1291z) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.y1(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C1279m.f1(((Integer) list.get(i13)).intValue());
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.z1(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public static void z(int i10, List list, J j10, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1279m c1279m = (C1279m) j10.f21218a;
        if (list instanceof H) {
            Re.j.t(list);
            if (!z5) {
                throw null;
            }
            c1279m.x1(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c1279m.A1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        c1279m.x1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C1279m.g1(((Long) list.get(i13)).longValue());
        }
        c1279m.z1(i12);
        while (i11 < list.size()) {
            c1279m.B1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }
}
