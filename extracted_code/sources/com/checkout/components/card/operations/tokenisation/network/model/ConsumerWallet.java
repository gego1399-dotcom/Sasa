package com.checkout.components.card.operations.tokenisation.network.model;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/checkout/components/card/operations/tokenisation/network/model/ConsumerWallet;", "", "", "setAsDefaultPaymentMethod", "Lcom/checkout/components/card/operations/tokenisation/network/model/Shipping;", "shipping", "<init>", "(ZLcom/checkout/components/card/operations/tokenisation/network/model/Shipping;)V", "copy", "(ZLcom/checkout/components/card/operations/tokenisation/network/model/Shipping;)Lcom/checkout/components/card/operations/tokenisation/network/model/ConsumerWallet;", "a", "Z", "getSetAsDefaultPaymentMethod", "()Z", "getSetAsDefaultPaymentMethod$annotations", "()V", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ConsumerWallet {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final boolean setAsDefaultPaymentMethod;

    /* renamed from: b, reason: collision with root package name */
    public final Shipping f25682b;

    public ConsumerWallet(@InterfaceC0529o(name = "set_as_default_payment_method") boolean z5, Shipping shipping) {
        this.setAsDefaultPaymentMethod = z5;
        this.f25682b = shipping;
    }

    @InterfaceC0529o(name = "set_as_default_payment_method")
    public static /* synthetic */ void getSetAsDefaultPaymentMethod$annotations() {
    }

    public final ConsumerWallet copy(@InterfaceC0529o(name = "set_as_default_payment_method") boolean setAsDefaultPaymentMethod, Shipping shipping) {
        return new ConsumerWallet(setAsDefaultPaymentMethod, shipping);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsumerWallet)) {
            return false;
        }
        ConsumerWallet consumerWallet = (ConsumerWallet) obj;
        return this.setAsDefaultPaymentMethod == consumerWallet.setAsDefaultPaymentMethod && Intrinsics.areEqual(this.f25682b, consumerWallet.f25682b);
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.setAsDefaultPaymentMethod) * 31;
        Shipping shipping = this.f25682b;
        return hashCode + (shipping == null ? 0 : shipping.hashCode());
    }

    public final String toString() {
        return "ConsumerWallet(setAsDefaultPaymentMethod=" + this.setAsDefaultPaymentMethod + ", shipping=" + this.f25682b + ")";
    }

    public /* synthetic */ ConsumerWallet(boolean z5, Shipping shipping, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, (i10 & 2) != 0 ? null : shipping);
    }
}
