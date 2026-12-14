package com.shakebugs.shake.internal.view;

import android.view.View;

/* loaded from: classes4.dex */
public final class e implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaletteView f41347a;

    public e(PaletteView paletteView) {
        this.f41347a = paletteView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f41347a.c();
    }
}
