package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f31493a;

    public b(ClockFaceView clockFaceView) {
        this.f31493a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f31493a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f31471s.f31481d) - clockFaceView.f31464A;
        if (height != clockFaceView.f31496q) {
            clockFaceView.f31496q = height;
            clockFaceView.e();
            ClockHandView clockHandView = clockFaceView.f31471s;
            clockHandView.f31489l = clockFaceView.f31496q;
            clockHandView.invalidate();
        }
        return true;
    }
}
