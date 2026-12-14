package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutEditText;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppLayoutInputBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayout f39510a;
    public final CheckoutEditText editText;
    public final CheckoutTextView helperTextView;
    public final TextInputLayout textInputLayout;

    private OppLayoutInputBinding(LinearLayout linearLayout, CheckoutEditText checkoutEditText, CheckoutTextView checkoutTextView, TextInputLayout textInputLayout) {
        this.f39510a = linearLayout;
        this.editText = checkoutEditText;
        this.helperTextView = checkoutTextView;
        this.textInputLayout = textInputLayout;
    }

    public static OppLayoutInputBinding bind(View view) {
        int i10 = R.id.edit_text;
        CheckoutEditText checkoutEditText = (CheckoutEditText) Qb.a.l(view, i10);
        if (checkoutEditText != null) {
            i10 = R.id.helper_text_view;
            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
            if (checkoutTextView != null) {
                i10 = R.id.text_input_layout;
                TextInputLayout textInputLayout = (TextInputLayout) Qb.a.l(view, i10);
                if (textInputLayout != null) {
                    return new OppLayoutInputBinding((LinearLayout) view, checkoutEditText, checkoutTextView, textInputLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppLayoutInputBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppLayoutInputBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_layout_input, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public LinearLayout getRoot() {
        return this.f39510a;
    }
}
