package com.google.android.material.datepicker;

import R1.W;
import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.C1353a0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.J0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k<S> extends s {

    /* renamed from: E, reason: collision with root package name */
    public int f31288E;

    /* renamed from: F, reason: collision with root package name */
    public CalendarConstraints f31289F;

    /* renamed from: G, reason: collision with root package name */
    public Month f31290G;

    /* renamed from: H, reason: collision with root package name */
    public int f31291H;

    /* renamed from: I, reason: collision with root package name */
    public d f31292I;

    /* renamed from: J, reason: collision with root package name */
    public RecyclerView f31293J;

    /* renamed from: K, reason: collision with root package name */
    public RecyclerView f31294K;

    /* renamed from: L, reason: collision with root package name */
    public View f31295L;

    /* renamed from: M, reason: collision with root package name */
    public View f31296M;

    /* renamed from: N, reason: collision with root package name */
    public View f31297N;

    /* renamed from: O, reason: collision with root package name */
    public View f31298O;

    public final void e0(Month month) {
        r rVar = (r) this.f31294K.getAdapter();
        int d7 = rVar.f31335h.f31255a.d(month);
        int d8 = d7 - rVar.f31335h.f31255a.d(this.f31290G);
        boolean z5 = Math.abs(d8) > 3;
        boolean z6 = d8 > 0;
        this.f31290G = month;
        if (z5 && z6) {
            this.f31294K.f0(d7 - 3);
            this.f31294K.post(new O1.a(d7, 3, this));
        } else if (!z5) {
            this.f31294K.post(new O1.a(d7, 3, this));
        } else {
            this.f31294K.f0(d7 + 3);
            this.f31294K.post(new O1.a(d7, 3, this));
        }
    }

    public final void f0(int i10) {
        this.f31291H = i10;
        if (i10 == 2) {
            this.f31293J.getLayoutManager().scrollToPosition(this.f31290G.f31266c - ((w) this.f31293J.getAdapter()).f31341h.f31289F.f31255a.f31266c);
            this.f31297N.setVisibility(0);
            this.f31298O.setVisibility(8);
            this.f31295L.setVisibility(8);
            this.f31296M.setVisibility(8);
            return;
        }
        if (i10 == 1) {
            this.f31297N.setVisibility(8);
            this.f31298O.setVisibility(0);
            this.f31295L.setVisibility(0);
            this.f31296M.setVisibility(0);
            e0(this.f31290G);
        }
    }

    @Override // androidx.fragment.app.I
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f31288E = bundle.getInt("THEME_RES_ID_KEY");
        this.f31289F = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f31290G = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.I
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        C1353a0 c1353a0;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f31288E);
        this.f31292I = new d(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.f31289F.f31255a;
        if (l.h0(contextThemeWrapper, R.attr.windowFullscreen)) {
            i10 = com.talabat.R.layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = com.talabat.R.layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View inflate = cloneInContext.inflate(i10, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.talabat.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.talabat.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.talabat.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.talabat.R.dimen.mtrl_calendar_days_of_week_height);
        int i12 = o.f31326d;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.talabat.R.dimen.mtrl_calendar_month_vertical_padding) * (i12 - 1)) + (resources.getDimensionPixelSize(com.talabat.R.dimen.mtrl_calendar_day_height) * i12) + resources.getDimensionPixelOffset(com.talabat.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(com.talabat.R.id.mtrl_calendar_days_of_week);
        W.l(gridView, new W1.d(1));
        int i13 = this.f31289F.f31259e;
        gridView.setAdapter((ListAdapter) (i13 > 0 ? new e(i13) : new e()));
        gridView.setNumColumns(month.f31267d);
        gridView.setEnabled(false);
        this.f31294K = (RecyclerView) inflate.findViewById(com.talabat.R.id.mtrl_calendar_months);
        getContext();
        this.f31294K.setLayoutManager(new g(this, i11, i11));
        this.f31294K.setTag("MONTHS_VIEW_GROUP_TAG");
        r rVar = new r(contextThemeWrapper, this.f31289F, new h(this));
        this.f31294K.setAdapter(rVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.talabat.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) inflate.findViewById(com.talabat.R.id.mtrl_calendar_year_selector_frame);
        this.f31293J = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f31293J.setLayoutManager(new GridLayoutManager(integer, 0));
            this.f31293J.setAdapter(new w(this));
            this.f31293J.g(new i(this));
        }
        if (inflate.findViewById(com.talabat.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(com.talabat.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            W.l(materialButton, new Dc.i(4, this));
            View findViewById = inflate.findViewById(com.talabat.R.id.month_navigation_previous);
            this.f31295L = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(com.talabat.R.id.month_navigation_next);
            this.f31296M = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f31297N = inflate.findViewById(com.talabat.R.id.mtrl_calendar_year_selector_frame);
            this.f31298O = inflate.findViewById(com.talabat.R.id.mtrl_calendar_day_selector_frame);
            f0(1);
            materialButton.setText(this.f31290G.c());
            this.f31294K.h(new j(this, rVar, materialButton));
            materialButton.setOnClickListener(new Dc.h(3, this));
            this.f31296M.setOnClickListener(new f(this, rVar, 1));
            this.f31295L.setOnClickListener(new f(this, rVar, 0));
        }
        if (!l.h0(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (c1353a0 = new C1353a0()).f22210a) != (recyclerView = this.f31294K)) {
            J0 j02 = c1353a0.f22211b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f22122Y0;
                if (arrayList != null) {
                    arrayList.remove(j02);
                }
                c1353a0.f22210a.setOnFlingListener(null);
            }
            c1353a0.f22210a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                c1353a0.f22210a.h(j02);
                c1353a0.f22210a.setOnFlingListener(c1353a0);
                new Scroller(c1353a0.f22210a.getContext(), new DecelerateInterpolator());
                c1353a0.f();
            }
        }
        this.f31294K.f0(rVar.f31335h.f31255a.d(this.f31290G));
        W.l(this.f31294K, new W1.d(2));
        return inflate;
    }

    @Override // androidx.fragment.app.I
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f31288E);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f31289F);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f31290G);
    }
}
