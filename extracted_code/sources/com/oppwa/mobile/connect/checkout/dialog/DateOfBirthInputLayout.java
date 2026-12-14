package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import com.oppwa.mobile.connect.R;
import java.util.Date;

/* loaded from: classes4.dex */
public class DateOfBirthInputLayout extends InputLayout {

    /* renamed from: i, reason: collision with root package name */
    private C2702l f38894i;

    public DateOfBirthInputLayout(Context context) {
        super(context);
        b();
    }

    private void b() {
        this.f38894i = new C2702l();
        getEditText().addTextChangedListener(this.f38894i);
        getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.dateOfBirthMaxLength))});
        getEditText().setInputType(524308);
    }

    public Date getDateOfBirth() {
        return this.f38894i.a();
    }

    public void setInputValidator() {
        setInputValidator(C2707q.d());
    }

    public DateOfBirthInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public DateOfBirthInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        b();
    }

    public DateOfBirthInputLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        b();
    }
}
