package com.oppwa.mobile.connect.checkout.uicomponent.util.view;

import android.widget.EditText;

/* loaded from: classes4.dex */
public class CardSecurityCodeEditTextWrapper extends EditTextWrapper {
    public CardSecurityCodeEditTextWrapper(EditText editText) {
        super(editText, 18);
        setMaxLength(4);
    }
}
