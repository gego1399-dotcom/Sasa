package hd;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: hd.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3582n {

    /* renamed from: a, reason: collision with root package name */
    public transient Set f46306a;

    /* renamed from: b, reason: collision with root package name */
    public transient Collection f46307b;

    /* renamed from: c, reason: collision with root package name */
    public transient Map f46308c;

    public Map a() {
        Map map = this.f46308c;
        if (map != null) {
            return map;
        }
        Map c2 = c();
        this.f46308c = c2;
        return c2;
    }

    public boolean b(Object obj) {
        Iterator it = a().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map c();

    public abstract Set d();

    public Set e() {
        Set set = this.f46306a;
        if (set != null) {
            return set;
        }
        Set d7 = d();
        this.f46306a = d7;
        return d7;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3582n) {
            return a().equals(((AbstractC3582n) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
