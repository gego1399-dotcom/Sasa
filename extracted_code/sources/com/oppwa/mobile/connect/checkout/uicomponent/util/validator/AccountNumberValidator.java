package com.oppwa.mobile.connect.checkout.uicomponent.util.validator;

import android.content.Context;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class AccountNumberValidator extends InputValidator {

    /* renamed from: d, reason: collision with root package name */
    private final Pattern f39421d;

    public AccountNumberValidator(Context context, InputValidator.Watcher watcher) {
        super(context, watcher);
        this.f39421d = Pattern.compile("[a-zA-Z0-9]{3,64}");
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator
    public String checkForValidationError(String str) {
        if (str == null || str.isEmpty() || !this.f39421d.matcher(str).matches()) {
            return this.f39428a.getString(R.string.checkout_error_account_number_invalid);
        }
        return null;
    }
}
