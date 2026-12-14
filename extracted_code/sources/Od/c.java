package Od;

import A.B;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f11295a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11296b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11297c;

    public c(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f11295a = str;
        this.f11296b = str2;
        this.f11297c = str3;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str3 = cVar.f11297c;
            String str4 = cVar.f11296b;
            if (this.f11295a.equals(cVar.f11295a) && ((str = this.f11296b) != null ? str.equals(str4) : str4 == null) && ((str2 = this.f11297c) != null ? str2.equals(str3) : str3 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f11295a.hashCode() ^ 1000003) * 1000003;
        String str = this.f11296b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f11297c;
        return hashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f11295a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f11296b);
        sb2.append(", firebaseAuthenticationToken=");
        return B.q(sb2, this.f11297c, "}");
    }
}
