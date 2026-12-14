package com.google.protobuf;

import com.google.android.gms.internal.identity.C2111q;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f33543a;

    /* renamed from: b, reason: collision with root package name */
    public static final E0 f33544b;

    /* renamed from: c, reason: collision with root package name */
    public static final E0 f33545c;

    /* renamed from: d, reason: collision with root package name */
    public static final G0 f33546d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f33543a = cls;
        f33544b = w(false);
        f33545c = w(true);
        f33546d = new G0();
    }

    public static void A(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.z(i10, list, z5);
    }

    public static void B(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.D(i10, list, z5);
    }

    public static void C(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.I(i10, list, z5);
    }

    public static void D(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.K(i10, list, z5);
    }

    public static void E(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.M(i10, list, z5);
    }

    public static void F(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.Q(i10, list, z5);
    }

    public static void G(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.S(i10, list, z5);
    }

    public static void H(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.X(i10, list, z5);
    }

    public static void I(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.Z(i10, list, z5);
    }

    public static void J(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.b0(i10, list, z5);
    }

    public static void K(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.d0(i10, list, z5);
    }

    public static void L(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.i0(i10, list, z5);
    }

    public static void M(int i10, List list, C2111q c2111q, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2111q.k0(i10, list, z5);
    }

    public static int a(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int D02 = AbstractC2680t.D0(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            D02 += AbstractC2680t.f0((AbstractC2663k) list.get(i11));
        }
        return D02;
    }

    public static int b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2680t.D0(i10) * size) + c(list);
    }

    public static int c(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2680t.i0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        K k10 = (K) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2680t.i0(k10.t(i10));
            i10++;
        }
        return i12;
    }

    public static int d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC2680t.j0(i10) * size;
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static int f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC2680t.k0(i10) * size;
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static int h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2680t.D0(i10) * size) + i(list);
    }

    public static int i(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2680t.o0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        K k10 = (K) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2680t.o0(k10.t(i10));
            i10++;
        }
        return i12;
    }

    public static int j(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC2680t.D0(i10) * list.size()) + k(list);
    }

    public static int k(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2650d0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2680t.q0(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        C2650d0 c2650d0 = (C2650d0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2680t.q0(c2650d0.t(i10));
            i10++;
        }
        return i12;
    }

    public static int l(int i10, List list, y0 y0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int D02 = AbstractC2680t.D0(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            D02 += AbstractC2680t.t0((InterfaceC2668m0) list.get(i11), y0Var);
        }
        return D02;
    }

    public static int m(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2680t.D0(i10) * size) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2680t.y0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        K k10 = (K) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2680t.y0(k10.t(i10));
            i10++;
        }
        return i12;
    }

    public static int o(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2680t.D0(i10) * size) + p(list);
    }

    public static int p(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2650d0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2680t.A0(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        C2650d0 c2650d0 = (C2650d0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2680t.A0(c2650d0.t(i10));
            i10++;
        }
        return i12;
    }

    public static int q(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int D02 = AbstractC2680t.D0(i10) * size;
        if (!(list instanceof Z)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                D02 = (obj instanceof AbstractC2663k ? AbstractC2680t.f0((AbstractC2663k) obj) : AbstractC2680t.C0((String) obj)) + D02;
                i11++;
            }
            return D02;
        }
        Z z5 = (Z) list;
        while (i11 < size) {
            Object j10 = z5.j(i11);
            D02 = (j10 instanceof AbstractC2663k ? AbstractC2680t.f0((AbstractC2663k) j10) : AbstractC2680t.C0((String) j10)) + D02;
            i11++;
        }
        return D02;
    }

    public static int r(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2680t.D0(i10) * size) + s(list);
    }

    public static int s(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2680t.F0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        K k10 = (K) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2680t.F0(k10.t(i10));
            i10++;
        }
        return i12;
    }

    public static int t(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2680t.D0(i10) * size) + u(list);
    }

    public static int u(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2650d0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2680t.H0(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        C2650d0 c2650d0 = (C2650d0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2680t.H0(c2650d0.t(i10));
            i10++;
        }
        return i12;
    }

    public static Object v(Object obj, int i10, List list, P p10, Object obj2, E0 e02) {
        if (p10 == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!p10.isInRange(intValue)) {
                    obj2 = z(obj, i10, intValue, obj2, e02);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int intValue2 = num.intValue();
            if (p10.isInRange(intValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = z(obj, i10, intValue2, obj2, e02);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }

    public static E0 w(boolean z5) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (E0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z5));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void x(E0 e02, Object obj, Object obj2) {
        ((G0) e02).getClass();
        J j10 = (J) obj;
        F0 f02 = j10.unknownFields;
        F0 f03 = ((J) obj2).unknownFields;
        F0 f04 = F0.f33373f;
        if (!f04.equals(f03)) {
            if (f04.equals(f02)) {
                f02 = F0.e(f02, f03);
            } else {
                f02.getClass();
                if (!f03.equals(f04)) {
                    f02.a();
                    int i10 = f02.f33374a + f03.f33374a;
                    f02.b(i10);
                    System.arraycopy(f03.f33375b, 0, f02.f33375b, f02.f33374a, f03.f33374a);
                    System.arraycopy(f03.f33376c, 0, f02.f33376c, f02.f33374a, f03.f33374a);
                    f02.f33374a = i10;
                }
            }
        }
        j10.unknownFields = f02;
    }

    public static boolean y(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object z(Object obj, int i10, int i11, Object obj2, E0 e02) {
        if (obj2 == null) {
            obj2 = e02.a(obj);
        }
        ((G0) e02).getClass();
        ((F0) obj2).f(B0.W(i10, 0), Long.valueOf(i11));
        return obj2;
    }
}
