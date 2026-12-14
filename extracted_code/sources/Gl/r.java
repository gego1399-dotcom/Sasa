package Gl;

import Rd.A0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class r implements Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f5971a;

    public r(String[] strArr) {
        this.f5971a = strArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return Arrays.equals(this.f5971a, ((r) obj).f5971a);
        }
        return false;
    }

    public final String f(String name) {
        Intrinsics.d(name, "name");
        String[] strArr = this.f5971a;
        int length = strArr.length - 2;
        int x10 = A0.x(length, 0, -2);
        if (x10 > length) {
            return null;
        }
        while (!kotlin.text.p.e1(name, strArr[length], true)) {
            if (length == x10) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5971a);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i10 = 0; i10 < size; i10++) {
            pairArr[i10] = new Pair(n(i10), t(i10));
        }
        return kotlin.jvm.internal.A.g(pairArr);
    }

    public final String n(int i10) {
        return this.f5971a[i10 * 2];
    }

    public final q r() {
        q qVar = new q(0);
        CollectionsKt.x(qVar.f5970a, this.f5971a);
        return qVar;
    }

    public final TreeMap s() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.c(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeMap treeMap = new TreeMap(CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String n = n(i10);
            Locale US = Locale.US;
            Intrinsics.c(US, "US");
            String lowerCase = n.toLowerCase(US);
            Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(t(i10));
        }
        return treeMap;
    }

    public final int size() {
        return this.f5971a.length / 2;
    }

    public final String t(int i10) {
        return this.f5971a[(i10 * 2) + 1];
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String n = n(i10);
            String t9 = t(i10);
            sb2.append(n);
            sb2.append(": ");
            if (Hl.b.q(n)) {
                t9 = "██";
            }
            sb2.append(t9);
            sb2.append("\n");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public final List w(String name) {
        Intrinsics.d(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (name.equalsIgnoreCase(n(i10))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(t(i10));
            }
        }
        if (arrayList == null) {
            return CollectionsKt.emptyList();
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        Intrinsics.c(unmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return unmodifiableList;
    }
}
