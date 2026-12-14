package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppItemPaymentBrandBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayout f39503a;
    public final ImageView listDisclosureImage;
    public final ProgressBar loadingPanel;
    public final RelativeLayout loadingPanelLayout;
    public final ImageView paymentBrandImage;
    public final TextView paymentBrandTitle;

    private OppItemPaymentBrandBinding(LinearLayout linearLayout, ImageView imageView, ProgressBar progressBar, RelativeLayout relativeLayout, ImageView imageView2, TextView textView) {
        this.f39503a = linearLayout;
        this.listDisclosureImage = imageView;
        this.loadingPanel = progressBar;
        this.loadingPanelLayout = relativeLayout;
        this.paymentBrandImage = imageView2;
        this.paymentBrandTitle = textView;
    }

    public static OppItemPaymentBrandBinding bind(View view) {
        int i10 = R.id.list_disclosure_image;
        ImageView imageView = (ImageView) Qb.a.l(view, i10);
        if (imageView != null) {
            i10 = R.id.loading_panel;
            ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
            if (progressBar != null) {
                i10 = R.id.loadingPanelLayout;
                RelativeLayout relativeLayout = (RelativeLayout) Qb.a.l(view, i10);
                if (relativeLayout != null) {
                    i10 = R.id.payment_brand_image;
                    ImageView imageView2 = (ImageView) Qb.a.l(view, i10);
                    if (imageView2 != null) {
                        i10 = R.id.payment_brand_title;
                        TextView textView = (TextView) Qb.a.l(view, i10);
                        if (textView != null) {
                            return new OppItemPaymentBrandBinding((LinearLayout) view, imageView, progressBar, relativeLayout, imageView2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppItemPaymentBrandBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemPaymentBrandBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_payment_brand, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public LinearLayout getRoot() {
        return this.f39503a;
    }
}
