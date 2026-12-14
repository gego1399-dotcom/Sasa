package com.oppwa.mobile.connect.checkout.uicomponent.util.view;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.widget.EditText;
import com.oppwa.mobile.connect.checkout.uicomponent.util.InputFormatter;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class EditTextWrapper {

    /* renamed from: g, reason: collision with root package name */
    private static final InputFilter[] f39432g = new InputFilter[0];

    /* renamed from: a, reason: collision with root package name */
    private final EditText f39433a;

    /* renamed from: b, reason: collision with root package name */
    private final TextWatcher f39434b;

    /* renamed from: c, reason: collision with root package name */
    private InputValidator f39435c;

    /* renamed from: d, reason: collision with root package name */
    private InputFormatter f39436d;

    /* renamed from: e, reason: collision with root package name */
    private InputWatcher f39437e;

    /* renamed from: f, reason: collision with root package name */
    private String f39438f = "";

    @FunctionalInterface
    public interface InputWatcher {
        void onInputChange(String str);
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EditTextWrapper.this.a(editable, this);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public EditTextWrapper(EditText editText, int i10) {
        this.f39433a = editText;
        editText.setInputType(i10);
        this.f39434b = a();
    }

    private void b() {
        if (this.f39433a.getText() != null) {
            EditText editText = this.f39433a;
            editText.setSelection(editText.getText().length());
        }
    }

    public void applyChanges() {
        if (this.f39433a.getText() != null) {
            this.f39434b.afterTextChanged(this.f39433a.getText());
        }
    }

    public EditText getEditText() {
        return this.f39433a;
    }

    public String getInput() {
        if (this.f39438f.isEmpty()) {
            return null;
        }
        return this.f39438f;
    }

    public boolean isInputValid() {
        InputValidator inputValidator = this.f39435c;
        return inputValidator == null || inputValidator.getError() == null;
    }

    public EditTextWrapper setInputMask(String str) {
        this.f39436d = new InputFormatter(str);
        return this;
    }

    public EditTextWrapper setInputValidator(InputValidator inputValidator) {
        this.f39435c = inputValidator;
        return this;
    }

    public EditTextWrapper setInputWatcher(InputWatcher inputWatcher) {
        this.f39437e = inputWatcher;
        return this;
    }

    public EditTextWrapper setMaxLength(int i10) {
        a(i10);
        return this;
    }

    public void validateInput() {
        InputValidator inputValidator = this.f39435c;
        if (inputValidator == null) {
            return;
        }
        inputValidator.validate(getInput());
    }

    private void a(int i10) {
        InputFilter[] filters = this.f39433a.getFilters();
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(i10);
        for (int i11 = 0; i11 < filters.length; i11++) {
            if (filters[i11] instanceof InputFilter.LengthFilter) {
                filters[i11] = lengthFilter;
                this.f39433a.setFilters(filters);
                return;
            }
        }
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[inputFilterArr.length - 1] = new InputFilter.LengthFilter(i10);
        this.f39433a.setFilters(inputFilterArr);
    }

    private TextWatcher a() {
        a aVar = new a();
        this.f39433a.addTextChangedListener(aVar);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Editable editable, TextWatcher textWatcher) {
        if (editable != null && editable.length() != 0) {
            InputFormatter inputFormatter = this.f39436d;
            if (inputFormatter != null) {
                a(editable, inputFormatter, textWatcher);
                this.f39438f = this.f39436d.getUnmaskedInput();
            } else {
                this.f39438f = editable.toString();
            }
            InputWatcher inputWatcher = this.f39437e;
            if (inputWatcher != null) {
                inputWatcher.onInputChange(this.f39438f);
            }
            validateInput();
            return;
        }
        this.f39438f = "";
    }

    private void a(Editable editable, InputFormatter inputFormatter, TextWatcher textWatcher) {
        this.f39433a.removeTextChangedListener(textWatcher);
        InputFilter[] filters = editable.getFilters();
        editable.setFilters(f39432g);
        inputFormatter.applyMask(editable);
        this.f39433a.setText(editable);
        b();
        editable.setFilters(filters);
        this.f39433a.addTextChangedListener(textWatcher);
    }
}
