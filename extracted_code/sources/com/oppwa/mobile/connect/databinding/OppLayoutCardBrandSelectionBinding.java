package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppLayoutCardBrandSelectionBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39508a;
    public final RecyclerView cardBrandsRecyclerView;
    public final CheckoutTextView chooseCardType;

    private OppLayoutCardBrandSelectionBinding(RelativeLayout relativeLayout, RecyclerView recyclerView, CheckoutTextView checkoutTextView) {
        this.f39508a = relativeLayout;
        this.cardBrandsRecyclerView = recyclerView;
        this.chooseCardType = checkoutTextView;
    }

    public static OppLayoutCardBrandSelectionBinding bind(View view) {
        int i10 = R.id.card_brands_recycler_view;
        RecyclerView recyclerView = (RecyclerView) Qb.a.l(view, i10);
        if (recyclerView != null) {
            i10 = R.id.choose_card_type;
            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
            if (checkoutTextView != null) {
                return new OppLayoutCardBrandSelectionBinding((RelativeLayout) view, recyclerView, checkoutTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppLayoutCardBrandSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppLayoutCardBrandSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_layout_card_brand_selection, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39508a;
    }
}
