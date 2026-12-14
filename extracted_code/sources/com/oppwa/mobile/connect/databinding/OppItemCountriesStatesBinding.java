package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppItemCountriesStatesBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f39499a;

    private OppItemCountriesStatesBinding(TextView textView) {
        this.f39499a = textView;
    }

    public static OppItemCountriesStatesBinding bind(View view) {
        if (view != null) {
            return new OppItemCountriesStatesBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppItemCountriesStatesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppItemCountriesStatesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_item_countries_states, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public TextView getRoot() {
        return this.f39499a;
    }
}
