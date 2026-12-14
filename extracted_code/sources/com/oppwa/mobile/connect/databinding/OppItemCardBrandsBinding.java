package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppItemCardBrandsBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final FrameLayout f39498a;
    public final RelativeLayout cardBrandBorder;
    public final ImageView cardBrandLogo;
    public final ImageView expandBrandSelectionImageview;
    public final ProgressBar loadingPanel;

    private OppItemCardBrandsBinding(FrameLayout frameLayout, RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ProgressBar progressBar) {
        this.f39498a = frameLayout;
        this.cardBrandBorder = relativeLayout;
        this.cardBrandLogo = imageView;
        this.expandBrandSelectionImageview = imageView2;
        this.loadingPanel = progressBar;
    }

    public static OppItemCardBrandsBinding bind(View view) {
        int i10 = R.id.card_brand_border;
        RelativeLayout relativeLayout = (RelativeLayout) Qb.a.l(view, i10);
        if (relativeLayout != null) {
            i10 = R.id.card_brand_logo;
            ImageView imageView = (ImageView) Qb.a.l(view, i10);
            if (imageView != null) {
                i10 = R.id.expand_brand_selection_imageview;
                ImageView imageView2 = (ImageView) Qb.a.l(view, i10);
                if (imageView2 != null) {
                    i10 = R.id.loading_panel;
                    ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
                    if (progressBar != null) {
                        return new OppItemCardBrandsBinding((FrameLayout) view, relativeLayout, imageView, imageView2, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppItemCardBrandsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemCardBrandsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_card_brands, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public FrameLayout getRoot() {
        return this.f39498a;
    }
}
