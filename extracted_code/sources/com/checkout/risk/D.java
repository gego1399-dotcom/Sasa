package com.checkout.risk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final String f26581a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26582b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f26583c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26584d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26585e;

    public D(String str, String message, Integer num, String str2, String str3) {
        Intrinsics.d(message, "message");
        this.f26581a = str;
        this.f26582b = message;
        this.f26583c = num;
        this.f26584d = str2;
        this.f26585e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d7 = (D) obj;
        return Intrinsics.areEqual(this.f26581a, d7.f26581a) && Intrinsics.areEqual(this.f26582b, d7.f26582b) && Intrinsics.areEqual(this.f26583c, d7.f26583c) && Intrinsics.areEqual(this.f26584d, d7.f26584d) && Intrinsics.areEqual(this.f26585e, d7.f26585e);
    }

    public final int hashCode() {
        int e10 = Rh.C.e(this.f26581a.hashCode() * 31, 31, this.f26582b);
        Integer num = this.f26583c;
        int hashCode = (e10 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f26584d;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26585e;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RiskLogError(reason=");
        sb2.append(this.f26581a);
        sb2.append(", message=");
        sb2.append(this.f26582b);
        sb2.append(", status=");
        sb2.append(this.f26583c);
        sb2.append(", type=");
        sb2.append(this.f26584d);
        sb2.append(", innerExceptionType=");
        return Rh.C.s(sb2, this.f26585e, ')');
    }
}
