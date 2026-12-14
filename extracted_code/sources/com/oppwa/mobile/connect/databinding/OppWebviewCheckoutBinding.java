package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppWebviewCheckoutBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39516a;
    public final OppLayoutActionbarBinding header;
    public final FrameLayout headerLayout;

    private OppWebviewCheckoutBinding(RelativeLayout relativeLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, FrameLayout frameLayout) {
        this.f39516a = relativeLayout;
        this.header = oppLayoutActionbarBinding;
        this.headerLayout = frameLayout;
    }

    public static OppWebviewCheckoutBinding bind(View view) {
        int i10 = R.id.header;
        View l10 = Qb.a.l(view, i10);
        if (l10 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
            int i11 = R.id.header_layout;
            FrameLayout frameLayout = (FrameLayout) Qb.a.l(view, i11);
            if (frameLayout != null) {
                return new OppWebviewCheckoutBinding((RelativeLayout) view, bind, frameLayout);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppWebviewCheckoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppWebviewCheckoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_webview_checkout, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39516a;
    }
}
