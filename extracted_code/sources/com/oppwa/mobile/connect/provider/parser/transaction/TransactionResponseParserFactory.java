package com.oppwa.mobile.connect.provider.parser.transaction;

import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class TransactionResponseParserFactory {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, Class<? extends TransactionResponseParser>> f39875a;

    static {
        HashMap hashMap = new HashMap();
        f39875a = hashMap;
        hashMap.put(CheckoutConstants.PaymentBrands.AFTERPAY_PACIFIC, b.class);
        hashMap.put(CheckoutConstants.PaymentBrands.BANCONTACT_LINK, d.class);
        hashMap.put("BOLETO", h.class);
        hashMap.put(CheckoutConstants.PaymentBrands.CLEARPAY, b.class);
        hashMap.put(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_PAYLATER, g.class);
        hashMap.put(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_PAYNOW, g.class);
        hashMap.put(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_SLICEIT, g.class);
        hashMap.put(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_ONE, g.class);
        hashMap.put("MASTERPASS", h.class);
        hashMap.put("VIPPS", h.class);
        hashMap.put(CheckoutConstants.PaymentBrands.CASH_APP_PAY, e.class);
        hashMap.put(CheckoutConstants.PaymentBrands.AMAZONPAY, c.class);
    }

    public static TransactionResponseParser createParser(String str) {
        Class<? extends TransactionResponseParser> cls = f39875a.get(str);
        if (cls == null) {
            return new f();
        }
        try {
            return cls.newInstance();
        } catch (Exception e10) {
            throw new IllegalStateException("Fail to instantiate parser", e10);
        }
    }
}
