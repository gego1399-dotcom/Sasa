package Rd;

/* loaded from: classes.dex */
public final class O extends C0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f14024a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14025b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14026c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14027d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14028e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14029f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14030g;

    /* renamed from: h, reason: collision with root package name */
    public final String f14031h;

    /* renamed from: i, reason: collision with root package name */
    public final String f14032i;

    public O(int i10, String str, int i11, long j10, long j11, boolean z5, int i12, String str2, String str3) {
        this.f14024a = i10;
        this.f14025b = str;
        this.f14026c = i11;
        this.f14027d = j10;
        this.f14028e = j11;
        this.f14029f = z5;
        this.f14030g = i12;
        this.f14031h = str2;
        this.f14032i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0) {
            O o3 = (O) ((C0) obj);
            if (this.f14024a == o3.f14024a && this.f14025b.equals(o3.f14025b) && this.f14026c == o3.f14026c && this.f14027d == o3.f14027d && this.f14028e == o3.f14028e && this.f14029f == o3.f14029f && this.f14030g == o3.f14030g && this.f14031h.equals(o3.f14031h) && this.f14032i.equals(o3.f14032i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((this.f14024a ^ 1000003) * 1000003) ^ this.f14025b.hashCode()) * 1000003) ^ this.f14026c) * 1000003;
        long j10 = this.f14027d;
        int i10 = (hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f14028e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f14029f ? 1231 : 1237)) * 1000003) ^ this.f14030g) * 1000003) ^ this.f14031h.hashCode()) * 1000003) ^ this.f14032i.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f14024a);
        sb2.append(", model=");
        sb2.append(this.f14025b);
        sb2.append(", cores=");
        sb2.append(this.f14026c);
        sb2.append(", ram=");
        sb2.append(this.f14027d);
        sb2.append(", diskSpace=");
        sb2.append(this.f14028e);
        sb2.append(", simulator=");
        sb2.append(this.f14029f);
        sb2.append(", state=");
        sb2.append(this.f14030g);
        sb2.append(", manufacturer=");
        sb2.append(this.f14031h);
        sb2.append(", modelClass=");
        return A.B.q(sb2, this.f14032i, "}");
    }
}
