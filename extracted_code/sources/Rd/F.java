package Rd;

/* loaded from: classes.dex */
public final class F extends v0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f13975a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13976b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13977c;

    public F(String str, String str2, String str3) {
        this.f13975a = str;
        this.f13976b = str2;
        this.f13977c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v0) {
            F f6 = (F) ((v0) obj);
            if (this.f13975a.equals(f6.f13975a) && this.f13976b.equals(f6.f13976b) && this.f13977c.equals(f6.f13977c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f13975a.hashCode() ^ 1000003) * 1000003) ^ this.f13976b.hashCode()) * 1000003) ^ this.f13977c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f13975a);
        sb2.append(", libraryName=");
        sb2.append(this.f13976b);
        sb2.append(", buildId=");
        return A.B.q(sb2, this.f13977c, "}");
    }
}
