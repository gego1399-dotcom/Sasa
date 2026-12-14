package Rd;

/* renamed from: Rd.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0798e0 extends G0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f14139a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14140b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14141c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14142d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14143e;

    public C0798e0(long j10, long j11, String str, String str2, int i10) {
        this.f14139a = j10;
        this.f14140b = str;
        this.f14141c = str2;
        this.f14142d = j11;
        this.f14143e = i10;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof G0) {
            C0798e0 c0798e0 = (C0798e0) ((G0) obj);
            String str2 = c0798e0.f14141c;
            if (this.f14139a == c0798e0.f14139a && this.f14140b.equals(c0798e0.f14140b) && ((str = this.f14141c) != null ? str.equals(str2) : str2 == null) && this.f14142d == c0798e0.f14142d && this.f14143e == c0798e0.f14143e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f14139a;
        int hashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f14140b.hashCode()) * 1000003;
        String str = this.f14141c;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f14142d;
        return ((hashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f14143e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f14139a);
        sb2.append(", symbol=");
        sb2.append(this.f14140b);
        sb2.append(", file=");
        sb2.append(this.f14141c);
        sb2.append(", offset=");
        sb2.append(this.f14142d);
        sb2.append(", importance=");
        return Rh.C.k(this.f14143e, "}", sb2);
    }
}
