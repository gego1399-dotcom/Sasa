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
public final class OppItemPaymentTokenBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayout f39505a;
    public final ProgressBar loadingPanel;
    public final ImageView paymentTokenImage;
    public final TextView paymentTokenTitle;

    private OppItemPaymentTokenBinding(LinearLayout linearLayout, ProgressBar progressBar, ImageView imageView, TextView textView) {
        this.f39505a = linearLayout;
        this.loadingPanel = progressBar;
        this.paymentTokenImage = imageView;
        this.paymentTokenTitle = textView;
    }

    public static OppItemPaymentTokenBinding bind(View view) {
        int i10 = R.id.loading_panel;
        ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
        if (progressBar != null) {
            i10 = R.id.payment_token_image;
            ImageView imageView = (ImageView) Qb.a.l(view, i10);
            if (imageView != null) {
                i10 = R.id.payment_token_title;
                TextView textView = (TextView) Qb.a.l(view, i10);
                if (textView != null) {
                    return new OppItemPaymentTokenBinding((LinearLayout) view, progressBar, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppItemPaymentTokenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemPaymentTokenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_payment_token, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public LinearLayout getRoot() {
        return this.f39505a;
    }
}
