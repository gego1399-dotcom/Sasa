package com.shakebugs.shake.internal;

import android.view.View;
import android.view.WindowManager;

/* loaded from: classes4.dex */
public final class E2 {

    /* renamed from: a, reason: collision with root package name */
    public final View f40075a;

    /* renamed from: b, reason: collision with root package name */
    public final WindowManager.LayoutParams f40076b;

    /* renamed from: c, reason: collision with root package name */
    public final int f40077c;

    /* renamed from: d, reason: collision with root package name */
    public final int f40078d;

    public E2(View view, WindowManager.LayoutParams layoutParams) {
        this.f40075a = view;
        this.f40076b = layoutParams;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f40078d = iArr[0];
        this.f40077c = iArr[1];
    }
}
