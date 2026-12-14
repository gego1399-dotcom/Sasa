package androidx.datastore.preferences.protobuf;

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

/* loaded from: classes.dex */
public final class c0 extends AbstractMap {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f21259f = 0;

    /* renamed from: a, reason: collision with root package name */
    public List f21260a;

    /* renamed from: b, reason: collision with root package name */
    public Map f21261b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f21262c;

    /* renamed from: d, reason: collision with root package name */
    public volatile Ak.J f21263d;

    /* renamed from: e, reason: collision with root package name */
    public Map f21264e;

    public static c0 f() {
        c0 c0Var = new c0();
        c0Var.f21260a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        c0Var.f21261b = map;
        c0Var.f21264e = map;
        return c0Var;
    }

    public final int a(Comparable comparable) {
        int i10;
        int size = this.f21260a.size();
        int i11 = size - 1;
        if (i11 >= 0) {
            int compareTo = comparable.compareTo(((d0) this.f21260a.get(i11)).a());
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
            int compareTo2 = comparable.compareTo(((d0) this.f21260a.get(i13)).a());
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
        if (this.f21262c) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i10) {
        return (Map.Entry) this.f21260a.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f21260a.isEmpty()) {
            this.f21260a.clear();
        }
        if (this.f21261b.isEmpty()) {
            return;
        }
        this.f21261b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f21261b.containsKey(comparable);
    }

    public final Set d() {
        return this.f21261b.isEmpty() ? Collections.EMPTY_SET : this.f21261b.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f21261b.isEmpty() && !(this.f21261b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f21261b = treeMap;
            this.f21264e = treeMap.descendingMap();
        }
        return (SortedMap) this.f21261b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f21263d == null) {
            this.f21263d = new Ak.J(1, this);
        }
        return this.f21263d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return super.equals(obj);
        }
        c0 c0Var = (c0) obj;
        int size = size();
        if (size == c0Var.size()) {
            int size2 = this.f21260a.size();
            if (size2 != c0Var.f21260a.size()) {
                return ((AbstractSet) entrySet()).equals(c0Var.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (c(i10).equals(c0Var.c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f21261b.equals(c0Var.f21261b);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a2 = a(comparable);
        if (a2 >= 0) {
            return ((d0) this.f21260a.get(a2)).setValue(obj);
        }
        b();
        if (this.f21260a.isEmpty() && !(this.f21260a instanceof ArrayList)) {
            this.f21260a = new ArrayList(16);
        }
        int i10 = -(a2 + 1);
        if (i10 >= 16) {
            return e().put(comparable, obj);
        }
        if (this.f21260a.size() == 16) {
            d0 d0Var = (d0) this.f21260a.remove(15);
            e().put(d0Var.a(), d0Var.getValue());
        }
        this.f21260a.add(i10, new d0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        return a2 >= 0 ? ((d0) this.f21260a.get(a2)).getValue() : this.f21261b.get(comparable);
    }

    public final Object h(int i10) {
        b();
        Object value = ((d0) this.f21260a.remove(i10)).getValue();
        if (!this.f21261b.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            this.f21260a.add(new d0(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f21260a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += ((d0) this.f21260a.get(i11)).hashCode();
        }
        return this.f21261b.size() > 0 ? this.f21261b.hashCode() + i10 : i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        if (a2 >= 0) {
            return h(a2);
        }
        if (this.f21261b.isEmpty()) {
            return null;
        }
        return this.f21261b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f21261b.size() + this.f21260a.size();
    }
}
