package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppwaUiComponentContainerFragmentBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39529a;
    public final FragmentContainerView uiComponentContainer;

    private OppwaUiComponentContainerFragmentBinding(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.f39529a = constraintLayout;
        this.uiComponentContainer = fragmentContainerView;
    }

    public static OppwaUiComponentContainerFragmentBinding bind(View view) {
        int i10 = R.id.ui_component_container;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) Qb.a.l(view, i10);
        if (fragmentContainerView != null) {
            return new OppwaUiComponentContainerFragmentBinding((ConstraintLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppwaUiComponentContainerFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaUiComponentContainerFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_ui_component_container_fragment, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39529a;
    }
}
