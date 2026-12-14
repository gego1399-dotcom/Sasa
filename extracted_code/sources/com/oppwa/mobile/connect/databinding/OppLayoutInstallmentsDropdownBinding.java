package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppLayoutInstallmentsDropdownBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayout f39511a;
    public final AppCompatSpinner numberOfInstallmentsSpinner;
    public final TextView spinnerTitle;

    private OppLayoutInstallmentsDropdownBinding(LinearLayout linearLayout, AppCompatSpinner appCompatSpinner, TextView textView) {
        this.f39511a = linearLayout;
        this.numberOfInstallmentsSpinner = appCompatSpinner;
        this.spinnerTitle = textView;
    }

    public static OppLayoutInstallmentsDropdownBinding bind(View view) {
        int i10 = R.id.number_of_installments_spinner;
        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) Qb.a.l(view, i10);
        if (appCompatSpinner != null) {
            i10 = R.id.spinner_title;
            TextView textView = (TextView) Qb.a.l(view, i10);
            if (textView != null) {
                return new OppLayoutInstallmentsDropdownBinding((LinearLayout) view, appCompatSpinner, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppLayoutInstallmentsDropdownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppLayoutInstallmentsDropdownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_layout_installments_dropdown, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public LinearLayout getRoot() {
        return this.f39511a;
    }
}
