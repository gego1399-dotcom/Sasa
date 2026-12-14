package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.exception.PaymentException;
import java.util.function.Supplier;

/* loaded from: classes4.dex */
public final /* synthetic */ class G implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38918a;

    public /* synthetic */ G(int i10) {
        this.f38918a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        PaymentException j10;
        PaymentException k10;
        PaymentException l10;
        PaymentException E10;
        PaymentException H4;
        PaymentException K5;
        PaymentException L10;
        PaymentException I10;
        PaymentException J10;
        IllegalStateException l11;
        PaymentException a2;
        IllegalStateException c2;
        IllegalStateException e10;
        IllegalStateException d7;
        switch (this.f38918a) {
            case 0:
                j10 = BaseActivity.j();
                return j10;
            case 1:
                k10 = BaseActivity.k();
                return k10;
            case 2:
                l10 = BaseActivity.l();
                return l10;
            case 3:
                E10 = BaseServiceActivity.E();
                return E10;
            case 4:
                H4 = BaseServiceActivity.H();
                return H4;
            case 5:
                K5 = BaseServiceActivity.K();
                return K5;
            case 6:
                L10 = BaseServiceActivity.L();
                return L10;
            case 7:
                I10 = BaseServiceActivity.I();
                return I10;
            case 8:
                J10 = BaseServiceActivity.J();
                return J10;
            case 9:
                l11 = BlikPaymentInfoFragment.l();
                return l11;
            case 10:
                a2 = CheckoutHelper.a();
                return a2;
            case 11:
                c2 = CheckoutViewModel.c();
                return c2;
            case 12:
                e10 = CheckoutViewModel.e();
                return e10;
            default:
                d7 = CheckoutViewModel.d();
                return d7;
        }
    }
}
