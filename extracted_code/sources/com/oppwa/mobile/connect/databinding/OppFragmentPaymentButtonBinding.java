package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppFragmentPaymentButtonBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39492a;
    public final GooglepayButtonBinding googlepayLayout;
    public final ProgressBar loadingPanel;
    public final ImageButton paymentButton;

    private OppFragmentPaymentButtonBinding(RelativeLayout relativeLayout, GooglepayButtonBinding googlepayButtonBinding, ProgressBar progressBar, ImageButton imageButton) {
        this.f39492a = relativeLayout;
        this.googlepayLayout = googlepayButtonBinding;
        this.loadingPanel = progressBar;
        this.paymentButton = imageButton;
    }

    public static OppFragmentPaymentButtonBinding bind(View view) {
        int i10 = R.id.googlepay_layout;
        View l10 = Qb.a.l(view, i10);
        if (l10 != null) {
            GooglepayButtonBinding bind = GooglepayButtonBinding.bind(l10);
            int i11 = R.id.loading_panel;
            ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i11);
            if (progressBar != null) {
                i11 = R.id.payment_button;
                ImageButton imageButton = (ImageButton) Qb.a.l(view, i11);
                if (imageButton != null) {
                    return new OppFragmentPaymentButtonBinding((RelativeLayout) view, bind, progressBar, imageButton);
                }
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentPaymentButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentPaymentButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_payment_button, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39492a;
    }
}
