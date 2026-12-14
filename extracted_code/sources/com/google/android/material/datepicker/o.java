package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.talabat.R;
import java.util.Calendar;

/* loaded from: classes3.dex */
public final class o extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public static final int f31326d = u.c(null).getMaximum(4);

    /* renamed from: e, reason: collision with root package name */
    public static final int f31327e = (u.c(null).getMaximum(7) + u.c(null).getMaximum(5)) - 1;

    /* renamed from: a, reason: collision with root package name */
    public final Month f31328a;

    /* renamed from: b, reason: collision with root package name */
    public d f31329b;

    /* renamed from: c, reason: collision with root package name */
    public final CalendarConstraints f31330c;

    public o(Month month, CalendarConstraints calendarConstraints) {
        this.f31328a = month;
        this.f31330c = calendarConstraints;
        throw null;
    }

    public final int a() {
        int i10 = this.f31330c.f31259e;
        Month month = this.f31328a;
        Calendar calendar = month.f31264a;
        int i11 = calendar.get(7);
        if (i10 <= 0) {
            i10 = calendar.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + month.f31267d : i12;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i10) {
        if (i10 < a() || i10 > c()) {
            return null;
        }
        int a2 = (i10 - a()) + 1;
        Calendar a10 = u.a(this.f31328a.f31264a);
        a10.set(5, a2);
        return Long.valueOf(a10.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.f31328a.f31268e) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f31327e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10 / this.f31328a.f31267d;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f31329b == null) {
            this.f31329b = new d(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int a2 = i10 - a();
        if (a2 >= 0) {
            Month month = this.f31328a;
            if (a2 < month.f31268e) {
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(a2 + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                if (getItem(i10) == null || textView == null) {
                    return textView;
                }
                textView.getContext();
                u.b().getTimeInMillis();
                throw null;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        if (getItem(i10) == null) {
            textView.getContext();
            u.b().getTimeInMillis();
            throw null;
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
