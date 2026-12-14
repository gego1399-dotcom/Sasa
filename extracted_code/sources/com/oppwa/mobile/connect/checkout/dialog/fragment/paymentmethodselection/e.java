package com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection;

import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import java.util.function.Predicate;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39169a;

    public /* synthetic */ e(int i10) {
        this.f39169a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean a2;
        boolean b7;
        boolean c2;
        boolean d7;
        PaymentMethod paymentMethod = (PaymentMethod) obj;
        switch (this.f39169a) {
            case 0:
                a2 = PaymentMethodSelectionFragment.a(paymentMethod);
                return a2;
            case 1:
                b7 = PaymentMethodSelectionFragment.b(paymentMethod);
                return b7;
            case 2:
                c2 = PaymentMethodSelectionFragment.c(paymentMethod);
                return c2;
            case 3:
                d7 = PaymentMethodSelectionFragment.d(paymentMethod);
                return d7;
            default:
                return paymentMethod.isToken();
        }
    }
}
