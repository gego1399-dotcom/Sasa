package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppFragmentListPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39489a;
    public final OppLayoutActionbarBinding header;
    public final RelativeLayout listPaymentInfoView;
    public final ListView listView;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final FrameLayout paymentInfoHeader;
    public final ProgressBar progressBar;
    public final CheckoutTextView progressText;
    public final RelativeLayout progressView;

    private OppFragmentListPaymentInfoBinding(RelativeLayout relativeLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, RelativeLayout relativeLayout2, ListView listView, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, FrameLayout frameLayout, ProgressBar progressBar, CheckoutTextView checkoutTextView, RelativeLayout relativeLayout3) {
        this.f39489a = relativeLayout;
        this.header = oppLayoutActionbarBinding;
        this.listPaymentInfoView = relativeLayout2;
        this.listView = listView;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = frameLayout;
        this.progressBar = progressBar;
        this.progressText = checkoutTextView;
        this.progressView = relativeLayout3;
    }

    public static OppFragmentListPaymentInfoBinding bind(View view) {
        View l10;
        int i10 = R.id.header;
        View l11 = Qb.a.l(view, i10);
        if (l11 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l11);
            i10 = R.id.list_payment_info_view;
            RelativeLayout relativeLayout = (RelativeLayout) Qb.a.l(view, i10);
            if (relativeLayout != null) {
                i10 = R.id.list_view;
                ListView listView = (ListView) Qb.a.l(view, i10);
                if (listView != null && (l10 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                    OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l10);
                    i10 = R.id.payment_info_header;
                    FrameLayout frameLayout = (FrameLayout) Qb.a.l(view, i10);
                    if (frameLayout != null) {
                        i10 = R.id.progress_bar;
                        ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
                        if (progressBar != null) {
                            i10 = R.id.progress_text;
                            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
                            if (checkoutTextView != null) {
                                i10 = R.id.progress_view;
                                RelativeLayout relativeLayout2 = (RelativeLayout) Qb.a.l(view, i10);
                                if (relativeLayout2 != null) {
                                    return new OppFragmentListPaymentInfoBinding((RelativeLayout) view, bind, relativeLayout, listView, bind2, frameLayout, progressBar, checkoutTextView, relativeLayout2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentListPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentListPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_list_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39489a;
    }
}
