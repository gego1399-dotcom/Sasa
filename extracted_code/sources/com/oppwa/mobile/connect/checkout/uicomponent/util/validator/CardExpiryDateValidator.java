package com.oppwa.mobile.connect.checkout.uicomponent.util.validator;

import android.content.Context;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import java.util.Calendar;

/* loaded from: classes4.dex */
public class CardExpiryDateValidator extends InputValidator {

    /* renamed from: d, reason: collision with root package name */
    private final boolean f39422d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f39423e;

    public CardExpiryDateValidator(Context context, InputValidator.Watcher watcher, boolean z5, boolean z6) {
        super(context, watcher);
        this.f39422d = z5;
        this.f39423e = z6;
    }

    public static String extractMonth(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 2) {
            return str;
        }
        if (str.length() >= 2) {
            return str.substring(0, 2);
        }
        return null;
    }

    public static String extractYear(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() != 4) {
            if (str.length() == 6) {
                return str.substring(2);
            }
            return null;
        }
        return String.valueOf(Calendar.getInstance().get(1)).substring(0, 2) + str.substring(2);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator
    public String checkForValidationError(String str) {
        if (this.f39422d && (str == null || str.isEmpty())) {
            return null;
        }
        String extractMonth = extractMonth(str);
        String extractYear = extractYear(str);
        if (!CardPaymentParams.isExpiryMonthValid(extractMonth) || !CardPaymentParams.isExpiryYearValid(extractYear)) {
            return this.f39428a.getString(R.string.checkout_error_expiration_date_invalid);
        }
        if (this.f39423e || !CardPaymentParams.isCardExpired(extractMonth, extractYear)) {
            return null;
        }
        return this.f39428a.getString(R.string.checkout_error_expiration_date);
    }
}
