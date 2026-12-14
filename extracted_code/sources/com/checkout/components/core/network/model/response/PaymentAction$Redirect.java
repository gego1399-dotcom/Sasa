package com.checkout.components.core.network.model.response;

import A.B;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l8.c;
import l8.d;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/checkout/components/core/network/model/response/PaymentAction$Redirect", "Ll8/c;", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaymentAction$Redirect extends c {

    /* renamed from: a, reason: collision with root package name */
    public final String f25854a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25855b;

    public PaymentAction$Redirect(String str) {
        this.f25854a = str;
        d[] dVarArr = d.f51345a;
        this.f25855b = "redirect";
    }

    @Override // l8.c
    /* renamed from: a, reason: from getter */
    public final String getF25855b() {
        return this.f25855b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaymentAction$Redirect) && Intrinsics.areEqual(this.f25854a, ((PaymentAction$Redirect) obj).f25854a);
    }

    public final int hashCode() {
        return this.f25854a.hashCode();
    }

    public final String toString() {
        return B.m("Redirect(url=", this.f25854a, ")");
    }
}
