package com.checkout.components.core.network.model.response;

import Ig.InterfaceC0532s;
import com.checkout.components.interfaces.model.PaymentMethodName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l8.b;
import l8.e;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/checkout/components/core/network/model/response/PayPaymentSessionResponse$Approved", "Ll8/b;", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PayPaymentSessionResponse$Approved extends b {

    /* renamed from: a, reason: collision with root package name */
    public final String f25836a;

    /* renamed from: b, reason: collision with root package name */
    public final PaymentMethodName f25837b;

    /* renamed from: c, reason: collision with root package name */
    public final e f25838c;

    static {
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
    }

    public PayPaymentSessionResponse$Approved(String id2, PaymentMethodName paymentMethodName, e eVar) {
        Intrinsics.d(id2, "id");
        this.f25836a = id2;
        this.f25837b = paymentMethodName;
        this.f25838c = eVar;
    }

    @Override // l8.b
    /* renamed from: a, reason: from getter */
    public final String getF25836a() {
        return this.f25836a;
    }

    @Override // l8.b
    /* renamed from: b, reason: from getter */
    public final e getF25838c() {
        return this.f25838c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayPaymentSessionResponse$Approved)) {
            return false;
        }
        PayPaymentSessionResponse$Approved payPaymentSessionResponse$Approved = (PayPaymentSessionResponse$Approved) obj;
        return Intrinsics.areEqual(this.f25836a, payPaymentSessionResponse$Approved.f25836a) && Intrinsics.areEqual(this.f25837b, payPaymentSessionResponse$Approved.f25837b) && this.f25838c == payPaymentSessionResponse$Approved.f25838c;
    }

    public final int hashCode() {
        return this.f25838c.hashCode() + ((this.f25837b.hashCode() + (this.f25836a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Approved(id=" + this.f25836a + ", type=" + this.f25837b + ", status=" + this.f25838c + ")";
    }
}
