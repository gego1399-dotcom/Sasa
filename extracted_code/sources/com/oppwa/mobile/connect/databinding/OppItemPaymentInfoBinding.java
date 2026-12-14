package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppItemPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39504a;
    public final ImageView markImageView;
    public final CheckoutTextView textView;

    private OppItemPaymentInfoBinding(RelativeLayout relativeLayout, ImageView imageView, CheckoutTextView checkoutTextView) {
        this.f39504a = relativeLayout;
        this.markImageView = imageView;
        this.textView = checkoutTextView;
    }

    public static OppItemPaymentInfoBinding bind(View view) {
        int i10 = R.id.mark_image_view;
        ImageView imageView = (ImageView) Qb.a.l(view, i10);
        if (imageView != null) {
            i10 = R.id.text_view;
            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
            if (checkoutTextView != null) {
                return new OppItemPaymentInfoBinding((RelativeLayout) view, imageView, checkoutTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppItemPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39504a;
    }
}
