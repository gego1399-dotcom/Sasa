package com.checkout.components.core.network.model.response;

import Ig.InterfaceC0532s;
import com.checkout.components.interfaces.model.PaymentMethodName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l8.b;
import l8.c;
import l8.e;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/checkout/components/core/network/model/response/PayPaymentSessionResponse$ActionRequired", "Ll8/b;", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PayPaymentSessionResponse$ActionRequired extends b {

    /* renamed from: a, reason: collision with root package name */
    public final String f25832a;

    /* renamed from: b, reason: collision with root package name */
    public final PaymentMethodName f25833b;

    /* renamed from: c, reason: collision with root package name */
    public final c f25834c;

    /* renamed from: d, reason: collision with root package name */
    public final e f25835d;

    static {
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
    }

    public PayPaymentSessionResponse$ActionRequired(String id2, PaymentMethodName paymentMethodName, c cVar, e eVar) {
        Intrinsics.d(id2, "id");
        this.f25832a = id2;
        this.f25833b = paymentMethodName;
        this.f25834c = cVar;
        this.f25835d = eVar;
    }

    @Override // l8.b
    /* renamed from: a, reason: from getter */
    public final String getF25832a() {
        return this.f25832a;
    }

    @Override // l8.b
    /* renamed from: b, reason: from getter */
    public final e getF25835d() {
        return this.f25835d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayPaymentSessionResponse$ActionRequired)) {
            return false;
        }
        PayPaymentSessionResponse$ActionRequired payPaymentSessionResponse$ActionRequired = (PayPaymentSessionResponse$ActionRequired) obj;
        return Intrinsics.areEqual(this.f25832a, payPaymentSessionResponse$ActionRequired.f25832a) && Intrinsics.areEqual(this.f25833b, payPaymentSessionResponse$ActionRequired.f25833b) && Intrinsics.areEqual(this.f25834c, payPaymentSessionResponse$ActionRequired.f25834c) && this.f25835d == payPaymentSessionResponse$ActionRequired.f25835d;
    }

    public final int hashCode() {
        return this.f25835d.hashCode() + ((this.f25834c.hashCode() + ((this.f25833b.hashCode() + (this.f25832a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ActionRequired(id=" + this.f25832a + ", type=" + this.f25833b + ", action=" + this.f25834c + ", status=" + this.f25835d + ")";
    }
}
