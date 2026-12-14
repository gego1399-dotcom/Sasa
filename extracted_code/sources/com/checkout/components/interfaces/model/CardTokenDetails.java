package com.checkout.components.interfaces.model;

import A.B;
import android.support.v4.media.session.a;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J`\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010\u0010R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0019¨\u00065"}, d2 = {"Lcom/checkout/components/interfaces/model/CardTokenDetails;", "", "", "token", "bin", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "billingAddress", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "phone", "preferredScheme", "tokenReference", "", "storeForFutureUse", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "component4", "()Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/checkout/components/interfaces/model/CardTokenDetails;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getToken", "b", "getBin", "c", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "getBillingAddress", "d", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "getPhone", "e", "getPreferredScheme", "f", "getTokenReference", "g", "Ljava/lang/Boolean;", "getStoreForFutureUse", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CardTokenDetails {
    public static final int $stable = 0;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String token;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String bin;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final BillingAddressNetworkEntity billingAddress;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PhoneNetworkEntity phone;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String preferredScheme;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String tokenReference;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Boolean storeForFutureUse;

    public CardTokenDetails(String token, String bin, BillingAddressNetworkEntity billingAddressNetworkEntity, PhoneNetworkEntity phoneNetworkEntity, String str, String str2, Boolean bool) {
        Intrinsics.d(token, "token");
        Intrinsics.d(bin, "bin");
        this.token = token;
        this.bin = bin;
        this.billingAddress = billingAddressNetworkEntity;
        this.phone = phoneNetworkEntity;
        this.preferredScheme = str;
        this.tokenReference = str2;
        this.storeForFutureUse = bool;
    }

    public static /* synthetic */ CardTokenDetails copy$default(CardTokenDetails cardTokenDetails, String str, String str2, BillingAddressNetworkEntity billingAddressNetworkEntity, PhoneNetworkEntity phoneNetworkEntity, String str3, String str4, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cardTokenDetails.token;
        }
        if ((i10 & 2) != 0) {
            str2 = cardTokenDetails.bin;
        }
        if ((i10 & 4) != 0) {
            billingAddressNetworkEntity = cardTokenDetails.billingAddress;
        }
        if ((i10 & 8) != 0) {
            phoneNetworkEntity = cardTokenDetails.phone;
        }
        if ((i10 & 16) != 0) {
            str3 = cardTokenDetails.preferredScheme;
        }
        if ((i10 & 32) != 0) {
            str4 = cardTokenDetails.tokenReference;
        }
        if ((i10 & 64) != 0) {
            bool = cardTokenDetails.storeForFutureUse;
        }
        String str5 = str4;
        Boolean bool2 = bool;
        String str6 = str3;
        BillingAddressNetworkEntity billingAddressNetworkEntity2 = billingAddressNetworkEntity;
        return cardTokenDetails.copy(str, str2, billingAddressNetworkEntity2, phoneNetworkEntity, str6, str5, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* renamed from: component3, reason: from getter */
    public final BillingAddressNetworkEntity getBillingAddress() {
        return this.billingAddress;
    }

    /* renamed from: component4, reason: from getter */
    public final PhoneNetworkEntity getPhone() {
        return this.phone;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPreferredScheme() {
        return this.preferredScheme;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTokenReference() {
        return this.tokenReference;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getStoreForFutureUse() {
        return this.storeForFutureUse;
    }

    public final CardTokenDetails copy(String token, String bin, BillingAddressNetworkEntity billingAddress, PhoneNetworkEntity phone, String preferredScheme, String tokenReference, Boolean storeForFutureUse) {
        Intrinsics.d(token, "token");
        Intrinsics.d(bin, "bin");
        return new CardTokenDetails(token, bin, billingAddress, phone, preferredScheme, tokenReference, storeForFutureUse);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardTokenDetails)) {
            return false;
        }
        CardTokenDetails cardTokenDetails = (CardTokenDetails) other;
        return Intrinsics.areEqual(this.token, cardTokenDetails.token) && Intrinsics.areEqual(this.bin, cardTokenDetails.bin) && Intrinsics.areEqual(this.billingAddress, cardTokenDetails.billingAddress) && Intrinsics.areEqual(this.phone, cardTokenDetails.phone) && Intrinsics.areEqual(this.preferredScheme, cardTokenDetails.preferredScheme) && Intrinsics.areEqual(this.tokenReference, cardTokenDetails.tokenReference) && Intrinsics.areEqual(this.storeForFutureUse, cardTokenDetails.storeForFutureUse);
    }

    public final BillingAddressNetworkEntity getBillingAddress() {
        return this.billingAddress;
    }

    public final String getBin() {
        return this.bin;
    }

    public final PhoneNetworkEntity getPhone() {
        return this.phone;
    }

    public final String getPreferredScheme() {
        return this.preferredScheme;
    }

    public final Boolean getStoreForFutureUse() {
        return this.storeForFutureUse;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTokenReference() {
        return this.tokenReference;
    }

    public final int hashCode() {
        int e10 = a.e(this.bin, this.token.hashCode() * 31);
        BillingAddressNetworkEntity billingAddressNetworkEntity = this.billingAddress;
        int hashCode = (e10 + (billingAddressNetworkEntity == null ? 0 : billingAddressNetworkEntity.hashCode())) * 31;
        PhoneNetworkEntity phoneNetworkEntity = this.phone;
        int hashCode2 = (hashCode + (phoneNetworkEntity == null ? 0 : phoneNetworkEntity.hashCode())) * 31;
        String str = this.preferredScheme;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tokenReference;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.storeForFutureUse;
        return hashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        String str = this.token;
        String str2 = this.bin;
        BillingAddressNetworkEntity billingAddressNetworkEntity = this.billingAddress;
        PhoneNetworkEntity phoneNetworkEntity = this.phone;
        String str3 = this.preferredScheme;
        String str4 = this.tokenReference;
        Boolean bool = this.storeForFutureUse;
        StringBuilder p10 = f.p("CardTokenDetails(token=", str, ", bin=", str2, ", billingAddress=");
        p10.append(billingAddressNetworkEntity);
        p10.append(", phone=");
        p10.append(phoneNetworkEntity);
        p10.append(", preferredScheme=");
        B.z(p10, str3, ", tokenReference=", str4, ", storeForFutureUse=");
        p10.append(bool);
        p10.append(")");
        return p10.toString();
    }

    public /* synthetic */ CardTokenDetails(String str, String str2, BillingAddressNetworkEntity billingAddressNetworkEntity, PhoneNetworkEntity phoneNetworkEntity, String str3, String str4, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : billingAddressNetworkEntity, (i10 & 8) != 0 ? null : phoneNetworkEntity, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : bool);
    }
}
