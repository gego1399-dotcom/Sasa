package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppItemGroupedCardsBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39500a;
    public final RecyclerView cardBrandsRecyclerView;
    public final ImageView listDisclosureImage;

    private OppItemGroupedCardsBinding(RelativeLayout relativeLayout, RecyclerView recyclerView, ImageView imageView) {
        this.f39500a = relativeLayout;
        this.cardBrandsRecyclerView = recyclerView;
        this.listDisclosureImage = imageView;
    }

    public static OppItemGroupedCardsBinding bind(View view) {
        int i10 = R.id.card_brands_recycler_view;
        RecyclerView recyclerView = (RecyclerView) Qb.a.l(view, i10);
        if (recyclerView != null) {
            i10 = R.id.list_disclosure_image;
            ImageView imageView = (ImageView) Qb.a.l(view, i10);
            if (imageView != null) {
                return new OppItemGroupedCardsBinding((RelativeLayout) view, recyclerView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppItemGroupedCardsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemGroupedCardsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_grouped_cards, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39500a;
    }
}
