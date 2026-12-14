package Rd;

/* renamed from: Rd.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0822q0 extends S0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14261a;

    public C0822q0(String str) {
        this.f14261a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof S0)) {
            return false;
        }
        return this.f14261a.equals(((C0822q0) ((S0) obj)).f14261a);
    }

    public final int hashCode() {
        return this.f14261a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return A.B.q(new StringBuilder("User{identifier="), this.f14261a, "}");
    }
}
