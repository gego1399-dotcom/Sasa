package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppwaPaymentMethodSelectionFragmentBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39526a;
    public final OppLayoutActionbarBinding header;
    public final TextView paymentBrandSectionTitle;
    public final RecyclerView paymentBrandsRecyclerView;
    public final TextView paymentCardsBrandSectionTitle;
    public final RecyclerView paymentCardsBrandsRecyclerView;
    public final RecyclerView paymentTokensRecyclerView;
    public final TextView paymentTokensSectionTitle;
    public final TextView totalAmountHeader;
    public final TextView totalAmountValue;
    public final LinearLayout totalAmountView;

    private OppwaPaymentMethodSelectionFragmentBinding(ConstraintLayout constraintLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, TextView textView, RecyclerView recyclerView, TextView textView2, RecyclerView recyclerView2, RecyclerView recyclerView3, TextView textView3, TextView textView4, TextView textView5, LinearLayout linearLayout) {
        this.f39526a = constraintLayout;
        this.header = oppLayoutActionbarBinding;
        this.paymentBrandSectionTitle = textView;
        this.paymentBrandsRecyclerView = recyclerView;
        this.paymentCardsBrandSectionTitle = textView2;
        this.paymentCardsBrandsRecyclerView = recyclerView2;
        this.paymentTokensRecyclerView = recyclerView3;
        this.paymentTokensSectionTitle = textView3;
        this.totalAmountHeader = textView4;
        this.totalAmountValue = textView5;
        this.totalAmountView = linearLayout;
    }

    public static OppwaPaymentMethodSelectionFragmentBinding bind(View view) {
        int i10 = R.id.header;
        View l10 = Qb.a.l(view, i10);
        if (l10 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
            i10 = R.id.payment_brand_section_title;
            TextView textView = (TextView) Qb.a.l(view, i10);
            if (textView != null) {
                i10 = R.id.payment_brands_recycler_view;
                RecyclerView recyclerView = (RecyclerView) Qb.a.l(view, i10);
                if (recyclerView != null) {
                    i10 = R.id.payment_cards_brand_section_title;
                    TextView textView2 = (TextView) Qb.a.l(view, i10);
                    if (textView2 != null) {
                        i10 = R.id.payment_cards_brands_recycler_view;
                        RecyclerView recyclerView2 = (RecyclerView) Qb.a.l(view, i10);
                        if (recyclerView2 != null) {
                            i10 = R.id.payment_tokens_recycler_view;
                            RecyclerView recyclerView3 = (RecyclerView) Qb.a.l(view, i10);
                            if (recyclerView3 != null) {
                                i10 = R.id.payment_tokens_section_title;
                                TextView textView3 = (TextView) Qb.a.l(view, i10);
                                if (textView3 != null) {
                                    i10 = R.id.total_amount_header;
                                    TextView textView4 = (TextView) Qb.a.l(view, i10);
                                    if (textView4 != null) {
                                        i10 = R.id.total_amount_value;
                                        TextView textView5 = (TextView) Qb.a.l(view, i10);
                                        if (textView5 != null) {
                                            i10 = R.id.total_amount_view;
                                            LinearLayout linearLayout = (LinearLayout) Qb.a.l(view, i10);
                                            if (linearLayout != null) {
                                                return new OppwaPaymentMethodSelectionFragmentBinding((ConstraintLayout) view, bind, textView, recyclerView, textView2, recyclerView2, recyclerView3, textView3, textView4, textView5, linearLayout);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppwaPaymentMethodSelectionFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaPaymentMethodSelectionFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_payment_method_selection_fragment, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39526a;
    }
}
