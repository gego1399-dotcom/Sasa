package com.oppwa.mobile.connect.payment.processor.affirm;

import com.affirm.android.model.Discount;
import com.affirm.android.model.Item;
import com.oppwa.mobile.connect.payment.Cart;
import com.oppwa.mobile.connect.payment.CartItem;
import com.oppwa.mobile.connect.payment.CheckoutData;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.Merchant;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.ShippingAddress;
import com.oppwa.mobile.connect.provider.Transaction;
import java.math.BigDecimal;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39761a;

    public /* synthetic */ h(int i10) {
        this.f39761a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Discount b7;
        String c2;
        Item a2;
        switch (this.f39761a) {
            case 0:
                b7 = a.b((Double) obj);
                return b7;
            case 1:
                c2 = a.c((String) obj);
                return c2;
            case 2:
                a2 = a.a((CartItem) obj);
                return a2;
            case 3:
                return ((AffirmViewModel) obj).getTransaction();
            case 4:
                return ((AffirmConfig) obj).getPublicKey();
            case 5:
                return ((Transaction) obj).getPaymentParams();
            case 6:
                return ((PaymentParams) obj).getCheckoutId();
            case 7:
                return ((CheckoutData) obj).getMerchant();
            case 8:
                return ((Merchant) obj).getName();
            case 9:
                return ((CheckoutInfo) obj).getAffirmConfig();
            case 10:
                return Boolean.valueOf(((AffirmConfig) obj).isVcnEnabled());
            case 11:
                return new BigDecimal((String) obj);
            case 12:
                return Double.valueOf(Double.parseDouble((String) obj));
            case 13:
                return Integer.valueOf(Integer.parseInt((String) obj));
            case 14:
                return ((ShippingAddress) obj).getCustomer();
            case 15:
                return ((Cart) obj).getItems();
            default:
                return ((CartItem) obj).getTotalDiscountAmount();
        }
    }
}
