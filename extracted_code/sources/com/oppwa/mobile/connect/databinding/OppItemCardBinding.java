package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppItemCardBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39497a;
    public final ImageView groupedCardsItemImage;
    public final ProgressBar loadingPanel;

    private OppItemCardBinding(RelativeLayout relativeLayout, ImageView imageView, ProgressBar progressBar) {
        this.f39497a = relativeLayout;
        this.groupedCardsItemImage = imageView;
        this.loadingPanel = progressBar;
    }

    public static OppItemCardBinding bind(View view) {
        int i10 = R.id.grouped_cards_item_image;
        ImageView imageView = (ImageView) Qb.a.l(view, i10);
        if (imageView != null) {
            i10 = R.id.loading_panel;
            ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
            if (progressBar != null) {
                return new OppItemCardBinding((RelativeLayout) view, imageView, progressBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppItemCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_card, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39497a;
    }
}
