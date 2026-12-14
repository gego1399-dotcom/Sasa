package com.oppwa.mobile.connect.checkout.uicomponent.util.validator;

import android.content.Context;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;

/* loaded from: classes4.dex */
public class CardSecurityCodeValidator extends InputValidator {

    /* renamed from: d, reason: collision with root package name */
    private final int f39426d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f39427e;

    public CardSecurityCodeValidator(Context context, InputValidator.Watcher watcher, int i10, boolean z5) {
        super(context, watcher);
        this.f39426d = i10;
        this.f39427e = z5;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator
    public String checkForValidationError(String str) {
        if (this.f39427e && (str == null || str.isEmpty())) {
            return null;
        }
        if (str == null || str.isEmpty() || str.length() != this.f39426d) {
            return this.f39426d == 4 ? this.f39428a.getString(R.string.checkout_error_security_code_invalid_amex) : this.f39428a.getString(R.string.checkout_error_security_code_invalid);
        }
        return null;
    }
}
