package com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay;

import A.B;
import android.content.Context;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutHelper;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSkipCVVMode;
import com.oppwa.mobile.connect.checkout.meta.WpwlOptions;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import java.util.Map;

/* loaded from: classes4.dex */
public class CopyAndPayCardHtmlFormatter extends a {
    public static final String ON_BEFORE_SUBMIT_CARD_TEMPLATE = "function() {\n           $(\"button#cp_submit_button\").hide();\n           return true;\n           }";
    public static final String ON_READY_TEMPLATE = "function() {\n            // Show or hide token form\n            if ({isTokenForm}) {\n                $(\"div.wpwl-container-card\").hide();\n            } else {\n                $(\"div#wpwl-registrations\").hide();\n            }\n            \n            $(\"button#cp_submit_button\").click(function() {\n            // Submit token or card form\n            if ({isTokenForm}) {\n                wpwl.executePayment(\"wpwl-container-registration\");\n            } else {\n                wpwl.executePayment(\"wpwl-container-card\");\n            }\n           });\n           }";

    /* renamed from: d, reason: collision with root package name */
    private final BrandsValidation f39142d;

    /* renamed from: e, reason: collision with root package name */
    private final String[] f39143e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f39144f;

    public CopyAndPayCardHtmlFormatter(Context context, CheckoutSettings checkoutSettings, BrandsValidation brandsValidation, String[] strArr, boolean z5) {
        super(context, checkoutSettings, "CARD");
        this.f39142d = brandsValidation;
        this.f39143e = strArr;
        this.f39144f = z5;
    }

    private String d() {
        return "#" + Integer.toHexString(this.f39149a.getResources().getColor(R.color.checkout_color_accent) & 16777215);
    }

    private WpwlOptions f() {
        WpwlOptions wpwlOptions = new WpwlOptions();
        wpwlOptions.addValue("cardNumberError", "Card number entered is not valid");
        wpwlOptions.addValue("cardHolderError", "Card holder name is not valid");
        wpwlOptions.addValue("expiryMonthError", "Card expiration date is not valid, use MM/YY format");
        wpwlOptions.addValue("expiryYearError", "Card expiration date is not valid, use MM/YY format");
        wpwlOptions.addValue("cvvError", "Security code must contain 3 or 4 digits");
        return wpwlOptions;
    }

    private WpwlOptions g() {
        WpwlOptions wpwlOptions = new WpwlOptions();
        wpwlOptions.addValue("cardNumber", "Credit Card Number");
        wpwlOptions.addValue("cardHolder", "Name of Card Holder");
        wpwlOptions.addValue("expiryDate", "Expiration Date");
        wpwlOptions.addValue("cvv", "Security Code or CVV");
        return wpwlOptions;
    }

    private String h() {
        return ON_BEFORE_SUBMIT_CARD_TEMPLATE;
    }

    private String i() {
        return ON_READY_TEMPLATE;
    }

    private WpwlOptions j() {
        WpwlOptions wpwlOptions = new WpwlOptions();
        wpwlOptions.addValue("cardNumberPlaceholder", "Long number on the front of your card");
        wpwlOptions.addValue("cardHolderPlaceholder", "Name as it appears on card");
        wpwlOptions.addValue("expiryDatePlaceholder", "Use MM/YY format");
        wpwlOptions.addValue("cvvPlaceholder", "Use 3 or 4 digit code");
        return wpwlOptions;
    }

    private WpwlOptions k() {
        WpwlOptions wpwlOptions = new WpwlOptions();
        Boolean bool = Boolean.FALSE;
        wpwlOptions.addValue("hideInitialPaymentForms", bool);
        wpwlOptions.addValue("requireCvv", bool);
        return wpwlOptions;
    }

    private boolean l() {
        CheckoutSkipCVVMode skipCVVMode = this.f39150b.getSkipCVVMode();
        return skipCVVMode == CheckoutSkipCVVMode.NEVER || skipCVVMode == CheckoutSkipCVVMode.FOR_STORED_CARDS;
    }

    private boolean m() {
        return this.f39150b.getSkipCVVMode() == CheckoutSkipCVVMode.NEVER;
    }

