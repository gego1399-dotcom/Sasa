package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppActivityCheckoutBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39474a;
    public final FrameLayout container;

    private OppActivityCheckoutBinding(RelativeLayout relativeLayout, FrameLayout frameLayout) {
        this.f39474a = relativeLayout;
        this.container = frameLayout;
    }

    public static OppActivityCheckoutBinding bind(View view) {
        int i10 = R.id.container;
        FrameLayout frameLayout = (FrameLayout) Qb.a.l(view, i10);
        if (frameLayout != null) {
            return new OppActivityCheckoutBinding((RelativeLayout) view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppActivityCheckoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppActivityCheckoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_activity_checkout, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39474a;
    }
}
