package com.checkout.components.core.model;

import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/checkout/components/core/model/PaymentMethodData;", "", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaymentMethodData {

    /* renamed from: a, reason: collision with root package name */
    public final TokenizationData f25712a;

    public PaymentMethodData(TokenizationData tokenizationData) {
        this.f25712a = tokenizationData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaymentMethodData) && Intrinsics.areEqual(this.f25712a, ((PaymentMethodData) obj).f25712a);
    }

    public final int hashCode() {
        return this.f25712a.f25714a.hashCode();
    }

    public final String toString() {
        return "PaymentMethodData(tokenizationData=" + this.f25712a + ")";
    }
}
