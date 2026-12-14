package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppLayoutStorePaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayout f39513a;
    public final AppCompatCheckBox storePaymentInfoCheckbox;
    public final CheckoutTextView storePaymentInfoText;

    private OppLayoutStorePaymentInfoBinding(LinearLayout linearLayout, AppCompatCheckBox appCompatCheckBox, CheckoutTextView checkoutTextView) {
        this.f39513a = linearLayout;
        this.storePaymentInfoCheckbox = appCompatCheckBox;
        this.storePaymentInfoText = checkoutTextView;
    }

    public static OppLayoutStorePaymentInfoBinding bind(View view) {
        int i10 = R.id.store_payment_info_checkbox;
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) Qb.a.l(view, i10);
        if (appCompatCheckBox != null) {
            i10 = R.id.store_payment_info_text;
            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
            if (checkoutTextView != null) {
                return new OppLayoutStorePaymentInfoBinding((LinearLayout) view, appCompatCheckBox, checkoutTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppLayoutStorePaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppLayoutStorePaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_layout_store_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public LinearLayout getRoot() {
        return this.f39513a;
    }
}
