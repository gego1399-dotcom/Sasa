package k3;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final z f50522a;

    /* renamed from: b, reason: collision with root package name */
    public final z f50523b;

    public x(z zVar) {
        this.f50522a = zVar;
        this.f50523b = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x.class == obj.getClass()) {
            x xVar = (x) obj;
            if (this.f50522a.equals(xVar.f50522a) && this.f50523b.equals(xVar.f50523b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f50523b.hashCode() + (this.f50522a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("[");
        z zVar = this.f50522a;
        sb2.append(zVar);
        z zVar2 = this.f50523b;
        if (zVar.equals(zVar2)) {
            str = "";
        } else {
            str = ", " + zVar2;
        }
        return A.B.q(sb2, str, "]");
    }

    public x(z zVar, z zVar2) {
        this.f50522a = zVar;
        this.f50523b = zVar2;
    }
}
