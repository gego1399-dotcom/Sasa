package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppwaPaymentMethodTokenListItemBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayout f39527a;
    public final ProgressBar loadingPanel;
    public final TextView paymentTokenErroredTitle;
    public final ImageView paymentTokenImage;
    public final TextView paymentTokenTitle;

    private OppwaPaymentMethodTokenListItemBinding(LinearLayout linearLayout, ProgressBar progressBar, TextView textView, ImageView imageView, TextView textView2) {
        this.f39527a = linearLayout;
        this.loadingPanel = progressBar;
        this.paymentTokenErroredTitle = textView;
        this.paymentTokenImage = imageView;
        this.paymentTokenTitle = textView2;
    }

    public static OppwaPaymentMethodTokenListItemBinding bind(View view) {
        int i10 = R.id.loading_panel;
        ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
        if (progressBar != null) {
            i10 = R.id.payment_token_errored_title;
            TextView textView = (TextView) Qb.a.l(view, i10);
            if (textView != null) {
                i10 = R.id.payment_token_image;
                ImageView imageView = (ImageView) Qb.a.l(view, i10);
                if (imageView != null) {
                    i10 = R.id.payment_token_title;
                    TextView textView2 = (TextView) Qb.a.l(view, i10);
                    if (textView2 != null) {
                        return new OppwaPaymentMethodTokenListItemBinding((LinearLayout) view, progressBar, textView, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppwaPaymentMethodTokenListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaPaymentMethodTokenListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_payment_method_token_list_item, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public LinearLayout getRoot() {
        return this.f39527a;
    }
}
