package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutEditText;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppFragmentBlikPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39479a;
    public final CheckoutEditText blikCode;
    public final CheckoutTextView blikHelperTextView;
    public final CheckoutTextView blikLabelTextView;
    public final ImageView blikLogo;
    public final CheckoutTextView blikTermsAndConditionsTextView;
    public final OppLayoutActionbarBinding header;
    public final View overlapView;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final ScrollView paymentInfoScrollView;
    public final ProgressBar progressBar;
    public final CheckoutTextView progressText;

    private OppFragmentBlikPaymentInfoBinding(ConstraintLayout constraintLayout, CheckoutEditText checkoutEditText, CheckoutTextView checkoutTextView, CheckoutTextView checkoutTextView2, ImageView imageView, CheckoutTextView checkoutTextView3, OppLayoutActionbarBinding oppLayoutActionbarBinding, View view, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, ScrollView scrollView, ProgressBar progressBar, CheckoutTextView checkoutTextView4) {
        this.f39479a = constraintLayout;
        this.blikCode = checkoutEditText;
        this.blikHelperTextView = checkoutTextView;
        this.blikLabelTextView = checkoutTextView2;
        this.blikLogo = imageView;
        this.blikTermsAndConditionsTextView = checkoutTextView3;
        this.header = oppLayoutActionbarBinding;
        this.overlapView = view;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.paymentInfoScrollView = scrollView;
        this.progressBar = progressBar;
        this.progressText = checkoutTextView4;
    }

    public static OppFragmentBlikPaymentInfoBinding bind(View view) {
        View l10;
        View l11;
        int i10 = R.id.blik_code;
        CheckoutEditText checkoutEditText = (CheckoutEditText) Qb.a.l(view, i10);
        if (checkoutEditText != null) {
            i10 = R.id.blik_helper_text_view;
            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
            if (checkoutTextView != null) {
                i10 = R.id.blik_label_text_view;
                CheckoutTextView checkoutTextView2 = (CheckoutTextView) Qb.a.l(view, i10);
                if (checkoutTextView2 != null) {
                    i10 = R.id.blik_logo;
                    ImageView imageView = (ImageView) Qb.a.l(view, i10);
                    if (imageView != null) {
                        i10 = R.id.blik_terms_and_conditions_text_view;
                        CheckoutTextView checkoutTextView3 = (CheckoutTextView) Qb.a.l(view, i10);
                        if (checkoutTextView3 != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
                            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
                            i10 = R.id.overlap_view;
                            View l12 = Qb.a.l(view, i10);
                            if (l12 != null && (l11 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                                OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                                i10 = R.id.payment_info_header;
                                View l13 = Qb.a.l(view, i10);
                                if (l13 != null) {
                                    OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l13);
                                    i10 = R.id.payment_info_scroll_view;
                                    ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                                    if (scrollView != null) {
                                        i10 = R.id.progress_bar;
                                        ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
                                        if (progressBar != null) {
                                            i10 = R.id.progress_text;
                                            CheckoutTextView checkoutTextView4 = (CheckoutTextView) Qb.a.l(view, i10);
                                            if (checkoutTextView4 != null) {
                                                return new OppFragmentBlikPaymentInfoBinding((ConstraintLayout) view, checkoutEditText, checkoutTextView, checkoutTextView2, imageView, checkoutTextView3, bind, l12, bind2, bind3, scrollView, progressBar, checkoutTextView4);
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

    public static OppFragmentBlikPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentBlikPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_blik_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39479a;
    }
}
