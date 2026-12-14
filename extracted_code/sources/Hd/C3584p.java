package hd;

import java.io.Serializable;

/* renamed from: hd.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3584p extends k0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final gd.e f46314a;

    /* renamed from: b, reason: collision with root package name */
    public final k0 f46315b;

    public C3584p(gd.e eVar, k0 k0Var) {
        this.f46314a = eVar;
        this.f46315b = k0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        gd.e eVar = this.f46314a;
        return this.f46315b.compare(eVar.apply(obj), eVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3584p) {
            C3584p c3584p = (C3584p) obj;
            if (this.f46314a.equals(c3584p.f46314a) && this.f46315b.equals(c3584p.f46315b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Ol.l.N(this.f46314a, this.f46315b);
    }

    public final String toString() {
        return this.f46315b + ".onResultOf(" + this.f46314a + ")";
    }
}
