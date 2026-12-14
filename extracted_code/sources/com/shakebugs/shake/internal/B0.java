package com.shakebugs.shake.internal;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;

/* loaded from: classes4.dex */
public final class B0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f40043a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f40044b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h6 f40045c;

    public B0(h6 h6Var, float f6, float f10) {
        this.f40045c = h6Var;
        this.f40043a = f6;
        this.f40044b = f10;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view;
        View view2;
        View view3;
        WindowManager.LayoutParams b7;
        WindowManager windowManager;
        View view4;
        WindowManager.LayoutParams layoutParams;
        h6 h6Var = this.f40045c;
        view = h6Var.f40608j;
        h6Var.f40602d = view.getHeight();
        view2 = h6Var.f40608j;
        h6Var.f40603e = view2.getWidth();
        if (this.f40043a == -1.0f && this.f40044b == -1.0f) {
            h6Var.f40613q = null;
            b7 = h6Var.b();
            h6Var.f40613q = b7;
            windowManager = h6Var.f40599a;
            view4 = h6Var.f40608j;
            layoutParams = h6Var.f40613q;
            windowManager.updateViewLayout(view4, layoutParams);
        }
        view3 = h6Var.f40608j;
        view3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
