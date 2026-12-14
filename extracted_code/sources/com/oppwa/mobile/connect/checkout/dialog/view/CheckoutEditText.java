package com.oppwa.mobile.connect.checkout.dialog.view;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.textfield.TextInputEditText;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public class CheckoutEditText extends TextInputEditText {

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f39257b = {R.attr.state_error};

    /* renamed from: a, reason: collision with root package name */
    private boolean f39258a;

    public CheckoutEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        Typeface a2 = a.a(context, attributeSet, R.styleable.CheckoutView, R.styleable.CheckoutView_typeface);
        if (a2 != null) {
            setTypeface(a2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (!this.f39258a) {
            return super.onCreateDrawableState(i10);
        }
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        View.mergeDrawableStates(onCreateDrawableState, f39257b);
        return onCreateDrawableState;
    }

    public void setErrorState(boolean z5) {
        if (this.f39258a != z5) {
            this.f39258a = z5;
            refreshDrawableState();
        }
    }

    public CheckoutEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet);
    }

    public CheckoutEditText(Context context) {
        super(context, null);
    }
}
