package com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection;

import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import java.util.function.IntFunction;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements IntFunction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39170a;

    public /* synthetic */ f(int i10) {
        this.f39170a = i10;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i10) {
        PaymentMethod[] c2;
        PaymentMethod[] a2;
        PaymentMethod[] b7;
        switch (this.f39170a) {
            case 0:
                c2 = PaymentMethodSelectionFragment.c(i10);
                return c2;
            case 1:
                a2 = PaymentMethodSelectionFragment.a(i10);
                return a2;
            default:
                b7 = PaymentMethodSelectionFragment.b(i10);
                return b7;
        }
    }
}
