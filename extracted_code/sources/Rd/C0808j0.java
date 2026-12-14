package Rd;

/* renamed from: Rd.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0808j0 extends M0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14200a;

    public C0808j0(String str) {
        this.f14200a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        return this.f14200a.equals(((C0808j0) ((M0) obj)).f14200a);
    }

    public final int hashCode() {
        return this.f14200a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return A.B.q(new StringBuilder("Log{content="), this.f14200a, "}");
    }
}
