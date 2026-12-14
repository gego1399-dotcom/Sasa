package Rd;

/* renamed from: Rd.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0790a0 extends F0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14095a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14096b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14097c;

    public C0790a0(String str, long j10, String str2) {
        this.f14095a = str;
        this.f14096b = str2;
        this.f14097c = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F0) {
            C0790a0 c0790a0 = (C0790a0) ((F0) obj);
            if (this.f14095a.equals(c0790a0.f14095a) && this.f14096b.equals(c0790a0.f14096b) && this.f14097c == c0790a0.f14097c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.f14095a.hashCode() ^ 1000003) * 1000003) ^ this.f14096b.hashCode()) * 1000003;
        long j10 = this.f14097c;
        return hashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f14095a);
        sb2.append(", code=");
        sb2.append(this.f14096b);
        sb2.append(", address=");
        return Rh.C.l(this.f14097c, "}", sb2);
    }
}
