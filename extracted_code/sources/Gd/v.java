package gd;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class v implements s, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f45317a;

    public v(Object obj) {
        this.f45317a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return Ol.l.w(this.f45317a, ((v) obj).f45317a);
        }
        return false;
    }

    @Override // gd.s
    public final Object get() {
        return this.f45317a;
    }

    public final int hashCode() {
        return Ol.l.N(this.f45317a);
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f45317a + ")";
    }
}
