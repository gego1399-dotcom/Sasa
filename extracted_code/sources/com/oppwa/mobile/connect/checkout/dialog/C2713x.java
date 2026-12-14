package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.HashMap;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.x, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2713x {

    /* renamed from: a, reason: collision with root package name */
    private static final String f39267a = "com.oppwa.mobile.connect.checkout.dialog.x";

    /* renamed from: b, reason: collision with root package name */
    private static HashMap<String, Class<?>> f39268b;

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.x$a */
    public class a extends HashMap<String, Class<?>> {
        public a() {
            put(CheckoutConstants.PaymentBrands.DIRECTDEBIT_SEPA, DirectDebitSepaPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.CHINAUNIONPAY, ChinaUnionPayPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.SOFORTUEBERWEISUNG, SofortPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.IDEAL, IdealPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.GIROPAY, GiropayPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.KLARNA_INVOICE, KlarnaPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.KLARNA_INSTALLMENTS, KlarnaPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_PAYLATER, KlarnaInlinePaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_PAYNOW, KlarnaInlinePaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_SLICEIT, KlarnaInlinePaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_ONE, KlarnaInlinePaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.MBWAY, MBWayPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.IKANOOI_FI, IkanoOiPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.IKANOOI_NO, IkanoOiPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.IKANOOI_SE, IkanoOiPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.IKANO_PRIVATE_LABEL_VA, IkanoPrivateLabelVAPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.STC_PAY, STCPayPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.RATEPAY_INVOICE, RatePayPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.ACI_INSTANTPAY, AciInstantPayPaymentInfoFragment.class);
            put(CheckoutConstants.PaymentBrands.BLIK, BlikPaymentInfoFragment.class);
        }
    }

    public static PaymentInfoFragment a(String str, boolean z5) throws PaymentException {
        if (z5) {
            return new CardPaymentInfoFragment();
        }
        Class<?> cls = a().get(str);
        if (cls == null) {
            return null;
        }
        try {
            return (PaymentInfoFragment) cls.newInstance();
        } catch (Exception e10) {
            Logger.error(f39267a, "Failed to create fragment instance for ".concat(cls.getName()), e10);
            throw new PaymentException(PaymentError.getUnexpectedExceptionError(e10));
        }
    }

    public static boolean a(String str) {
        return (a().get(str) == null || CheckoutConstants.PaymentBrands.b(str)) ? false : true;
    }

    private static HashMap<String, Class<?>> a() {
        if (f39268b == null) {
            f39268b = new a();
        }
        return f39268b;
    }
}
