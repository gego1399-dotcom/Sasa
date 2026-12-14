package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class GooglepayButtonBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39473a;

    private GooglepayButtonBinding(RelativeLayout relativeLayout) {
        this.f39473a = relativeLayout;
    }

    public static GooglepayButtonBinding bind(View view) {
        if (view != null) {
            return new GooglepayButtonBinding((RelativeLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static GooglepayButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GooglepayButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.googlepay_button, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39473a;
    }
}
