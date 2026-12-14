package com.oppwa.mobile.connect.checkout.uicomponent.util.validator;

import android.content.Context;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class CardNumberValidator extends InputValidator {

    /* renamed from: d, reason: collision with root package name */
    private final boolean f39424d;

    /* renamed from: e, reason: collision with root package name */
    private final Matcher f39425e;

    public CardNumberValidator(Context context, InputValidator.Watcher watcher, String str, boolean z5) {
        super(context, watcher);
        this.f39424d = z5;
        this.f39425e = Pattern.compile(str).matcher("");
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator
    public String checkForValidationError(String str) {
        if (str == null || str.isEmpty() || !CardPaymentParams.isNumberValid(str, this.f39424d) || !this.f39425e.reset(str).matches()) {
            return this.f39428a.getString(R.string.checkout_error_card_number_invalid);
        }
        return null;
    }
}
