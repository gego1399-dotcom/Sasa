package com.google.android.material.timepicker;

import R1.W;
import Ye.p;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.talabat.R;
import java.util.WeakHashMap;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public abstract class e extends ConstraintLayout {

    /* renamed from: p, reason: collision with root package name */
    public final p f31495p;

    /* renamed from: q, reason: collision with root package name */
    public int f31496q;

    /* renamed from: r, reason: collision with root package name */
    public final Tc.g f31497r;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        Tc.g gVar = new Tc.g();
        this.f31497r = gVar;
        Tc.h hVar = new Tc.h(0.5f);
        Dl.c e10 = gVar.f15743a.f15728a.e();
        e10.f3587e = hVar;
        e10.f3588f = hVar;
        e10.f3589g = hVar;
        e10.f3590h = hVar;
        gVar.setShapeAppearanceModel(e10.a());
        this.f31497r.k(ColorStateList.valueOf(-1));
        Tc.g gVar2 = this.f31497r;
        WeakHashMap weakHashMap = W.f13115a;
        setBackground(gVar2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58514x, R.attr.materialClockStyle, 0);
        this.f31496q = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f31495p = new p(6, this);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = W.f13115a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            p pVar = this.f31495p;
            handler.removeCallbacks(pVar);
            handler.post(pVar);
        }
    }

    public abstract void e();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        e();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            p pVar = this.f31495p;
            handler.removeCallbacks(pVar);
            handler.post(pVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i10) {
        this.f31497r.k(ColorStateList.valueOf(i10));
    }
}
