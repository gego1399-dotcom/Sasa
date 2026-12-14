package com.checkout.components.rememberme.model.authentication;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ`\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/CreateChallengeRequestBody;", "", "", "type", "merchant", "email", "phone", "countryCode", "hint", "", "ordinal", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/checkout/components/rememberme/model/authentication/CreateChallengeRequestBody;", "a", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getType$annotations", "()V", "e", "getCountryCode", "getCountryCode$annotations", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateChallengeRequestBody {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String type;

    /* renamed from: b, reason: collision with root package name */
    public final String f26399b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26400c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26401d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String countryCode;

    /* renamed from: f, reason: collision with root package name */
    public final String f26403f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f26404g;

    public CreateChallengeRequestBody(@InterfaceC0529o(name = "type") String type, String merchant, String str, String str2, @InterfaceC0529o(name = "country_code") String str3, String str4, Integer num) {
        Intrinsics.d(type, "type");
        Intrinsics.d(merchant, "merchant");
        this.type = type;
        this.f26399b = merchant;
        this.f26400c = str;
        this.f26401d = str2;
        this.countryCode = str3;
        this.f26403f = str4;
        this.f26404g = num;
    }

    @InterfaceC0529o(name = "country_code")
    public static /* synthetic */ void getCountryCode$annotations() {
    }

    @InterfaceC0529o(name = "type")
    public static /* synthetic */ void getType$annotations() {
    }

    public final CreateChallengeRequestBody copy(@InterfaceC0529o(name = "type") String type, String merchant, String email, String phone, @InterfaceC0529o(name = "country_code") String countryCode, String hint, Integer ordinal) {
        Intrinsics.d(type, "type");
        Intrinsics.d(merchant, "merchant");
        return new CreateChallengeRequestBody(type, merchant, email, phone, countryCode, hint, ordinal);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateChallengeRequestBody)) {
            return false;
        }
        CreateChallengeRequestBody createChallengeRequestBody = (CreateChallengeRequestBody) obj;
        return Intrinsics.areEqual(this.type, createChallengeRequestBody.type) && Intrinsics.areEqual(this.f26399b, createChallengeRequestBody.f26399b) && Intrinsics.areEqual(this.f26400c, createChallengeRequestBody.f26400c) && Intrinsics.areEqual(this.f26401d, createChallengeRequestBody.f26401d) && Intrinsics.areEqual(this.countryCode, createChallengeRequestBody.countryCode) && Intrinsics.areEqual(this.f26403f, createChallengeRequestBody.f26403f) && Intrinsics.areEqual(this.f26404g, createChallengeRequestBody.f26404g);
    }

    public final int hashCode() {
        int e10 = C.e(this.type.hashCode() * 31, 31, this.f26399b);
        String str = this.f26400c;
        int hashCode = (e10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26401d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.countryCode;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26403f;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f26404g;
        return hashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = f.p("CreateChallengeRequestBody(type=", this.type, ", merchant=", this.f26399b, ", email=");
        B.z(p10, this.f26400c, ", phone=", this.f26401d, ", countryCode=");
        B.z(p10, this.countryCode, ", hint=", this.f26403f, ", ordinal=");
        p10.append(this.f26404g);
        p10.append(")");
        return p10.toString();
    }

    public /* synthetic */ CreateChallengeRequestBody(String str, String str2, String str3, String str4, String str5, String str6, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : num);
    }
}
