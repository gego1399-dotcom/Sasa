package com.oppwa.mobile.connect.checkout.uicomponent.util.validator;

import android.content.Context;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class RoutingNumberValidator extends InputValidator {

    /* renamed from: d, reason: collision with root package name */
    private final Pattern f39431d;

    public RoutingNumberValidator(Context context, InputValidator.Watcher watcher) {
        super(context, watcher);
        this.f39431d = Pattern.compile("[0-9]{1,9}");
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator
    public String checkForValidationError(String str) {
        if (str == null || str.isEmpty() || !this.f39431d.matcher(str).matches()) {
            return this.f39428a.getString(R.string.checkout_error_routing_number_invalid);
        }
        return null;
    }
}
