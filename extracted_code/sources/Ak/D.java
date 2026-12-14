package Ak;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes4.dex */
public final class D extends AbstractMap {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f857f = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f858a;

    /* renamed from: b, reason: collision with root package name */
    public List f859b = Collections.EMPTY_LIST;

    /* renamed from: c, reason: collision with root package name */
    public Map f860c = Collections.EMPTY_MAP;

    /* renamed from: d, reason: collision with root package name */
    public boolean f861d;

    /* renamed from: e, reason: collision with root package name */
    public volatile J f862e;

    public D(int i10) {
        this.f858a = i10;
    }

    public final int a(Comparable comparable) {
        int i10;
        int size = this.f859b.size();
        int i11 = size - 1;
        if (i11 >= 0) {
            int compareTo = comparable.compareTo(((H) this.f859b.get(i11)).f867a);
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
            int compareTo2 = comparable.compareTo(((H) this.f859b.get(i13)).f867a);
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
        if (this.f861d) {
            throw new UnsupportedOperationException();
        }
    }

    public final Iterable c() {
        return this.f860c.isEmpty() ? G.f866b : this.f860c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f859b.isEmpty()) {
            this.f859b.clear();
        }
        if (this.f860c.isEmpty()) {
            return;
        }
        this.f860c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f860c.containsKey(comparable);
    }

    public final SortedMap d() {
        b();
        if (this.f860c.isEmpty() && !(this.f860c instanceof TreeMap)) {
            this.f860c = new TreeMap();
        }
        return (SortedMap) this.f860c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a2 = a(comparable);
        if (a2 >= 0) {
            return ((H) this.f859b.get(a2)).setValue(obj);
        }
        b();
        boolean isEmpty = this.f859b.isEmpty();
        int i10 = this.f858a;
        if (isEmpty && !(this.f859b instanceof ArrayList)) {
            this.f859b = new ArrayList(i10);
        }
        int i11 = -(a2 + 1);
        if (i11 >= i10) {
            return d().put(comparable, obj);
        }
        if (this.f859b.size() == i10) {
            H h6 = (H) this.f859b.remove(i10 - 1);
            d().put(h6.f867a, h6.f868b);
        }
        this.f859b.add(i11, new H(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f862e == null) {
            this.f862e = new J(0, this);
        }
        return this.f862e;
    }

    public final Object f(int i10) {
        b();
        Object obj = ((H) this.f859b.remove(i10)).f868b;
        if (!this.f860c.isEmpty()) {
            Iterator it = d().entrySet().iterator();
            List list = this.f859b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new H(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        return a2 >= 0 ? ((H) this.f859b.get(a2)).f868b : this.f860c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        if (a2 >= 0) {
            return f(a2);
        }
        if (this.f860c.isEmpty()) {
            return null;
        }
        return this.f860c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f860c.size() + this.f859b.size();
    }
}
