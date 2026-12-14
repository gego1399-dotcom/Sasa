package Yg;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f18851a;

    /* renamed from: b, reason: collision with root package name */
    public final b f18852b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f18853c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f18854d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f18855e;

    /* renamed from: f, reason: collision with root package name */
    public final String f18856f;

    public d(String str, b bVar, Integer num, boolean z5, boolean z6, String str2) {
        this.f18851a = str;
        this.f18852b = bVar;
        this.f18853c = num;
        this.f18854d = z5;
        this.f18855e = z6;
        this.f18856f = str2;
    }

    public final String a() {
        return this.f18851a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f18851a, dVar.f18851a) && Intrinsics.areEqual(this.f18852b, dVar.f18852b) && Intrinsics.areEqual(this.f18853c, dVar.f18853c) && this.f18854d == dVar.f18854d && this.f18855e == dVar.f18855e && Intrinsics.areEqual(this.f18856f, dVar.f18856f);
    }

    public final int hashCode() {
        int hashCode = this.f18851a.hashCode() * 31;
        b bVar = this.f18852b;
        int hashCode2 = (hashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Integer num = this.f18853c;
        int h6 = B.h(B.h((hashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.f18854d), 31, this.f18855e);
        String str = this.f18856f;
        return h6 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "LiveNotificationData(orderId=" + this.f18851a + ", liveActivityContent=" + this.f18852b + ", dismissalTimeInSeconds=" + this.f18853c + ", isRtl=" + this.f18854d + ", rtlUnspecified=" + this.f18855e + ", vendorLogoUrl=" + this.f18856f + ")";
    }
}
