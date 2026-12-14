package Ch;

import A.AbstractC0032a;
import A.B;
import Rh.C;
import j0.f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f2717a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2718b;

    /* renamed from: c, reason: collision with root package name */
    public final double f2719c;

    /* renamed from: d, reason: collision with root package name */
    public final double f2720d;

    /* renamed from: e, reason: collision with root package name */
    public final float f2721e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2722f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2723g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2724h;

    /* renamed from: i, reason: collision with root package name */
    public final String f2725i;

    /* renamed from: j, reason: collision with root package name */
    public final String f2726j;

    public c(String str, String str2, double d7, double d8, float f6, String str3, String str4, String str5, String str6, String str7) {
        this.f2717a = str;
        this.f2718b = str2;
        this.f2719c = d7;
        this.f2720d = d8;
        this.f2721e = f6;
        this.f2722f = str3;
        this.f2723g = str4;
        this.f2724h = str5;
        this.f2725i = str6;
        this.f2726j = str7;
    }

    public final String a() {
        return this.f2724h;
    }

    public final String b() {
        return this.f2725i;
    }

    public final String c() {
        return this.f2723g;
    }

    public final String d() {
        return this.f2722f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f2717a, cVar.f2717a) && Intrinsics.areEqual(this.f2718b, cVar.f2718b) && Double.compare(this.f2719c, cVar.f2719c) == 0 && Double.compare(this.f2720d, cVar.f2720d) == 0 && Float.compare(this.f2721e, cVar.f2721e) == 0 && Intrinsics.areEqual(this.f2722f, cVar.f2722f) && Intrinsics.areEqual(this.f2723g, cVar.f2723g) && Intrinsics.areEqual(this.f2724h, cVar.f2724h) && Intrinsics.areEqual(this.f2725i, cVar.f2725i) && Intrinsics.areEqual(this.f2726j, cVar.f2726j);
    }

    public final int hashCode() {
        return this.f2726j.hashCode() + C.e(C.e(C.e(C.e(AbstractC0032a.c(this.f2721e, AbstractC0032a.b(this.f2720d, AbstractC0032a.b(this.f2719c, C.e(this.f2717a.hashCode() * 31, 31, this.f2718b), 31), 31), 31), 31, this.f2722f), 31, this.f2723g), 31, this.f2724h), 31, this.f2725i);
    }

    public final String toString() {
        StringBuilder p10 = f.p("CountryGeofenceEntry(countryCode=", this.f2717a, ", countryName=", this.f2718b, ", latitude=");
        p10.append(this.f2719c);
        p10.append(", longitude=");
        p10.append(this.f2720d);
        p10.append(", radius=");
        p10.append(this.f2721e);
        p10.append(", messageTitle=");
        p10.append(this.f2722f);
        p10.append(", messageBody=");
        B.z(p10, this.f2723g, ", deepLink=", this.f2724h, ", entryPoint=");
        return B.r(p10, this.f2725i, ", type=", this.f2726j, ")");
    }
}
