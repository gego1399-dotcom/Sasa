package Rd;

/* loaded from: classes.dex */
public final class G extends x0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f13978a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13979b;

    public G(String str, String str2) {
        this.f13978a = str;
        this.f13979b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x0) {
            G g8 = (G) ((x0) obj);
            if (this.f13978a.equals(g8.f13978a) && this.f13979b.equals(g8.f13979b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f13978a.hashCode() ^ 1000003) * 1000003) ^ this.f13979b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f13978a);
        sb2.append(", value=");
        return A.B.q(sb2, this.f13979b, "}");
    }
}
