package Yg;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f18838a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18839b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18840c;

    /* renamed from: d, reason: collision with root package name */
    public final String f18841d;

    /* renamed from: e, reason: collision with root package name */
    public final String f18842e;

    /* renamed from: f, reason: collision with root package name */
    public final n f18843f;

    /* renamed from: g, reason: collision with root package name */
    public final p f18844g;

    /* renamed from: h, reason: collision with root package name */
    public final String f18845h;

    public b(String str, String str2, String str3, String str4, String str5, n nVar, p pVar, String str6) {
        this.f18838a = str;
        this.f18839b = str2;
        this.f18840c = str3;
        this.f18841d = str4;
        this.f18842e = str5;
        this.f18843f = nVar;
        this.f18844g = pVar;
        this.f18845h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f18838a, bVar.f18838a) && Intrinsics.areEqual(this.f18839b, bVar.f18839b) && Intrinsics.areEqual(this.f18840c, bVar.f18840c) && Intrinsics.areEqual(this.f18841d, bVar.f18841d) && Intrinsics.areEqual(this.f18842e, bVar.f18842e) && Intrinsics.areEqual(this.f18843f, bVar.f18843f) && Intrinsics.areEqual(this.f18844g, bVar.f18844g) && Intrinsics.areEqual(this.f18845h, bVar.f18845h);
    }

    public final int hashCode() {
        int hashCode = this.f18838a.hashCode() * 31;
        String str = this.f18839b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18840c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f18841d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f18842e;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        n nVar = this.f18843f;
        int hashCode6 = (hashCode5 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        p pVar = this.f18844g;
        int hashCode7 = (hashCode6 + (pVar == null ? 0 : pVar.hashCode())) * 31;
        String str5 = this.f18845h;
        return hashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("LiveActivityContent(title=", this.f18838a, ", collapsedTitle=", this.f18839b, ", subtitle=");
        B.z(p10, this.f18840c, ", collapsedSubtitle=", this.f18841d, ", collapsedSubtitleColor=");
        p10.append(this.f18842e);
        p10.append(", progressBar=");
        p10.append(this.f18843f);
        p10.append(", statusBanner=");
        p10.append(this.f18844g);
        p10.append(", vendorLogoUrl=");
        p10.append(this.f18845h);
        p10.append(")");
        return p10.toString();
    }
}
