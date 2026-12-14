package Be;

import A.AbstractC0032a;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f1981a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1982b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1983c;

    /* renamed from: d, reason: collision with root package name */
    public final b f1984d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1985e;

    public a(String str, String str2, String str3, b bVar, int i10) {
        this.f1981a = str;
        this.f1982b = str2;
        this.f1983c = str3;
        this.f1984d = bVar;
        this.f1985e = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int i10 = aVar.f1985e;
        b bVar = aVar.f1984d;
        String str = aVar.f1983c;
        String str2 = aVar.f1982b;
        String str3 = aVar.f1981a;
        String str4 = this.f1981a;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = this.f1982b;
        if (str5 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str5.equals(str2)) {
            return false;
        }
        String str6 = this.f1983c;
        if (str6 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str6.equals(str)) {
            return false;
        }
        b bVar2 = this.f1984d;
        if (bVar2 == null) {
            if (bVar != null) {
                return false;
            }
        } else if (!bVar2.equals(bVar)) {
            return false;
        }
        int i11 = this.f1985e;
        return i11 == 0 ? i10 == 0 : AbstractC3328c.c(i11, i10);
    }

    public final int hashCode() {
        String str = this.f1981a;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f1982b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f1983c;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        b bVar = this.f1984d;
        int hashCode4 = (hashCode3 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        int i10 = this.f1985e;
        return (i10 != 0 ? AbstractC3328c.d(i10) : 0) ^ hashCode4;
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.f1981a + ", fid=" + this.f1982b + ", refreshToken=" + this.f1983c + ", authToken=" + this.f1984d + ", responseCode=" + AbstractC0032a.o(this.f1985e) + "}";
    }
}
