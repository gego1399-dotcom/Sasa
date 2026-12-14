package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC1361e0;
import androidx.recyclerview.widget.G0;
import com.talabat.R;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class w extends AbstractC1361e0 {

    /* renamed from: h, reason: collision with root package name */
    public final k f31341h;

    public w(k kVar) {
        this.f31341h = kVar;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public final int getItemCount() {
        return this.f31341h.f31289F.f31260f;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public final void onBindViewHolder(G0 g02, int i10) {
        v vVar = (v) g02;
        k kVar = this.f31341h;
        int i11 = kVar.f31289F.f31255a.f31266c + i10;
        vVar.f31340k.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i11)));
        TextView textView = vVar.f31340k;
        Context context = textView.getContext();
        textView.setContentDescription(u.b().get(1) == i11 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i11)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i11)));
        d dVar = kVar.f31292I;
        if (u.b().get(1) == i11) {
            c cVar = dVar.f31274b;
        } else {
            c cVar2 = dVar.f31273a;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public final G0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new v((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
