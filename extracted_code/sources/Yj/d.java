package Yj;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final e f18956a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18957b;

    public d(e eVar, int i10) {
        this.f18956a = eVar;
        this.f18957b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f18956a == dVar.f18956a && this.f18957b == dVar.f18957b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18957b) + (this.f18956a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KindWithArity(kind=");
        sb2.append(this.f18956a);
        sb2.append(", arity=");
        return j0.f.j(sb2, this.f18957b, ')');
    }
}
