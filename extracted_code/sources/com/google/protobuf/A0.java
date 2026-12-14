package com.google.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class A0 extends AbstractMap {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f33351g = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f33352a;

    /* renamed from: b, reason: collision with root package name */
    public List f33353b = Collections.EMPTY_LIST;

    /* renamed from: c, reason: collision with root package name */
    public Map f33354c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f33355d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Ak.J f33356e;

    /* renamed from: f, reason: collision with root package name */
    public Map f33357f;

    public A0(int i10) {
        this.f33352a = i10;
        Map map = Collections.EMPTY_MAP;
        this.f33354c = map;
        this.f33357f = map;
    }

    public final int a(Comparable comparable) {
        int i10;
        int size = this.f33353b.size();
        int i11 = size - 1;
        if (i11 >= 0) {
            int compareTo = comparable.compareTo(((C0) this.f33353b.get(i11)).f33368a);
            if (compareTo > 0) {
                i10 = size + 1;
                return -i10;
            }
            if (compareTo == 0) {
                return i11;
            }
        }
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int compareTo2 = comparable.compareTo(((C0) this.f33353b.get(i13)).f33368a);
            if (compareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        i10 = i12 + 1;
        return -i10;
    }

    public final void b() {
        if (this.f33355d) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i10) {
        return (Map.Entry) this.f33353b.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f33353b.isEmpty()) {
            this.f33353b.clear();
        }
        if (this.f33354c.isEmpty()) {
            return;
        }
        this.f33354c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f33354c.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f33354c.isEmpty() ? B0.f33364b : this.f33354c.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f33354c.isEmpty() && !(this.f33354c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f33354c = treeMap;
            this.f33357f = treeMap.descendingMap();
        }
        return (SortedMap) this.f33354c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f33356e == null) {
            this.f33356e = new Ak.J(4, this);
        }
        return this.f33356e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A0)) {
            return super.equals(obj);
        }
        A0 a02 = (A0) obj;
        int size = size();
        if (size == a02.size()) {
            int size2 = this.f33353b.size();
            if (size2 != a02.f33353b.size()) {
                return ((AbstractSet) entrySet()).equals(a02.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (c(i10).equals(a02.c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f33354c.equals(a02.f33354c);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a2 = a(comparable);
        if (a2 >= 0) {
            return ((C0) this.f33353b.get(a2)).setValue(obj);
        }
        b();
        boolean isEmpty = this.f33353b.isEmpty();
        int i10 = this.f33352a;
        if (isEmpty && !(this.f33353b instanceof ArrayList)) {
            this.f33353b = new ArrayList(i10);
        }
        int i11 = -(a2 + 1);
        if (i11 >= i10) {
            return e().put(comparable, obj);
        }
        if (this.f33353b.size() == i10) {
            C0 c0 = (C0) this.f33353b.remove(i10 - 1);
            e().put(c0.f33368a, c0.f33369b);
        }
        this.f33353b.add(i11, new C0(this, comparable, obj));
        return null;
    }

    public final Object g(int i10) {
        b();
        Object obj = ((C0) this.f33353b.remove(i10)).f33369b;
        if (!this.f33354c.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f33353b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        return a2 >= 0 ? ((C0) this.f33353b.get(a2)).f33369b : this.f33354c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f33353b.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += ((C0) this.f33353b.get(i11)).hashCode();
        }
        return this.f33354c.size() > 0 ? this.f33354c.hashCode() + i10 : i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        if (a2 >= 0) {
            return g(a2);
        }
        if (this.f33354c.isEmpty()) {
            return null;
        }
        return this.f33354c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f33354c.size() + this.f33353b.size();
    }
}