    public String a(String str) {
        if (str == null) {
            str = CheckoutHelper.getSystemLocale(this.f39149a);
        }
        if (str.length() > 2) {
            str = str.substring(0, 2);
        }
        return str.toLowerCase();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.a
    public Map<String, String> b() {
        Map<String, String> b7 = super.b();
        b7.put("{checkout_color_accent}", d());
        b7.put("{locale}", a(this.f39150b.getLocale()));
        b7.put("{brandDetectionPriority}", e());
        b7.put("{brands}", String.join(" ", this.f39143e));
        b7.put("{isTokenForm}", String.valueOf(this.f39144f));
        b7.put("{requireCvv}", String.valueOf(l()));
        b7.put("{registrations.requireCvv}", String.valueOf(m()));
        b7.put("{checkout_layout_hint_card_number}", this.f39149a.getString(R.string.checkout_layout_hint_card_number));
        b7.put("{checkout_layout_hint_card_holder}", this.f39149a.getString(R.string.checkout_layout_hint_card_holder));
        b7.put("{checkout_layout_hint_card_expiration_date}", this.f39149a.getString(R.string.checkout_layout_hint_card_expiration_date));
        b7.put("{checkout_layout_hint_card_cvv}", this.f39149a.getString(R.string.checkout_layout_hint_card_cvv));
        b7.put("{checkout_helper_card_number}", this.f39149a.getString(R.string.checkout_helper_card_number));
        b7.put("{checkout_helper_card_holder}", this.f39149a.getString(R.string.checkout_helper_card_holder));
        b7.put("{checkout_helper_expiry_date}", this.f39149a.getString(R.string.checkout_helper_expiry_date));
        b7.put("{checkout_helper_cvv}", this.f39149a.getString(R.string.checkout_helper_cvv));
        b7.put("{checkout_error_card_number_invalid}", this.f39149a.getString(R.string.checkout_error_card_number_invalid));
        b7.put("{checkout_error_card_holder_invalid}", this.f39149a.getString(R.string.checkout_error_card_holder_invalid));
        b7.put("{checkout_error_expiry_date_invalid}", this.f39149a.getString(R.string.checkout_error_expiry_date_invalid));
        b7.put("{checkout_error_cvv_invalid}", this.f39149a.getString(R.string.checkout_error_cvv_invalid));
        b7.put("{payNow}", this.f39149a.getString(R.string.checkout_layout_text_pay));
        return b7;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.a
    public String c() {
        WpwlOptions wpwlOptions = new WpwlOptions();
        wpwlOptions.addValue("style", "plain");
        Boolean bool = Boolean.TRUE;
        wpwlOptions.addValue("enableSAQACompliance", bool);
        wpwlOptions.addValue("requireCvv", bool);
        wpwlOptions.addValue("locale", "en");
        wpwlOptions.addValue("brandDetection", bool);
        wpwlOptions.addValue("brandDetectionType", "binlist");
        wpwlOptions.addValue("brandDetectionPriority", new String[]{"VISA", "MAESTRO", "MASTER", CheckoutConstants.PaymentBrands.AMEX});
        wpwlOptions.addValue("labels", g());
        wpwlOptions.addValue("placeholders", j());
        wpwlOptions.addValue("errorMessages", f());
        wpwlOptions.addJSFunction("onReady", i());
        wpwlOptions.addJSFunction("onBeforeSubmitCard", h());
        wpwlOptions.addValue("registrations", k());
        return wpwlOptions.getWpwlConfigurations() + ";";
    }

    public String e() {
        return B.q(new StringBuilder("[\""), String.join("\",\"", this.f39142d.getBrandDetectionPriority() != null ? (String[]) this.f39142d.getBrandDetectionPriority().toArray(new String[0]) : this.f39143e), "\"]");
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.a
    public String formatHtml(String str) {
        return super.formatHtml(str.replace("{css}", "body {\n                background-color: #ffffff;\n                font-family: sans-serif;\n            }\n\n            .cp_submit_button {\n                width: 100%;\n                background-color: {checkout_color_accent};\n                color: white;\n                border: 0;\n                padding: 20px;\n                font-size: large;\n            }\n\n            .wpwl-control {\n                background: transparent;\n                border: none;\n                border-bottom: 1px solid #000000;\n            }\n\n            .wpwl-wrapper {\n                margin: 20px auto;\n            }").replace("{wpwl}", c()).replace("{submitButton}", "<button id=\"cp_submit_button\" class=\"cp_submit_button\">{payNow}</button>"));
    }
}
