package Rd;

/* loaded from: classes.dex */
public final class L extends B0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14008a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14009b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14010c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14011d;

    /* renamed from: e, reason: collision with root package name */
    public final String f14012e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14013f;

    public L(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f14008a = str;
        this.f14009b = str2;
        this.f14010c = str3;
        this.f14011d = str4;
        this.f14012e = str5;
        this.f14013f = str6;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof B0) {
            L l10 = (L) ((B0) obj);
            String str5 = l10.f14013f;
            String str6 = l10.f14012e;
            String str7 = l10.f14011d;
            String str8 = l10.f14010c;
            if (this.f14008a.equals(l10.f14008a) && this.f14009b.equals(l10.f14009b) && ((str = this.f14010c) != null ? str.equals(str8) : str8 == null) && ((str2 = this.f14011d) != null ? str2.equals(str7) : str7 == null) && ((str3 = this.f14012e) != null ? str3.equals(str6) : str6 == null) && ((str4 = this.f14013f) != null ? str4.equals(str5) : str5 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.f14008a.hashCode() ^ 1000003) * 1000003) ^ this.f14009b.hashCode()) * 1000003;
        String str = this.f14010c;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f14011d;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f14012e;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f14013f;
        return hashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f14008a);
        sb2.append(", version=");
        sb2.append(this.f14009b);
        sb2.append(", displayVersion=");
        sb2.append(this.f14010c);
        sb2.append(", organization=null, installationUuid=");
        sb2.append(this.f14011d);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f14012e);
        sb2.append(", developmentPlatformVersion=");
        return A.B.q(sb2, this.f14013f, "}");
    }
}
