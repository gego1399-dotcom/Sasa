package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.meta.CheckoutValidationResult;

/* loaded from: classes4.dex */
public class InputLayout extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private TextInputLayout f38959a;

    /* renamed from: b, reason: collision with root package name */
    private EditText f38960b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f38961c;

    /* renamed from: d, reason: collision with root package name */
    private c f38962d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f38963e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f38964f;

    /* renamed from: g, reason: collision with root package name */
    private d f38965g;

    /* renamed from: h, reason: collision with root package name */
    IPaymentFormListener f38966h;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (InputLayout.this.f38965g != null) {
                InputLayout.this.f38965g.a(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38968a;

        static {
            int[] iArr = new int[CheckoutValidationResult.values().length];
            f38968a = iArr;
            try {
                iArr[CheckoutValidationResult.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38968a[CheckoutValidationResult.NOT_VALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface c {
        int a();

        int a(CharSequence charSequence);

        CheckoutValidationResult a(String str, IPaymentFormListener iPaymentFormListener);
    }

    public interface d {
        void a(Editable editable);

        void a(boolean z5);
    }

    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f38969a;

        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public /* synthetic */ e(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f38969a);
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        private e(Parcel parcel) {
            super(parcel);
            this.f38969a = parcel.readInt();
        }
    }

    public InputLayout(Context context) {
        this(context, null);
    }

    private void b() {
        TextInputLayout textInputLayout = (TextInputLayout) findViewById(R.id.text_input_layout);
        this.f38959a = textInputLayout;
        textInputLayout.setErrorEnabled(true);
        EditText editText = (EditText) findViewById(R.id.edit_text);
        this.f38960b = editText;
        editText.setOnFocusChangeListener(new O(2, this));
        this.f38960b.addTextChangedListener(new a());
        TextView textView = (TextView) findViewById(R.id.helper_text_view);
        this.f38961c = textView;
        textView.setVisibility(4);
    }

    private void c() {
        if (this.f38961c.getVisibility() == 4) {
            this.f38961c.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.opp_helper_in));
            this.f38961c.setVisibility(0);
        }
    }

    public void clear() {
        clearError();
        a();
    }

    public void clearError() {
        this.f38959a.setError(null);
        this.f38961c.setText("");
        this.f38963e = false;
    }

    public EditText getEditText() {
        return this.f38960b;
    }

    public String getErrorText() {
        return this.f38961c.getText().toString();
    }

    public String getHelperText() {
        return this.f38961c.getHint() != null ? this.f38961c.getHint().toString() : "";
    }

    public TextView getHelperTextView() {
        return this.f38961c;
    }

    public String getHint() {
        if (this.f38959a.getHint() != null) {
            return this.f38959a.getHint().toString();
        }
        return null;
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return this.f38960b.getPaddingStart();
    }

    public String getText() {
        return this.f38960b.getText().toString();
    }

    public boolean hasError() {
        return this.f38963e;
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.f38960b.getText());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f38960b.getId() == R.id.edit_text) {
            this.f38960b.setId(View.generateViewId());
        }
        if (this.f38960b.getText().toString().isEmpty()) {
            return;
        }
        validate();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        this.f38960b.setId(eVar.f38969a);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        eVar.f38969a = this.f38960b.getId();
        return eVar;
    }

    public void setGravityForRTLLanguages() {
        this.f38960b.setTextDirection(3);
        this.f38960b.setEllipsize(TextUtils.TruncateAt.END);
        this.f38960b.setGravity(21);
    }

    public void setHelperText(String str) {
        this.f38961c.setHint(str);
    }

    public void setHint(String str) {
        this.f38959a.setHint(str);
    }

    public void setInputValidator(c cVar) {
        this.f38962d = cVar;
    }

    public void setListener(d dVar) {
        this.f38965g = dVar;
    }

    public void setNotEditableText(String str) {
        this.f38960b.setText(str);
        this.f38960b.setFocusable(false);
        this.f38960b.setBackgroundResource(0);
        a();
    }

    public void setOptional(boolean z5) {
        this.f38964f = z5;
    }

    public void setPaddingEnd(int i10) {
        EditText editText = this.f38960b;
        editText.setPaddingRelative(editText.getPaddingStart(), this.f38960b.getPaddingTop(), i10, this.f38960b.getPaddingBottom());
    }

    public void setPaddingStart(int i10) {
        EditText editText = this.f38960b;
        editText.setPaddingRelative(i10, editText.getPaddingTop(), this.f38960b.getPaddingEnd(), this.f38960b.getPaddingBottom());
    }

    public void setPaymentFormListener(IPaymentFormListener iPaymentFormListener) {
        this.f38966h = iPaymentFormListener;
    }

    public void setSelectionAtTheEnd() {
        EditText editText = this.f38960b;
        editText.setSelection(editText.getText().length());
    }

    public void setText(String str) {
        this.f38960b.setText(str);
    }

    public void showError(String str) {
        this.f38959a.setError(" ");
        c();
        this.f38961c.setText(str);
        this.f38963e = true;
    }

    public boolean validate() {
        if (!this.f38960b.isFocusable()) {
            return true;
        }
        if (this.f38962d == null) {
            a();
            return false;
        }
        int a2 = a(this.f38960b.getText());
        if (a2 == -1) {
            clearError();
            a();
        } else {
            showError(getContext().getString(a2));
        }
        return a2 == -1;
    }

    public InputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f38963e = false;
        this.f38964f = false;
        setSaveEnabled(true);
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        if (layoutInflater != null) {
            layoutInflater.inflate(R.layout.opp_layout_input, (ViewGroup) this, true);
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view, boolean z5) {
        if (!z5) {
            validate();
        } else {
            clearError();
            c();
        }
        d dVar = this.f38965g;
        if (dVar != null) {
            dVar.a(z5);
        }
    }

    private int a(CharSequence charSequence) {
        int i10 = b.f38968a[this.f38962d.a(charSequence.toString(), this.f38966h).ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return -1;
            }
            return this.f38962d.a();
        }
        if (TextUtils.isEmpty(charSequence) && this.f38964f) {
            return -1;
        }
        return this.f38962d.a(charSequence);
    }

    public InputLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet);
    }

    public InputLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet);
    }

    private void a() {
        this.f38961c.setVisibility(4);
    }
}
