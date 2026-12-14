package com.fingerprintjs.android.fpjs_pro;

import A.AbstractC0032a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\u0086\b\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/FingerprintJSProResponse;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FingerprintJSProResponse {

    /* renamed from: a, reason: collision with root package name */
    public final String f26878a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26879b;

    /* renamed from: c, reason: collision with root package name */
    public final e f26880c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f26881d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26882e;

    /* renamed from: f, reason: collision with root package name */
    public final q f26883f;

    /* renamed from: g, reason: collision with root package name */
    public final String f26884g;

    /* renamed from: h, reason: collision with root package name */
    public final String f26885h;

    /* renamed from: i, reason: collision with root package name */
    public final A f26886i;

    /* renamed from: j, reason: collision with root package name */
    public final A f26887j;

    /* renamed from: k, reason: collision with root package name */
    public final String f26888k;

    /* renamed from: l, reason: collision with root package name */
    public final String f26889l;

    public FingerprintJSProResponse(String str, String str2, e eVar, boolean z5, String str3, q qVar, String str4, String str5, A a2, A a10, String str6, String str7) {
        this.f26878a = str;
        this.f26879b = str2;
        this.f26880c = eVar;
        this.f26881d = z5;
        this.f26882e = str3;
        this.f26883f = qVar;
        this.f26884g = str4;
        this.f26885h = str5;
        this.f26886i = a2;
        this.f26887j = a10;
        this.f26888k = str6;
        this.f26889l = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FingerprintJSProResponse)) {
            return false;
        }
        FingerprintJSProResponse fingerprintJSProResponse = (FingerprintJSProResponse) obj;
        return Intrinsics.areEqual(this.f26878a, fingerprintJSProResponse.f26878a) && Intrinsics.areEqual(this.f26879b, fingerprintJSProResponse.f26879b) && Intrinsics.areEqual(this.f26880c, fingerprintJSProResponse.f26880c) && this.f26881d == fingerprintJSProResponse.f26881d && Intrinsics.areEqual(this.f26882e, fingerprintJSProResponse.f26882e) && Intrinsics.areEqual(this.f26883f, fingerprintJSProResponse.f26883f) && Intrinsics.areEqual(this.f26884g, fingerprintJSProResponse.f26884g) && Intrinsics.areEqual(this.f26885h, fingerprintJSProResponse.f26885h) && Intrinsics.areEqual(this.f26886i, fingerprintJSProResponse.f26886i) && Intrinsics.areEqual(this.f26887j, fingerprintJSProResponse.f26887j) && Intrinsics.areEqual(this.f26888k, fingerprintJSProResponse.f26888k) && Intrinsics.areEqual(this.f26889l, fingerprintJSProResponse.f26889l) && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        int hashCode = (this.f26882e.hashCode() + A.B.h(AbstractC0032a.b(this.f26880c.f26909a, (this.f26879b.hashCode() + (this.f26878a.hashCode() * 31)) * 31, 31), 31, this.f26881d)) * 31;
        q qVar = this.f26883f;
        int hashCode2 = (this.f26887j.hashCode() + ((this.f26886i.hashCode() + ((this.f26885h.hashCode() + ((this.f26884g.hashCode() + ((hashCode + (qVar == null ? 0 : qVar.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f26888k;
        return (this.f26889l.hashCode() + ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31;
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("FingerprintJSProResponse(requestId=", this.f26878a, ", visitorId=", this.f26879b, ", confidenceScore=");
        p10.append(this.f26880c);
        p10.append(", visitorFound=");
        p10.append(this.f26881d);
        p10.append(", ipAddress=");
        p10.append(this.f26882e);
        p10.append(", ipLocation=");
        p10.append(this.f26883f);
        p10.append(", osName=");
        A.B.z(p10, this.f26884g, ", osVersion=", this.f26885h, ", firstSeenAt=");
        p10.append(this.f26886i);
        p10.append(", lastSeenAt=");
        p10.append(this.f26887j);
        p10.append(", sealedResult=");
        return A.B.r(p10, this.f26888k, ", asJson=", this.f26889l, ", errorMessage=null)");
    }
}
