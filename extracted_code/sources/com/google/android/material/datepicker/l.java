package com.google.android.material.datepicker;

import B.a1;
import D4.AbstractC0257e;
import Na.Q;
import R1.I0;
import R1.J0;
import R1.L0;
import R1.N;
import R1.W;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.CheckableImageButton;
import com.talabat.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import x8.AbstractC5192a;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public final class l<S> extends DialogInterfaceOnCancelListenerC1322v {

    /* renamed from: D, reason: collision with root package name */
    public final LinkedHashSet f31299D;

    /* renamed from: E, reason: collision with root package name */
    public final LinkedHashSet f31300E;

    /* renamed from: F, reason: collision with root package name */
    public int f31301F;

    /* renamed from: G, reason: collision with root package name */
    public s f31302G;

    /* renamed from: H, reason: collision with root package name */
    public CalendarConstraints f31303H;

    /* renamed from: I, reason: collision with root package name */
    public k f31304I;

    /* renamed from: J, reason: collision with root package name */
    public int f31305J;

    /* renamed from: K, reason: collision with root package name */
    public CharSequence f31306K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f31307L;

    /* renamed from: M, reason: collision with root package name */
    public int f31308M;

    /* renamed from: N, reason: collision with root package name */
    public int f31309N;

    /* renamed from: O, reason: collision with root package name */
    public CharSequence f31310O;

    /* renamed from: O0, reason: collision with root package name */
    public CharSequence f31311O0;

    /* renamed from: P, reason: collision with root package name */
    public int f31312P;

    /* renamed from: P0, reason: collision with root package name */
    public CharSequence f31313P0;

    /* renamed from: Q, reason: collision with root package name */
    public CharSequence f31314Q;

    /* renamed from: R, reason: collision with root package name */
    public int f31315R;

    /* renamed from: S, reason: collision with root package name */
    public CharSequence f31316S;

    /* renamed from: T, reason: collision with root package name */
    public int f31317T;

    /* renamed from: V, reason: collision with root package name */
    public CharSequence f31318V;

    /* renamed from: W, reason: collision with root package name */
    public TextView f31319W;

    /* renamed from: X, reason: collision with root package name */
    public CheckableImageButton f31320X;

    /* renamed from: Y, reason: collision with root package name */
    public Tc.g f31321Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f31322Z;

    public l() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f31299D = new LinkedHashSet();
        this.f31300E = new LinkedHashSet();
    }

    public static int g0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Month month = new Month(u.b());
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding);
        int i10 = month.f31267d;
        return ((i10 - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i10) + (dimensionPixelOffset * 2);
    }

    public static boolean h0(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(kc.d.K(context, R.attr.materialCalendarStyle, k.class.getCanonicalName()).data, new int[]{i10});
        boolean z5 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z5;
    }

    public final void f0() {
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f31299D.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f31301F = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f31303H = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f31305J = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f31306K = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f31308M = bundle.getInt("INPUT_MODE_KEY");
        this.f31309N = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f31310O = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f31312P = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f31314Q = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f31315R = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f31316S = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f31317T = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f31318V = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence = this.f31306K;
        if (charSequence == null) {
            charSequence = requireContext().getResources().getText(this.f31305J);
        }
        this.f31311O0 = charSequence;
        if (charSequence != null) {
            CharSequence[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            if (split.length > 1) {
                charSequence = split[0];
            }
        } else {
            charSequence = null;
        }
        this.f31313P0 = charSequence;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v
    public final Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        requireContext();
        int i10 = this.f31301F;
        if (i10 == 0) {
            f0();
            throw null;
        }
        Dialog dialog = new Dialog(requireContext, i10);
        Context context = dialog.getContext();
        this.f31307L = h0(context, android.R.attr.windowFullscreen);
        this.f31321Y = new Tc.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC5339a.f58506o, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        this.f31321Y.i(context);
        this.f31321Y.k(ColorStateList.valueOf(color));
        Tc.g gVar = this.f31321Y;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = W.f13115a;
        gVar.j(decorView.getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.I
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f31307L ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        if (this.f31307L) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(g0(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(g0(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = W.f13115a;
        textView.setAccessibilityLiveRegion(1);
        this.f31320X = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f31319W = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        this.f31320X.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f31320X;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, Hf.c.D(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], Hf.c.D(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f31320X.setChecked(this.f31308M != 0);
        W.l(this.f31320X, null);
        CheckableImageButton checkableImageButton2 = this.f31320X;
        this.f31320X.setContentDescription(this.f31308M == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.f31320X.setOnClickListener(new Q(6, this));
        f0();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f31300E.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f31301F);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        CalendarConstraints calendarConstraints = this.f31303H;
        b bVar = new b();
        int i10 = b.f31271b;
        int i11 = b.f31271b;
        long j10 = calendarConstraints.f31255a.f31269f;
        long j11 = calendarConstraints.f31256b.f31269f;
        bVar.f31272a = Long.valueOf(calendarConstraints.f31258d.f31269f);
        int i12 = calendarConstraints.f31259e;
        CalendarConstraints.DateValidator dateValidator = calendarConstraints.f31257c;
        k kVar = this.f31304I;
        Month month = kVar == null ? null : kVar.f31290G;
        if (month != null) {
            bVar.f31272a = Long.valueOf(month.f31269f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", dateValidator);
        Month b7 = Month.b(j10);
        Month b8 = Month.b(j11);
        CalendarConstraints.DateValidator dateValidator2 = (CalendarConstraints.DateValidator) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l10 = bVar.f31272a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new CalendarConstraints(b7, b8, dateValidator2, l10 == null ? null : Month.b(l10.longValue()), i12));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f31305J);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f31306K);
        bundle.putInt("INPUT_MODE_KEY", this.f31308M);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f31309N);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f31310O);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f31312P);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f31314Q);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f31315R);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f31316S);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f31317T);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f31318V);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f31307L) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f31321Y);
            if (!this.f31322Z) {
                View findViewById = requireView().findViewById(R.id.fullscreen_header);
                ColorStateList c2 = AbstractC0257e.c(findViewById.getBackground());
                Integer valueOf = c2 != null ? Integer.valueOf(c2.getDefaultColor()) : null;
                int i10 = Build.VERSION.SDK_INT;
                boolean z5 = false;
                boolean z6 = valueOf == null || valueOf.intValue() == 0;
                int y6 = AbstractC5192a.y(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z6) {
                    valueOf = Integer.valueOf(y6);
                }
                Hf.c.Q(window, false);
                window.getContext();
                int d7 = i10 < 27 ? I1.a.d(AbstractC5192a.y(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(d7);
                boolean z10 = AbstractC5192a.D(0) || AbstractC5192a.D(valueOf.intValue());
                C3.c cVar = new C3.c(window.getDecorView());
                (i10 >= 35 ? new L0(window, cVar) : i10 >= 30 ? new J0(window, cVar) : new I0(window, cVar)).X(z10);
                boolean D10 = AbstractC5192a.D(y6);
                if (AbstractC5192a.D(d7) || (d7 == 0 && D10)) {
                    z5 = true;
                }
                C3.c cVar2 = new C3.c(window.getDecorView());
                int i11 = Build.VERSION.SDK_INT;
                (i11 >= 35 ? new L0(window, cVar2) : i11 >= 30 ? new J0(window, cVar2) : new I0(window, cVar2)).W(z5);
                a1 a1Var = new a1(findViewById, findViewById.getLayoutParams().height, findViewById.getPaddingTop());
                WeakHashMap weakHashMap = W.f13115a;
                N.c(findViewById, a1Var);
                this.f31322Z = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f31321Y, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new Kc.a(requireDialog(), rect));
        }
        requireContext();
        int i12 = this.f31301F;
        if (i12 == 0) {
            f0();
            throw null;
        }
        f0();
        CalendarConstraints calendarConstraints = this.f31303H;
        k kVar = new k();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i12);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.f31258d);
        kVar.setArguments(bundle);
        this.f31304I = kVar;
        s sVar = kVar;
        if (this.f31308M == 1) {
            f0();
            CalendarConstraints calendarConstraints2 = this.f31303H;
            s mVar = new m();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i12);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints2);
            mVar.setArguments(bundle2);
            sVar = mVar;
        }
        this.f31302G = sVar;
        this.f31319W.setText((this.f31308M == 1 && getResources().getConfiguration().orientation == 2) ? this.f31313P0 : this.f31311O0);
        f0();
        getContext();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public final void onStop() {
        this.f31302G.f31338D.clear();
        super.onStop();
    }
}
