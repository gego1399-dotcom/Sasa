package de;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: de.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2957h implements Iterable, Comparable {

    /* renamed from: d, reason: collision with root package name */
    public static final C2957h f42393d = new C2957h("");

    /* renamed from: a, reason: collision with root package name */
    public final le.c[] f42394a;

    /* renamed from: b, reason: collision with root package name */
    public final int f42395b;

    /* renamed from: c, reason: collision with root package name */
    public final int f42396c;

    public C2957h(le.c... cVarArr) {
        this.f42394a = (le.c[]) Arrays.copyOf(cVarArr, cVarArr.length);
        this.f42395b = 0;
        this.f42396c = cVarArr.length;
        for (le.c cVar : cVarArr) {
            ge.k.b("Can't construct a path with a null value!", cVar != null);
        }
    }

    public static C2957h z(C2957h c2957h, C2957h c2957h2) {
        le.c x10 = c2957h.x();
        le.c x11 = c2957h2.x();
        if (x10 == null) {
            return c2957h2;
        }
        if (x10.equals(x11)) {
            return z(c2957h.A(), c2957h2.A());
        }
        throw new Yd.d("INTERNAL ERROR: " + c2957h2 + " is not contained in " + c2957h);
    }

    public final C2957h A() {
        boolean isEmpty = isEmpty();
        int i10 = this.f42395b;
        if (!isEmpty) {
            i10++;
        }
        return new C2957h(this.f42394a, i10, this.f42396c);
    }

    public final String B() {
        if (isEmpty()) {
            return "/";
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f42395b;
        for (int i11 = i10; i11 < this.f42396c; i11++) {
            if (i11 > i10) {
                sb2.append("/");
            }
            sb2.append(this.f42394a[i11].f51393a);
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2957h)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2957h c2957h = (C2957h) obj;
        if (size() != c2957h.size()) {
            return false;
        }
        int i10 = this.f42395b;
        for (int i11 = c2957h.f42395b; i10 < this.f42396c && i11 < c2957h.f42396c; i11++) {
            if (!this.f42394a[i10].equals(c2957h.f42394a[i11])) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public final ArrayList f() {
        ArrayList arrayList = new ArrayList(size());
        ae.j jVar = new ae.j(this);
        while (jVar.hasNext()) {
            arrayList.add(((le.c) jVar.next()).f51393a);
        }
        return arrayList;
    }

    public final int hashCode() {
        int i10 = 0;
        for (int i11 = this.f42395b; i11 < this.f42396c; i11++) {
            i10 = (i10 * 37) + this.f42394a[i11].f51393a.hashCode();
        }
        return i10;
    }

    public final boolean isEmpty() {
        return this.f42395b >= this.f42396c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ae.j(this);
    }

    public final C2957h n(C2957h c2957h) {
        int size = c2957h.size() + size();
        le.c[] cVarArr = new le.c[size];
        System.arraycopy(this.f42394a, this.f42395b, cVarArr, 0, size());
        System.arraycopy(c2957h.f42394a, c2957h.f42395b, cVarArr, size(), c2957h.size());
        return new C2957h(cVarArr, 0, size);
    }

    public final C2957h r(le.c cVar) {
        int size = size();
        int i10 = size + 1;
        le.c[] cVarArr = new le.c[i10];
        System.arraycopy(this.f42394a, this.f42395b, cVarArr, 0, size);
        cVarArr[size] = cVar;
        return new C2957h(cVarArr, 0, i10);
    }

    @Override // java.lang.Comparable
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2957h c2957h) {
        int i10;
        int i11 = c2957h.f42395b;
        int i12 = c2957h.f42396c;
        int i13 = this.f42395b;
        while (true) {
            i10 = this.f42396c;
            if (i13 >= i10 || i11 >= i12) {
                break;
            }
            int compareTo = this.f42394a[i13].compareTo(c2957h.f42394a[i11]);
            if (compareTo != 0) {
                return compareTo;
            }
            i13++;
            i11++;
        }
        if (i13 == i10 && i11 == i12) {
            return 0;
        }
        return i13 == i10 ? -1 : 1;
    }

    public final int size() {
        return this.f42396c - this.f42395b;
    }

    public final boolean t(C2957h c2957h) {
        if (size() > c2957h.size()) {
            return false;
        }
        int i10 = c2957h.f42395b;
        int i11 = this.f42395b;
        while (i11 < this.f42396c) {
            if (!this.f42394a[i11].equals(c2957h.f42394a[i10])) {
                return false;
            }
            i11++;
            i10++;
        }
        return true;
    }

    public final String toString() {
        if (isEmpty()) {
            return "/";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = this.f42395b; i10 < this.f42396c; i10++) {
            sb2.append("/");
            sb2.append(this.f42394a[i10].f51393a);
        }
        return sb2.toString();
    }

    public final le.c w() {
        if (isEmpty()) {
            return null;
        }
        return this.f42394a[this.f42396c - 1];
    }

    public final le.c x() {
        if (isEmpty()) {
            return null;
        }
        return this.f42394a[this.f42395b];
    }

    public final C2957h y() {
        if (isEmpty()) {
            return null;
        }
        return new C2957h(this.f42394a, this.f42395b, this.f42396c - 1);
    }

    public C2957h(List list) {
        this.f42394a = new le.c[list.size()];
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            this.f42394a[i10] = le.c.b((String) it.next());
            i10++;
        }
        this.f42395b = 0;
        this.f42396c = list.size();
    }

    public C2957h(String str) {
        String[] split = str.split("/", -1);
        int i10 = 0;
        for (String str2 : split) {
            if (str2.length() > 0) {
                i10++;
            }
        }
        this.f42394a = new le.c[i10];
        int i11 = 0;
        for (String str3 : split) {
            if (str3.length() > 0) {
                this.f42394a[i11] = le.c.b(str3);
                i11++;
            }
        }
        this.f42395b = 0;
        this.f42396c = this.f42394a.length;
    }

    public C2957h(le.c[] cVarArr, int i10, int i11) {
        this.f42394a = cVarArr;
        this.f42395b = i10;
        this.f42396c = i11;
    }
}
