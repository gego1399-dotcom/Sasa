package Qd;

import Rh.C;

/* loaded from: classes3.dex */
public final class b extends p {

    /* renamed from: b, reason: collision with root package name */
    public final String f12837b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12838c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12839d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12840e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12841f;

    public b(String str, String str2, String str3, String str4, long j10) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f12837b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f12838c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f12839d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f12840e = str4;
        this.f12841f = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            b bVar = (b) ((p) obj);
            if (this.f12837b.equals(bVar.f12837b) && this.f12838c.equals(bVar.f12838c) && this.f12839d.equals(bVar.f12839d) && this.f12840e.equals(bVar.f12840e) && this.f12841f == bVar.f12841f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.f12837b.hashCode() ^ 1000003) * 1000003) ^ this.f12838c.hashCode()) * 1000003) ^ this.f12839d.hashCode()) * 1000003) ^ this.f12840e.hashCode()) * 1000003;
        long j10 = this.f12841f;
        return hashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f12837b);
        sb2.append(", parameterKey=");
        sb2.append(this.f12838c);
        sb2.append(", parameterValue=");
        sb2.append(this.f12839d);
        sb2.append(", variantId=");
        sb2.append(this.f12840e);
        sb2.append(", templateVersion=");
        return C.l(this.f12841f, "}", sb2);
    }
}
