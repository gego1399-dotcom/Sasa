package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppFragmentOrderSummaryBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39491a;
    public final ImageView brandLogo;
    public final TextView cardDescription;
    public final OppLayoutActionbarBinding header;
    public final LinearLayout orderDetailsLayout;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final ScrollView paymentInfoScrollView;
    public final TextView shippingAddress;
    public final LinearLayout shippingAddressLayout;
    public final View totalAmountDivider;
    public final LinearLayout totalAmountLayout;
    public final TextView totalAmountValue;

    private OppFragmentOrderSummaryBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, OppLayoutActionbarBinding oppLayoutActionbarBinding, LinearLayout linearLayout, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, ScrollView scrollView, TextView textView2, LinearLayout linearLayout2, View view, LinearLayout linearLayout3, TextView textView3) {
        this.f39491a = relativeLayout;
        this.brandLogo = imageView;
        this.cardDescription = textView;
        this.header = oppLayoutActionbarBinding;
        this.orderDetailsLayout = linearLayout;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoScrollView = scrollView;
        this.shippingAddress = textView2;
        this.shippingAddressLayout = linearLayout2;
        this.totalAmountDivider = view;
        this.totalAmountLayout = linearLayout3;
        this.totalAmountValue = textView3;
    }

    public static OppFragmentOrderSummaryBinding bind(View view) {
        View l10;
        View l11;
        View l12;
        int i10 = R.id.brand_logo;
        ImageView imageView = (ImageView) Qb.a.l(view, i10);
        if (imageView != null) {
            i10 = R.id.card_description;
            TextView textView = (TextView) Qb.a.l(view, i10);
            if (textView != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
                OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
                i10 = R.id.order_details_layout;
                LinearLayout linearLayout = (LinearLayout) Qb.a.l(view, i10);
                if (linearLayout != null && (l11 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                    OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                    i10 = R.id.payment_info_scroll_view;
                    ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                    if (scrollView != null) {
                        i10 = R.id.shipping_address;
                        TextView textView2 = (TextView) Qb.a.l(view, i10);
                        if (textView2 != null) {
                            i10 = R.id.shipping_address_layout;
                            LinearLayout linearLayout2 = (LinearLayout) Qb.a.l(view, i10);
                            if (linearLayout2 != null && (l12 = Qb.a.l(view, (i10 = R.id.total_amount_divider))) != null) {
                                i10 = R.id.total_amount_layout;
                                LinearLayout linearLayout3 = (LinearLayout) Qb.a.l(view, i10);
                                if (linearLayout3 != null) {
                                    i10 = R.id.total_amount_value;
                                    TextView textView3 = (TextView) Qb.a.l(view, i10);
                                    if (textView3 != null) {
                                        return new OppFragmentOrderSummaryBinding((RelativeLayout) view, imageView, textView, bind, linearLayout, bind2, scrollView, textView2, linearLayout2, l12, linearLayout3, textView3);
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

    public static OppFragmentOrderSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentOrderSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_order_summary, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39491a;
    }
}
