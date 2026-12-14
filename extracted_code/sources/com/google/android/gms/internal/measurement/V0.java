package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class V0 extends AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f30013a;

    /* renamed from: b, reason: collision with root package name */
    public int f30014b;

    /* renamed from: c, reason: collision with root package name */
    public Map f30015c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f30016d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Ak.J f30017e;

    /* renamed from: f, reason: collision with root package name */
    public Map f30018f;

    public V0() {
        Map map = Collections.EMPTY_MAP;
        this.f30015c = map;
        this.f30018f = map;
    }

    public final W0 a(int i10) {
        if (i10 < this.f30014b) {
            return (W0) this.f30013a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    public final Set b() {
        return this.f30015c.isEmpty() ? Collections.EMPTY_SET : this.f30015c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        f();
        int e10 = e(comparable);
        if (e10 >= 0) {
            return ((W0) this.f30013a[e10]).setValue(obj);
        }
        f();
        if (this.f30013a == null) {
            this.f30013a = new Object[16];
        }
        int i10 = -(e10 + 1);
        if (i10 >= 16) {
            return g().put(comparable, obj);
        }
        if (this.f30014b == 16) {
            W0 w02 = (W0) this.f30013a[15];
            this.f30014b = 15;
            g().put(w02.f30036a, w02.f30037b);
        }
        Object[] objArr = this.f30013a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f30013a[i10] = new W0(this, comparable, obj);
        this.f30014b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        f();
        if (this.f30014b != 0) {
            this.f30013a = null;
            this.f30014b = 0;
        }
        if (this.f30015c.isEmpty()) {
            return;
        }
        this.f30015c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f30015c.containsKey(comparable);
    }

    public final Object d(int i10) {
        f();
        Object[] objArr = this.f30013a;
        Object obj = ((W0) objArr[i10]).f30037b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f30014b - i10) - 1);
        this.f30014b--;
        if (!this.f30015c.isEmpty()) {
            Iterator it = g().entrySet().iterator();
            Object[] objArr2 = this.f30013a;
            int i11 = this.f30014b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new W0(this, (Comparable) entry.getKey(), entry.getValue());
            this.f30014b++;
            it.remove();
        }
        return obj;
    }

    public final int e(Comparable comparable) {
        int i10 = this.f30014b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int compareTo = comparable.compareTo(((W0) this.f30013a[i11]).f30036a);
            if (compareTo > 0) {
                return -(i10 + 1);
            }
            if (compareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int compareTo2 = comparable.compareTo(((W0) this.f30013a[i13]).f30036a);
            if (compareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        return -(i12 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f30017e == null) {
            this.f30017e = new Ak.J(2, this);
        }
        return this.f30017e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V0)) {
            return super.equals(obj);
        }
        V0 v02 = (V0) obj;
        int size = size();
        if (size == v02.size()) {
            int i10 = this.f30014b;
            if (i10 != v02.f30014b) {
                return entrySet().equals(v02.entrySet());
            }
            for (int i11 = 0; i11 < i10; i11++) {
                if (a(i11).equals(v02.a(i11))) {
                }
            }
            if (i10 != size) {
                return this.f30015c.equals(v02.f30015c);
            }
            return true;
        }
        return false;
    }

    public final void f() {
        if (this.f30016d) {
            throw new UnsupportedOperationException();
        }
    }

    public final SortedMap g() {
        f();
        if (this.f30015c.isEmpty() && !(this.f30015c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f30015c = treeMap;
            this.f30018f = treeMap.descendingMap();
        }
        return (SortedMap) this.f30015c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int e10 = e(comparable);
        return e10 >= 0 ? ((W0) this.f30013a[e10]).f30037b : this.f30015c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f30014b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += this.f30013a[i12].hashCode();
        }
        return this.f30015c.size() > 0 ? this.f30015c.hashCode() + i11 : i11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int e10 = e(comparable);
        if (e10 >= 0) {
            return d(e10);
        }
        if (this.f30015c.isEmpty()) {
            return null;
        }
        return this.f30015c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f30015c.size() + this.f30014b;
    }
}
