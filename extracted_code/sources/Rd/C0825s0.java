package Rd;

/* renamed from: Rd.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0825s0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14277a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14278b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14279c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14280d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14281e;

    /* renamed from: f, reason: collision with root package name */
    public final Ae.d f14282f;

    public C0825s0(String str, String str2, String str3, String str4, int i10, Ae.d dVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f14277a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f14278b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f14279c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f14280d = str4;
        this.f14281e = i10;
        this.f14282f = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0825s0)) {
            return false;
        }
        C0825s0 c0825s0 = (C0825s0) obj;
        return this.f14277a.equals(c0825s0.f14277a) && this.f14278b.equals(c0825s0.f14278b) && this.f14279c.equals(c0825s0.f14279c) && this.f14280d.equals(c0825s0.f14280d) && this.f14281e == c0825s0.f14281e && this.f14282f.equals(c0825s0.f14282f);
    }

    public final int hashCode() {
        return ((((((((((this.f14277a.hashCode() ^ 1000003) * 1000003) ^ this.f14278b.hashCode()) * 1000003) ^ this.f14279c.hashCode()) * 1000003) ^ this.f14280d.hashCode()) * 1000003) ^ this.f14281e) * 1000003) ^ this.f14282f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f14277a + ", versionCode=" + this.f14278b + ", versionName=" + this.f14279c + ", installUuid=" + this.f14280d + ", deliveryMechanism=" + this.f14281e + ", developmentPlatformProvider=" + this.f14282f + "}";
    }
}
