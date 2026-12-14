package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppItemOrderDetailsBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayout f39502a;
    public final TextView orderItemAmount;
    public final TextView orderItemTitle;

    private OppItemOrderDetailsBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f39502a = linearLayout;
        this.orderItemAmount = textView;
        this.orderItemTitle = textView2;
    }

    public static OppItemOrderDetailsBinding bind(View view) {
        int i10 = R.id.order_item_amount;
        TextView textView = (TextView) Qb.a.l(view, i10);
        if (textView != null) {
            i10 = R.id.order_item_title;
            TextView textView2 = (TextView) Qb.a.l(view, i10);
            if (textView2 != null) {
                return new OppItemOrderDetailsBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppItemOrderDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemOrderDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_order_details, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public LinearLayout getRoot() {
        return this.f39502a;
    }
}
