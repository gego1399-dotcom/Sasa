package com.checkout.components.rememberme.model;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJN\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\n\u001a\u00020\b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001a\u0010\u0016\u001a\u0004\b\t\u0010\u0019R \u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\n\u0010\u0019R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\u0016\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/checkout/components/rememberme/model/PaymentMethod;", "", "", User.JsonKeys.ID, "", "type", "Lcom/checkout/components/rememberme/model/CardDetails;", "cardDetails", "", "isDefaultPaymentMethod", "isVerifiedPaymentMethod", "Lcom/checkout/components/rememberme/model/BillingAddress;", "billingAddress", "<init>", "(Ljava/lang/String;ILcom/checkout/components/rememberme/model/CardDetails;ZZLcom/checkout/components/rememberme/model/BillingAddress;)V", "copy", "(Ljava/lang/String;ILcom/checkout/components/rememberme/model/CardDetails;ZZLcom/checkout/components/rememberme/model/BillingAddress;)Lcom/checkout/components/rememberme/model/PaymentMethod;", "c", "Lcom/checkout/components/rememberme/model/CardDetails;", "getCardDetails", "()Lcom/checkout/components/rememberme/model/CardDetails;", "getCardDetails$annotations", "()V", "d", "Z", "()Z", "isDefaultPaymentMethod$annotations", "e", "isVerifiedPaymentMethod$annotations", "f", "Lcom/checkout/components/rememberme/model/BillingAddress;", "getBillingAddress", "()Lcom/checkout/components/rememberme/model/BillingAddress;", "getBillingAddress$annotations", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaymentMethod {

    /* renamed from: a, reason: collision with root package name */
    public final String f26371a;

    /* renamed from: b, reason: collision with root package name */
    public final int f26372b;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final CardDetails cardDetails;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final boolean isDefaultPaymentMethod;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final boolean isVerifiedPaymentMethod;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final BillingAddress billingAddress;

    public PaymentMethod(String id2, int i10, @InterfaceC0529o(name = "card_details") CardDetails cardDetails, @InterfaceC0529o(name = "is_default_payment_method") boolean z5, @InterfaceC0529o(name = "is_verified_payment_method") boolean z6, @InterfaceC0529o(name = "billing_address") BillingAddress billingAddress) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(cardDetails, "cardDetails");
        this.f26371a = id2;
        this.f26372b = i10;
        this.cardDetails = cardDetails;
        this.isDefaultPaymentMethod = z5;
        this.isVerifiedPaymentMethod = z6;
        this.billingAddress = billingAddress;
    }

    @InterfaceC0529o(name = "billing_address")
    public static /* synthetic */ void getBillingAddress$annotations() {
    }

    @InterfaceC0529o(name = "card_details")
    public static /* synthetic */ void getCardDetails$annotations() {
    }

    @InterfaceC0529o(name = "is_default_payment_method")
    public static /* synthetic */ void isDefaultPaymentMethod$annotations() {
    }

    @InterfaceC0529o(name = "is_verified_payment_method")
    public static /* synthetic */ void isVerifiedPaymentMethod$annotations() {
    }

    public final PaymentMethod copy(String id2, int type, @InterfaceC0529o(name = "card_details") CardDetails cardDetails, @InterfaceC0529o(name = "is_default_payment_method") boolean isDefaultPaymentMethod, @InterfaceC0529o(name = "is_verified_payment_method") boolean isVerifiedPaymentMethod, @InterfaceC0529o(name = "billing_address") BillingAddress billingAddress) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(cardDetails, "cardDetails");
        return new PaymentMethod(id2, type, cardDetails, isDefaultPaymentMethod, isVerifiedPaymentMethod, billingAddress);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentMethod)) {
            return false;
        }
        PaymentMethod paymentMethod = (PaymentMethod) obj;
        return Intrinsics.areEqual(this.f26371a, paymentMethod.f26371a) && this.f26372b == paymentMethod.f26372b && Intrinsics.areEqual(this.cardDetails, paymentMethod.cardDetails) && this.isDefaultPaymentMethod == paymentMethod.isDefaultPaymentMethod && this.isVerifiedPaymentMethod == paymentMethod.isVerifiedPaymentMethod && Intrinsics.areEqual(this.billingAddress, paymentMethod.billingAddress);
    }

    public final int hashCode() {
        int h6 = B.h(B.h((this.cardDetails.hashCode() + B.e(this.f26372b, this.f26371a.hashCode() * 31, 31)) * 31, 31, this.isDefaultPaymentMethod), 31, this.isVerifiedPaymentMethod);
        BillingAddress billingAddress = this.billingAddress;
        return h6 + (billingAddress == null ? 0 : billingAddress.hashCode());
    }

    public final String toString() {
        return "PaymentMethod(id=" + this.f26371a + ", type=" + this.f26372b + ", cardDetails=" + this.cardDetails + ", isDefaultPaymentMethod=" + this.isDefaultPaymentMethod + ", isVerifiedPaymentMethod=" + this.isVerifiedPaymentMethod + ", billingAddress=" + this.billingAddress + ")";
    }
}
