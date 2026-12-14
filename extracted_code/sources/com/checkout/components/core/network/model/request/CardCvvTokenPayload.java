package com.checkout.components.core.network.model.request;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/checkout/components/core/network/model/request/CardCvvTokenPayload;", "", "Lcom/checkout/components/core/network/model/request/CardCvvTokenData;", "tokenData", "", "type", "<init>", "(Lcom/checkout/components/core/network/model/request/CardCvvTokenData;Ljava/lang/String;)V", "copy", "(Lcom/checkout/components/core/network/model/request/CardCvvTokenData;Ljava/lang/String;)Lcom/checkout/components/core/network/model/request/CardCvvTokenPayload;", "a", "Lcom/checkout/components/core/network/model/request/CardCvvTokenData;", "getTokenData", "()Lcom/checkout/components/core/network/model/request/CardCvvTokenData;", "getTokenData$annotations", "()V", "b", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getType$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CardCvvTokenPayload {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final CardCvvTokenData tokenData;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String type;

    public CardCvvTokenPayload(@InterfaceC0529o(name = "token_data") CardCvvTokenData tokenData, @InterfaceC0529o(name = "type") String type) {
        Intrinsics.d(tokenData, "tokenData");
        Intrinsics.d(type, "type");
        this.tokenData = tokenData;
        this.type = type;
    }

    @InterfaceC0529o(name = "token_data")
    public static /* synthetic */ void getTokenData$annotations() {
    }

    @InterfaceC0529o(name = "type")
    public static /* synthetic */ void getType$annotations() {
    }

    public final CardCvvTokenPayload copy(@InterfaceC0529o(name = "token_data") CardCvvTokenData tokenData, @InterfaceC0529o(name = "type") String type) {
        Intrinsics.d(tokenData, "tokenData");
        Intrinsics.d(type, "type");
        return new CardCvvTokenPayload(tokenData, type);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardCvvTokenPayload)) {
            return false;
        }
        CardCvvTokenPayload cardCvvTokenPayload = (CardCvvTokenPayload) obj;
        return Intrinsics.areEqual(this.tokenData, cardCvvTokenPayload.tokenData) && Intrinsics.areEqual(this.type, cardCvvTokenPayload.type);
    }

    public final int hashCode() {
        return this.type.hashCode() + (this.tokenData.cvv.hashCode() * 31);
    }

    public final String toString() {
        return "CardCvvTokenPayload(tokenData=" + this.tokenData + ", type=" + this.type + ")";
    }

    public /* synthetic */ CardCvvTokenPayload(CardCvvTokenData cardCvvTokenData, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cardCvvTokenData, (i10 & 2) != 0 ? "cvv" : str);
    }
}
