package kotlin.collections;

import A.P;
import Ak.J;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"kotlin/collections/CollectionsKt__CollectionsJVMKt", "kotlin/collections/CollectionsKt__CollectionsKt", "kotlin/collections/CollectionsKt__IterablesKt", "kotlin/collections/CollectionsKt__IteratorsJVMKt", "kotlin/collections/CollectionsKt__IteratorsKt", "kotlin/collections/CollectionsKt__MutableCollectionsJVMKt", "kotlin/collections/CollectionsKt__MutableCollectionsKt", "kotlin/collections/CollectionsKt__ReversedViewsKt", "kotlin/collections/CollectionsKt___CollectionsJvmKt", "kotlin/collections/CollectionsKt___CollectionsKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
/* loaded from: classes.dex */
public final class CollectionsKt extends CollectionsKt___CollectionsKt {
    private CollectionsKt() {
    }

    public static al.r A(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        return new al.r(2, iterable);
    }

    public static List A0(int i10, List list) {
        Intrinsics.d(list, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(Rh.C.j(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int size = list.size();
        if (i10 >= size) {
            return G0(list);
        }
        if (i10 == 1) {
            return o.h(V(list));
        }
        ArrayList arrayList = new ArrayList(i10);
        if (list instanceof RandomAccess) {
            for (int i11 = size - i10; i11 < size; i11++) {
                arrayList.add(list.get(i11));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i10);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static int B(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        Intrinsics.d(arrayList, "<this>");
        int size2 = arrayList.size();
        int i10 = 0;
        if (size < 0) {
            throw new IllegalArgumentException(j0.f.e(0, size, "fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException(j0.f.e(size, size2, "toIndex (", ") is greater than size (", ")."));
        }
        int i11 = size - 1;
        while (i10 <= i11) {
            int i12 = (i10 + i11) >>> 1;
            int D10 = P4.y.D((Comparable) arrayList.get(i12), comparable);
            if (D10 < 0) {
                i10 = i12 + 1;
            } else {
                if (D10 <= 0) {
                    return i12;
                }
                i11 = i12 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static void B0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static boolean[] C0(Collection collection) {
        Intrinsics.d(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            zArr[i10] = ((Boolean) it.next()).booleanValue();
            i10++;
        }
        return zArr;
    }

    public static boolean D(Iterable iterable, Object obj) {
        Intrinsics.d(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : Q(iterable, obj) >= 0;
    }

    public static float[] D0(Collection collection) {
        Intrinsics.d(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            fArr[i10] = ((Number) it.next()).floatValue();
            i10++;
        }
        return fArr;
    }

    public static List E(Iterable iterable, int i10) {
        ArrayList arrayList;
        Intrinsics.d(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(Rh.C.j(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return G0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i10;
            if (size <= 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (size == 1) {
                return o.h(U(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i10 < size2) {
                        arrayList.add(list.get(i10));
                        i10++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i10);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i11 = 0;
        for (Object obj : iterable) {
            if (i11 >= i10) {
                arrayList.add(obj);
            } else {
                i11++;
            }
        }
        return CollectionsKt__CollectionsKt.l(arrayList);
    }

    public static HashSet E0(ArrayList arrayList) {
        Intrinsics.d(arrayList, "<this>");
        HashSet hashSet = new HashSet(z.l(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 12)));
        CollectionsKt___CollectionsKt.v(arrayList, hashSet);
        return hashSet;
    }

    public static List F(List list) {
        Intrinsics.d(list, "<this>");
        List list2 = list;
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return z0(list2, size);
    }

    public static int[] F0(Collection collection) {
        Intrinsics.d(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = ((Number) it.next()).intValue();
            i10++;
        }
        return iArr;
    }

    public static Object G(Iterable iterable, int i10) {
        Intrinsics.d(iterable, "<this>");
        boolean z5 = iterable instanceof List;
        if (z5) {
            return ((List) iterable).get(i10);
        }
        K.p pVar = new K.p(i10, 3);
        if (z5) {
            List list = (List) iterable;
            if (i10 >= 0 && i10 < list.size()) {
                return list.get(i10);
            }
            pVar.invoke(Integer.valueOf(i10));
            throw null;
        }
        if (i10 < 0) {
            pVar.invoke(Integer.valueOf(i10));
            throw null;
        }
        int i11 = 0;
        for (Object obj : iterable) {
            int i12 = i11 + 1;
            if (i10 == i11) {
                return obj;
            }
            i11 = i12;
        }
        pVar.invoke(Integer.valueOf(i10));
        throw null;
    }

    public static List G0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return CollectionsKt__CollectionsKt.l(CollectionsKt___CollectionsKt.w(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (size != 1) {
            return I0(collection);
        }
        return o.h(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static ArrayList H(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static long[] H0(Collection collection) {
        Intrinsics.d(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = ((Number) it.next()).longValue();
            i10++;
        }
        return jArr;
    }

    public static Object I(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if (iterable instanceof List) {
            return J((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static ArrayList I0(Collection collection) {
        Intrinsics.d(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Object J(List list) {
        Intrinsics.d(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static LinkedHashSet J0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        CollectionsKt___CollectionsKt.v(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Object K(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Set K0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return o.i(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(z.l(collection.size()));
                CollectionsKt___CollectionsKt.v(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            CollectionsKt___CollectionsKt.v(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : o.i(linkedHashSet2.iterator().next());
            }
        }
        return u.f50854a;
    }

    public static Object L(List list) {
        Intrinsics.d(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static LinkedHashSet L0(LinkedHashSet linkedHashSet, LinkedHashSet other) {
        Intrinsics.d(linkedHashSet, "<this>");
        Intrinsics.d(other, "other");
        LinkedHashSet J02 = J0(linkedHashSet);
        CollectionsKt__MutableCollectionsKt.addAll(J02, other);
        return J02;
    }

    public static ArrayList M(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) it.next());
        }
        return arrayList;
    }

    public static ArrayList M0(ArrayList arrayList, Function1 transform) {
        Intrinsics.d(transform, "transform");
        za.i.i(2, 1);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList((size % 1 == 0 ? 0 : 1) + size);
        C4075e c4075e = new C4075e(arrayList);
        for (int i10 = 0; i10 >= 0 && i10 < size; i10++) {
            int i11 = size - i10;
            if (2 <= i11) {
                i11 = 2;
            }
            if (i11 < 2) {
                break;
            }
            c4075e.n(i10, i11 + i10);
            arrayList2.add(transform.invoke(c4075e));
        }
        return arrayList2;
    }

    public static Qj.g N(Collection collection) {
        Intrinsics.d(collection, "<this>");
        return new Qj.g(0, collection.size() - 1, 1);
    }

    public static al.t N0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        return new al.t(2, new com.deliveryhero.perseus.e(16, iterable));
    }

    public static int O(List list) {
        Intrinsics.d(list, "<this>");
        return list.size() - 1;
    }

    public static ArrayList O0(Iterable iterable, Iterable other) {
        Intrinsics.d(iterable, "<this>");
        Intrinsics.d(other, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static Object P(int i10, List list) {
        Intrinsics.d(list, "<this>");
        if (i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    public static int Q(Iterable iterable, Object obj) {
        Intrinsics.d(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i10 = 0;
        for (Object obj2 : iterable) {
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(obj, obj2)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static LinkedHashSet R(Iterable iterable, Iterable other) {
        Intrinsics.d(iterable, "<this>");
        Intrinsics.d(other, "other");
        Collection o3 = CollectionsKt__MutableCollectionsKt.o(other);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : iterable) {
            if (o3.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public static /* synthetic */ void S(Iterable iterable, StringBuilder sb2, String str, String str2, String str3, Function1 function1, int i10) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        if ((i10 & 64) != 0) {
            function1 = null;
        }
        CollectionsKt___CollectionsKt.u(iterable, sb2, str, str2, str3, "...", function1);
    }

    public static String T(Iterable iterable, String str, String str2, String str3, Function1 function1, int i10) {
        if ((i10 & 1) != 0) {
            str = ", ";
        }
        String separator = str;
        String prefix = (i10 & 2) != 0 ? "" : str2;
        String str4 = (i10 & 4) != 0 ? "" : str3;
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        Intrinsics.d(iterable, "<this>");
        Intrinsics.d(separator, "separator");
        Intrinsics.d(prefix, "prefix");
        StringBuilder sb2 = new StringBuilder();
        CollectionsKt___CollectionsKt.u(iterable, sb2, separator, prefix, str4, "...", function1);
        return sb2.toString();
    }

    public static Object U(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if (iterable instanceof List) {
            return V((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object V(List list) {
        Intrinsics.d(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(O(list));
    }

    public static Object W(List list) {
        Intrinsics.d(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static List X(Object obj) {
        return obj != null ? o.h(obj) : CollectionsKt__CollectionsKt.emptyList();
    }

    public static List Y(Object... elements) {
        Intrinsics.d(elements, "elements");
        return ArraysKt___ArraysKt.filterNotNull(elements);
    }

    public static ArrayList Z(Collection collection, Function1 transform) {
        Intrinsics.d(transform, "transform");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    public static Comparable a0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable b0(Collection collection) {
        Intrinsics.d(collection, "<this>");
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable c0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Float d0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float floatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            floatValue = Math.min(floatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(floatValue);
    }

    public static ArrayList e0(List list, Object obj) {
        Intrinsics.d(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        boolean z5 = false;
        for (Object obj2 : list) {
            boolean z6 = true;
            if (!z5 && Intrinsics.areEqual(obj2, obj)) {
                z5 = true;
                z6 = false;
            }
            if (z6) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static ArrayList f0(Object... elements) {
        Intrinsics.d(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new l(elements, true));
    }

    public static ArrayList g0(Iterable iterable, Iterable elements) {
        Intrinsics.d(iterable, "<this>");
        Intrinsics.d(elements, "elements");
        if (iterable instanceof Collection) {
            return h0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, iterable);
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, elements);
        return arrayList;
    }

    public static ArrayList h0(Collection collection, Iterable elements) {
        Intrinsics.d(collection, "<this>");
        Intrinsics.d(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List i0(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return CollectionsKt___CollectionsKt.plus((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    public static void j0(Iterable iterable, Function1 predicate) {
        Intrinsics.d(iterable, "<this>");
        Intrinsics.d(predicate, "predicate");
        CollectionsKt__MutableCollectionsKt.p(iterable, predicate, true);
    }

    public static void k0(List list, Function1 predicate) {
        int O6;
        Intrinsics.d(list, "<this>");
        Intrinsics.d(predicate, "predicate");
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof Lj.a) && !(list instanceof Lj.b)) {
                kotlin.jvm.internal.A.h(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            try {
                CollectionsKt__MutableCollectionsKt.p(list, predicate, true);
                return;
            } catch (ClassCastException e10) {
                Intrinsics.i(e10, kotlin.jvm.internal.A.class.getName());
                throw e10;
            }
        }
        int O10 = O(list);
        int i10 = 0;
        if (O10 >= 0) {
            int i11 = 0;
            while (true) {
                Object obj = list.get(i10);
                if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                    if (i11 != i10) {
                        list.set(i11, obj);
                    }
                    i11++;
                }
                if (i10 == O10) {
                    break;
                } else {
                    i10++;
                }
            }
            i10 = i11;
        }
        if (i10 >= list.size() || i10 > (O6 = O(list))) {
            return;
        }
        while (true) {
            list.remove(O6);
            if (O6 == i10) {
                return;
            } else {
                O6--;
            }
        }
    }

    public static Object l0(ArrayList arrayList) {
        Intrinsics.d(arrayList, "<this>");
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.remove(0);
    }

    public static Object m0(List list) {
        Intrinsics.d(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(O(list));
    }

    public static Object n0(AbstractList abstractList) {
        Intrinsics.d(abstractList, "<this>");
        if (abstractList.isEmpty()) {
            return null;
        }
        return abstractList.remove(O(abstractList));
    }

    public static void o0(J j10, P p10) {
        CollectionsKt__MutableCollectionsKt.p(j10, p10, false);
    }

    public static List p0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return G0(iterable);
        }
        List w6 = CollectionsKt___CollectionsKt.w(iterable);
        Collections.reverse(w6);
        return w6;
    }

    public static Object q0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if (iterable instanceof List) {
            return r0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static Object r0(List list) {
        Intrinsics.d(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static Object s0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object t0(List list) {
        Intrinsics.d(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List u0(List list, Qj.g gVar) {
        return gVar.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : G0(list.subList(gVar.f12957a, gVar.f12958b + 1));
    }

    public static List v0(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List w6 = CollectionsKt___CollectionsKt.w(iterable);
            p.m(w6);
            return w6;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return G0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        Intrinsics.d(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return ArraysKt.o(array);
    }

    public static List w0(Iterable iterable, Comparator comparator) {
        Intrinsics.d(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List w6 = CollectionsKt___CollectionsKt.w(iterable);
            p.n(comparator, w6);
            return w6;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return G0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        ArraysKt.a0(comparator, array);
        return ArraysKt.o(array);
    }

    public static void x(AbstractList abstractList, Object[] elements) {
        Intrinsics.d(abstractList, "<this>");
        Intrinsics.d(elements, "elements");
        abstractList.addAll(ArraysKt.o(elements));
    }

    public static double x0(Collection collection) {
        Intrinsics.d(collection, "<this>");
        Iterator it = collection.iterator();
        double d7 = 0.0d;
        while (it.hasNext()) {
            d7 += ((Number) it.next()).doubleValue();
        }
        return d7;
    }

    public static int y0(Collection collection) {
        Intrinsics.d(collection, "<this>");
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((Number) it.next()).intValue();
        }
        return i10;
    }

    public static ArrayList z(Object... elements) {
        Intrinsics.d(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new l(elements, true));
    }

    public static List z0(Iterable iterable, int i10) {
        Intrinsics.d(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(Rh.C.j(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return G0(iterable);
            }
            if (i10 == 1) {
                return o.h(I(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return CollectionsKt__CollectionsKt.l(arrayList);
    }
}
