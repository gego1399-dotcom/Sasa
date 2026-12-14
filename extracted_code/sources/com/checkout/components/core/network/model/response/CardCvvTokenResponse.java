package com.checkout.components.core.network.model.response;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/checkout/components/core/network/model/response/CardCvvTokenResponse;", "", "", "expiresOn", "token", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/checkout/components/core/network/model/response/CardCvvTokenResponse;", "a", "Ljava/lang/String;", "getExpiresOn", "()Ljava/lang/String;", "getExpiresOn$annotations", "()V", "b", "getToken", "getToken$annotations", "c", "getType", "getType$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CardCvvTokenResponse {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String expiresOn;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String token;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String type;

    public CardCvvTokenResponse(@InterfaceC0529o(name = "expires_on") String expiresOn, @InterfaceC0529o(name = "token") String token, @InterfaceC0529o(name = "type") String type) {
        Intrinsics.d(expiresOn, "expiresOn");
        Intrinsics.d(token, "token");
        Intrinsics.d(type, "type");
        this.expiresOn = expiresOn;
        this.token = token;
        this.type = type;
    }

    @InterfaceC0529o(name = "expires_on")
    public static /* synthetic */ void getExpiresOn$annotations() {
    }

    @InterfaceC0529o(name = "token")
    public static /* synthetic */ void getToken$annotations() {
    }

    @InterfaceC0529o(name = "type")
    public static /* synthetic */ void getType$annotations() {
    }

    public final CardCvvTokenResponse copy(@InterfaceC0529o(name = "expires_on") String expiresOn, @InterfaceC0529o(name = "token") String token, @InterfaceC0529o(name = "type") String type) {
        Intrinsics.d(expiresOn, "expiresOn");
        Intrinsics.d(token, "token");
        Intrinsics.d(type, "type");
        return new CardCvvTokenResponse(expiresOn, token, type);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardCvvTokenResponse)) {
            return false;
        }
        CardCvvTokenResponse cardCvvTokenResponse = (CardCvvTokenResponse) obj;
        return Intrinsics.areEqual(this.expiresOn, cardCvvTokenResponse.expiresOn) && Intrinsics.areEqual(this.token, cardCvvTokenResponse.token) && Intrinsics.areEqual(this.type, cardCvvTokenResponse.type);
    }

    public final int hashCode() {
        return this.type.hashCode() + C.e(this.expiresOn.hashCode() * 31, 31, this.token);
    }

    public final String toString() {
        return B.q(f.p("CardCvvTokenResponse(expiresOn=", this.expiresOn, ", token=", this.token, ", type="), this.type, ")");
    }
}
