package com.checkout.components.rememberme.model.authentication;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import com.checkout.components.interfaces.model.rememberme.HintType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ>\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/CreateHintRequest;", "", "Lcom/checkout/components/interfaces/model/rememberme/HintType;", "type", "", "email", "phone", "countryCode", "<init>", "(Lcom/checkout/components/interfaces/model/rememberme/HintType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Lcom/checkout/components/interfaces/model/rememberme/HintType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/checkout/components/rememberme/model/authentication/CreateHintRequest;", "d", "Ljava/lang/String;", "getCountryCode", "()Ljava/lang/String;", "getCountryCode$annotations", "()V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateHintRequest {

    /* renamed from: a, reason: collision with root package name */
    public final HintType f26415a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26416b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26417c;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String countryCode;

    public CreateHintRequest(HintType type, String str, String str2, @InterfaceC0529o(name = "country_code") String str3) {
        Intrinsics.d(type, "type");
        this.f26415a = type;
        this.f26416b = str;
        this.f26417c = str2;
        this.countryCode = str3;
    }

    @InterfaceC0529o(name = "country_code")
    public static /* synthetic */ void getCountryCode$annotations() {
    }

    public final CreateHintRequest copy(HintType type, String email, String phone, @InterfaceC0529o(name = "country_code") String countryCode) {
        Intrinsics.d(type, "type");
        return new CreateHintRequest(type, email, phone, countryCode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateHintRequest)) {
            return false;
        }
        CreateHintRequest createHintRequest = (CreateHintRequest) obj;
        return this.f26415a == createHintRequest.f26415a && Intrinsics.areEqual(this.f26416b, createHintRequest.f26416b) && Intrinsics.areEqual(this.f26417c, createHintRequest.f26417c) && Intrinsics.areEqual(this.countryCode, createHintRequest.countryCode);
    }

    public final int hashCode() {
        int hashCode = this.f26415a.hashCode() * 31;
        String str = this.f26416b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26417c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.countryCode;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreateHintRequest(type=");
        sb2.append(this.f26415a);
        sb2.append(", email=");
        sb2.append(this.f26416b);
        sb2.append(", phone=");
        return B.r(sb2, this.f26417c, ", countryCode=", this.countryCode, ")");
    }

    public /* synthetic */ CreateHintRequest(HintType hintType, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hintType, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }
}
