package v9;

import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes3.dex */
public final class p {

    /* renamed from: e, reason: collision with root package name */
    public static final P9.f f56757e = new P9.f();

    /* renamed from: a, reason: collision with root package name */
    public final String f56758a;

    /* renamed from: b, reason: collision with root package name */
    public final String f56759b;

    /* renamed from: c, reason: collision with root package name */
    public final String f56760c;

    /* renamed from: d, reason: collision with root package name */
    public final long f56761d;

    public /* synthetic */ p(int i10, String str, String str2, String str3, long j10) {
        if (15 != (i10 & 15)) {
            AbstractC5155i0.j(i10, 15, P9.e.f12404a.getDescriptor());
            throw null;
        }
        this.f56758a = str;
        this.f56759b = str2;
        this.f56760c = str3;
        this.f56761d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f56758a, pVar.f56758a) && Intrinsics.areEqual(this.f56759b, pVar.f56759b) && Intrinsics.areEqual(this.f56760c, pVar.f56760c) && this.f56761d == pVar.f56761d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f56761d) + Rh.C.e(Rh.C.e(this.f56758a.hashCode() * 31, 31, this.f56759b), 31, this.f56760c);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("Payload(email=", this.f56758a, ", phone=", this.f56759b, ", countryCode=");
        p10.append(this.f56760c);
        p10.append(", iat=");
        p10.append(this.f56761d);
        p10.append(")");
        return p10.toString();
    }

    public p(long j10, String str, String str2, String countryCode) {
        Intrinsics.d(countryCode, "countryCode");
        this.f56758a = str;
        this.f56759b = str2;
        this.f56760c = countryCode;
        this.f56761d = j10;
    }
}
