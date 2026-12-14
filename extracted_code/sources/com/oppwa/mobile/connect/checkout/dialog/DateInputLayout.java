package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.C2707q;
import com.oppwa.mobile.connect.utils.StringUtils;

/* loaded from: classes4.dex */
public class DateInputLayout extends InputLayout {

    /* renamed from: i, reason: collision with root package name */
    private C2701k f38893i;

    public DateInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private void b() {
        this.f38893i = new C2701k('/', 2);
        getEditText().addTextChangedListener(this.f38893i);
        getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.cardExpirationDateMaxLength))});
        getEditText().setInputType(524292);
    }

    public String getMonth() {
        if (isEmpty()) {
            return null;
        }
        return StringUtils.replaceNonstandardDigits(this.f38893i.a());
    }

    public String getYear() {
        if (isEmpty()) {
            return null;
        }
        return StringUtils.replaceNonstandardDigits(this.f38893i.b());
    }

    public void setInputValidator(C2707q.o oVar) {
        setInputValidator(C2707q.a(this.f38893i, oVar));
    }

    public DateInputLayout(Context context) {
        this(context, null);
    }

    public DateInputLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet);
    }

    public DateInputLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet);
    }
}
