package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppFragmentKlarnaInlineInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39487a;
    public final OppLayoutActionbarBinding header;
    public final View overlapView;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final RelativeLayout paymentInfo;
    public final ScrollView paymentInfoScrollView;
    public final ProgressBar progressBar;
    public final CheckoutTextView progressText;
    public final RelativeLayout progressView;

    private OppFragmentKlarnaInlineInfoBinding(RelativeLayout relativeLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, View view, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, RelativeLayout relativeLayout2, ScrollView scrollView, ProgressBar progressBar, CheckoutTextView checkoutTextView, RelativeLayout relativeLayout3) {
        this.f39487a = relativeLayout;
        this.header = oppLayoutActionbarBinding;
        this.overlapView = view;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfo = relativeLayout2;
        this.paymentInfoScrollView = scrollView;
        this.progressBar = progressBar;
        this.progressText = checkoutTextView;
        this.progressView = relativeLayout3;
    }

    public static OppFragmentKlarnaInlineInfoBinding bind(View view) {
        View l10;
        int i10 = R.id.header;
        View l11 = Qb.a.l(view, i10);
        if (l11 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l11);
            i10 = R.id.overlap_view;
            View l12 = Qb.a.l(view, i10);
            if (l12 != null && (l10 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l10);
                i10 = R.id.payment_info;
                RelativeLayout relativeLayout = (RelativeLayout) Qb.a.l(view, i10);
                if (relativeLayout != null) {
                    i10 = R.id.payment_info_scroll_view;
                    ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                    if (scrollView != null) {
                        i10 = R.id.progress_bar;
                        ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
                        if (progressBar != null) {
                            i10 = R.id.progress_text;
                            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
                            if (checkoutTextView != null) {
                                i10 = R.id.progress_view;
                                RelativeLayout relativeLayout2 = (RelativeLayout) Qb.a.l(view, i10);
                                if (relativeLayout2 != null) {
                                    return new OppFragmentKlarnaInlineInfoBinding((RelativeLayout) view, bind, l12, bind2, relativeLayout, scrollView, progressBar, checkoutTextView, relativeLayout2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentKlarnaInlineInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentKlarnaInlineInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_klarna_inline_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39487a;
    }
}
