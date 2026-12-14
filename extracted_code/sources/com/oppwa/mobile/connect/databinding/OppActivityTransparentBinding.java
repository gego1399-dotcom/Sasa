package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppActivityTransparentBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39475a;

    private OppActivityTransparentBinding(ConstraintLayout constraintLayout) {
        this.f39475a = constraintLayout;
    }

    public static OppActivityTransparentBinding bind(View view) {
        if (view != null) {
            return new OppActivityTransparentBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppActivityTransparentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppActivityTransparentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_activity_transparent, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39475a;
    }
}
