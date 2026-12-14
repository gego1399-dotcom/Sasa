package com.oppwa.mobile.connect.checkout.dialog;

import android.text.Editable;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.meta.CheckoutPaymentBrandConfig;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.checkout.meta.SamsungPayConfig;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.googlepay.GooglePayPaymentData;
import com.oppwa.mobile.connect.provider.Transaction;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class A implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38785a;

    public /* synthetic */ A(int i10) {
        this.f38785a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String[] a2;
        BillingAddress b7;
        switch (this.f38785a) {
            case 0:
                return ((PaymentParams) obj).getPaymentBrand();
            case 1:
                return ((SamsungPayConfig) obj).getCardInfoUpdateListener();
            case 2:
                return ((SamsungPayConfig) obj).getServiceId();
            case 3:
                return Boolean.valueOf(CheckoutConstants.PaymentBrands.AFFIRM.equals((String) obj));
            case 4:
                return ((GooglePayPaymentData) obj).getPaymentMethodData();
            case 5:
                return ((GooglePayPaymentData.PaymentMethodData) obj).getInfo();
            case 6:
                return ((GooglePayPaymentData.CardInfo) obj).getCardNetwork();
            case 7:
                return ((SamsungPayConfig) obj).getCustomSheetPaymentInfo();
            case 8:
                return ((TransactionResult) obj).getTransaction();
            case 9:
                return ((CheckoutPaymentBrandConfig) obj).getCashAppPayConfig();
            case 10:
                return ((Editable) obj).toString();
            case 11:
                return ((Transaction) obj).getRedirectUrl();
            case 12:
                return ((GooglePayPaymentData.PaymentMethodData) obj).getTokenizationData();
            case 13:
                return ((GooglePayPaymentData.PaymentMethodToken) obj).getToken();
            case 14:
                return ((GooglePayPaymentData.CardInfo) obj).getBillingAddress();
            case 15:
                return ((GooglePayPaymentData.Address) obj).getName();
            case 16:
                a2 = CheckoutHelper.a((String) obj);
                return a2;
            case 17:
                return ((GooglePayPaymentData.Address) obj).getPhoneNumber();
            case 18:
                b7 = CheckoutHelper.b((GooglePayPaymentData.Address) obj);
                return b7;
            case 19:
                return (BrandsValidation) ((androidx.lifecycle.J) obj).getValue();
            case 20:
                return (CheckoutInfo) ((androidx.lifecycle.G) obj).getValue();
            case 21:
                return Boolean.valueOf(((CheckoutInfo) obj).isCollectRedShieldDeviceId());
            case 22:
                return (CheckoutInfo) ((androidx.lifecycle.J) obj).getValue();
            case 23:
                return ((androidx.fragment.app.N) obj).getCurrentFocus();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return ((Class) obj).getName();
            default:
                return ((CheckoutSettings) obj).getUiComponentsConfig();
        }
    }
}
