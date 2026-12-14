package com.google.android.gms.common.util;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import y.C5263f;
import y.C5264g;

/* loaded from: classes.dex */
public final class CollectionUtils {
    private CollectionUtils() {
    }

    public static Set a(int i10, boolean z5) {
        if (i10 <= (true != z5 ? 256 : 128)) {
            return new C5264g(i10);
        }
        return new HashSet(i10, true != z5 ? 1.0f : 0.75f);
    }

    public static Map b(int i10) {
        return i10 <= 256 ? new C5263f(i10) : new HashMap(i10, 1.0f);
    }

    public static boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    @Deprecated
    public static <T> List<T> listOf() {
        return Collections.EMPTY_LIST;
    }

    public static <K, V> Map<K, V> mapOf(K k10, V v10, K k11, V v11, K k12, V v12) {
        Map b7 = b(3);
        b7.put(k10, v10);
        b7.put(k11, v11);
        b7.put(k12, v12);
        return Collections.unmodifiableMap(b7);
    }

    public static <K, V> Map<K, V> mapOfKeyValueArrays(K[] kArr, V[] vArr) {
        int length = kArr.length;
        int length2 = vArr.length;
        if (length != length2) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 44 + String.valueOf(length2).length());
            sb2.append("Key and values array lengths not equal: ");
            sb2.append(length);
            sb2.append(" != ");
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (length == 0) {
            return Collections.EMPTY_MAP;
        }
        if (length == 1) {
            return Collections.singletonMap(kArr[0], vArr[0]);
        }
        Map b7 = b(length);
        for (int i10 = 0; i10 < kArr.length; i10++) {
            b7.put(kArr[i10], vArr[i10]);
        }
        return Collections.unmodifiableMap(b7);
    }

    public static <T> Set<T> mutableSetOfWithSize(int i10) {
        return i10 == 0 ? new C5264g(0) : a(i10, true);
    }

    @Deprecated
    public static <T> Set<T> setOf(T t9, T t10, T t11) {
        Set a2 = a(3, false);
        a2.add(t9);
        a2.add(t10);
        a2.add(t11);
        return Collections.unmodifiableSet(a2);
    }

    @Deprecated
    public static <T> List<T> listOf(T t9) {
        return Collections.singletonList(t9);
    }

    @Deprecated
    public static <T> List<T> listOf(T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.EMPTY_LIST;
        }
        if (length != 1) {
            return Collections.unmodifiableList(Arrays.asList(tArr));
        }
        return Collections.singletonList(tArr[0]);
    }

    public static <K, V> Map<K, V> mapOf(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        Map b7 = b(6);
        b7.put(k10, v10);
        b7.put(k11, v11);
        b7.put(k12, v12);
        b7.put(k13, v13);
        b7.put(k14, v14);
        b7.put(k15, v15);
        return Collections.unmodifiableMap(b7);
    }

    @Deprecated
    public static <T> Set<T> setOf(T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.EMPTY_SET;
        }
        if (length == 1) {
            return Collections.singleton(tArr[0]);
        }
        if (length == 2) {
            T t9 = tArr[0];
            T t10 = tArr[1];
            Set a2 = a(2, false);
            a2.add(t9);
            a2.add(t10);
            return Collections.unmodifiableSet(a2);
        }
        if (length == 3) {
            return setOf(tArr[0], tArr[1], tArr[2]);
        }
        if (length != 4) {
            Set a10 = a(length, false);
            Collections.addAll(a10, tArr);
            return Collections.unmodifiableSet(a10);
        }
        T t11 = tArr[0];
        T t12 = tArr[1];
        T t13 = tArr[2];
        T t14 = tArr[3];
        Set a11 = a(4, false);
        a11.add(t11);
        a11.add(t12);
        a11.add(t13);
        a11.add(t14);
        return Collections.unmodifiableSet(a11);
    }
}
