package P2;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f12186a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12187b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12188c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12189d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12190e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12191f;

    public r(int i10, int i11, String str, String str2, String str3, String str4) {
        this.f12186a = i10;
        this.f12187b = i11;
        this.f12188c = str;
        this.f12189d = str2;
        this.f12190e = str3;
        this.f12191f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f12186a == rVar.f12186a && this.f12187b == rVar.f12187b && TextUtils.equals(this.f12188c, rVar.f12188c) && TextUtils.equals(this.f12189d, rVar.f12189d) && TextUtils.equals(this.f12190e, rVar.f12190e) && TextUtils.equals(this.f12191f, rVar.f12191f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = ((this.f12186a * 31) + this.f12187b) * 31;
        String str = this.f12188c;
        int hashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f12189d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f12190e;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f12191f;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }
}
