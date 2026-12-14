package com.oppwa.mobile.connect.checkout.dialog;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.google.android.gms.security.ProviderInstaller;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.PaymentMethodToken;
import com.nsoftware.ipworks3ds.sdk.Warning;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.meta.GooglePaySubmitType;
import com.oppwa.mobile.connect.checkout.meta.PaymentDetails;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.payment.Customer;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import com.oppwa.mobile.connect.payment.googlepay.GooglePayPaymentData;
import com.oppwa.mobile.connect.payment.googlepay.GooglePayPaymentParams;
import com.oppwa.mobile.connect.payment.token.Card;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.OppwaInitProvider;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import com.samsung.android.sdk.samsungpay.v2.payment.CustomSheetPaymentInfo;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;

/* loaded from: classes4.dex */
public class CheckoutHelper {
    private CheckoutHelper() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PaymentParams a(String str, PaymentData paymentData, String str2, EnumSet<GooglePaySubmitType> enumSet) throws PaymentException {
        String str3;
        Customer customer;
        Customer customer2;
        BillingAddress billingAddress;
        BillingAddress billingAddress2;
        if (paymentData != null) {
            String str4 = paymentData.f30997g;
            if (str4 == null) {
                PaymentMethodToken paymentMethodToken = paymentData.f30994d;
                if (paymentMethodToken != null) {
                    str3 = paymentMethodToken.f31012b;
                    customer = null;
                    customer2 = customer;
                    billingAddress = customer;
                    return new GooglePayPaymentParams(str, str3, str2, billingAddress, customer2);
                }
            } else {
                try {
                    GooglePayPaymentData googlePayPaymentData = (GooglePayPaymentData) new com.google.gson.i().c(str4, GooglePayPaymentData.class);
                    if (googlePayPaymentData != null) {
                        String str5 = (String) Optional.ofNullable(c(googlePayPaymentData)).orElseThrow(new G(10));
                        if (enumSet != null) {
                            BillingAddress a2 = enumSet.contains(GooglePaySubmitType.BILLING) ? a(googlePayPaymentData) : null;
                            customer2 = enumSet.contains(GooglePaySubmitType.CUSTOMER) ? b(googlePayPaymentData) : null;
                            billingAddress2 = a2;
                        } else {
                            billingAddress2 = null;
                            customer2 = null;
                        }
                        str3 = str5;
                        billingAddress = billingAddress2;
                        return new GooglePayPaymentParams(str, str3, str2, billingAddress, customer2);
                    }
                } catch (com.google.gson.r e10) {
                    StringBuilder sb2 = new StringBuilder("Failed to parse Google Pay response json.");
                    sb2.append(e10.getMessage() != null ? e10.getMessage() : "");
                    throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_GOOGLEPAY, sb2.toString()));
                }
            }
        }
        str3 = null;
        customer = null;
        customer2 = customer;
        billingAddress = customer;
        return new GooglePayPaymentParams(str, str3, str2, billingAddress, customer2);
    }

    public static void b(String str) throws PaymentException {
        if (str == null || str.length() == 0) {
            throw new PaymentException(PaymentError.getPaymentProviderInternalError("Redirect URL is null or empty."));
        }
        if (!str.startsWith("http") && !str.startsWith(Constants.SCHEME)) {
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError("Redirect URL is not valid: ".concat(str)));
        }
    }

    public static String getCashAppPayShopperResultUrl() {
        Context requireAppContext = OppwaInitProvider.requireAppContext();
        return requireAppContext.getString(R.string.oppwa_scheme) + "://" + requireAppContext.getPackageName() + "." + requireAppContext.getString(R.string.cash_app) + "." + requireAppContext.getString(R.string.oppwa_host);
    }

    public static String getShopperResultUrl() {
        Context requireAppContext = OppwaInitProvider.requireAppContext();
        return requireAppContext.getString(R.string.oppwa_scheme) + "://" + requireAppContext.getPackageName() + "." + requireAppContext.getString(R.string.oppwa_host);
    }

    public static String getSystemLocale(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0).getLanguage();
    }

    public static void setLocale(Context context, String str) {
        Configuration configuration = context.getResources().getConfiguration();
        String[] split = str.split("_");
        if (split.length != 2) {
            return;
        }
        Locale locale = new Locale(split[0], split[1]);
        Locale.setDefault(locale);
        Configuration configuration2 = new Configuration(configuration);
        configuration2.locale = locale;
        context.getResources().updateConfiguration(configuration2, context.getResources().getDisplayMetrics());
    }

    private static String c(GooglePayPaymentData googlePayPaymentData) {
        return (String) Optional.ofNullable(googlePayPaymentData.getPaymentMethodData()).map(new A(12)).map(new A(13)).orElse(null);
    }

    public static Customer b(GooglePayPaymentData googlePayPaymentData) {
        String str;
        GooglePayPaymentData.Address address = (GooglePayPaymentData.Address) Optional.ofNullable(googlePayPaymentData.getPaymentMethodData()).map(new A(5)).map(new A(14)).orElse(null);
        GooglePayPaymentData.Address shippingAddress = googlePayPaymentData.getShippingAddress();
        if (address == null && shippingAddress == null && TextUtils.isEmpty(googlePayPaymentData.getEmail())) {
            return null;
        }
        String[] strArr = (String[]) Optional.ofNullable(a(address, shippingAddress, new A(15))).map(new A(16)).orElse(null);
        if (strArr != null) {
            String str2 = strArr[0];
            str = strArr.length == 2 ? strArr[1] : null;
            r1 = str2;
        } else {
            str = null;
        }
        return new Customer.Builder().setGivenName(r1).setSurname(str).setPhone(a(address, shippingAddress, new A(17))).setEmail(googlePayPaymentData.getEmail()).build();
    }

    public static Token a(String str, Token[] tokenArr) {
        if (tokenArr == null) {
            return null;
        }
        for (Token token : tokenArr) {
            if ((token.getPaymentBrand().equals(str) && !a(token)) || (str.equalsIgnoreCase("CARD") && !a(token) && token.getCard() != null)) {
                return token;
            }
        }
        return null;
    }

    public static void a(Context context, String str, Connect.ProviderMode providerMode) {
        if (LibraryHelper.isPlayServicesBaseAvailable) {
            try {
                ProviderInstaller.a(context);
            } catch (com.google.android.gms.common.b | com.google.android.gms.common.c e10) {
                Logger.error(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ BillingAddress b(GooglePayPaymentData.Address address) {
        return new BillingAddress.Builder().setStreet1(address.getAddress1()).setStreet2(a(address)).setCity(address.getLocality()).setState(address.getAdministrativeArea()).setPostCode(address.getPostalCode()).setCountry(address.getCountryCode()).build();
    }

    public static Intent a(Activity activity, ComponentName componentName, PaymentParams paymentParams, PaymentData paymentData, CustomSheetPaymentInfo customSheetPaymentInfo, List<Warning> list) {
        Intent intent = new Intent(CheckoutActivity.ACTION_ON_BEFORE_SUBMIT);
        intent.setComponent(componentName);
        intent.setPackage(componentName.getPackageName());
        if (paymentParams.getPaymentBrand() != null) {
            intent.putExtra(CheckoutActivity.EXTRA_PAYMENT_BRAND, paymentParams.getPaymentBrand());
        }
        intent.putExtra(CheckoutActivity.EXTRA_CHECKOUT_ID, paymentParams.getCheckoutId());
        if (paymentData != null) {
            intent.putExtra(CheckoutActivity.EXTRA_GOOGLE_PAY_PAYMENT_DATA, paymentData);
        }
        if (customSheetPaymentInfo != null) {
            intent.putExtra(CheckoutActivity.EXTRA_SAMSUNG_PAY_PAYMENT_DATA, (Parcelable) customSheetPaymentInfo);
        }
        if (list != null && !list.isEmpty()) {
            intent.putParcelableArrayListExtra(CheckoutActivity.EXTRA_THREEDS_WARNINGS, new ArrayList<>(list));
        }
        intent.putExtra(CheckoutActivity.EXTRA_SENDER_COMPONENT_NAME, new ComponentName(activity.getPackageName(), activity.getClass().getName()));
        return intent;
    }

    public static PaymentDetails a(String str, String str2, PaymentData paymentData, CustomSheetPaymentInfo customSheetPaymentInfo, List<Warning> list) {
        PaymentDetails paymentDetails = new PaymentDetails(str, str2);
        if (paymentData != null) {
            paymentDetails.setGooglePayData(paymentData);
        }
        if (customSheetPaymentInfo != null) {
            paymentDetails.setSamsungPayData(customSheetPaymentInfo);
        }
        if (list != null && !list.isEmpty()) {
            paymentDetails.setThreeDS2Warnings(list);
        }
        return paymentDetails;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException a() {
        return new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_GOOGLEPAY, "Google Pay payment token is null in json response."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String[] a(String str) {
        return str.split(" ", 2);
    }

    public static String a(GooglePayPaymentData.Address address, GooglePayPaymentData.Address address2, Function<GooglePayPaymentData.Address, String> function) {
        String str = (String) Optional.ofNullable(address).map(function).orElse(null);
        return TextUtils.isEmpty(str) ? (String) Optional.ofNullable(address2).map(function).orElse(null) : str;
    }

    private static BillingAddress a(GooglePayPaymentData googlePayPaymentData) {
        return (BillingAddress) Optional.ofNullable(googlePayPaymentData.getPaymentMethodData()).map(new A(5)).map(new A(14)).map(new A(18)).orElse(null);
    }

    private static String a(GooglePayPaymentData.Address address) {
        if (TextUtils.isEmpty(address.getAddress2())) {
            return null;
        }
        String address2 = address.getAddress2();
        if (TextUtils.isEmpty(address.getAddress3())) {
            return address2;
        }
        StringBuilder o3 = j0.f.o(address2, ", ");
        o3.append(address.getAddress3());
        return o3.toString();
    }

    private static boolean a(Token token) {
        if (token == null || token.getCard() == null) {
            return false;
        }
        Card card = token.getCard();
        return CardPaymentParams.isCardExpired(card.getExpiryMonth(), card.getExpiryYear());
    }
}
