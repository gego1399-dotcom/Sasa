package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppLayoutActionbarBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39506a;
    public final ImageButton backButton;
    public final ImageButton closeButton;
    public final CheckoutTextView title;

    private OppLayoutActionbarBinding(RelativeLayout relativeLayout, ImageButton imageButton, ImageButton imageButton2, CheckoutTextView checkoutTextView) {
        this.f39506a = relativeLayout;
        this.backButton = imageButton;
        this.closeButton = imageButton2;
        this.title = checkoutTextView;
    }

    public static OppLayoutActionbarBinding bind(View view) {
        int i10 = R.id.back_button;
        ImageButton imageButton = (ImageButton) Qb.a.l(view, i10);
        if (imageButton != null) {
            i10 = R.id.close_button;
            ImageButton imageButton2 = (ImageButton) Qb.a.l(view, i10);
            if (imageButton2 != null) {
                i10 = R.id.title;
                CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
                if (checkoutTextView != null) {
                    return new OppLayoutActionbarBinding((RelativeLayout) view, imageButton, imageButton2, checkoutTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppLayoutActionbarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppLayoutActionbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_layout_actionbar, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39506a;
    }
}
