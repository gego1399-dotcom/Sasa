package io.flutter.view;

import android.hardware.display.DisplayManager;

/* loaded from: classes.dex */
public final class q implements DisplayManager.DisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayManager f47616a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f47617b;

    public q(s sVar, DisplayManager displayManager) {
        this.f47617b = sVar;
        this.f47616a = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i10) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i10) {
        if (i10 == 0) {
            float refreshRate = this.f47616a.getDisplay(0).getRefreshRate();
            s sVar = this.f47617b;
            sVar.f47622a = (long) (1.0E9d / refreshRate);
            sVar.f47623b.setRefreshRateFPS(refreshRate);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i10) {
    }
}
