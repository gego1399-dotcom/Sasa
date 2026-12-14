package com.google.android.material.datepicker;

import androidx.recyclerview.widget.AbstractC1388s0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;

/* loaded from: classes3.dex */
public final class j extends AbstractC1388s0 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f31285f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f31286g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f31287h;

    public j(k kVar, r rVar, MaterialButton materialButton) {
        this.f31287h = kVar;
        this.f31285f = rVar;
        this.f31286g = materialButton;
    }

    @Override // androidx.recyclerview.widget.AbstractC1388s0
    public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        if (i10 == 0) {
            recyclerView.announceForAccessibility(this.f31286g.getText());
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1388s0
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        CalendarConstraints calendarConstraints = this.f31285f.f31335h;
        k kVar = this.f31287h;
        int findFirstVisibleItemPosition = i10 < 0 ? ((LinearLayoutManager) kVar.f31294K.getLayoutManager()).findFirstVisibleItemPosition() : ((LinearLayoutManager) kVar.f31294K.getLayoutManager()).findLastVisibleItemPosition();
        Calendar a2 = u.a(calendarConstraints.f31255a.f31264a);
        a2.add(2, findFirstVisibleItemPosition);
        kVar.f31290G = new Month(a2);
        Calendar a10 = u.a(calendarConstraints.f31255a.f31264a);
        a10.add(2, findFirstVisibleItemPosition);
        this.f31286g.setText(new Month(a10).c());
    }
}
