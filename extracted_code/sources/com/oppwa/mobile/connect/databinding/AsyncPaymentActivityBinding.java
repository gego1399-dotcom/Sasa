package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class AsyncPaymentActivityBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39472a;
    public final FragmentContainerView contentView;

    private AsyncPaymentActivityBinding(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.f39472a = constraintLayout;
        this.contentView = fragmentContainerView;
    }

    public static AsyncPaymentActivityBinding bind(View view) {
        int i10 = R.id.content_view;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) Qb.a.l(view, i10);
        if (fragmentContainerView != null) {
            return new AsyncPaymentActivityBinding((ConstraintLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static AsyncPaymentActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AsyncPaymentActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.async_payment_activity, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39472a;
    }
}
