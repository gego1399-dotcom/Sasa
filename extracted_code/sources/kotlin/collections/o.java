package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import xj.C5218b;
import xj.C5222f;
import xj.C5226j;

/* loaded from: classes.dex */
public abstract class o {
    public static C5218b a(C5218b c5218b) {
        c5218b.w();
        c5218b.f57663c = true;
        return c5218b.f57662b > 0 ? c5218b : C5218b.f57660d;
    }

    public static C5226j b(C5226j c5226j) {
        C5222f c5222f = c5226j.f57686a;
        c5222f.b();
        return c5222f.f57676i > 0 ? c5226j : C5226j.f57685b;
    }

    public static void c(int i10, int i11, int i12) {
        if (i10 < 0 || i11 > i12) {
            StringBuilder k10 = j0.f.k(i10, i11, "startIndex: ", ", endIndex: ", ", size: ");
            k10.append(i12);
            throw new IndexOutOfBoundsException(k10.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(j0.f.g(i10, "startIndex: ", i11, " > endIndex: "));
        }
    }

    public static void d(int i10, int i11, int i12) {
        if (i10 < 0 || i11 > i12) {
            StringBuilder k10 = j0.f.k(i10, i11, "fromIndex: ", ", toIndex: ", ", size: ");
            k10.append(i12);
            throw new IndexOutOfBoundsException(k10.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(j0.f.g(i10, "fromIndex: ", i11, " > toIndex: "));
        }
    }

    public static boolean e(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr != null && objArr2 != null && objArr.length == objArr2.length) {
            int length = objArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = objArr[i10];
                Object obj2 = objArr2[i10];
                if (obj != obj2) {
                    if (obj != null && obj2 != null) {
                        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                            if (!e((Object[]) obj, (Object[]) obj2)) {
                            }
                        } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                            if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            }
                        } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                            if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            }
                        } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                            if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            }
                        } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                            if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            }
                        } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                            if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            }
                        } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                            if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            }
                        } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                            if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            }
                        } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                            if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            }
                        } else if ((obj instanceof kotlin.n) && (obj2 instanceof kotlin.n)) {
                            if (!r0.r.d(((kotlin.n) obj).f(), ((kotlin.n) obj2).f())) {
                            }
                        } else if ((obj instanceof kotlin.t) && (obj2 instanceof kotlin.t)) {
                            if (!r0.r.b(((kotlin.t) obj).f(), ((kotlin.t) obj2).f())) {
                            }
                        } else if ((obj instanceof kotlin.o) && (obj2 instanceof kotlin.o)) {
                            if (!r0.r.c(((kotlin.o) obj).f(), ((kotlin.o) obj2).f())) {
                            }
                        } else if ((obj instanceof kotlin.q) && (obj2 instanceof kotlin.q)) {
                            if (!r0.r.e(((kotlin.q) obj).f(), ((kotlin.q) obj2).f())) {
                            }
                        } else if (!Intrinsics.areEqual(obj, obj2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final void f(int i10, int i11) {
        if (i10 > i11) {
            throw new IndexOutOfBoundsException(j0.f.e(i10, i11, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static C5218b g() {
        return new C5218b(10);
    }

    public static List h(Object obj) {
        List singletonList = Collections.singletonList(obj);
        Intrinsics.c(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static Set i(Object obj) {
        Set singleton = Collections.singleton(obj);
        Intrinsics.c(singleton, "singleton(...)");
        return singleton;
    }

    public static List j(ArrayList arrayList) {
        List w6 = CollectionsKt___CollectionsKt.w(arrayList);
        Collections.shuffle(w6);
        return w6;
    }

    public static Map k(LinkedHashMap linkedHashMap, C5.i iVar) {
        return new A(linkedHashMap, iVar);
    }
}
