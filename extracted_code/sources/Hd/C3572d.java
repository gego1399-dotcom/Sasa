package hd;

import com.google.android.recaptcha.internal.C2406d5;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: hd.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C3572d extends AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    public transient C3568b f46275a;

    /* renamed from: b, reason: collision with root package name */
    public transient C2406d5 f46276b;

    /* renamed from: c, reason: collision with root package name */
    public final transient Map f46277c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f46278d;

    public C3572d(h0 h0Var, Map map) {
        this.f46278d = h0Var;
        this.f46277c = map;
    }

    public final D a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z5 = list instanceof RandomAccess;
        h0 h0Var = this.f46278d;
        return new D(key, z5 ? new C3576h(h0Var, key, list, null) : new C3580l(h0Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        h0 h0Var = this.f46278d;
        if (this.f46277c == h0Var.f46288d) {
            h0Var.f();
            return;
        }
        C3570c c3570c = new C3570c(this);
        while (c3570c.hasNext()) {
            c3570c.next();
            c3570c.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f46277c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C3568b c3568b = this.f46275a;
        if (c3568b != null) {
            return c3568b;
        }
        C3568b c3568b2 = new C3568b(this);
        this.f46275a = c3568b2;
        return c3568b2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f46277c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f46277c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z5 = list instanceof RandomAccess;
        h0 h0Var = this.f46278d;
        return z5 ? new C3576h(h0Var, obj, list, null) : new C3580l(h0Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f46277c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.f46278d.e();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f46277c.remove(obj);
        if (collection == null) {
            return null;
        }
        h0 h0Var = this.f46278d;
        Collection g8 = h0Var.g();
        g8.addAll(collection);
        h0Var.f46289e -= collection.size();
        collection.clear();
        return g8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f46277c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f46277c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C2406d5 c2406d5 = this.f46276b;
        if (c2406d5 != null) {
            return c2406d5;
        }
        C2406d5 c2406d52 = new C2406d5(this);
        this.f46276b = c2406d52;
        return c2406d52;
    }
}
