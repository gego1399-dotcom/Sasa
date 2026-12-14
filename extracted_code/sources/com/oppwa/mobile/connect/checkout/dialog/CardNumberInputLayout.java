package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.C2707q;

/* loaded from: classes4.dex */
public class CardNumberInputLayout extends InputLayout {

    /* renamed from: i, reason: collision with root package name */
    private String f38858i;

    /* renamed from: j, reason: collision with root package name */
    private C2711v f38859j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f38860k;

    public CardNumberInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f38860k = true;
        b();
    }

    private C2711v a(String str) {
        C2711v c2711v = new C2711v(' ', str);
        c2711v.a(true);
        return c2711v;
    }

    private void b() {
        getEditText().setInputType(524292);
        getEditText().setCustomSelectionActionModeCallback(new ActionModeCallbackC2699i());
    }

    private void setLengthFilter(String str) {
        getEditText().setFilters(new InputFilter[]{a(str == null ? getResources().getInteger(R.integer.cardNumberMaxLength) : str.length())});
    }

    private void setNumberInputFormatter(String str) {
        if (this.f38859j != null) {
            getEditText().removeTextChangedListener(this.f38859j);
        }
        this.f38859j = a(str);
        getEditText().addTextChangedListener(this.f38859j);
        getEditText().setText(getEditText().getText().toString());
        setSelectionAtTheEnd();
    }

    private void setNumberPattern(String str) {
        String a2 = a(getEditText().getText(), str);
        setLengthFilter(a2);
        setNumberInputFormatter(a2);
    }

    private void setNumberValidator(C2707q.n nVar) {
        setInputValidator(C2707q.a(this.f38859j, nVar));
    }

    public void setBrandDetected(boolean z5) {
        this.f38860k = z5;
    }

    public void setCardBrand(String str) {
        this.f38858i = str;
    }

    public void setNumberPatternAndValidator(String str, C2707q.n nVar) {
        setNumberPattern(str);
        setNumberValidator(nVar);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout
    public boolean validate() {
        String str = this.f38858i;
        if (str != null && !"CARD".equals(str) && this.f38860k) {
            return super.validate();
        }
        showError(getContext().getString(R.string.checkout_error_card_number_invalid));
        return false;
    }

    private String a(CharSequence charSequence, String str) {
        if (charSequence.length() <= str.length()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < charSequence.length() - str.length(); i10++) {
            sb2.append("#");
        }
        StringBuilder m = j0.f.m(str);
        m.append(sb2.toString());
        return m.toString();
    }

    public CardNumberInputLayout(Context context) {
        this(context, null);
    }

    public CardNumberInputLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet);
    }

    public CardNumberInputLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet);
    }

    private InputFilter a(int i10) {
        return new InputFilter.LengthFilter(i10);
    }
}
