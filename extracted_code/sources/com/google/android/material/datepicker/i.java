package com.google.android.material.datepicker;

import android.graphics.Canvas;
import androidx.recyclerview.widget.AbstractC1373k0;
import androidx.recyclerview.widget.C0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public final class i extends AbstractC1373k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f31284a;

    public i(k kVar) {
        this.f31284a = kVar;
        u.c(null);
        u.c(null);
    }

    @Override // androidx.recyclerview.widget.AbstractC1373k0
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, C0 c0) {
        if ((recyclerView.getAdapter() instanceof w) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            this.f31284a.getClass();
            throw null;
        }
    }
}
