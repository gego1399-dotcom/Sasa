package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppFragmentCopyAndPayBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39482a;
    public final OppLayoutActionbarBinding header;
    public final FrameLayout webViewContainer;

    private OppFragmentCopyAndPayBinding(ConstraintLayout constraintLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, FrameLayout frameLayout) {
        this.f39482a = constraintLayout;
        this.header = oppLayoutActionbarBinding;
        this.webViewContainer = frameLayout;
    }

    public static OppFragmentCopyAndPayBinding bind(View view) {
        int i10 = R.id.header;
        View l10 = Qb.a.l(view, i10);
        if (l10 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
            int i11 = R.id.web_view_container;
            FrameLayout frameLayout = (FrameLayout) Qb.a.l(view, i11);
            if (frameLayout != null) {
                return new OppFragmentCopyAndPayBinding((ConstraintLayout) view, bind, frameLayout);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentCopyAndPayBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentCopyAndPayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_copy_and_pay, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39482a;
    }
}
