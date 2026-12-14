package Rd;

/* renamed from: Rd.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0814m0 extends N0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14229a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14230b;

    public C0814m0(String str, String str2) {
        this.f14229a = str;
        this.f14230b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N0) {
            C0814m0 c0814m0 = (C0814m0) ((N0) obj);
            if (this.f14229a.equals(c0814m0.f14229a) && this.f14230b.equals(c0814m0.f14230b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f14229a.hashCode() ^ 1000003) * 1000003) ^ this.f14230b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f14229a);
        sb2.append(", variantId=");
        return A.B.q(sb2, this.f14230b, "}");
    }
}
