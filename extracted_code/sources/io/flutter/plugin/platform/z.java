package io.flutter.plugin.platform;

import L.I;
import android.os.Build;

/* loaded from: classes4.dex */
public final class z implements io.flutter.view.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f47496a;

    public z(I i10) {
        this.f47496a = i10;
    }

    @Override // io.flutter.view.m
    public final void onTrimMemory(int i10) {
        if (i10 != 80 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.f47496a.f9421c = true;
    }
}
