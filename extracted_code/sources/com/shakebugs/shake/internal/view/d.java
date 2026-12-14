package com.shakebugs.shake.internal.view;

import android.view.ViewTreeObserver;

/* loaded from: classes4.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaletteView f41346a;

    public d(PaletteView paletteView) {
        this.f41346a = paletteView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f41346a.h();
    }
}
