package com.google.android.material.datepicker;

import androidx.recyclerview.widget.C0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public final class g extends LinearLayoutManager {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31281b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f31282c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, int i10, int i11) {
        super(i10, false);
        this.f31282c = kVar;
        this.f31281b = i11;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(C0 c0, int[] iArr) {
        int i10 = this.f31281b;
        k kVar = this.f31282c;
        if (i10 == 0) {
            iArr[0] = kVar.f31294K.getWidth();
            iArr[1] = kVar.f31294K.getWidth();
        } else {
            iArr[0] = kVar.f31294K.getHeight();
            iArr[1] = kVar.f31294K.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    public final void smoothScrollToPosition(RecyclerView recyclerView, C0 c0, int i10) {
        Gc.b bVar = new Gc.b(recyclerView.getContext());
        bVar.setTargetPosition(i10);
        startSmoothScroll(bVar);
    }
}
