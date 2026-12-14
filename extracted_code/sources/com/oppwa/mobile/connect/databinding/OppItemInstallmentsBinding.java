package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppItemInstallmentsBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f39501a;

    private OppItemInstallmentsBinding(TextView textView) {
        this.f39501a = textView;
    }

    public static OppItemInstallmentsBinding bind(View view) {
        if (view != null) {
            return new OppItemInstallmentsBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppItemInstallmentsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemInstallmentsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_installments, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public TextView getRoot() {
        return this.f39501a;
    }
}
