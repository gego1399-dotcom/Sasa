package c9;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f extends Ol.d {

    /* renamed from: b, reason: collision with root package name */
    public final int f23624b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f23625c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f23626d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f23627e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f23628f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f23629g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f23630h;

    public f(int i10, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.f23624b = i10;
        this.f23625c = num;
        this.f23626d = num2;
        this.f23627e = num3;
        this.f23628f = num4;
        this.f23629g = num5;
        this.f23630h = num6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f23624b == fVar.f23624b && Intrinsics.areEqual(this.f23625c, fVar.f23625c) && Intrinsics.areEqual(this.f23626d, fVar.f23626d) && Intrinsics.areEqual(this.f23627e, fVar.f23627e) && Intrinsics.areEqual(this.f23628f, fVar.f23628f) && Intrinsics.areEqual(this.f23629g, fVar.f23629g) && Intrinsics.areEqual(this.f23630h, fVar.f23630h);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f23624b) * 31;
        Integer num = this.f23625c;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f23626d;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f23627e;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f23628f;
        int hashCode5 = (hashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f23629g;
        int hashCode6 = (hashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f23630h;
        return hashCode6 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        return "Custom(normalFont=" + this.f23624b + ", normalItalicFont=" + this.f23625c + ", lightFont=" + this.f23626d + ", mediumFont=" + this.f23627e + ", semiBold=" + this.f23628f + ", boldFont=" + this.f23629g + ", extraBoldFont=" + this.f23630h + ")";
    }
}
