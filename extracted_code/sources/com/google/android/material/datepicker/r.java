package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.AbstractC1361e0;
import androidx.recyclerview.widget.C1383p0;
import androidx.recyclerview.widget.G0;
import com.talabat.R;
import java.util.Calendar;

/* loaded from: classes3.dex */
public final class r extends AbstractC1361e0 {

    /* renamed from: h, reason: collision with root package name */
    public final CalendarConstraints f31335h;

    /* renamed from: i, reason: collision with root package name */
    public final h f31336i;

    /* renamed from: j, reason: collision with root package name */
    public final int f31337j;

    public r(ContextThemeWrapper contextThemeWrapper, CalendarConstraints calendarConstraints, h hVar) {
        Month month = calendarConstraints.f31255a;
        Month month2 = calendarConstraints.f31256b;
        Month month3 = calendarConstraints.f31258d;
        if (month.f31264a.compareTo(month3.f31264a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (month3.f31264a.compareTo(month2.f31264a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f31337j = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * o.f31326d) + (l.h0(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f31335h = calendarConstraints;
        this.f31336i = hVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public final int getItemCount() {
        return this.f31335h.f31261g;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public final long getItemId(int i10) {
        Calendar a2 = u.a(this.f31335h.f31255a.f31264a);
        a2.add(2, i10);
        return new Month(a2).f31264a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public final void onBindViewHolder(G0 g02, int i10) {
        q qVar = (q) g02;
        CalendarConstraints calendarConstraints = this.f31335h;
        Calendar a2 = u.a(calendarConstraints.f31255a.f31264a);
        a2.add(2, i10);
        Month month = new Month(a2);
        qVar.f31333k.setText(month.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) qVar.f31334l.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !month.equals(materialCalendarGridView.a().f31328a)) {
            new o(month, calendarConstraints);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public final G0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!l.h0(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new q(linearLayout, false);
        }
        linearLayout.setLayoutParams(new C1383p0(-1, this.f31337j));
        return new q(linearLayout, true);
    }
}
