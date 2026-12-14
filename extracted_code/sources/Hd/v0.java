package hd;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class v0 extends k0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f46351a;

    public v0(k0 k0Var) {
        this.f46351a = k0Var;
    }

    @Override // hd.k0
    public final k0 a() {
        return this.f46351a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f46351a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v0) {
            return this.f46351a.equals(((v0) obj).f46351a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f46351a.hashCode();
    }

    public final String toString() {
        return this.f46351a + ".reverse()";
    }
}
