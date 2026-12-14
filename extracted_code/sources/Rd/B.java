package Rd;

/* loaded from: classes.dex */
public final class B extends U0 {

    /* renamed from: b, reason: collision with root package name */
    public final String f13942b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13943c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13944d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13945e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13946f;

    /* renamed from: g, reason: collision with root package name */
    public final String f13947g;

    /* renamed from: h, reason: collision with root package name */
    public final String f13948h;

    /* renamed from: i, reason: collision with root package name */
    public final String f13949i;

    /* renamed from: j, reason: collision with root package name */
    public final String f13950j;

    /* renamed from: k, reason: collision with root package name */
    public final T0 f13951k;

    /* renamed from: l, reason: collision with root package name */
    public final z0 f13952l;
    public final w0 m;

    public B(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, T0 t02, z0 z0Var, w0 w0Var) {
        this.f13942b = str;
        this.f13943c = str2;
        this.f13944d = i10;
        this.f13945e = str3;
        this.f13946f = str4;
        this.f13947g = str5;
        this.f13948h = str6;
        this.f13949i = str7;
        this.f13950j = str8;
        this.f13951k = t02;
        this.f13952l = z0Var;
        this.m = w0Var;
    }

    @Override // Rd.U0
    public final A a() {
        A a2 = new A();
        a2.f13929a = this.f13942b;
        a2.f13930b = this.f13943c;
        a2.f13931c = this.f13944d;
        a2.f13932d = this.f13945e;
        a2.f13933e = this.f13946f;
        a2.f13934f = this.f13947g;
        a2.f13935g = this.f13948h;
        a2.f13936h = this.f13949i;
        a2.f13937i = this.f13950j;
        a2.f13938j = this.f13951k;
        a2.f13939k = this.f13952l;
        a2.f13940l = this.m;
        a2.m = (byte) 1;
        return a2;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        T0 t02;
        z0 z0Var;
        w0 w0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof U0) {
            B b7 = (B) ((U0) obj);
            w0 w0Var2 = b7.m;
            z0 z0Var2 = b7.f13952l;
            T0 t03 = b7.f13951k;
            String str4 = b7.f13948h;
            String str5 = b7.f13947g;
            String str6 = b7.f13946f;
            if (this.f13942b.equals(b7.f13942b) && this.f13943c.equals(b7.f13943c) && this.f13944d == b7.f13944d && this.f13945e.equals(b7.f13945e) && ((str = this.f13946f) != null ? str.equals(str6) : str6 == null) && ((str2 = this.f13947g) != null ? str2.equals(str5) : str5 == null) && ((str3 = this.f13948h) != null ? str3.equals(str4) : str4 == null) && this.f13949i.equals(b7.f13949i) && this.f13950j.equals(b7.f13950j) && ((t02 = this.f13951k) != null ? t02.equals(t03) : t03 == null) && ((z0Var = this.f13952l) != null ? z0Var.equals(z0Var2) : z0Var2 == null) && ((w0Var = this.m) != null ? w0Var.equals(w0Var2) : w0Var2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.f13942b.hashCode() ^ 1000003) * 1000003) ^ this.f13943c.hashCode()) * 1000003) ^ this.f13944d) * 1000003) ^ this.f13945e.hashCode()) * 1000003;
        String str = this.f13946f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f13947g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f13948h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f13949i.hashCode()) * 1000003) ^ this.f13950j.hashCode()) * 1000003;
        T0 t02 = this.f13951k;
        int hashCode5 = (hashCode4 ^ (t02 == null ? 0 : t02.hashCode())) * 1000003;
        z0 z0Var = this.f13952l;
        int hashCode6 = (hashCode5 ^ (z0Var == null ? 0 : z0Var.hashCode())) * 1000003;
        w0 w0Var = this.m;
        return hashCode6 ^ (w0Var != null ? w0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f13942b + ", gmpAppId=" + this.f13943c + ", platform=" + this.f13944d + ", installationUuid=" + this.f13945e + ", firebaseInstallationId=" + this.f13946f + ", firebaseAuthenticationToken=" + this.f13947g + ", appQualitySessionId=" + this.f13948h + ", buildVersion=" + this.f13949i + ", displayVersion=" + this.f13950j + ", session=" + this.f13951k + ", ndkPayload=" + this.f13952l + ", appExitInfo=" + this.m + "}";
    }
}
