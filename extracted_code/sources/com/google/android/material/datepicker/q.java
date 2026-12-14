package com.google.android.material.datepicker;

import R1.J;
import R1.W;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.G0;
import com.talabat.R;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class q extends G0 {

    /* renamed from: k, reason: collision with root package name */
    public final TextView f31333k;

    /* renamed from: l, reason: collision with root package name */
    public final MaterialCalendarGridView f31334l;

    public q(LinearLayout linearLayout, boolean z5) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f31333k = textView;
        WeakHashMap weakHashMap = W.f13115a;
        new J(3).b(textView, Boolean.TRUE);
        this.f31334l = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z5) {
            return;
        }
        textView.setVisibility(8);
    }
}
