package Id;

import A.B;
import P4.y;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final t f7899a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7900b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7901c;

    public j(int i10, int i11, Class cls) {
        this(t.a(cls), i10, i11);
    }

    public static j a(t tVar) {
        return new j(tVar, 1, 0);
    }

    public static j b(Class cls) {
        return new j(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f7899a.equals(jVar.f7899a) && this.f7900b == jVar.f7900b && this.f7901c == jVar.f7901c;
    }

    public final int hashCode() {
        return ((((this.f7899a.hashCode() ^ 1000003) * 1000003) ^ this.f7900b) * 1000003) ^ this.f7901c;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f7899a);
        sb2.append(", type=");
        int i10 = this.f7900b;
        sb2.append(i10 == 1 ? "required" : i10 == 0 ? "optional" : "set");
        sb2.append(", injection=");
        int i11 = this.f7901c;
        if (i11 == 0) {
            str = "direct";
        } else if (i11 == 1) {
            str = "provider";
        } else {
            if (i11 != 2) {
                throw new AssertionError(j0.f.f(i11, "Unsupported injection: "));
            }
            str = "deferred";
        }
        return B.q(sb2, str, "}");
    }

    public j(t tVar, int i10, int i11) {
        y.r(tVar, "Null dependency anInterface.");
        this.f7899a = tVar;
        this.f7900b = i10;
        this.f7901c = i11;
    }
}
