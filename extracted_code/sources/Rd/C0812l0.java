package Rd;

/* renamed from: Rd.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0812l0 extends O0 {

    /* renamed from: a, reason: collision with root package name */
    public final N0 f14219a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14220b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14221c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14222d;

    public C0812l0(C0814m0 c0814m0, String str, String str2, long j10) {
        this.f14219a = c0814m0;
        this.f14220b = str;
        this.f14221c = str2;
        this.f14222d = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O0) {
            C0812l0 c0812l0 = (C0812l0) ((O0) obj);
            if (this.f14219a.equals(c0812l0.f14219a) && this.f14220b.equals(c0812l0.f14220b) && this.f14221c.equals(c0812l0.f14221c) && this.f14222d == c0812l0.f14222d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((this.f14219a.hashCode() ^ 1000003) * 1000003) ^ this.f14220b.hashCode()) * 1000003) ^ this.f14221c.hashCode()) * 1000003;
        long j10 = this.f14222d;
        return hashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f14219a);
        sb2.append(", parameterKey=");
        sb2.append(this.f14220b);
        sb2.append(", parameterValue=");
        sb2.append(this.f14221c);
        sb2.append(", templateVersion=");
        return Rh.C.l(this.f14222d, "}", sb2);
    }
}
