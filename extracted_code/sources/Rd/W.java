package Rd;

/* loaded from: classes.dex */
public final class W extends D0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f14072a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14073b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14074c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14075d;

    public W(long j10, long j11, String str, String str2) {
        this.f14072a = j10;
        this.f14073b = j11;
        this.f14074c = str;
        this.f14075d = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof D0) {
            W w6 = (W) ((D0) obj);
            String str2 = w6.f14075d;
            if (this.f14072a == w6.f14072a && this.f14073b == w6.f14073b && this.f14074c.equals(w6.f14074c) && ((str = this.f14075d) != null ? str.equals(str2) : str2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f14072a;
        long j11 = this.f14073b;
        int hashCode = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f14074c.hashCode()) * 1000003;
        String str = this.f14075d;
        return hashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f14072a);
        sb2.append(", size=");
        sb2.append(this.f14073b);
        sb2.append(", name=");
        sb2.append(this.f14074c);
        sb2.append(", uuid=");
        return A.B.q(sb2, this.f14075d, "}");
    }
}
