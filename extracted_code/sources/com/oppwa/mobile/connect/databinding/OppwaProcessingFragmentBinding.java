package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppwaProcessingFragmentBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39528a;
    public final OppLayoutActionbarBinding header;
    public final CheckoutTextView processingText;
    public final ProgressBar progressBar;

    private OppwaProcessingFragmentBinding(ConstraintLayout constraintLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, CheckoutTextView checkoutTextView, ProgressBar progressBar) {
        this.f39528a = constraintLayout;
        this.header = oppLayoutActionbarBinding;
        this.processingText = checkoutTextView;
        this.progressBar = progressBar;
    }

    public static OppwaProcessingFragmentBinding bind(View view) {
        int i10 = R.id.header;
        View l10 = Qb.a.l(view, i10);
        if (l10 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
            int i11 = R.id.processing_text;
            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i11);
            if (checkoutTextView != null) {
                i11 = R.id.progress_bar;
                ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i11);
                if (progressBar != null) {
                    return new OppwaProcessingFragmentBinding((ConstraintLayout) view, bind, checkoutTextView, progressBar);
                }
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppwaProcessingFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaProcessingFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_processing_fragment, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39528a;
    }
}
