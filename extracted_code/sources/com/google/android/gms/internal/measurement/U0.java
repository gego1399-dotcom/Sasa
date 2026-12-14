package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class U0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2215k0 f29989a;

    static {
        int i10 = O.f29847a;
        f29989a = new C2215k0(1);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void b(Object obj, Object obj2) {
        AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) obj;
        Z0 z02 = abstractC2245n0.zzc;
        Z0 z03 = ((AbstractC2245n0) obj2).zzc;
        Z0 z04 = Z0.f30108f;
        if (!z04.equals(z03)) {
            if (z04.equals(z02)) {
                int i10 = z02.f30109a + z03.f30109a;
                int[] copyOf = Arrays.copyOf(z02.f30110b, i10);
                System.arraycopy(z03.f30110b, 0, copyOf, z02.f30109a, z03.f30109a);
                Object[] copyOf2 = Arrays.copyOf(z02.f30111c, i10);
                System.arraycopy(z03.f30111c, 0, copyOf2, z02.f30109a, z03.f30109a);
                z02 = new Z0(i10, copyOf, copyOf2, true);
            } else {
                z02.getClass();
                if (!z03.equals(z04)) {
                    if (!z02.f30113e) {
                        throw new UnsupportedOperationException();
                    }
                    int i11 = z02.f30109a + z03.f30109a;
                    z02.e(i11);
                    System.arraycopy(z03.f30110b, 0, z02.f30110b, z02.f30109a, z03.f30109a);
                    System.arraycopy(z03.f30111c, 0, z02.f30111c, z02.f30109a, z03.f30109a);
                    z02.f30109a = i11;
                }
            }
        }
        abstractC2245n0.zzc = z02;
    }

    public static Object c(Object obj, int i10, InterfaceC2344x0 interfaceC2344x0, InterfaceC2275q0 interfaceC2275q0, Object obj2, C2215k0 c2215k0) {
        if (interfaceC2275q0 == null) {
            return obj2;
        }
        if (interfaceC2344x0 == null) {
            Iterator it = interfaceC2344x0.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!interfaceC2275q0.a(intValue)) {
                    if (obj2 == null) {
                        c2215k0.getClass();
                        obj2 = C2215k0.e(obj);
                    }
                    c2215k0.getClass();
                    ((Z0) obj2).d(i10 << 3, Long.valueOf(intValue));
                    it.remove();
                }
            }
            return obj2;
        }
        int size = interfaceC2344x0.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) interfaceC2344x0.get(i12);
            int intValue2 = num.intValue();
            if (interfaceC2275q0.a(intValue2)) {
                if (i12 != i11) {
                    interfaceC2344x0.set(i11, num);
                }
                i11++;
            } else {
                if (obj2 == null) {
                    c2215k0.getClass();
                    obj2 = C2215k0.e(obj);
                }
                c2215k0.getClass();
                ((Z0) obj2).d(i10 << 3, Long.valueOf(intValue2));
            }
        }
        if (i11 != size) {
            interfaceC2344x0.subList(i11, size).clear();
        }
        return obj2;
    }

    public static int d(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof D0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2135c0.o0(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        D0 d02 = (D0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2135c0.o0(d02.n(i10));
            i10++;
        }
        return i12;
    }

    public static int e(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof D0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2135c0.o0(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        D0 d02 = (D0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2135c0.o0(d02.n(i10));
            i10++;
        }
        return i12;
    }

    public static int f(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof D0)) {
            int i11 = 0;
            while (i10 < size) {
                long longValue = ((Long) list.get(i10)).longValue();
                i11 += AbstractC2135c0.o0((longValue >> 63) ^ (longValue + longValue));
                i10++;
            }
            return i11;
        }
        D0 d02 = (D0) list;
        int i12 = 0;
        while (i10 < size) {
            long n = d02.n(i10);
            i12 += AbstractC2135c0.o0((n >> 63) ^ (n + n));
            i10++;
        }
        return i12;
    }

    public static int g(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2255o0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2135c0.o0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2135c0.o0(c2255o0.r(i10));
            i10++;
        }
        return i12;
    }

    public static int h(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2255o0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2135c0.o0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2135c0.o0(c2255o0.r(i10));
            i10++;
        }
        return i12;
    }

    public static int i(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2255o0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2135c0.n0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2135c0.n0(c2255o0.r(i10));
            i10++;
        }
        return i12;
    }

    public static int j(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2255o0)) {
            int i11 = 0;
            while (i10 < size) {
                int intValue = ((Integer) list.get(i10)).intValue();
                i11 += AbstractC2135c0.n0((intValue >> 31) ^ (intValue + intValue));
                i10++;
            }
            return i11;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        int i12 = 0;
        while (i10 < size) {
            int r5 = c2255o0.r(i10);
            i12 += AbstractC2135c0.n0((r5 >> 31) ^ (r5 + r5));
            i10++;
        }
        return i12;
    }

    public static int k(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2135c0.n0(i10 << 3) + 4) * size;
    }

    public static int l(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2135c0.n0(i10 << 3) + 8) * size;
    }
}
