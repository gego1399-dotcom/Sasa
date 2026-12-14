package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes3.dex */
public final class p implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f31331a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f31332b;

    public p(r rVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f31332b = rVar;
        this.f31331a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        MaterialCalendarGridView materialCalendarGridView = this.f31331a;
        o a2 = materialCalendarGridView.a();
        if (i10 < a2.a() || i10 > a2.c()) {
            return;
        }
        if (materialCalendarGridView.a().getItem(i10).longValue() >= ((DateValidatorPointForward) this.f31332b.f31336i.f31283a.f31289F.f31257c).f31262a) {
            throw null;
        }
    }
}
