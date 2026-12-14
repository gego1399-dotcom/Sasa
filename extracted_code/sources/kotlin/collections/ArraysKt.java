package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"kotlin/collections/ArraysKt__ArraysJVMKt", "kotlin/collections/ArraysKt__ArraysKt", "kotlin/collections/ArraysKt___ArraysJvmKt", "kotlin/collections/ArraysKt___ArraysKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
/* loaded from: classes.dex */
public final class ArraysKt extends ArraysKt___ArraysKt {
    private ArraysKt() {
    }

    public static Object[] A(int i10, int i11, Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        o.f(i11, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        Intrinsics.c(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static List B(int[] iArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(z.l(iArr.length));
        for (int i10 : iArr) {
            linkedHashSet.add(Integer.valueOf(i10));
        }
        return CollectionsKt.G0(linkedHashSet);
    }

    public static List C(byte[] bArr) {
        int length = bArr.length - 12;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(Rh.C.j(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length2 = bArr.length;
        if (length >= length2) {
            return e0(bArr);
        }
        if (length == 1) {
            return o.h(Byte.valueOf(bArr[length2 - 1]));
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = length2 - length; i10 < length2; i10++) {
            arrayList.add(Byte.valueOf(bArr[i10]));
        }
        return arrayList;
    }

    public static List D(Object[] objArr) {
        int length = objArr.length - 2;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(Rh.C.j(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length2 = objArr.length;
        if (length >= length2) {
            return k0(objArr);
        }
        if (length == 1) {
            return o.h(objArr[length2 - 1]);
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = length2 - length; i10 < length2; i10++) {
            arrayList.add(objArr[i10]);
        }
        return arrayList;
    }

    public static void E(int i10, int i11, Object obj, Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        Arrays.fill(objArr, i10, i11, obj);
    }

    public static void F(long[] jArr, long j10) {
        int length = jArr.length;
        Intrinsics.d(jArr, "<this>");
        Arrays.fill(jArr, 0, length, j10);
    }

    public static Object H(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object I(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static Qj.g J(byte[] bArr) {
        return new Qj.g(0, ArraysKt___ArraysKt.getLastIndex(bArr), 1);
    }

    public static Qj.g K(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        return new Qj.g(0, objArr.length - 1, 1);
    }

    public static int L(long[] jArr) {
        Intrinsics.d(jArr, "<this>");
        return jArr.length - 1;
    }

    public static Integer M(int i10, int[] iArr) {
        Intrinsics.d(iArr, "<this>");
        if (i10 < 0 || i10 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    public static Object N(int i10, Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        if (i10 < 0 || i10 >= objArr.length) {
            return null;
        }
        return objArr[i10];
    }

    public static int O(int i10, int[] iArr) {
        Intrinsics.d(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static int P(Object[] objArr, Object obj) {
        Intrinsics.d(objArr, "<this>");
        int i10 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i10 < length) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i10 < length2) {
            if (Intrinsics.areEqual(obj, objArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static String R(byte[] bArr, String str, int i10, Function1 function1, int i11) {
        if ((i11 & 1) != 0) {
            str = ", ";
        }
        String str2 = (i11 & 2) != 0 ? "" : "[";
        String str3 = (i11 & 4) == 0 ? "]" : "";
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        Intrinsics.d(bArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str2);
        int i12 = 0;
        for (byte b7 : bArr) {
            i12++;
            if (i12 > 1) {
                sb2.append((CharSequence) str);
            }
            if (i10 >= 0 && i12 > i10) {
                break;
            }
            if (function1 != null) {
                sb2.append((CharSequence) function1.invoke(Byte.valueOf(b7)));
            } else {
                sb2.append((CharSequence) String.valueOf((int) b7));
            }
        }
        if (i10 >= 0 && i12 > i10) {
            sb2.append((CharSequence) "...");
        }
        sb2.append((CharSequence) str3);
        return sb2.toString();
    }

    public static String S(Object[] objArr, String str, String str2, String str3, Function1 function1, int i10) {
        if ((i10 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i10 & 2) != 0 ? "" : str2;
        String str6 = (i10 & 4) != 0 ? "" : str3;
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        Intrinsics.d(objArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        ArraysKt___ArraysKt.l(objArr, sb2, str4, str5, str6, "...", function1);
        return sb2.toString();
    }

    public static Object T(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static byte[] U(byte[] bArr, byte[] elements) {
        Intrinsics.d(bArr, "<this>");
        Intrinsics.d(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] copyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, copyOf, length, length2);
        Intrinsics.checkNotNull(copyOf);
        return copyOf;
    }

    public static Object[] V(Object[] objArr, Object obj) {
        Intrinsics.d(objArr, "<this>");
        int length = objArr.length;
        Object[] copyOf = Arrays.copyOf(objArr, length + 1);
        copyOf[length] = obj;
        Intrinsics.checkNotNull(copyOf);
        return copyOf;
    }

    public static char W(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object X(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static List Y(Object[] objArr, Qj.g indices) {
        Intrinsics.d(objArr, "<this>");
        Intrinsics.d(indices, "indices");
        return indices.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : o(A(indices.f12957a, indices.f12958b + 1, objArr));
    }

    public static byte[] Z(byte[] bArr, Qj.g indices) {
        Intrinsics.d(bArr, "<this>");
        Intrinsics.d(indices, "indices");
        return indices.isEmpty() ? new byte[0] : ArraysKt___ArraysJvmKt.copyOfRange(bArr, indices.f12957a, indices.f12958b + 1);
    }

    public static void a0(Comparator comparator, Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        Intrinsics.d(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static void b0(Object[] objArr, Comparator comparator, int i10, int i11) {
        Intrinsics.d(objArr, "<this>");
        Intrinsics.d(comparator, "comparator");
        Arrays.sort(objArr, i10, i11, comparator);
    }

    public static List c0(short[] sArr, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(Rh.C.j(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i10 >= sArr.length) {
            return l0(sArr);
        }
        if (i10 == 1) {
            return o.h(Short.valueOf(sArr[0]));
        }
        ArrayList arrayList = new ArrayList(i10);
        int i11 = 0;
        for (short s6 : sArr) {
            arrayList.add(Short.valueOf(s6));
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return arrayList;
    }

    public static HashSet d0(Object[] objArr) {
        HashSet hashSet = new HashSet(z.l(objArr.length));
        ArraysKt___ArraysKt.m(objArr, hashSet);
        return hashSet;
    }

    public static List e0(byte[] bArr) {
        Intrinsics.d(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length == 1) {
            return o.h(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b7 : bArr) {
            arrayList.add(Byte.valueOf(b7));
        }
        return arrayList;
    }

    public static List f0(char[] cArr) {
        Intrinsics.d(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length == 1) {
            return o.h(Character.valueOf(cArr[0]));
        }
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c2 : cArr) {
            arrayList.add(Character.valueOf(c2));
        }
        return arrayList;
    }

    public static List g0(double[] dArr) {
        Intrinsics.d(dArr, "<this>");
        int length = dArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length == 1) {
            return o.h(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d7 : dArr) {
            arrayList.add(Double.valueOf(d7));
        }
        return arrayList;
    }

    public static List h0(float[] fArr) {
        Intrinsics.d(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length == 1) {
            return o.h(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f6 : fArr) {
            arrayList.add(Float.valueOf(f6));
        }
        return arrayList;
    }

    public static List i0(int[] iArr) {
        Intrinsics.d(iArr, "<this>");
        int length = iArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length == 1) {
            return o.h(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    public static List j0(long[] jArr) {
        Intrinsics.d(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length == 1) {
            return o.h(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j10 : jArr) {
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public static List k0(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? n0(objArr) : o.h(objArr[0]) : CollectionsKt__CollectionsKt.emptyList();
    }

    public static List l0(short[] sArr) {
        Intrinsics.d(sArr, "<this>");
        int length = sArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length == 1) {
            return o.h(Short.valueOf(sArr[0]));
        }
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s6 : sArr) {
            arrayList.add(Short.valueOf(s6));
        }
        return arrayList;
    }

    public static List m0(boolean[] zArr) {
        Intrinsics.d(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length == 1) {
            return o.h(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z5 : zArr) {
            arrayList.add(Boolean.valueOf(z5));
        }
        return arrayList;
    }

    public static Iterable n(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        return objArr.length == 0 ? CollectionsKt__CollectionsKt.emptyList() : new al.t(1, objArr);
    }

    public static ArrayList n0(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        return new ArrayList(new l(objArr, false));
    }

    public static List o(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        List asList = Arrays.asList(objArr);
        Intrinsics.c(asList, "asList(...)");
        return asList;
    }

    public static Set o0(Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return u.f50854a;
        }
        if (length == 1) {
            return o.i(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(z.l(objArr.length));
        ArraysKt___ArraysKt.m(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static al.k p(Object[] objArr) {
        return objArr.length == 0 ? al.d.f20061a : new al.r(1, objArr);
    }

    public static ArrayList p0(Object[] objArr, Object[] other) {
        Intrinsics.d(objArr, "<this>");
        Intrinsics.d(other, "other");
        int min = Math.min(objArr.length, other.length);
        ArrayList arrayList = new ArrayList(min);
        for (int i10 = 0; i10 < min; i10++) {
            arrayList.add(new Pair(objArr[i10], other[i10]));
        }
        return arrayList;
    }

    public static boolean q(char[] cArr, char c2) {
        int length = cArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (c2 == cArr[i10]) {
                break;
            }
            i10++;
        }
        return i10 >= 0;
    }

    public static boolean r(int[] iArr, int i10) {
        Intrinsics.d(iArr, "<this>");
        return O(i10, iArr) >= 0;
    }

    public static boolean s(Object[] objArr, Object obj) {
        Intrinsics.d(objArr, "<this>");
        return P(objArr, obj) >= 0;
    }

    public static void t(int i10, int i11, int i12, byte[] bArr, byte[] destination) {
        Intrinsics.d(bArr, "<this>");
        Intrinsics.d(destination, "destination");
        System.arraycopy(bArr, i11, destination, i10, i12 - i11);
    }

    public static void u(int i10, int i11, int i12, Object[] objArr, Object[] destination) {
        Intrinsics.d(objArr, "<this>");
        Intrinsics.d(destination, "destination");
        System.arraycopy(objArr, i11, destination, i10, i12 - i11);
    }

    public static void v(int i10, int i11, int[] iArr, int[] destination, int i12) {
        Intrinsics.d(iArr, "<this>");
        Intrinsics.d(destination, "destination");
        System.arraycopy(iArr, i11, destination, i10, i12 - i11);
    }

    public static void w(char[] cArr, char[] cArr2, int i10, int i11, int i12) {
        Intrinsics.d(cArr, "<this>");
        System.arraycopy(cArr, i11, cArr2, i10, i12 - i11);
    }

    public static void x(long[] jArr, long[] destination, int i10, int i11, int i12) {
        Intrinsics.d(jArr, "<this>");
        Intrinsics.d(destination, "destination");
        System.arraycopy(jArr, i11, destination, i10, i12 - i11);
    }

    public static /* synthetic */ void y(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = objArr.length;
        }
        u(0, i10, i11, objArr, objArr2);
    }

    public static /* synthetic */ void z(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = iArr.length;
        }
        v(i10, 0, iArr, iArr2, i11);
    }
}
