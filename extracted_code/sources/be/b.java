package Be;

import A.AbstractC0032a;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f1986a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1987b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1988c;

    public b(int i10, long j10, String str) {
        this.f1986a = str;
        this.f1987b = j10;
        this.f1988c = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        int i10 = bVar.f1988c;
        String str = bVar.f1986a;
        String str2 = this.f1986a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f1987b != bVar.f1987b) {
            return false;
        }
        int i11 = this.f1988c;
        return i11 == 0 ? i10 == 0 : AbstractC3328c.c(i11, i10);
    }

    public final int hashCode() {
        String str = this.f1986a;
        int hashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f1987b;
        int i10 = (((hashCode ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        int i11 = this.f1988c;
        return (i11 != 0 ? AbstractC3328c.d(i11) : 0) ^ i10;
    }

    public final String toString() {
        return "TokenResult{token=" + this.f1986a + ", tokenExpirationTimestamp=" + this.f1987b + ", responseCode=" + AbstractC0032a.r(this.f1988c) + "}";
    }
}
