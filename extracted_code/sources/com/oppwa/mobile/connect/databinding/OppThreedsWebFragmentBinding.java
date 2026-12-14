package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppThreedsWebFragmentBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final FrameLayout f39515a;
    public final FrameLayout webViewContainer;

    private OppThreedsWebFragmentBinding(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f39515a = frameLayout;
        this.webViewContainer = frameLayout2;
    }

    public static OppThreedsWebFragmentBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new OppThreedsWebFragmentBinding(frameLayout, frameLayout);
    }

    public static OppThreedsWebFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppThreedsWebFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_threeds_web_fragment, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public FrameLayout getRoot() {
        return this.f39515a;
    }
}
